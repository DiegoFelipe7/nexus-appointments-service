CREATE TABLE appointments (
          id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
          branch_id UUID NOT NULL,
          doctor_id UUID NOT NULL,
          medical_service_id UUID NOT NULL,
          medical_service_name VARCHAR(150) NOT NULL,
          patient_id VARCHAR(50) NOT NULL,
          doctor_name VARCHAR(150) NOT NULL,
          patient_name VARCHAR(150) NOT NULL,
          document_type VARCHAR(20) NOT NULL,
          document_number VARCHAR(50) NOT NULL,
          start_at TIMESTAMP NOT NULL,
          end_at   TIMESTAMP NOT NULL,
          status VARCHAR(30) NOT NULL,
          notes TEXT,
          search_key TEXT,
          created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
          updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);
