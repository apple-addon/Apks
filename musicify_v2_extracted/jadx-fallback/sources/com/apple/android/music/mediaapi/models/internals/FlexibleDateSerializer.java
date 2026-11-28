package com.apple.android.music.mediaapi.models.internals;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u0004\u0018\u00010\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0012\u001a\u0010\u0012\f\u0012\n \u0011*\u0004\u0018\u00010\u00100\u00100\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0014\u001a\n \u0011*\u0004\u0018\u00010\u00100\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0017\u001a\u00020\u00168\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/FlexibleDateSerializer;", "Lbk/c;", "Ljava/util/Date;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Ljava/util/Date;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Ljava/util/Date;", "", "Ljava/time/format/DateTimeFormatter;", "kotlin.jvm.PlatformType", "parsers", "Ljava/util/List;", "serializeFormatter", "Ljava/time/format/DateTimeFormatter;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FlexibleDateSerializer implements p044bk.c<java.util.Date> {
    public static final com.apple.android.music.mediaapi.models.internals.FlexibleDateSerializer INSTANCE = null;
    private static final p088dk.e descriptor = null;
    private static final java.util.List<java.time.format.DateTimeFormatter> parsers = null;
    private static final java.time.format.DateTimeFormatter serializeFormatter = null;

    static {
            com.apple.android.music.mediaapi.models.internals.FlexibleDateSerializer r0 = new com.apple.android.music.mediaapi.models.internals.FlexibleDateSerializer
            r0.<init>()
            com.apple.android.music.mediaapi.models.internals.FlexibleDateSerializer.INSTANCE = r0
            java.lang.String r0 = "yyyy-MM-dd"
            java.time.format.DateTimeFormatter r1 = java.time.format.DateTimeFormatter.ofPattern(r0)
            java.lang.String r2 = "yyyy-MM"
            java.time.format.DateTimeFormatter r2 = java.time.format.DateTimeFormatter.ofPattern(r2)
            java.lang.String r3 = "yyyy"
            java.time.format.DateTimeFormatter r3 = java.time.format.DateTimeFormatter.ofPattern(r3)
            java.time.format.DateTimeFormatter[] r1 = new java.time.format.DateTimeFormatter[]{r1, r2, r3}
            java.util.List r1 = p042bi.o.t(r1)
            com.apple.android.music.mediaapi.models.internals.FlexibleDateSerializer.parsers = r1
            java.time.format.DateTimeFormatter r0 = java.time.format.DateTimeFormatter.ofPattern(r0)
            com.apple.android.music.mediaapi.models.internals.FlexibleDateSerializer.serializeFormatter = r0
            java.lang.String r0 = "Date"
            dk.d$i r1 = dk.d.i.f56960a
            fk.g0 r0 = p088dk.h.a(r0, r1)
            com.apple.android.music.mediaapi.models.internals.FlexibleDateSerializer.descriptor = r0
            return
    }

    private FlexibleDateSerializer() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // p044bk.b
    public /* bridge */ /* synthetic */ java.lang.Object deserialize(ek.c r1) {
            r0 = this;
            java.util.Date r0 = r0.deserialize(r1)
            return r0
    }

    @Override // p044bk.b
    public java.util.Date deserialize(ek.c r7) {
            r6 = this;
            java.lang.String r6 = "decoder"
            kotlin.jvm.internal.l.g(r7, r6)
            java.lang.String r6 = r7.p0()
            java.util.List<java.time.format.DateTimeFormatter> r7 = com.apple.android.music.mediaapi.models.internals.FlexibleDateSerializer.parsers
            java.util.Iterator r7 = r7.iterator()
        Lf:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L55
            java.lang.Object r0 = r7.next()
            java.time.format.DateTimeFormatter r0 = (java.time.format.DateTimeFormatter) r0
            java.time.temporal.TemporalAccessor r0 = r0.parse(r6)     // Catch: java.time.format.DateTimeParseException -> Lf
            java.time.temporal.ChronoField r1 = java.time.temporal.ChronoField.YEAR     // Catch: java.time.format.DateTimeParseException -> Lf
            int r1 = r0.get(r1)     // Catch: java.time.format.DateTimeParseException -> Lf
            java.time.temporal.ChronoField r2 = java.time.temporal.ChronoField.MONTH_OF_YEAR     // Catch: java.time.format.DateTimeParseException -> Lf
            boolean r3 = r0.isSupported(r2)     // Catch: java.time.format.DateTimeParseException -> Lf
            r4 = 1
            if (r3 == 0) goto L33
            int r2 = r0.get(r2)     // Catch: java.time.format.DateTimeParseException -> Lf
            goto L34
        L33:
            r2 = r4
        L34:
            java.time.temporal.ChronoField r3 = java.time.temporal.ChronoField.DAY_OF_MONTH     // Catch: java.time.format.DateTimeParseException -> Lf
            boolean r5 = r0.isSupported(r3)     // Catch: java.time.format.DateTimeParseException -> Lf
            if (r5 == 0) goto L40
            int r4 = r0.get(r3)     // Catch: java.time.format.DateTimeParseException -> Lf
        L40:
            java.time.LocalDate r0 = java.time.LocalDate.of(r1, r2, r4)     // Catch: java.time.format.DateTimeParseException -> Lf
            java.time.ZoneId r1 = java.time.ZoneId.systemDefault()     // Catch: java.time.format.DateTimeParseException -> Lf
            java.time.ZonedDateTime r0 = r0.atStartOfDay(r1)     // Catch: java.time.format.DateTimeParseException -> Lf
            java.time.Instant r0 = r0.toInstant()     // Catch: java.time.format.DateTimeParseException -> Lf
            java.util.Date r6 = java.util.Date.from(r0)     // Catch: java.time.format.DateTimeParseException -> Lf
            return r6
        L55:
            r6 = 0
            return r6
    }

    @Override // p044bk.j, p044bk.b
    public p088dk.e getDescriptor() {
            r0 = this;
            dk.e r0 = com.apple.android.music.mediaapi.models.internals.FlexibleDateSerializer.descriptor
            return r0
    }

    @Override // p044bk.j
    public /* bridge */ /* synthetic */ void serialize(ek.d r1, java.lang.Object r2) {
            r0 = this;
            java.util.Date r2 = (java.util.Date) r2
            r0.serialize(r1, r2)
            return
    }

    public void serialize(ek.d r1, java.util.Date r2) {
            r0 = this;
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.l.g(r1, r0)
            if (r2 == 0) goto L26
            java.time.Instant r0 = r2.toInstant()
            java.time.ZoneId r2 = java.time.ZoneId.systemDefault()
            java.time.ZonedDateTime r0 = r0.atZone(r2)
            java.time.LocalDate r0 = r0.toLocalDate()
            java.time.format.DateTimeFormatter r2 = com.apple.android.music.mediaapi.models.internals.FlexibleDateSerializer.serializeFormatter
            java.lang.String r0 = r2.format(r0)
            java.lang.String r2 = "format(...)"
            kotlin.jvm.internal.l.f(r0, r2)
            r1.D0(r0)
            return
        L26:
            r1.b0()
            return
    }
}
