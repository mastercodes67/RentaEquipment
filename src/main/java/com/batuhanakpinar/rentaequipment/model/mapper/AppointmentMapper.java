package com.batuhanakpinar.rentaequipment.model.mapper;

import com.batuhanakpinar.rentaequipment.model.dto.AppointmentRequestDTO;
import com.batuhanakpinar.rentaequipment.model.dto.AppointmentResponseDTO;
import com.batuhanakpinar.rentaequipment.model.entity.Appointment;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface AppointmentMapper {
    @Mapping(source = "product.name" , target = "productName")
    AppointmentResponseDTO toResponseDTO(Appointment appointment);
    @Mapping(source = "productId" , target = "product.id")
    Appointment toEntity(AppointmentRequestDTO requestDTO);
    List<AppointmentResponseDTO> toResposeDTOList(List<Appointment> appointments);
}
