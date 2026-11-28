package com.apple.android.music.concerts;

import android.content.Context;
import java.time.LocalDateTime;
import java.time.ZoneId;
import kotlin.Unit;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import p710j8.C19360w;
import p803oi.InterfaceC21240s;

/* JADX INFO: renamed from: com.apple.android.music.concerts.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C12258e extends C19980k implements InterfaceC21240s<String, LocalDateTime, LocalDateTime, ZoneId, String, Unit> {
    @Override // p803oi.InterfaceC21240s
    /* JADX INFO: renamed from: k */
    public final Unit mo3070k(String str, LocalDateTime localDateTime, LocalDateTime localDateTime2, ZoneId zoneId, String str2) {
        LocalDateTime p8 = localDateTime;
        LocalDateTime p10 = localDateTime2;
        ZoneId p11 = zoneId;
        C19981l.m26525g(p8, "p1");
        C19981l.m26525g(p10, "p2");
        C19981l.m26525g(p11, "p3");
        ConcertDetailsFragment concertDetailsFragment = (ConcertDetailsFragment) this.receiver;
        int i10 = ConcertDetailsFragment.f43928g;
        concertDetailsFragment.getClass();
        C19360w c19360w = C19360w.f61923a;
        Context contextRequireContext = concertDetailsFragment.requireContext();
        C19981l.m26524f(contextRequireContext, "requireContext(...)");
        c19360w.getClass();
        C19360w.m25661a(contextRequireContext, str, p8, p10, p11, str2);
        return Unit.f64582a;
    }
}
