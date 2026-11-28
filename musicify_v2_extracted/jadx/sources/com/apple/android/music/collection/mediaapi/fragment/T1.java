package com.apple.android.music.collection.mediaapi.fragment;

import kotlin.Unit;
import p338q8.AbstractC6131tb;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class T1 implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PlaylistFragment f39035a;

    public T1(PlaylistFragment playlistFragment) {
        this.f39035a = playlistFragment;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            p506z0.E1 e10 = Rb.n.f17006a;
            PlaylistFragment playlistFragment = this.f39035a;
            AbstractC6131tb abstractC6131tb = playlistFragment.f38934d;
            if (abstractC6131tb == null) {
                kotlin.jvm.internal.l.m("mBinding");
                throw null;
            }
            p506z0.F.a(e10.b(abstractC6131tb.f73562X), H0.i.c(47034909, true, new S1(playlistFragment), interfaceC6988n2), interfaceC6988n2, 56);
        }
        return Unit.f62964a;
    }
}
