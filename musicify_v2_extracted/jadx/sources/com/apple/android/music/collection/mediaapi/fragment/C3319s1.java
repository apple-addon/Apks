package com.apple.android.music.collection.mediaapi.fragment;

import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.s1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3319s1 implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PlaylistEditFragment f39286a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.ui.modal.O0 f39287b;

    public C3319s1(PlaylistEditFragment playlistEditFragment, com.apple.android.music.ui.modal.O0 o10) {
        this.f39286a = playlistEditFragment;
        this.f39287b = o10;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            interfaceC6988n2.P(-1070627116);
            PlaylistEditFragment playlistEditFragment = this.f39286a;
            boolean zC = interfaceC6988n2.C(playlistEditFragment);
            com.apple.android.music.ui.modal.O0 o10 = this.f39287b;
            boolean zC2 = zC | interfaceC6988n2.C(o10);
            Object objA = interfaceC6988n2.A();
            if (zC2 || objA == InterfaceC6988n.a.f86081a) {
                objA = new L1.i(playlistEditFragment, 1, o10);
                interfaceC6988n2.t(objA);
            }
            interfaceC6988n2.J();
            p453w7.I.b((p308oi.a) objA, interfaceC6988n2, 0);
        }
        return Unit.f62964a;
    }
}
