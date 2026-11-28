package K;

import V0.AbstractC2555v;
import V0.C2545k;
import V0.C2558y;
import com.apple.android.music.playback.BR;
import p291o1.C5574l0;
import p291o1.C5583s;
import p291o1.InterfaceC5572k0;

/* JADX INFO: renamed from: K.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1569y extends O0.i.c implements p291o1.r, InterfaceC5572k0, p291o1.G0 {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public long f9837L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public AbstractC2555v f9838M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public float f9839Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public V0.f0 f9840T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public long f9841U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public O1.n f9842V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public V0.U f9843W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public V0.f0 f9844X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public V0.U f9845Y;

    @Override // p291o1.G0
    public final void I0(p447w1.L l) {
        p447w1.H.o(l, this.f9840T);
    }

    @Override // p291o1.r
    public final void i(p291o1.H h3) {
        V0.U u9;
        AbstractC2555v abstractC2555v;
        C2545k c2545k;
        if (this.f9840T == V0.a0.f23213a) {
            if (!C2558y.c(this.f9837L, C2558y.f23311i)) {
                X0.e.u1(h3, this.f9837L, 0L, 0L, 0.0f, 0, 126);
            }
            AbstractC2555v abstractC2555v2 = this.f9838M;
            if (abstractC2555v2 != null) {
                X0.e.J1(h3, abstractC2555v2, 0L, 0L, this.f9839Q, null, null, 0, BR.drawableResId);
            }
        } else {
            X0.a aVar = h3.f66522a;
            if (U0.f.a(aVar.c(), this.f9841U) && h3.getLayoutDirection() == this.f9842V && kotlin.jvm.internal.l.c(this.f9844X, this.f9840T)) {
                u9 = this.f9843W;
                kotlin.jvm.internal.l.d(u9);
            } else {
                C5574l0.a(this, new C1567x(this, 0, h3));
                u9 = this.f9845Y;
                this.f9845Y = null;
            }
            this.f9843W = u9;
            this.f9841U = aVar.c();
            this.f9842V = h3.getLayoutDirection();
            this.f9844X = this.f9840T;
            kotlin.jvm.internal.l.d(u9);
            if (!C2558y.c(this.f9837L, C2558y.f23311i)) {
                V0.V.b(h3, u9, this.f9837L);
            }
            AbstractC2555v abstractC2555v3 = this.f9838M;
            if (abstractC2555v3 != null) {
                float f10 = this.f9839Q;
                X0.i iVar = X0.i.f25382a;
                if (u9 instanceof V0.U.b) {
                    U0.d dVar = ((V0.U.b) u9).f23206a;
                    h3.P0(abstractC2555v3, (4294967295L & ((long) Float.floatToRawIntBits(dVar.f21746b))) | (Float.floatToRawIntBits(dVar.f21745a) << 32), V0.V.c(dVar), f10, iVar, null, 3);
                } else {
                    if (u9 instanceof V0.U.c) {
                        V0.U.c cVar = (V0.U.c) u9;
                        abstractC2555v = abstractC2555v3;
                        c2545k = cVar.f23208b;
                        if (c2545k == null) {
                            U0.e eVar = cVar.f23207a;
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (eVar.f21756h >> 32));
                            h3.D(abstractC2555v, (((long) Float.floatToRawIntBits(eVar.f21749a)) << 32) | (((long) Float.floatToRawIntBits(eVar.f21750b)) & 4294967295L), (((long) Float.floatToRawIntBits(eVar.b())) << 32) | (((long) Float.floatToRawIntBits(eVar.a())) & 4294967295L), (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L), f10, iVar, null, 3);
                        }
                    } else {
                        if (!(u9 instanceof V0.U.a)) {
                            throw new p020ai.n();
                        }
                        abstractC2555v = abstractC2555v3;
                        c2545k = ((V0.U.a) u9).f23205a;
                    }
                    h3.b2(c2545k, abstractC2555v, f10, iVar, null, 3);
                }
            }
        }
        h3.Z1();
    }

    @Override // p291o1.InterfaceC5572k0
    public final void u0() {
        this.f9841U = 9205357640488583168L;
        this.f9842V = null;
        this.f9843W = null;
        this.f9844X = null;
        C5583s.a(this);
    }

    @Override // p291o1.G0
    public final boolean w() {
        return false;
    }
}
