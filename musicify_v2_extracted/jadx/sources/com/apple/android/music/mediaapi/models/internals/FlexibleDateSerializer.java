package com.apple.android.music.mediaapi.models.internals;

import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoField;
import java.time.temporal.TemporalAccessor;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p042bi.o;
import p044bk.c;
import p088dk.d;
import p088dk.e;
import p088dk.h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u0004\u0018\u00010\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0012\u001a\u0010\u0012\f\u0012\n \u0011*\u0004\u0018\u00010\u00100\u00100\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0014\u001a\n \u0011*\u0004\u0018\u00010\u00100\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0017\u001a\u00020\u00168\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/FlexibleDateSerializer;", "Lbk/c;", "Ljava/util/Date;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Ljava/util/Date;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Ljava/util/Date;", "", "Ljava/time/format/DateTimeFormatter;", "kotlin.jvm.PlatformType", "parsers", "Ljava/util/List;", "serializeFormatter", "Ljava/time/format/DateTimeFormatter;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FlexibleDateSerializer implements c<Date> {
    public static final FlexibleDateSerializer INSTANCE = new FlexibleDateSerializer();
    private static final List<DateTimeFormatter> parsers = o.t(DateTimeFormatter.ofPattern("yyyy-MM-dd"), DateTimeFormatter.ofPattern("yyyy-MM"), DateTimeFormatter.ofPattern("yyyy"));
    private static final DateTimeFormatter serializeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private static final e descriptor = h.a("Date", d.i.f56960a);

    private FlexibleDateSerializer() {
    }

    @Override // p044bk.j, p044bk.b
    public e getDescriptor() {
        return descriptor;
    }

    @Override // p044bk.b
    public Date deserialize(ek.c decoder) {
        l.g(decoder, "decoder");
        String strP0 = decoder.p0();
        Iterator<DateTimeFormatter> it = parsers.iterator();
        while (it.hasNext()) {
            try {
                TemporalAccessor temporalAccessor = it.next().parse(strP0);
                int i10 = temporalAccessor.get(ChronoField.YEAR);
                ChronoField chronoField = ChronoField.MONTH_OF_YEAR;
                int i11 = temporalAccessor.isSupported(chronoField) ? temporalAccessor.get(chronoField) : 1;
                ChronoField chronoField2 = ChronoField.DAY_OF_MONTH;
                return Date.from(LocalDate.of(i10, i11, temporalAccessor.isSupported(chronoField2) ? temporalAccessor.get(chronoField2) : 1).atStartOfDay(ZoneId.systemDefault()).toInstant());
            } catch (DateTimeParseException unused) {
            }
        }
        return null;
    }

    @Override // p044bk.j
    public void serialize(ek.d encoder, Date value) {
        l.g(encoder, "encoder");
        if (value == null) {
            encoder.b0();
            return;
        }
        String str = serializeFormatter.format(value.toInstant().atZone(ZoneId.systemDefault()).toLocalDate());
        l.f(str, "format(...)");
        encoder.D0(str);
    }
}
