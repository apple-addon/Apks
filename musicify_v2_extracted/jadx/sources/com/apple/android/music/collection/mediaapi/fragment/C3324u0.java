package com.apple.android.music.collection.mediaapi.fragment;

import Sb.C2208i;
import java.util.HashMap;
import kotlin.Unit;
import p312p1.InterfaceC5645a1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.u0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3324u0 implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC5645a1 f39297a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PlaylistEditCoverFragment f39298b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f39299c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<Boolean> f39300d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<String> f39301e;

    public C3324u0(InterfaceC5645a1 interfaceC5645a1, PlaylistEditCoverFragment playlistEditCoverFragment, InterfaceC7000t0 interfaceC7000t0, InterfaceC7000t0 interfaceC7000t1, InterfaceC7000t0 interfaceC7000t2) {
        this.f39297a = interfaceC5645a1;
        this.f39298b = playlistEditCoverFragment;
        this.f39299c = interfaceC7000t0;
        this.f39300d = interfaceC7000t1;
        this.f39301e = interfaceC7000t2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            HashMap<String, String> map = PlaylistEditCoverFragment.f38841g;
            boolean z10 = !Gj.A.Q((String) this.f39299c.getValue());
            long j10 = ((p036bc.a) interfaceC6988n2.y(Rb.n.f17009d)).l;
            PlaylistEditCoverFragment playlistEditCoverFragment = this.f39298b;
            H0.h hVarC = H0.i.c(-1113439485, true, new C3321t0(playlistEditCoverFragment), interfaceC6988n2);
            interfaceC6988n2.P(-852571910);
            InterfaceC5645a1 interfaceC5645a1 = this.f39297a;
            boolean zO = interfaceC6988n2.O(interfaceC5645a1) | interfaceC6988n2.C(playlistEditCoverFragment);
            Object objA = interfaceC6988n2.A();
            if (zO || objA == InterfaceC6988n.a.f86081a) {
                C3318s0 c3318s0 = new C3318s0(interfaceC5645a1, playlistEditCoverFragment, this.f39300d, this.f39301e, 0);
                interfaceC6988n2.t(c3318s0);
                objA = c3318s0;
            }
            interfaceC6988n2.J();
            C2208i.a(hVarC, (p308oi.a) objA, z10, j10, interfaceC6988n2, 6, 0);
        }
        return Unit.f62964a;
    }
}
