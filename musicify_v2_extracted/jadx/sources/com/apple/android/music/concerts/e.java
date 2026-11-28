package com.apple.android.music.concerts;

import android.content.Context;
import java.time.LocalDateTime;
import java.time.ZoneId;
import kotlin.Unit;
import kotlin.jvm.internal.C5267k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e extends C5267k implements p308oi.s<String, LocalDateTime, LocalDateTime, ZoneId, String, Unit> {
    @Override // p308oi.s
    public final Unit k(String str, LocalDateTime localDateTime, LocalDateTime localDateTime2, ZoneId zoneId, String str2) {
        LocalDateTime p8 = localDateTime;
        LocalDateTime p10 = localDateTime2;
        ZoneId p11 = zoneId;
        kotlin.jvm.internal.l.g(p8, "p1");
        kotlin.jvm.internal.l.g(p10, "p2");
        kotlin.jvm.internal.l.g(p11, "p3");
        ConcertDetailsFragment concertDetailsFragment = (ConcertDetailsFragment) this.receiver;
        int i10 = ConcertDetailsFragment.f42721g;
        concertDetailsFragment.getClass();
        p200j8.w wVar = p200j8.w.f60352a;
        Context contextRequireContext = concertDetailsFragment.requireContext();
        kotlin.jvm.internal.l.f(contextRequireContext, "requireContext(...)");
        wVar.getClass();
        p200j8.w.a(contextRequireContext, str, p8, p10, p11, str2);
        return Unit.f62964a;
    }
}
