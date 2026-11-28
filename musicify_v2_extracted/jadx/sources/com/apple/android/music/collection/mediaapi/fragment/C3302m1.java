package com.apple.android.music.collection.mediaapi.fragment;

import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.m1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3302m1 implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f39222a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PlaylistEditFragment f39223b;

    public C3302m1(boolean z10, PlaylistEditFragment playlistEditFragment) {
        this.f39222a = z10;
        this.f39223b = playlistEditFragment;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            interfaceC6988n2.P(-1070745808);
            PlaylistEditFragment playlistEditFragment = this.f39223b;
            boolean zC = interfaceC6988n2.C(playlistEditFragment);
            Object objA = interfaceC6988n2.A();
            if (zC || objA == InterfaceC6988n.a.f86081a) {
                objA = new Ck.V(playlistEditFragment, 3);
                interfaceC6988n2.t(objA);
            }
            interfaceC6988n2.J();
            p453w7.I.e(this.f39222a, (p308oi.a) objA, interfaceC6988n2, 0);
        }
        return Unit.f62964a;
    }
}
