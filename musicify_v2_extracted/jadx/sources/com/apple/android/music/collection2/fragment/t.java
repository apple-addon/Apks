package com.apple.android.music.collection2.fragment;

import Ck.l0;
import Sb.H2;
import java.util.List;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class t implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List<A7.b> f39807a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m7.d.a f39808b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AlbumPageFragment f39809c;

    public t(List<A7.b> list, m7.d.a aVar, AlbumPageFragment albumPageFragment) {
        this.f39807a = list;
        this.f39808b = aVar;
        this.f39809c = albumPageFragment;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            long jC = F3.m.c(this.f39808b.f65136b);
            interfaceC6988n2.P(-675526887);
            AlbumPageFragment albumPageFragment = this.f39809c;
            boolean zC = interfaceC6988n2.C(albumPageFragment);
            Object objA = interfaceC6988n2.A();
            if (zC || objA == InterfaceC6988n.a.f86081a) {
                objA = new l0(albumPageFragment, 3);
                interfaceC6988n2.t(objA);
            }
            interfaceC6988n2.J();
            H2.a(this.f39807a, jC, (p308oi.l) objA, interfaceC6988n2, 0);
        }
        return Unit.f62964a;
    }
}
