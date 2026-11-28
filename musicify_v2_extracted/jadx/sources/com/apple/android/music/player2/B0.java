package com.apple.android.music.player2;

import I.C1231c;
import I.C1255o;
import S.C2062f1;
import com.apple.android.music.R;
import kotlin.Unit;
import p446w0.R1;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class B0 implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f47186a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1231c<Float, C1255o> f47187b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ H.a f47188c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f47189d;

    public B0(boolean z10, C1231c<Float, C1255o> c1231c, H.a aVar, long j10) {
        this.f47186a = z10;
        this.f47187b = c1231c;
        this.f47188c = aVar;
        this.f47189d = j10;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            boolean z10 = this.f47186a;
            p025b1.d dVarB = p411u1.f.b(z10 ? R.drawable.ic_video_player_forward : R.drawable.ic_video_player_rewind, interfaceC6988n2, 6);
            O0.i.a aVar = O0.i.a.f14365a;
            interfaceC6988n2.P(373431295);
            Object objA = interfaceC6988n2.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = new A0(0);
                interfaceC6988n2.t(objA);
            }
            interfaceC6988n2.J();
            O0.i iVarB = p447w1.v.b(aVar, false, (p308oi.l) objA);
            interfaceC6988n2.P(373433231);
            C1231c<Float, C1255o> c1231c = this.f47187b;
            boolean zC = interfaceC6988n2.C(c1231c);
            Object objA2 = interfaceC6988n2.A();
            if (zC || objA2 == c0912a) {
                objA2 = new U5.G(c1231c, 5);
                interfaceC6988n2.t(objA2);
            }
            interfaceC6988n2.J();
            O0.i iVarA = V0.L.a(iVarB, (p308oi.l) objA2);
            float f10 = this.f47188c.f47264b;
            R1.c(dVarB, null, C2062f1.n(iVarA, f10), this.f47189d, interfaceC6988n2, 48, 0);
            R1.c(p411u1.f.b(R.drawable.ic_video_player_seek_10_text, interfaceC6988n2, 54), O1.q.s(interfaceC6988n2, z10 ? R.string.ax_video_player_fast_forward : R.string.ax_video_player_rewind), C2062f1.n(aVar, f10), this.f47189d, interfaceC6988n2, 0, 0);
        }
        return Unit.f62964a;
    }
}
