package dianafriptuleac.spotify_be.payloads;

import java.time.LocalDateTime;

public record ErrorsResponseDTO(String msg, LocalDateTime timeprint) {
}
