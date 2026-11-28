package com.apple.android.music.collection.mediaapi.fragment;

import java.util.HashMap;
import kotlin.Unit;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.b1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3269b1 implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PlaylistEditFragment f39090a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f39091b;

    public C3269b1(PlaylistEditFragment playlistEditFragment, InterfaceC7000t0 interfaceC7000t0) {
        this.f39090a = playlistEditFragment;
        this.f39091b = interfaceC7000t0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            interfaceC6988n2.P(-1449016319);
            PlaylistEditFragment playlistEditFragment = this.f39090a;
            boolean zC = interfaceC6988n2.C(playlistEditFragment);
            Object objA = interfaceC6988n2.A();
            if (zC || objA == InterfaceC6988n.a.f86081a) {
                objA = new Ac.a(playlistEditFragment, 4);
                interfaceC6988n2.t(objA);
            }
            interfaceC6988n2.J();
            InterfaceC7000t0 interfaceC7000t0 = this.f39091b;
            HashMap<String, String> map = PlaylistEditFragment.f38861e;
            playlistEditFragment.v1((p308oi.l) objA, ((Number) interfaceC7000t0.getValue()).intValue(), interfaceC6988n2, 0);
        }
        return Unit.f62964a;
    }
}
