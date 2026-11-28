package p212K;

import p378S0.C5654d;
import p378S0.C5656f;
import p378S0.InterfaceC5653c;
import p438V0.C6997i0;
import p438V0.InterfaceC6991f0;
import p786o1.AbstractC21012m;
import p786o1.InterfaceC20961G0;
import p921w1.C24249H;
import p921w1.InterfaceC24253L;

/* JADX INFO: renamed from: K.K */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2961K extends AbstractC21012m implements InterfaceC20961G0 {

    /* JADX INFO: renamed from: Q */
    public C2943B f9584Q;

    /* JADX INFO: renamed from: T */
    public float f9585T;

    /* JADX INFO: renamed from: U */
    public C6997i0 f9586U;

    /* JADX INFO: renamed from: V */
    public InterfaceC6991f0 f9587V;

    /* JADX INFO: renamed from: W */
    public final InterfaceC5653c f9588W;

    public C2961K(float f10, C6997i0 c6997i0, InterfaceC6991f0 interfaceC6991f0) {
        this.f9585T = f10;
        this.f9586U = c6997i0;
        this.f9587V = interfaceC6991f0;
        C5654d c5654d = new C5654d(new C5656f(), new C2951F(this, 0));
        m27774r2(c5654d);
        this.f9588W = c5654d;
    }

    @Override // p786o1.InterfaceC20961G0
    /* JADX INFO: renamed from: I0 */
    public final void mo4787I0(InterfaceC24253L interfaceC24253L) {
        C24249H.m30475o(interfaceC24253L, this.f9587V);
    }

    @Override // p294O0.InterfaceC4280i.c
    /* JADX INFO: renamed from: g2 */
    public final boolean mo4788g2() {
        return false;
    }

    @Override // p786o1.InterfaceC20961G0
    /* JADX INFO: renamed from: w */
    public final boolean mo4789w() {
        return false;
    }
}
