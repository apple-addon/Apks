package com.apple.android.music.collection.mediaapi.fragment;

import Nj.C1699g;
import kotlin.Unit;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.w1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3331w1 implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PlaylistEditFragment f39316a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f39317b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Nj.G f39318c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<Boolean, Unit> f39319d;

    public C3331w1(PlaylistEditFragment playlistEditFragment, InterfaceC7000t0 interfaceC7000t0, Nj.G g10, p308oi.l lVar) {
        this.f39316a = playlistEditFragment;
        this.f39317b = interfaceC7000t0;
        this.f39318c = g10;
        this.f39319d = lVar;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            interfaceC6988n2.P(-1070619961);
            final PlaylistEditFragment playlistEditFragment = this.f39316a;
            boolean zC = interfaceC6988n2.C(playlistEditFragment);
            final InterfaceC7000t0 interfaceC7000t0 = this.f39317b;
            boolean zO = zC | interfaceC6988n2.O(interfaceC7000t0);
            final Nj.G g10 = this.f39318c;
            boolean zC2 = zO | interfaceC6988n2.C(g10);
            final p308oi.l<Boolean, Unit> lVar = this.f39319d;
            boolean zO2 = zC2 | interfaceC6988n2.O(lVar);
            Object objA = interfaceC6988n2.A();
            if (zO2 || objA == InterfaceC6988n.a.f86081a) {
                objA = new p308oi.a() { // from class: com.apple.android.music.collection.mediaapi.fragment.t1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p308oi.a
                    public final Object invoke() {
                        int iIntValue = ((Number) interfaceC7000t0.getValue()).intValue();
                        final p308oi.l lVar2 = lVar;
                        final Nj.G g11 = g10;
                        final PlaylistEditFragment playlistEditFragment2 = playlistEditFragment;
                        C3271c0.a(playlistEditFragment2, iIntValue, new p308oi.a() { // from class: com.apple.android.music.collection.mediaapi.fragment.u1
                            @Override // p308oi.a
                            public final Object invoke() {
                                C1699g.c(g11, null, null, new C3328v1(playlistEditFragment2, lVar2, null), 3);
                                return Unit.f62964a;
                            }
                        });
                        return Unit.f62964a;
                    }
                };
                interfaceC6988n2.t(objA);
            }
            interfaceC6988n2.J();
            p453w7.I.a((p308oi.a) objA, interfaceC6988n2, 0);
        }
        return Unit.f62964a;
    }
}
