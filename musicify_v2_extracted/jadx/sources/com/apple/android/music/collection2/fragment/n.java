package com.apple.android.music.collection2.fragment;

import Rb.C1875d;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class n implements p308oi.q<O0.i, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1875d f39787a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AlbumPageFragment f39788b;

    public n(C1875d c1875d, AlbumPageFragment albumPageFragment) {
        this.f39787a = c1875d;
        this.f39788b = albumPageFragment;
    }

    @Override // p308oi.q
    public final Unit invoke(O0.i iVar, InterfaceC6988n interfaceC6988n, Integer num) {
        O0.i modifier = iVar;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        kotlin.jvm.internal.l.g(modifier, "modifier");
        if ((iIntValue & 6) == 0) {
            iIntValue |= interfaceC6988n2.O(modifier) ? 4 : 2;
        }
        if ((iIntValue & 19) == 18 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            C1875d c1875d = this.f39787a;
            interfaceC6988n2.P(-1874729403);
            AlbumPageFragment albumPageFragment = this.f39788b;
            boolean zC = interfaceC6988n2.C(albumPageFragment);
            Object objA = interfaceC6988n2.A();
            if (zC || objA == InterfaceC6988n.a.f86081a) {
                objA = new Yb.a(albumPageFragment, 1);
                interfaceC6988n2.t(objA);
            }
            interfaceC6988n2.J();
            p417u7.g.a(modifier, c1875d.f16996f, (p308oi.a) objA, interfaceC6988n2, iIntValue & 14);
        }
        return Unit.f62964a;
    }
}
