--
-- PostgreSQL database dump
--


-- Dumped from database version 16.14 (Debian 16.14-1.pgdg13+1)
-- Dumped by pg_dump version 16.14 (Debian 16.14-1.pgdg13+1)

SET statement_timeout = 0;
SET lock_timeout = 0;
SET idle_in_transaction_session_timeout = 0;
SET client_encoding = 'UTF8';
SET standard_conforming_strings = on;
SELECT pg_catalog.set_config('search_path', '', false);
SET check_function_bodies = false;
SET xmloption = content;
SET client_min_messages = warning;
SET row_security = off;

SET default_tablespace = '';

SET default_table_access_method = heap;

--
-- Name: feature_requests; Type: TABLE; Schema: public; Owner: -
--

CREATE TABLE public.feature_requests (
    id uuid NOT NULL,
    attachment_data_url text,
    attachment_name character varying(255),
    category character varying(255) NOT NULL,
    created_at timestamp(6) without time zone NOT NULL,
    decision_note character varying(1000),
    description character varying(2000) NOT NULL,
    expected_benefit character varying(1000) NOT NULL,
    status character varying(255) NOT NULL,
    title character varying(255) NOT NULL,
    created_by_audit character varying(255),
    last_modified_at timestamp(6) without time zone,
    last_modified_by character varying(255),
    deleted boolean DEFAULT false NOT NULL,
    deleted_at timestamp without time zone,
    deleted_by character varying(255),
    CONSTRAINT feature_requests_category_check CHECK (((category)::text = ANY ((ARRAY['YENI_OZELLIK'::character varying, 'IYILESTIRME'::character varying, 'HATA_BILDIRIMI'::character varying])::text[]))),
    CONSTRAINT feature_requests_status_check CHECK (((status)::text = ANY ((ARRAY['DEGERLENDIRILIYOR'::character varying, 'PLANLANDI'::character varying, 'GELISTIRILIYOR'::character varying, 'TAMAMLANDI'::character varying, 'REDDEDILDI'::character varying])::text[])))
);


--
-- Name: status_history; Type: TABLE; Schema: public; Owner: -
--

CREATE TABLE public.status_history (
    id uuid NOT NULL,
    changed_at timestamp(6) without time zone NOT NULL,
    changed_by character varying(255) NOT NULL,
    feature_request_id uuid NOT NULL,
    new_status character varying(255) NOT NULL,
    note character varying(255),
    old_status character varying(255),
    CONSTRAINT status_history_new_status_check CHECK (((new_status)::text = ANY ((ARRAY['DEGERLENDIRILIYOR'::character varying, 'PLANLANDI'::character varying, 'GELISTIRILIYOR'::character varying, 'TAMAMLANDI'::character varying, 'REDDEDILDI'::character varying])::text[]))),
    CONSTRAINT status_history_old_status_check CHECK (((old_status)::text = ANY ((ARRAY['DEGERLENDIRILIYOR'::character varying, 'PLANLANDI'::character varying, 'GELISTIRILIYOR'::character varying, 'TAMAMLANDI'::character varying, 'REDDEDILDI'::character varying])::text[])))
);


--
-- Name: users; Type: TABLE; Schema: public; Owner: -
--

CREATE TABLE public.users (
    id uuid NOT NULL,
    email character varying(255) NOT NULL,
    full_name character varying(255) NOT NULL,
    password character varying(255) NOT NULL,
    role character varying(255) NOT NULL,
    CONSTRAINT users_role_check CHECK (((role)::text = ANY ((ARRAY['USER'::character varying, 'PRODUCT_OWNER'::character varying])::text[])))
);


--
-- Name: votes; Type: TABLE; Schema: public; Owner: -
--

CREATE TABLE public.votes (
    id uuid NOT NULL,
    created_at timestamp(6) without time zone NOT NULL,
    feature_request_id uuid NOT NULL,
    voter_id character varying(255) NOT NULL
);


--
-- Name: feature_requests feature_requests_pkey; Type: CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.feature_requests
    ADD CONSTRAINT feature_requests_pkey PRIMARY KEY (id);


--
-- Name: status_history status_history_pkey; Type: CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.status_history
    ADD CONSTRAINT status_history_pkey PRIMARY KEY (id);


--
-- Name: users uk6dotkott2kjsp8vw4d0m25fb7; Type: CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.users
    ADD CONSTRAINT uk6dotkott2kjsp8vw4d0m25fb7 UNIQUE (email);


--
-- Name: votes uknidhhtm696q85mwta8aq6qjbr; Type: CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.votes
    ADD CONSTRAINT uknidhhtm696q85mwta8aq6qjbr UNIQUE (feature_request_id, voter_id);


--
-- Name: users users_pkey; Type: CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.users
    ADD CONSTRAINT users_pkey PRIMARY KEY (id);


--
-- Name: votes votes_pkey; Type: CONSTRAINT; Schema: public; Owner: -
--

ALTER TABLE ONLY public.votes
    ADD CONSTRAINT votes_pkey PRIMARY KEY (id);


--
-- PostgreSQL database dump complete
--


