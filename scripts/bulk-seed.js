const BASE_URL = 'http://localhost:8080/api/requests';

const titleWords = ['Karanlık mod', 'Excel export', 'Bildirim ayarları', 'Mobil uygulama', 'Arama özelliği', 'Filtreleme', 'Toplu silme', 'Yorum ekleme', 'Grafik görünümü', 'Takvim entegrasyonu'];
const categories = ['Yeni Özellik', 'İyileştirme', 'Hata Bildirimi'];

function randomFrom(array) {
    return array[Math.floor(Math.random() * array.length)];
}

function generateRequest(index) {
    return {
        title: `${randomFrom(titleWords)} #${index}`,
        description: `Bu, otomatik oluşturulmuş test talebidir. Talep numarası: ${index}.`,
        category: randomFrom(categories),
        expectedBenefit: 'Test verisi olarak sisteme performans ve ölçek testi sağlar.',
    };
}

async function seedBulkData(count) {
    console.log(`${count} adet talep oluşturuluyor...`);
    let successCount = 0;
    let failCount = 0;

    for (let i = 1; i <= count; i++) {
        const body = generateRequest(i);
        try {
            const response = await fetch(BASE_URL, {
                method: 'POST',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify(body),
            });
            if (response.ok) {
                successCount++;
            } else {
                failCount++;
                if (failCount <= 3) {
                    const errorText = await response.text();
                    console.log(`HATA (status ${response.status}):`, errorText);
                }
            }
        } catch (error) {
            failCount++;
            if (failCount <= 3) {
                console.log('BAĞLANTI HATASI:', error.message);
            }
        }

        if (i % 100 === 0) {
            console.log(`${i}/${count} tamamlandı...`);
        }
    }

    console.log(`Bitti. Başarılı: ${successCount}, Başarısız: ${failCount}`);
}

seedBulkData(1000);