package Y0;

import Ei.N;
import F.L;
import F.Y;
import O1.m;
import O1.n;
import V0.C2536b;
import V0.C2537c;
import V0.C2541g;
import V0.C2543i;
import V0.C2544j;
import V0.C2545k;
import V0.C2547m;
import V0.InterfaceC2557x;
import V0.Q;
import V0.U;
import V0.X;
import V0.b0;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.os.Build;
import java.util.Locale;
import kotlin.Unit;
import p020ai.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final i f26541y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f26542a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Outline f26547f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f26551j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public U f26552k;
    public C2545k l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public C2545k f26553m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f26554n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public X0.a f26555o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public C2543i f26556p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f26557q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f26559s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f26560t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f26561u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f26562v;
    public boolean w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public RectF f26563x;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public O1.c f26543b = X0.d.f25378a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public n f26544c = n.Ltr;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p308oi.l<? super X0.e, Unit> f26545d = c.f26537a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f26546e = new b(this, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f26548g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f26549h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f26550i = 9205357640488583168L;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final a f26558r = new a();

    static {
        String lowerCase = Build.FINGERPRINT.toLowerCase(Locale.ROOT);
        kotlin.jvm.internal.l.f(lowerCase, "toLowerCase(...)");
        f26541y = lowerCase.equals("robolectric") ? j.f26589a : k.f26590a;
    }

    public e(h hVar) {
        this.f26542a = hVar;
        hVar.d(false);
        this.f26560t = 0L;
        this.f26561u = 0L;
        this.f26562v = 9205357640488583168L;
    }

    public final void a() {
        if (this.f26548g) {
            boolean z10 = this.w;
            h hVar = this.f26542a;
            if (z10 || hVar.f26578n > 0.0f) {
                C2545k c2545k = this.l;
                if (c2545k != null) {
                    RectF rectF = this.f26563x;
                    if (rectF == null) {
                        rectF = new RectF();
                        this.f26563x = rectF;
                    }
                    Path path = c2545k.f23283a;
                    path.computeBounds(rectF, false);
                    Outline outline = this.f26547f;
                    if (outline == null) {
                        outline = new Outline();
                        this.f26547f = outline;
                    }
                    outline.setPath(path);
                    this.f26554n = !outline.canClip();
                    this.l = c2545k;
                    outline.setAlpha(hVar.f26573h);
                    hVar.e(outline, (((long) Math.round(rectF.height())) & 4294967295L) | (((long) Math.round(rectF.width())) << 32));
                    if (this.f26554n && this.w) {
                        hVar.d(false);
                        hVar.c();
                    } else {
                        hVar.d(this.w);
                    }
                } else {
                    hVar.d(z10);
                    Outline outline2 = this.f26547f;
                    if (outline2 == null) {
                        outline2 = new Outline();
                        this.f26547f = outline2;
                    }
                    Outline outline3 = outline2;
                    long jC = m.c(this.f26561u);
                    long j10 = this.f26549h;
                    long j11 = this.f26550i;
                    long j12 = j11 == 9205357640488583168L ? jC : j11;
                    int i10 = (int) (j10 >> 32);
                    int i11 = (int) (j10 & 4294967295L);
                    outline3.setRoundRect(Math.round(Float.intBitsToFloat(i10)), Math.round(Float.intBitsToFloat(i11)), Math.round(Float.intBitsToFloat((int) (j12 >> 32)) + Float.intBitsToFloat(i10)), Math.round(Float.intBitsToFloat((int) (j12 & 4294967295L)) + Float.intBitsToFloat(i11)), this.f26551j);
                    outline3.setAlpha(hVar.f26573h);
                    hVar.e(outline3, m.a(j12));
                }
            } else {
                hVar.d(false);
                hVar.e(null, 0L);
            }
        }
        this.f26548g = false;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0058 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x005a A[LOOP:0: B:14:0x0023->B:24:0x005a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x005d A[EDGE_INSN: B:29:0x005d->B:25:0x005d BREAK  A[LOOP:0: B:14:0x0023->B:24:0x005a], SYNTHETIC] */
    public final void b() {
        if (this.f26559s && this.f26557q == 0) {
            a aVar = this.f26558r;
            e eVar = aVar.f26530a;
            if (eVar != null) {
                eVar.f();
                aVar.f26530a = null;
            }
            L<e> l = aVar.f26532c;
            if (l != null) {
                Object[] objArr = l.f3555b;
                long[] jArr = l.f3554a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i10 = 0;
                    while (true) {
                        long j10 = jArr[i10];
                        if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i10 != length) {
                                break;
                                break;
                            }
                            i10++;
                        } else {
                            int i11 = 8 - ((~(i10 - length)) >>> 31);
                            for (int i12 = 0; i12 < i11; i12++) {
                                if ((255 & j10) < 128) {
                                    ((e) objArr[(i10 << 3) + i12]).f();
                                }
                                j10 >>= 8;
                            }
                            if (i11 != 8) {
                                break;
                            } else if (i10 != length) {
                                break;
                            } else {
                                i10++;
                            }
                        }
                    }
                }
                l.e();
            }
            this.f26542a.c();
        }
    }

    public final void c(InterfaceC2557x interfaceC2557x, e eVar) {
        boolean z10;
        float f10;
        if (this.f26559s) {
            return;
        }
        a();
        h hVar = this.f26542a;
        RenderNode renderNode = hVar.f26568c;
        if (!renderNode.hasDisplayList()) {
            try {
                O1.c cVar = this.f26543b;
                n nVar = this.f26544c;
                b bVar = this.f26546e;
                X0.a aVar = hVar.f26567b;
                RenderNode renderNode2 = hVar.f26568c;
                RecordingCanvas recordingCanvasBeginRecording = renderNode2.beginRecording();
                try {
                    p248lh.f fVar = hVar.f26566a;
                    C2536b c2536b = (C2536b) fVar.f64508a;
                    Canvas canvas = c2536b.f23214a;
                    c2536b.f23214a = recordingCanvasBeginRecording;
                    X0.a.b bVar2 = aVar.f25367b;
                    bVar2.f(cVar);
                    bVar2.g(nVar);
                    bVar2.f25375b = this;
                    bVar2.h(hVar.f26569d);
                    bVar2.e(c2536b);
                    bVar.invoke(aVar);
                    ((C2536b) fVar.f64508a).f23214a = canvas;
                    renderNode2.endRecording();
                } catch (Throwable th2) {
                    renderNode2.endRecording();
                    throw th2;
                }
            } catch (Throwable unused) {
            }
        }
        boolean z11 = hVar.f26578n > 0.0f;
        if (z11) {
            interfaceC2557x.i();
        }
        Canvas canvasB = C2537c.b(interfaceC2557x);
        boolean zIsHardwareAccelerated = canvasB.isHardwareAccelerated();
        if (!zIsHardwareAccelerated) {
            long j10 = this.f26560t;
            float f11 = (int) (j10 >> 32);
            float f12 = (int) (j10 & 4294967295L);
            long j11 = this.f26561u;
            float f13 = f11 + ((int) (j11 >> 32));
            float f14 = ((int) (j11 & 4294967295L)) + f12;
            float f15 = hVar.f26573h;
            int i10 = hVar.f26574i;
            if (f15 < 1.0f || i10 != 3 || hVar.f26588y == 1) {
                C2543i c2543iA = this.f26556p;
                if (c2543iA == null) {
                    c2543iA = C2544j.a();
                    this.f26556p = c2543iA;
                }
                c2543iA.r(f15);
                c2543iA.e(i10);
                c2543iA.l(null);
                canvasB = canvasB;
                f10 = f11;
                canvasB.saveLayer(f10, f12, f13, f14, c2543iA.f23273a);
            } else {
                canvasB.save();
                canvasB = canvasB;
                f10 = f11;
            }
            canvasB.translate(f10, f12);
            Matrix matrix = hVar.f26571f;
            if (matrix == null) {
                matrix = new Matrix();
                hVar.f26571f = matrix;
            }
            renderNode.getMatrix(matrix);
            canvasB.concat(matrix);
        }
        boolean z12 = !zIsHardwareAccelerated && this.w;
        if (z12) {
            interfaceC2557x.save();
            U uE = e();
            if (uE instanceof U.b) {
                interfaceC2557x.r(((U.b) uE).f23206a);
            } else if (uE instanceof U.c) {
                C2545k c2545kA = this.f26553m;
                if (c2545kA != null) {
                    c2545kA.t();
                } else {
                    c2545kA = C2547m.a();
                    this.f26553m = c2545kA;
                }
                c2545kA.A(((U.c) uE).f23207a, X.a.CounterClockwise);
                interfaceC2557x.j(c2545kA, 1);
            } else {
                if (!(uE instanceof U.a)) {
                    throw new p020ai.n();
                }
                interfaceC2557x.j(((U.a) uE).f23205a, 1);
            }
        }
        if (eVar != null) {
            a aVar2 = eVar.f26558r;
            if (!aVar2.f26534e) {
                Q.a("Only add dependencies during a tracking");
            }
            L<e> l = aVar2.f26532c;
            if (l != null) {
                l.d(this);
            } else if (aVar2.f26530a != null) {
                L<e> lA = Y.a();
                e eVar2 = aVar2.f26530a;
                kotlin.jvm.internal.l.d(eVar2);
                lA.d(eVar2);
                lA.d(this);
                aVar2.f26532c = lA;
                aVar2.f26530a = null;
            } else {
                aVar2.f26530a = this;
            }
            L<e> l10 = aVar2.f26533d;
            if (l10 != null) {
                z10 = !l10.l(this);
            } else if (aVar2.f26531b != this) {
                z10 = true;
            } else {
                aVar2.f26531b = null;
                z10 = false;
            }
            if (z10) {
                this.f26557q++;
            }
        }
        if (C2537c.b(interfaceC2557x).isHardwareAccelerated()) {
            C2537c.b(interfaceC2557x).drawRenderNode(renderNode);
        } else {
            X0.a aVar3 = this.f26555o;
            if (aVar3 == null) {
                aVar3 = new X0.a();
                this.f26555o = aVar3;
            }
            O1.c cVar2 = this.f26543b;
            n nVar2 = this.f26544c;
            long jC = m.c(this.f26561u);
            X0.a.b bVar3 = aVar3.f25367b;
            O1.c cVarB = bVar3.b();
            n nVarC = bVar3.c();
            InterfaceC2557x interfaceC2557xA = bVar3.a();
            long jD = bVar3.d();
            e eVar3 = bVar3.f25375b;
            bVar3.f(cVar2);
            bVar3.g(nVar2);
            bVar3.e(interfaceC2557x);
            bVar3.h(jC);
            bVar3.f25375b = this;
            interfaceC2557x.save();
            try {
                d(aVar3);
                interfaceC2557x.g();
                bVar3.f(cVarB);
                bVar3.g(nVarC);
                bVar3.e(interfaceC2557xA);
                bVar3.h(jD);
                bVar3.f25375b = eVar3;
            } catch (Throwable th3) {
                interfaceC2557x.g();
                bVar3.f(cVarB);
                bVar3.g(nVarC);
                bVar3.e(interfaceC2557xA);
                bVar3.h(jD);
                bVar3.f25375b = eVar3;
                throw th3;
            }
        }
        if (z12) {
            interfaceC2557x.g();
        }
        if (z11) {
            interfaceC2557x.p();
        }
        if (zIsHardwareAccelerated) {
            return;
        }
        canvasB.restore();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x007b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x007d A[LOOP:0: B:20:0x0046->B:30:0x007d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x0080 A[EDGE_INSN: B:34:0x0080->B:31:0x0080 BREAK  A[LOOP:0: B:20:0x0046->B:30:0x007d], SYNTHETIC] */
    public final void d(X0.e eVar) {
        a aVar = this.f26558r;
        aVar.f26531b = aVar.f26530a;
        L<e> l = aVar.f26532c;
        if (l != null && l.c()) {
            L<e> lA = aVar.f26533d;
            if (lA == null) {
                lA = Y.a();
                aVar.f26533d = lA;
            }
            lA.j(l);
            l.e();
        }
        aVar.f26534e = true;
        this.f26545d.invoke(eVar);
        aVar.f26534e = false;
        e eVar2 = aVar.f26531b;
        if (eVar2 != null) {
            eVar2.f();
        }
        L<e> l10 = aVar.f26533d;
        if (l10 == null || !l10.c()) {
            return;
        }
        Object[] objArr = l10.f3555b;
        long[] jArr = l10.f3554a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j10 = jArr[i10];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i10 != length) {
                        break;
                        break;
                    }
                    i10++;
                } else {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j10) < 128) {
                            ((e) objArr[(i10 << 3) + i12]).f();
                        }
                        j10 >>= 8;
                    }
                    if (i11 != 8) {
                        break;
                    } else if (i10 != length) {
                        break;
                    } else {
                        i10++;
                    }
                }
            }
        }
        l10.e();
    }

    public final U e() {
        U bVar;
        U u9 = this.f26552k;
        C2545k c2545k = this.l;
        if (u9 != null) {
            return u9;
        }
        if (c2545k != null) {
            U.a aVar = new U.a(c2545k);
            this.f26552k = aVar;
            return aVar;
        }
        long jC = m.c(this.f26561u);
        long j10 = this.f26549h;
        long j11 = this.f26550i;
        if (j11 != 9205357640488583168L) {
            jC = j11;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L));
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (jC >> 32)) + fIntBitsToFloat;
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (jC & 4294967295L)) + fIntBitsToFloat2;
        float f10 = this.f26551j;
        if (f10 > 0.0f) {
            bVar = new U.c(N.b(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat3, fIntBitsToFloat4, (((long) Float.floatToRawIntBits(f10)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(f10)))));
        } else {
            bVar = new U.b(new U0.d(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat3, fIntBitsToFloat4));
        }
        this.f26552k = bVar;
        return bVar;
    }

    public final void f() {
        this.f26557q--;
        b();
    }

    public final void g(O1.c cVar, n nVar, long j10, p308oi.l<? super X0.e, Unit> lVar) {
        boolean zB = O1.l.b(this.f26561u, j10);
        h hVar = this.f26542a;
        if (!zB) {
            this.f26561u = j10;
            long j11 = this.f26560t;
            int i10 = (int) (j11 >> 32);
            int i11 = (int) (j11 & 4294967295L);
            RenderNode renderNode = hVar.f26568c;
            renderNode.setPosition(i10, i11, ((int) (j10 >> 32)) + i10, ((int) (4294967295L & j10)) + i11);
            hVar.f26569d = m.c(j10);
            if (this.f26550i == 9205357640488583168L) {
                this.f26548g = true;
                a();
            }
        }
        this.f26543b = cVar;
        this.f26544c = nVar;
        this.f26545d = lVar;
        b bVar = this.f26546e;
        X0.a aVar = hVar.f26567b;
        RenderNode renderNode2 = hVar.f26568c;
        RecordingCanvas recordingCanvasBeginRecording = renderNode2.beginRecording();
        try {
            p248lh.f fVar = hVar.f26566a;
            C2536b c2536b = (C2536b) fVar.f64508a;
            Canvas canvas = c2536b.f23214a;
            c2536b.f23214a = recordingCanvasBeginRecording;
            X0.a.b bVar2 = aVar.f25367b;
            bVar2.f(cVar);
            bVar2.g(nVar);
            bVar2.f25375b = this;
            bVar2.h(hVar.f26569d);
            bVar2.e(c2536b);
            bVar.invoke(aVar);
            ((C2536b) fVar.f64508a).f23214a = canvas;
        } finally {
            renderNode2.endRecording();
        }
    }

    public final void h(float f10) {
        h hVar = this.f26542a;
        if (hVar.f26573h == f10) {
            return;
        }
        hVar.f26573h = f10;
        hVar.f26568c.setAlpha(f10);
    }

    public final void i(boolean z10) {
        if (this.w != z10) {
            this.w = z10;
            this.f26548g = true;
            a();
        }
    }

    public final void j(b0 b0Var) {
        RenderEffect renderEffectA;
        h hVar = this.f26542a;
        if (kotlin.jvm.internal.l.c(hVar.f26587x, b0Var)) {
            return;
        }
        hVar.f26587x = b0Var;
        if (Build.VERSION.SDK_INT >= 31) {
            if (b0Var != null) {
                renderEffectA = b0Var.f23217a;
                if (renderEffectA == null) {
                    renderEffectA = b0Var.a();
                    b0Var.f23217a = renderEffectA;
                }
            } else {
                renderEffectA = null;
            }
            hVar.f26568c.setRenderEffect(renderEffectA);
        }
    }

    public final void k(long j10, long j11, float f10) {
        if (U0.c.b(this.f26549h, j10) && U0.f.a(this.f26550i, j11) && this.f26551j == f10 && this.l == null) {
            return;
        }
        this.f26552k = null;
        this.l = null;
        this.f26548g = true;
        this.f26554n = false;
        this.f26549h = j10;
        this.f26550i = j11;
        this.f26551j = f10;
        a();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object l(p150gi.c cVar) {
        d dVar;
        if (cVar instanceof d) {
            dVar = (d) cVar;
            int i10 = dVar.f26540c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f26540c = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(this, cVar);
            }
        } else {
            dVar = new d(this, cVar);
        }
        Object objA = dVar.f26538a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = dVar.f26540c;
        if (i11 == 0) {
            r.b(objA);
            dVar.f26540c = 1;
            objA = f26541y.a(this, dVar);
            if (objA == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objA);
        }
        return new C2541g((Bitmap) objA);
    }
}
