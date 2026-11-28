package com.apple.android.music.collection.mediaapi.fragment;

import Sb.C2223k0;
import java.util.HashMap;
import kotlin.Unit;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC6996r0;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Y0 implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PlaylistEditFragment f39061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Nj.G f39062b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<Boolean> f39063c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<Boolean> f39064d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<Boolean> f39065e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f39066f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ InterfaceC6996r0 f39067g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<p337q7.l> f39068h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<Boolean> f39069j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<Boolean> f39070k;

    public Y0(PlaylistEditFragment playlistEditFragment, Nj.G g10, InterfaceC7000t0 interfaceC7000t0, InterfaceC7000t0 interfaceC7000t1, InterfaceC7000t0 interfaceC7000t2, InterfaceC7000t0 interfaceC7000t3, InterfaceC6996r0 interfaceC6996r0, InterfaceC7000t0 interfaceC7000t4, InterfaceC7000t0 interfaceC7000t5, InterfaceC7000t0 interfaceC7000t6) {
        this.f39061a = playlistEditFragment;
        this.f39062b = g10;
        this.f39063c = interfaceC7000t0;
        this.f39064d = interfaceC7000t1;
        this.f39065e = interfaceC7000t2;
        this.f39066f = interfaceC7000t3;
        this.f39067g = interfaceC6996r0;
        this.f39068h = interfaceC7000t4;
        this.f39069j = interfaceC7000t5;
        this.f39070k = interfaceC7000t6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            HashMap<String, String> map = PlaylistEditFragment.f38861e;
            InterfaceC7000t0<Boolean> interfaceC7000t0 = this.f39063c;
            boolean zBooleanValue = interfaceC7000t0.getValue().booleanValue();
            boolean zBooleanValue2 = this.f39064d.getValue().booleanValue();
            boolean zBooleanValue3 = this.f39065e.getValue().booleanValue();
            int iIntValue = ((Number) this.f39066f.getValue()).intValue();
            interfaceC6988n2.P(2105726404);
            Object objA = interfaceC6988n2.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = new X0(interfaceC7000t0, 0);
                interfaceC6988n2.t(objA);
            }
            p308oi.l lVar = (p308oi.l) objA;
            Object objC = A.b.c(interfaceC6988n2, 2105761787);
            if (objC == c0912a) {
                objC = new C2223k0(this.f39067g, 3);
                interfaceC6988n2.t(objC);
            }
            p308oi.l lVar2 = (p308oi.l) objC;
            interfaceC6988n2.J();
            interfaceC6988n2.P(2105729907);
            PlaylistEditFragment playlistEditFragment = this.f39061a;
            boolean zC = interfaceC6988n2.C(playlistEditFragment);
            Object objA2 = interfaceC6988n2.A();
            if (zC || objA2 == c0912a) {
                objA2 = new Aa.h(playlistEditFragment, 5, this.f39068h);
                interfaceC6988n2.t(objA2);
            }
            p308oi.l lVar3 = (p308oi.l) objA2;
            Object objC2 = A.b.c(interfaceC6988n2, 2105784980);
            if (objC2 == c0912a) {
                objC2 = new R4.i(this.f39069j, 5);
                interfaceC6988n2.t(objC2);
            }
            p308oi.l lVar4 = (p308oi.l) objC2;
            interfaceC6988n2.J();
            interfaceC6988n2.P(2105770927);
            boolean zC2 = interfaceC6988n2.C(playlistEditFragment);
            Object objA3 = interfaceC6988n2.A();
            if (zC2 || objA3 == c0912a) {
                objA3 = new Ba.F(playlistEditFragment, 5, this.f39070k);
                interfaceC6988n2.t(objA3);
            }
            interfaceC6988n2.J();
            Nj.G g10 = this.f39062b;
            this.f39061a.w1(zBooleanValue, lVar, g10, zBooleanValue2, zBooleanValue3, iIntValue, lVar2, lVar3, lVar4, (p308oi.a) objA3, interfaceC6988n2, 819462192);
        }
        return Unit.f62964a;
    }
}
