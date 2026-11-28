package com.apple.android.music.mediaapi.models.internals;

import bi.C10076o;
import dk.AbstractC18176d;
import dk.C18180h;
import dk.InterfaceC18177e;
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
import kotlin.jvm.internal.C19981l;
import p569bk.InterfaceC10091c;
import p627ek.InterfaceC18340c;
import p627ek.InterfaceC18341d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u0004\u0018\u00010\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0012\u001a\u0010\u0012\f\u0012\n \u0011*\u0004\u0018\u00010\u00100\u00100\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0014\u001a\n \u0011*\u0004\u0018\u00010\u00100\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0017\u001a\u00020\u00168\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/internals/FlexibleDateSerializer;", "Lbk/c;", "Ljava/util/Date;", "<init>", "()V", "Lek/d;", "encoder", "value", "", "serialize", "(Lek/d;Ljava/util/Date;)V", "Lek/c;", "decoder", "deserialize", "(Lek/c;)Ljava/util/Date;", "", "Ljava/time/format/DateTimeFormatter;", "kotlin.jvm.PlatformType", "parsers", "Ljava/util/List;", "serializeFormatter", "Ljava/time/format/DateTimeFormatter;", "Ldk/e;", "descriptor", "Ldk/e;", "getDescriptor", "()Ldk/e;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class FlexibleDateSerializer implements InterfaceC10091c<Date> {
    public static final FlexibleDateSerializer INSTANCE = new FlexibleDateSerializer();
    private static final List<DateTimeFormatter> parsers = C10076o.m14390t(DateTimeFormatter.ofPattern("yyyy-MM-dd"), DateTimeFormatter.ofPattern("yyyy-MM"), DateTimeFormatter.ofPattern("yyyy"));
    private static final DateTimeFormatter serializeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private static final InterfaceC18177e descriptor = C18180h.m24204a("Date", AbstractC18176d.i.f58471a);

    private FlexibleDateSerializer() {
    }

    @Override // p569bk.InterfaceC10098j, p569bk.InterfaceC10090b
    public InterfaceC18177e getDescriptor() {
        return descriptor;
    }

    @Override // p569bk.InterfaceC10090b
    public Date deserialize(InterfaceC18340c decoder) {
        C19981l.m26525g(decoder, "decoder");
        String strMo1954p0 = decoder.mo1954p0();
        Iterator<DateTimeFormatter> it = parsers.iterator();
        while (it.hasNext()) {
            try {
                TemporalAccessor temporalAccessor = it.next().parse(strMo1954p0);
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

    @Override // p569bk.InterfaceC10098j
    public void serialize(InterfaceC18341d encoder, Date value) {
        C19981l.m26525g(encoder, "encoder");
        if (value == null) {
            encoder.mo24116b0();
            return;
        }
        String str = serializeFormatter.format(value.toInstant().atZone(ZoneId.systemDefault()).toLocalDate());
        C19981l.m26524f(str, "format(...)");
        encoder.mo3426D0(str);
    }
}
