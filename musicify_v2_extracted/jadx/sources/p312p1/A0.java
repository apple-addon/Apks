package p312p1;

import F3.m;
import J3.C1336f;
import O1.c;
import O1.j;
import O1.l;
import O1.n;
import U0.b;
import U0.d;
import V0.C2535a;
import V0.C2545k;
import V0.C2547m;
import V0.C2558y;
import V0.I;
import V0.InterfaceC2557x;
import V0.T;
import V0.U;
import V0.X;
import V0.c0;
import V0.l0;
import Y0.e;
import Y0.g;
import Y0.h;
import android.graphics.Paint;
import android.graphics.RenderNode;
import android.os.Build;
import android.view.ViewParent;
import androidx.compose.ui.platform.a;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.util.Log;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import p291o1.AbstractC5558d0;
import p291o1.p0;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class A0 implements p0 {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public int f67747H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public long f67748L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public U f67749M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public boolean f67750Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public boolean f67751T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public boolean f67752U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f67753V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final C5696z0 f67754W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f67755a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final I f67756b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f67757c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p<? super InterfaceC2557x, ? super e, Unit> f67758d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public AbstractC5558d0.f f67759e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f67760f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f67761g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float[] f67762h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float[] f67763j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f67764k;
    public c l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public n f67765x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final X0.a f67766y;

    public A0(e eVar, I i10, a aVar, p pVar, AbstractC5558d0.f fVar) {
        this.f67755a = eVar;
        this.f67756b = i10;
        this.f67757c = aVar;
        this.f67758d = pVar;
        this.f67759e = fVar;
        long j10 = Log.LOG_LEVEL_OFF;
        this.f67760f = (j10 & 4294967295L) | (j10 << 32);
        this.f67762h = T.a();
        this.l = p133g1.c.b();
        this.f67765x = n.Ltr;
        this.f67766y = new X0.a();
        this.f67748L = l0.f23288b;
        this.f67752U = true;
        this.f67754W = new C5696z0(this);
    }

    @Override // p291o1.p0
    public final void a(float[] fArr) {
        T.e(fArr, m());
    }

    @Override // p291o1.p0
    public final void b(b bVar, boolean z10) {
        float[] fArrL = z10 ? l() : m();
        if (this.f67752U) {
            return;
        }
        if (fArrL != null) {
            T.c(fArrL, bVar);
            return;
        }
        bVar.f21739a = 0.0f;
        bVar.f21740b = 0.0f;
        bVar.f21741c = 0.0f;
        bVar.f21742d = 0.0f;
    }

    @Override // p291o1.p0
    public final long c(long j10, boolean z10) {
        float[] fArrM;
        if (z10) {
            fArrM = l();
            if (fArrM == null) {
                return 9187343241974906880L;
            }
        } else {
            fArrM = m();
        }
        return this.f67752U ? j10 : T.b(j10, fArrM);
    }

    @Override // p291o1.p0
    public final void d(long j10) {
        if (l.b(j10, this.f67760f)) {
            return;
        }
        a aVar = this.f67757c;
        if (aVar.f30079x) {
            aVar.R(-4.0f);
        }
        this.f67760f = j10;
        if (this.f67764k || this.f67761g) {
            return;
        }
        aVar.invalidate();
        if (true != this.f67764k) {
            this.f67764k = true;
            aVar.A(this, true);
        }
    }

    @Override // p291o1.p0
    public final void destroy() {
        Qg.b bVar;
        Reference referencePoll;
        B0.c cVar;
        this.f67758d = null;
        this.f67759e = null;
        this.f67761g = true;
        boolean z10 = this.f67764k;
        a aVar = this.f67757c;
        if (z10) {
            this.f67764k = false;
            aVar.A(this, false);
        }
        I i10 = this.f67756b;
        if (i10 != null) {
            i10.a(this.f67755a);
            do {
                bVar = aVar.f30032X0;
                referencePoll = ((ReferenceQueue) bVar.f15829b).poll();
                cVar = (B0.c) bVar.f15828a;
                if (referencePoll != null) {
                    cVar.s(referencePoll);
                }
            } while (referencePoll != null);
            cVar.e(new WeakReference(this, (ReferenceQueue) bVar.f15829b));
            aVar.f30059i0.k(this);
        }
    }

    @Override // p291o1.p0
    public final void e(c0 c0Var) {
        AbstractC5558d0.f fVar;
        int i10;
        AbstractC5558d0.f fVar2;
        int i11 = c0Var.f23229a | this.f67747H;
        this.f67765x = c0Var.f23225V;
        this.l = c0Var.f23224U;
        int i12 = i11 & 4096;
        if (i12 != 0) {
            this.f67748L = c0Var.f23219H;
        }
        if ((i11 & 1) != 0) {
            e eVar = this.f67755a;
            float f10 = c0Var.f23230b;
            h hVar = eVar.f26542a;
            if (hVar.f26575j != f10) {
                hVar.f26575j = f10;
                hVar.f26568c.setScaleX(f10);
            }
        }
        if ((i11 & 2) != 0) {
            e eVar2 = this.f67755a;
            float f11 = c0Var.f23231c;
            h hVar2 = eVar2.f26542a;
            if (hVar2.f26576k != f11) {
                hVar2.f26576k = f11;
                hVar2.f26568c.setScaleY(f11);
            }
        }
        if ((i11 & 4) != 0) {
            this.f67755a.h(c0Var.f23232d);
        }
        if ((i11 & 8) != 0) {
            e eVar3 = this.f67755a;
            float f12 = c0Var.f23233e;
            h hVar3 = eVar3.f26542a;
            if (hVar3.l != f12) {
                hVar3.l = f12;
                hVar3.f26568c.setTranslationX(f12);
            }
        }
        if ((i11 & 16) != 0) {
            e eVar4 = this.f67755a;
            float f13 = c0Var.f23234f;
            h hVar4 = eVar4.f26542a;
            if (hVar4.f26577m != f13) {
                hVar4.f26577m = f13;
                hVar4.f26568c.setTranslationY(f13);
            }
        }
        boolean z10 = true;
        if ((i11 & 32) != 0) {
            e eVar5 = this.f67755a;
            float f14 = c0Var.f23235g;
            h hVar5 = eVar5.f26542a;
            if (hVar5.f26578n != f14) {
                hVar5.f26578n = f14;
                hVar5.f26568c.setElevation(f14);
                eVar5.f26548g = true;
                eVar5.a();
            }
            if (c0Var.f23235g > 0.0f && !this.f67753V && (fVar2 = this.f67759e) != null) {
                fVar2.invoke();
            }
        }
        if ((i11 & 64) != 0) {
            e eVar6 = this.f67755a;
            long j10 = c0Var.f23236h;
            h hVar6 = eVar6.f26542a;
            if (!C2558y.c(j10, hVar6.f26579o)) {
                hVar6.f26579o = j10;
                hVar6.f26568c.setAmbientShadowColor(m.L(j10));
            }
        }
        if ((i11 & 128) != 0) {
            e eVar7 = this.f67755a;
            long j11 = c0Var.f23237j;
            h hVar7 = eVar7.f26542a;
            if (!C2558y.c(j11, hVar7.f26580p)) {
                hVar7.f26580p = j11;
                hVar7.f26568c.setSpotShadowColor(m.L(j11));
            }
        }
        if ((i11 & 1024) != 0) {
            e eVar8 = this.f67755a;
            float f15 = c0Var.f23239x;
            h hVar8 = eVar8.f26542a;
            if (hVar8.f26583s != f15) {
                hVar8.f26583s = f15;
                hVar8.f26568c.setRotationZ(f15);
            }
        }
        if ((i11 & 256) != 0) {
            e eVar9 = this.f67755a;
            float f16 = c0Var.f23238k;
            h hVar9 = eVar9.f26542a;
            if (hVar9.f26581q != f16) {
                hVar9.f26581q = f16;
                hVar9.f26568c.setRotationX(f16);
            }
        }
        if ((i11 & 512) != 0) {
            e eVar10 = this.f67755a;
            float f17 = c0Var.l;
            h hVar10 = eVar10.f26542a;
            if (hVar10.f26582r != f17) {
                hVar10.f26582r = f17;
                hVar10.f26568c.setRotationY(f17);
            }
        }
        if ((i11 & C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0) {
            e eVar11 = this.f67755a;
            float f18 = c0Var.f23240y;
            h hVar11 = eVar11.f26542a;
            if (hVar11.f26584t != f18) {
                hVar11.f26584t = f18;
                hVar11.f26568c.setCameraDistance(f18);
            }
        }
        if (i12 != 0) {
            if (l0.a(this.f67748L, l0.f23288b)) {
                e eVar12 = this.f67755a;
                if (!U0.c.b(eVar12.f26562v, 9205357640488583168L)) {
                    eVar12.f26562v = 9205357640488583168L;
                    eVar12.f26542a.f26568c.resetPivot();
                }
            } else {
                e eVar13 = this.f67755a;
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(l0.c(this.f67748L) * ((int) (this.f67760f & 4294967295L)))) & 4294967295L) | (((long) Float.floatToRawIntBits(l0.b(this.f67748L) * ((int) (this.f67760f >> 32)))) << 32);
                if (!U0.c.b(eVar13.f26562v, jFloatToRawIntBits)) {
                    eVar13.f26562v = jFloatToRawIntBits;
                    long j12 = 9223372034707292159L & jFloatToRawIntBits;
                    RenderNode renderNode = eVar13.f26542a.f26568c;
                    if (j12 == 9205357640488583168L) {
                        renderNode.resetPivot();
                    } else {
                        renderNode.setPivotX(Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)));
                        renderNode.setPivotY(Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)));
                    }
                }
            }
        }
        if ((i11 & C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
            this.f67755a.i(c0Var.f23221M);
        }
        if ((131072 & i11) != 0) {
            this.f67755a.j(c0Var.f23226W);
        }
        if ((262144 & i11) != 0) {
            h hVar12 = this.f67755a.f26542a;
        }
        if ((524288 & i11) != 0) {
            e eVar14 = this.f67755a;
            int i13 = c0Var.f23227X;
            h hVar13 = eVar14.f26542a;
            if (hVar13.f26574i != i13) {
                hVar13.f26574i = i13;
                Paint paint = hVar13.f26570e;
                if (paint == null) {
                    paint = new Paint();
                    hVar13.f26570e = paint;
                }
                paint.setBlendMode(C2535a.a(i13));
                hVar13.f();
            }
        }
        if ((32768 & i11) != 0) {
            e eVar15 = this.f67755a;
            int i14 = c0Var.f23222Q;
            if (i14 == 0) {
                i10 = 0;
            } else if (i14 == 1) {
                i10 = 1;
            } else {
                i10 = 2;
                if (i14 != 2) {
                    throw new IllegalStateException("Not supported composition strategy");
                }
            }
            h hVar14 = eVar15.f26542a;
            if (hVar14.f26588y != i10) {
                hVar14.f26588y = i10;
                hVar14.f();
            }
        }
        if ((i11 & 7963) != 0) {
            this.f67750Q = true;
            this.f67751T = true;
        }
        if (kotlin.jvm.internal.l.c(this.f67749M, c0Var.f23228Y)) {
            z10 = false;
        } else {
            U u9 = c0Var.f23228Y;
            this.f67749M = u9;
            if (u9 != null) {
                g.b(this.f67755a, u9);
                if ((u9 instanceof U.a) && Build.VERSION.SDK_INT < 33 && (fVar = this.f67759e) != null) {
                    fVar.invoke();
                }
            }
        }
        this.f67747H = c0Var.f23229a;
        if (i11 != 0 || z10) {
            a aVar = this.f67757c;
            ViewParent parent = aVar.getParent();
            if (parent != null) {
                parent.onDescendantInvalidated(aVar, aVar);
            }
            if (aVar.f30079x) {
                aVar.R(0.0f);
            }
        }
    }

    @Override // p291o1.p0
    public final void f(InterfaceC2557x interfaceC2557x, e eVar) {
        k();
        this.f67753V = this.f67755a.f26542a.f26578n > 0.0f;
        X0.a aVar = this.f67766y;
        X0.a.b bVar = aVar.f25367b;
        bVar.e(interfaceC2557x);
        bVar.f25375b = eVar;
        g.a(aVar, this.f67755a);
    }

    @Override // p291o1.p0
    public final boolean g(long j10) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L));
        e eVar = this.f67755a;
        if (!eVar.w) {
            return true;
        }
        U uE = eVar.e();
        if (uE instanceof U.b) {
            d dVar = ((U.b) uE).f23206a;
            return dVar.f21745a <= fIntBitsToFloat && fIntBitsToFloat < dVar.f21747c && dVar.f21746b <= fIntBitsToFloat2 && fIntBitsToFloat2 < dVar.f21748d;
        }
        if (!(uE instanceof U.c)) {
            if (uE instanceof U.a) {
                return Z0.a(((U.a) uE).f23205a, fIntBitsToFloat, fIntBitsToFloat2);
            }
            throw new p020ai.n();
        }
        U0.e eVar2 = ((U.c) uE).f23207a;
        if (fIntBitsToFloat >= eVar2.f21749a) {
            float f10 = eVar2.f21751c;
            if (fIntBitsToFloat < f10) {
                float f11 = eVar2.f21750b;
                if (fIntBitsToFloat2 >= f11) {
                    float f12 = eVar2.f21752d;
                    if (fIntBitsToFloat2 < f12) {
                        long j11 = eVar2.f21753e;
                        int i10 = (int) (j11 >> 32);
                        float fIntBitsToFloat3 = Float.intBitsToFloat(i10);
                        long j12 = eVar2.f21754f;
                        int i11 = (int) (j12 >> 32);
                        if (Float.intBitsToFloat(i11) + fIntBitsToFloat3 <= eVar2.b()) {
                            long j13 = eVar2.f21756h;
                            int i12 = (int) (j13 >> 32);
                            float fIntBitsToFloat4 = Float.intBitsToFloat(i12);
                            long j14 = eVar2.f21755g;
                            int i13 = (int) (j14 >> 32);
                            if (Float.intBitsToFloat(i13) + fIntBitsToFloat4 <= eVar2.b()) {
                                int i14 = (int) (j11 & 4294967295L);
                                int i15 = (int) (j13 & 4294967295L);
                                if (Float.intBitsToFloat(i15) + Float.intBitsToFloat(i14) <= eVar2.a()) {
                                    int i16 = (int) (j12 & 4294967295L);
                                    int i17 = (int) (j14 & 4294967295L);
                                    if (Float.intBitsToFloat(i17) + Float.intBitsToFloat(i16) <= eVar2.a()) {
                                        float fIntBitsToFloat5 = Float.intBitsToFloat(i10);
                                        float f13 = eVar2.f21749a;
                                        float f14 = fIntBitsToFloat5 + f13;
                                        float fIntBitsToFloat6 = Float.intBitsToFloat(i14) + f11;
                                        float fIntBitsToFloat7 = f10 - Float.intBitsToFloat(i11);
                                        float fIntBitsToFloat8 = f11 + Float.intBitsToFloat(i16);
                                        float fIntBitsToFloat9 = f10 - Float.intBitsToFloat(i13);
                                        float fIntBitsToFloat10 = f12 - Float.intBitsToFloat(i17);
                                        float fIntBitsToFloat11 = f12 - Float.intBitsToFloat(i15);
                                        float fIntBitsToFloat12 = Float.intBitsToFloat(i12) + f13;
                                        if (fIntBitsToFloat < f14 && fIntBitsToFloat2 < fIntBitsToFloat6) {
                                            return Z0.b(fIntBitsToFloat, fIntBitsToFloat2, f14, fIntBitsToFloat6, eVar2.f21753e);
                                        }
                                        if (fIntBitsToFloat < fIntBitsToFloat12 && fIntBitsToFloat2 > fIntBitsToFloat11) {
                                            return Z0.b(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat12, fIntBitsToFloat11, eVar2.f21756h);
                                        }
                                        if (fIntBitsToFloat > fIntBitsToFloat7 && fIntBitsToFloat2 < fIntBitsToFloat8) {
                                            return Z0.b(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat7, fIntBitsToFloat8, eVar2.f21754f);
                                        }
                                        if (fIntBitsToFloat > fIntBitsToFloat9 && fIntBitsToFloat2 > fIntBitsToFloat10) {
                                            return Z0.b(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat9, fIntBitsToFloat10, eVar2.f21755g);
                                        }
                                    }
                                }
                            }
                            fIntBitsToFloat2 = fIntBitsToFloat2;
                            fIntBitsToFloat = fIntBitsToFloat;
                        }
                        C2545k c2545kA = C2547m.a();
                        c2545kA.A(eVar2, X.a.CounterClockwise);
                        return Z0.a(c2545kA, fIntBitsToFloat, fIntBitsToFloat2);
                    }
                }
            }
        }
    }

    @Override // p291o1.p0
    /* JADX INFO: renamed from: getUnderlyingMatrix-sQKQjiQ */
    public final float[] mo570getUnderlyingMatrixsQKQjiQ() {
        return m();
    }

    @Override // p291o1.p0
    public final void h(p pVar, AbstractC5558d0.f fVar) {
        I i10 = this.f67756b;
        if (i10 == null) {
            throw C1336f.a("currently reuse is only supported when we manage the layer lifecycle");
        }
        if (!this.f67755a.f26559s) {
            p234l1.a.a("layer should have been released before reuse");
        }
        this.f67755a = i10.c();
        this.f67761g = false;
        this.f67758d = pVar;
        this.f67759e = fVar;
        this.f67750Q = false;
        this.f67751T = false;
        this.f67752U = true;
        T.d(this.f67762h);
        float[] fArr = this.f67763j;
        if (fArr != null) {
            T.d(fArr);
        }
        this.f67748L = l0.f23288b;
        this.f67753V = false;
        long j10 = Log.LOG_LEVEL_OFF;
        this.f67760f = (j10 & 4294967295L) | (j10 << 32);
        this.f67749M = null;
        this.f67747H = 0;
    }

    @Override // p291o1.p0
    public final void i(float[] fArr) {
        float[] fArrL = l();
        if (fArrL != null) {
            T.e(fArr, fArrL);
        }
    }

    @Override // p291o1.p0
    public final void invalidate() {
        if (this.f67764k || this.f67761g) {
            return;
        }
        a aVar = this.f67757c;
        aVar.invalidate();
        if (true != this.f67764k) {
            this.f67764k = true;
            aVar.A(this, true);
        }
    }

    @Override // p291o1.p0
    public final void j(long j10) {
        a aVar = this.f67757c;
        if (aVar.f30079x) {
            aVar.R(-4.0f);
        }
        e eVar = this.f67755a;
        if (!j.b(eVar.f26560t, j10)) {
            eVar.f26560t = j10;
            long j11 = eVar.f26561u;
            int i10 = (int) (j10 >> 32);
            int i11 = (int) (j10 & 4294967295L);
            h hVar = eVar.f26542a;
            RenderNode renderNode = hVar.f26568c;
            renderNode.setPosition(i10, i11, ((int) (j11 >> 32)) + i10, ((int) (4294967295L & j11)) + i11);
            hVar.f26569d = O1.m.c(j11);
        }
        ViewParent parent = aVar.getParent();
        if (parent != null) {
            parent.onDescendantInvalidated(aVar, aVar);
        }
    }

    @Override // p291o1.p0
    public final void k() {
        a aVar = this.f67757c;
        boolean z10 = aVar.f30079x;
        if (this.f67764k) {
            if (!l0.a(this.f67748L, l0.f23288b) && !l.b(this.f67755a.f26561u, this.f67760f)) {
                e eVar = this.f67755a;
                float fB = l0.b(this.f67748L) * ((int) (this.f67760f >> 32));
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(l0.c(this.f67748L) * ((int) (this.f67760f & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fB) << 32);
                if (!U0.c.b(eVar.f26562v, jFloatToRawIntBits)) {
                    eVar.f26562v = jFloatToRawIntBits;
                    long j10 = 9223372034707292159L & jFloatToRawIntBits;
                    RenderNode renderNode = eVar.f26542a.f26568c;
                    if (j10 == 9205357640488583168L) {
                        renderNode.resetPivot();
                    } else {
                        renderNode.setPivotX(Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)));
                        renderNode.setPivotY(Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)));
                    }
                }
            }
            this.f67755a.g(this.l, this.f67765x, this.f67760f, this.f67754W);
            if (this.f67764k) {
                this.f67764k = false;
                aVar.A(this, false);
            }
        }
    }

    public final float[] l() {
        float[] fArrA = this.f67763j;
        if (fArrA == null) {
            fArrA = T.a();
            this.f67763j = fArrA;
        }
        if (this.f67751T) {
            this.f67751T = false;
            float[] fArrM = m();
            if (this.f67752U) {
                return fArrM;
            }
            if (!H1.n.f(fArrM, fArrA)) {
                fArrA[0] = Float.NaN;
                return null;
            }
        } else if (Float.isNaN(fArrA[0])) {
            return null;
        }
        return fArrA;
    }

    public final float[] m() {
        boolean z10 = this.f67750Q;
        float[] fArr = this.f67762h;
        if (z10) {
            e eVar = this.f67755a;
            long jG = eVar.f26562v;
            if ((9223372034707292159L & jG) == 9205357640488583168L) {
                jG = J2.a.g(O1.m.c(this.f67760f));
            }
            float fIntBitsToFloat = Float.intBitsToFloat((int) (jG >> 32));
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jG & 4294967295L));
            h hVar = eVar.f26542a;
            float f10 = hVar.l;
            float f11 = hVar.f26577m;
            float f12 = hVar.f26581q;
            float f13 = hVar.f26582r;
            float f14 = hVar.f26583s;
            float f15 = hVar.f26575j;
            float f16 = hVar.f26576k;
            double d10 = ((double) f12) * 0.017453292519943295d;
            float fSin = (float) Math.sin(d10);
            float fCos = (float) Math.cos(d10);
            float f17 = -fSin;
            float f18 = (f11 * fCos) - (0.0f * fSin);
            float f19 = (0.0f * fCos) + (f11 * fSin);
            double d11 = ((double) f13) * 0.017453292519943295d;
            float fSin2 = (float) Math.sin(d11);
            float fCos2 = (float) Math.cos(d11);
            float f20 = -fSin2;
            float f21 = fSin * fSin2;
            float f22 = fSin * fCos2;
            float f23 = fCos * fSin2;
            float f24 = fCos * fCos2;
            float f25 = (f19 * fSin2) + (f10 * fCos2);
            float f26 = (f19 * fCos2) + ((-f10) * fSin2);
            double d12 = ((double) f14) * 0.017453292519943295d;
            float fSin3 = (float) Math.sin(d12);
            float fCos3 = (float) Math.cos(d12);
            float f27 = -fSin3;
            float f28 = (fCos3 * f21) + (f27 * fCos2);
            float f29 = (f21 * fSin3) + (fCos2 * fCos3);
            float f30 = fSin3 * fCos;
            float f31 = f29 * f15;
            float f32 = f30 * f15;
            float f33 = ((fSin3 * f22) + (fCos3 * f20)) * f15;
            float f34 = f28 * f16;
            float f35 = fCos * fCos3 * f16;
            float f36 = ((fCos3 * f22) + (f27 * f20)) * f16;
            float f37 = f23 * 1.0f;
            float f38 = f17 * 1.0f;
            float f39 = f24 * 1.0f;
            if (fArr.length >= 16) {
                fArr[0] = f31;
                fArr[1] = f32;
                fArr[2] = f33;
                fArr[3] = 0.0f;
                fArr[4] = f34;
                fArr[5] = f35;
                fArr[6] = f36;
                fArr[7] = 0.0f;
                fArr[8] = f37;
                fArr[9] = f38;
                fArr[10] = f39;
                fArr[11] = 0.0f;
                float f40 = -fIntBitsToFloat;
                fArr[12] = ((f31 * f40) - (fIntBitsToFloat2 * f34)) + f25 + fIntBitsToFloat;
                fArr[13] = ((f32 * f40) - (fIntBitsToFloat2 * f35)) + f18 + fIntBitsToFloat2;
                fArr[14] = ((f40 * f33) - (fIntBitsToFloat2 * f36)) + f26;
                fArr[15] = 1.0f;
            }
            this.f67750Q = false;
            this.f67752U = com.apple.android.music.library3.librarypin.p.k(fArr);
        }
        return fArr;
    }
}
