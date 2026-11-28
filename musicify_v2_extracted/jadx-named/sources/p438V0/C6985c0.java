package p438V0;

import com.google.android.exoplayer2.C16311C;
import kotlin.jvm.internal.C19981l;
import p295O1.EnumC4300n;
import p295O1.InterfaceC4289c;
import p649g1.C18623c;

/* JADX INFO: renamed from: V0.c0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6985c0 implements InterfaceC6967M {

    /* JADX INFO: renamed from: H */
    public long f23519H;

    /* JADX INFO: renamed from: L */
    public InterfaceC6991f0 f23520L;

    /* JADX INFO: renamed from: M */
    public boolean f23521M;

    /* JADX INFO: renamed from: Q */
    public int f23522Q;

    /* JADX INFO: renamed from: T */
    public long f23523T;

    /* JADX INFO: renamed from: U */
    public InterfaceC4289c f23524U;

    /* JADX INFO: renamed from: V */
    public EnumC4300n f23525V;

    /* JADX INFO: renamed from: W */
    public AbstractC6983b0 f23526W;

    /* JADX INFO: renamed from: X */
    public int f23527X;

    /* JADX INFO: renamed from: Y */
    public AbstractC6974U f23528Y;

    /* JADX INFO: renamed from: a */
    public int f23529a;

    /* JADX INFO: renamed from: b */
    public float f23530b = 1.0f;

    /* JADX INFO: renamed from: c */
    public float f23531c = 1.0f;

    /* JADX INFO: renamed from: d */
    public float f23532d = 1.0f;

    /* JADX INFO: renamed from: e */
    public float f23533e;

    /* JADX INFO: renamed from: f */
    public float f23534f;

    /* JADX INFO: renamed from: g */
    public float f23535g;

    /* JADX INFO: renamed from: h */
    public long f23536h;

    /* JADX INFO: renamed from: j */
    public long f23537j;

    /* JADX INFO: renamed from: k */
    public float f23538k;

    /* JADX INFO: renamed from: l */
    public float f23539l;

    /* JADX INFO: renamed from: x */
    public float f23540x;

    /* JADX INFO: renamed from: y */
    public float f23541y;

    public C6985c0() {
        long j10 = C6968N.f23497a;
        this.f23536h = j10;
        this.f23537j = j10;
        this.f23541y = 8.0f;
        this.f23519H = C7003l0.f23589b;
        this.f23520L = C6981a0.f23513a;
        this.f23522Q = 0;
        this.f23523T = 9205357640488583168L;
        this.f23524U = C18623c.m24747b();
        this.f23525V = EnumC4300n.Ltr;
        this.f23527X = 3;
    }

    @Override // p438V0.InterfaceC6967M
    /* JADX INFO: renamed from: B1 */
    public final void mo9339B1(InterfaceC6991f0 interfaceC6991f0) {
        if (C19981l.m26521c(this.f23520L, interfaceC6991f0)) {
            return;
        }
        this.f23529a |= C16311C.ROLE_FLAG_EASY_TO_READ;
        this.f23520L = interfaceC6991f0;
    }

    @Override // p438V0.InterfaceC6967M
    /* JADX INFO: renamed from: F */
    public final void mo9340F(float f10) {
        if (this.f23534f == f10) {
            return;
        }
        this.f23529a |= 16;
        this.f23534f = f10;
    }

    @Override // p438V0.InterfaceC6967M
    /* JADX INFO: renamed from: K0 */
    public final void mo9341K0(float f10) {
        if (this.f23541y == f10) {
            return;
        }
        this.f23529a |= C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
        this.f23541y = f10;
    }

    @Override // p438V0.InterfaceC6967M
    /* JADX INFO: renamed from: L */
    public final void mo9342L(AbstractC6983b0 abstractC6983b0) {
        if (C19981l.m26521c(this.f23526W, abstractC6983b0)) {
            return;
        }
        this.f23529a |= 131072;
        this.f23526W = abstractC6983b0;
    }

    @Override // p438V0.InterfaceC6967M
    /* JADX INFO: renamed from: L0 */
    public final void mo9343L0(float f10) {
        if (this.f23538k == f10) {
            return;
        }
        this.f23529a |= 256;
        this.f23538k = f10;
    }

    @Override // p438V0.InterfaceC6967M
    /* JADX INFO: renamed from: L1 */
    public final void mo9344L1(float f10) {
        if (this.f23533e == f10) {
            return;
        }
        this.f23529a |= 8;
        this.f23533e = f10;
    }

    @Override // p438V0.InterfaceC6967M
    /* JADX INFO: renamed from: N0 */
    public final void mo9345N0(float f10) {
        if (this.f23539l == f10) {
            return;
        }
        this.f23529a |= 512;
        this.f23539l = f10;
    }

    @Override // p438V0.InterfaceC6967M
    /* JADX INFO: renamed from: P */
    public final void mo9346P(int i10) {
        if (this.f23522Q == i10) {
            return;
        }
        this.f23529a |= 32768;
        this.f23522Q = i10;
    }

    @Override // p438V0.InterfaceC6967M
    /* JADX INFO: renamed from: Q0 */
    public final void mo9347Q0(float f10) {
        if (this.f23535g == f10) {
            return;
        }
        this.f23529a |= 32;
        this.f23535g = f10;
    }

    @Override // p438V0.InterfaceC6967M
    /* JADX INFO: renamed from: a1 */
    public final void mo9348a1(float f10) {
        if (this.f23540x == f10) {
            return;
        }
        this.f23529a |= 1024;
        this.f23540x = f10;
    }

    /* JADX INFO: renamed from: b */
    public final void m9428b() {
        mo9355r0(1.0f);
        mo9351f1(1.0f);
        mo9354r(1.0f);
        mo9344L1(0.0f);
        mo9340F(0.0f);
        mo9347Q0(0.0f);
        long j10 = C6968N.f23497a;
        mo9352o0(j10);
        mo9358z0(j10);
        mo9343L0(0.0f);
        mo9345N0(0.0f);
        mo9348a1(0.0f);
        mo9341K0(8.0f);
        mo9357y0(C7003l0.f23589b);
        mo9339B1(C6981a0.f23513a);
        mo9356v0(false);
        mo9342L(null);
        mo9350e(3);
        mo9346P(0);
        this.f23523T = 9205357640488583168L;
        this.f23528Y = null;
        this.f23529a = 0;
    }

    @Override // p438V0.InterfaceC6967M
    /* JADX INFO: renamed from: c */
    public final long mo9349c() {
        return this.f23523T;
    }

    @Override // p438V0.InterfaceC6967M
    /* JADX INFO: renamed from: e */
    public final void mo9350e(int i10) {
        if (this.f23527X == i10) {
            return;
        }
        this.f23529a |= 524288;
        this.f23527X = i10;
    }

    @Override // p438V0.InterfaceC6967M
    /* JADX INFO: renamed from: f1 */
    public final void mo9351f1(float f10) {
        if (this.f23531c == f10) {
            return;
        }
        this.f23529a |= 2;
        this.f23531c = f10;
    }

    @Override // p295O1.InterfaceC4289c
    public final float getDensity() {
        return this.f23524U.getDensity();
    }

    @Override // p438V0.InterfaceC6967M
    /* JADX INFO: renamed from: o0 */
    public final void mo9352o0(long j10) {
        if (C7017y.m9470c(this.f23536h, j10)) {
            return;
        }
        this.f23529a |= 64;
        this.f23536h = j10;
    }

    @Override // p438V0.InterfaceC6967M
    /* JADX INFO: renamed from: r */
    public final void mo9354r(float f10) {
        if (this.f23532d == f10) {
            return;
        }
        this.f23529a |= 4;
        this.f23532d = f10;
    }

    @Override // p438V0.InterfaceC6967M
    /* JADX INFO: renamed from: r0 */
    public final void mo9355r0(float f10) {
        if (this.f23530b == f10) {
            return;
        }
        this.f23529a |= 1;
        this.f23530b = f10;
    }

    @Override // p438V0.InterfaceC6967M
    /* JADX INFO: renamed from: v0 */
    public final void mo9356v0(boolean z10) {
        if (this.f23521M != z10) {
            this.f23529a |= C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            this.f23521M = z10;
        }
    }

    @Override // p438V0.InterfaceC6967M
    /* JADX INFO: renamed from: y0 */
    public final void mo9357y0(long j10) {
        if (C7003l0.m9445a(this.f23519H, j10)) {
            return;
        }
        this.f23529a |= 4096;
        this.f23519H = j10;
    }

    @Override // p295O1.InterfaceC4289c
    /* JADX INFO: renamed from: y1 */
    public final float mo6325y1() {
        return this.f23524U.mo6325y1();
    }

    @Override // p438V0.InterfaceC6967M
    /* JADX INFO: renamed from: z0 */
    public final void mo9358z0(long j10) {
        if (C7017y.m9470c(this.f23537j, j10)) {
            return;
        }
        this.f23529a |= 128;
        this.f23537j = j10;
    }

    @Override // p438V0.InterfaceC6967M
    /* JADX INFO: renamed from: q0 */
    public final void mo9353q0() {
    }
}
