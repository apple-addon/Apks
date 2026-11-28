package com.apple.android.music.collection.mediaapi.fragment;

import T0.InterfaceC2347o;
import java.util.HashMap;
import kotlin.Unit;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.c1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3272c1 implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PlaylistEditFragment f39096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC2347o f39097b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f39098c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<Boolean> f39099d;

    public C3272c1(PlaylistEditFragment playlistEditFragment, InterfaceC2347o interfaceC2347o, InterfaceC7000t0 interfaceC7000t0, InterfaceC7000t0 interfaceC7000t1) {
        this.f39096a = playlistEditFragment;
        this.f39097b = interfaceC2347o;
        this.f39098c = interfaceC7000t0;
        this.f39099d = interfaceC7000t1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            InterfaceC7000t0 interfaceC7000t0 = this.f39098c;
            HashMap<String, String> map = PlaylistEditFragment.f38861e;
            int iIntValue = ((Number) interfaceC7000t0.getValue()).intValue();
            boolean zBooleanValue = this.f39099d.getValue().booleanValue();
            PlaylistEditFragment playlistEditFragment = this.f39096a;
            boolean zIsAnthemEnabled = playlistEditFragment.A1().isAnthemEnabled();
            interfaceC6988n2.P(-1448992749);
            InterfaceC2347o interfaceC2347o = this.f39097b;
            boolean zC = interfaceC6988n2.C(interfaceC2347o) | interfaceC6988n2.C(playlistEditFragment);
            Object objA = interfaceC6988n2.A();
            if (zC || objA == InterfaceC6988n.a.f86081a) {
                objA = new p033b9.N(interfaceC2347o, 3, playlistEditFragment);
                interfaceC6988n2.t(objA);
            }
            interfaceC6988n2.J();
            p453w7.C.b((p308oi.a) objA, zBooleanValue, zIsAnthemEnabled, iIntValue, interfaceC6988n2, 0);
        }
        return Unit.f62964a;
    }
}
