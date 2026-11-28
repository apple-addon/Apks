package com.apple.android.music.collection2.fragment;

import com.apple.android.music.collection.mediaapi.viewmodel.C3348b;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p268mh.C5525w;
import p435v7.F;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class q implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ F f39795a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ B7.c f39796b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C5525w f39797c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f39798d;

    public q(F f10, B7.c cVar, C5525w c5525w, InterfaceC7000t0 interfaceC7000t0) {
        this.f39795a = f10;
        this.f39796b = cVar;
        this.f39797c = c5525w;
        this.f39798d = interfaceC7000t0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            int i10 = AlbumPageFragment.f39671k;
            C3348b c3348b = (C3348b) this.f39798d.getValue();
            p435v7.r.a(this.f39795a, c3348b, this.f39796b, this.f39797c, interfaceC6988n2, BR.showDescription);
        }
        return Unit.f62964a;
    }
}
