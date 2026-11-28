package K;

import V0.C2536b;
import V0.C2537c;
import V0.InterfaceC2557x;
import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.os.Build;
import android.widget.EdgeEffect;
import p291o1.AbstractC5575m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class u1 extends AbstractC5575m implements p291o1.r {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final C1542k f9809Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final C1535g0 f9810T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public RenderNode f9811U;

    public u1(p173i1.T t9, C1542k c1542k, C1535g0 c1535g0) {
        this.f9809Q = c1542k;
        this.f9810T = c1535g0;
        r2(t9);
    }

    public static boolean u2(float f10, EdgeEffect edgeEffect, RecordingCanvas recordingCanvas) {
        if (f10 == 0.0f) {
            return edgeEffect.draw(recordingCanvas);
        }
        int iSave = recordingCanvas.save();
        recordingCanvas.rotate(f10);
        boolean zDraw = edgeEffect.draw(recordingCanvas);
        recordingCanvas.restoreToCount(iSave);
        return zDraw;
    }

    /* JADX WARN: Code duplicated, block: B:111:0x01ea A[PHI: r18
      0x01ea: PHI (r18v2 boolean) = (r18v1 boolean), (r18v11 boolean) binds: [B:92:0x019f, B:100:0x01ba] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p291o1.r
    public final void i(p291o1.H h3) {
        boolean zU2;
        char c10;
        float f10;
        X0.a aVar = h3.f66522a;
        long jC = aVar.c();
        C1542k c1542k = this.f9809Q;
        c1542k.l(jC);
        Canvas canvasB = C2537c.b(aVar.f25367b.a());
        c1542k.f9714d.getValue();
        if (U0.f.e(aVar.c())) {
            h3.Z1();
            return;
        }
        boolean zIsHardwareAccelerated = canvasB.isHardwareAccelerated();
        C1535g0 c1535g0 = this.f9810T;
        if (!zIsHardwareAccelerated) {
            EdgeEffect edgeEffect = c1535g0.f9680d;
            if (edgeEffect != null) {
                edgeEffect.finish();
            }
            EdgeEffect edgeEffect2 = c1535g0.f9681e;
            if (edgeEffect2 != null) {
                edgeEffect2.finish();
            }
            EdgeEffect edgeEffect3 = c1535g0.f9682f;
            if (edgeEffect3 != null) {
                edgeEffect3.finish();
            }
            EdgeEffect edgeEffect4 = c1535g0.f9683g;
            if (edgeEffect4 != null) {
                edgeEffect4.finish();
            }
            EdgeEffect edgeEffect5 = c1535g0.f9684h;
            if (edgeEffect5 != null) {
                edgeEffect5.finish();
            }
            EdgeEffect edgeEffect6 = c1535g0.f9685i;
            if (edgeEffect6 != null) {
                edgeEffect6.finish();
            }
            EdgeEffect edgeEffect7 = c1535g0.f9686j;
            if (edgeEffect7 != null) {
                edgeEffect7.finish();
            }
            EdgeEffect edgeEffect8 = c1535g0.f9687k;
            if (edgeEffect8 != null) {
                edgeEffect8.finish();
            }
            h3.Z1();
            return;
        }
        float fA1 = h3.A1(X.f9558a);
        boolean z10 = C1535g0.f(c1535g0.f9680d) || C1535g0.g(c1535g0.f9684h) || C1535g0.f(c1535g0.f9681e) || C1535g0.g(c1535g0.f9685i);
        boolean z11 = C1535g0.f(c1535g0.f9682f) || C1535g0.g(c1535g0.f9686j) || C1535g0.f(c1535g0.f9683g) || C1535g0.g(c1535g0.f9687k);
        if (z10 && z11) {
            v2().setPosition(0, 0, canvasB.getWidth(), canvasB.getHeight());
        } else if (z10) {
            v2().setPosition(0, 0, (p347qi.a.b(fA1) * 2) + canvasB.getWidth(), canvasB.getHeight());
        } else {
            if (!z11) {
                h3.Z1();
                return;
            }
            v2().setPosition(0, 0, canvasB.getWidth(), (p347qi.a.b(fA1) * 2) + canvasB.getHeight());
        }
        RecordingCanvas recordingCanvasBeginRecording = v2().beginRecording();
        if (C1535g0.g(c1535g0.f9686j)) {
            EdgeEffect edgeEffectA = c1535g0.f9686j;
            if (edgeEffectA == null) {
                edgeEffectA = c1535g0.a(O.D0.Horizontal);
                c1535g0.f9686j = edgeEffectA;
            }
            u2(90.0f, edgeEffectA, recordingCanvasBeginRecording);
            edgeEffectA.finish();
        }
        if (C1535g0.f(c1535g0.f9682f)) {
            EdgeEffect edgeEffectC = c1535g0.c();
            zU2 = u2(270.0f, edgeEffectC, recordingCanvasBeginRecording);
            if (C1535g0.g(c1535g0.f9682f)) {
                float fIntBitsToFloat = Float.intBitsToFloat((int) (c1542k.b() & 4294967295L));
                EdgeEffect edgeEffectA2 = c1535g0.f9686j;
                if (edgeEffectA2 == null) {
                    edgeEffectA2 = c1535g0.a(O.D0.Horizontal);
                    c1535g0.f9686j = edgeEffectA2;
                }
                int i10 = Build.VERSION.SDK_INT;
                float fB = i10 >= 31 ? C1561u.b(edgeEffectC) : 0.0f;
                float f11 = 1 - fIntBitsToFloat;
                if (i10 >= 31) {
                    C1561u.c(edgeEffectA2, fB, f11);
                } else {
                    edgeEffectA2.onPull(fB, f11);
                }
            }
        } else {
            zU2 = false;
        }
        if (C1535g0.g(c1535g0.f9684h)) {
            EdgeEffect edgeEffectA3 = c1535g0.f9684h;
            if (edgeEffectA3 == null) {
                edgeEffectA3 = c1535g0.a(O.D0.Vertical);
                c1535g0.f9684h = edgeEffectA3;
            }
            u2(180.0f, edgeEffectA3, recordingCanvasBeginRecording);
            edgeEffectA3.finish();
        }
        if (C1535g0.f(c1535g0.f9680d)) {
            EdgeEffect edgeEffectE = c1535g0.e();
            zU2 = u2(0.0f, edgeEffectE, recordingCanvasBeginRecording) || zU2;
            if (C1535g0.g(c1535g0.f9680d)) {
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (c1542k.b() >> 32));
                EdgeEffect edgeEffectA4 = c1535g0.f9684h;
                if (edgeEffectA4 == null) {
                    edgeEffectA4 = c1535g0.a(O.D0.Vertical);
                    c1535g0.f9684h = edgeEffectA4;
                }
                c10 = ' ';
                int i11 = Build.VERSION.SDK_INT;
                float fB2 = i11 >= 31 ? C1561u.b(edgeEffectE) : 0.0f;
                if (i11 >= 31) {
                    C1561u.c(edgeEffectA4, fB2, fIntBitsToFloat2);
                } else {
                    edgeEffectA4.onPull(fB2, fIntBitsToFloat2);
                }
            } else {
                c10 = ' ';
            }
        } else {
            c10 = ' ';
        }
        if (C1535g0.g(c1535g0.f9687k)) {
            EdgeEffect edgeEffectA5 = c1535g0.f9687k;
            if (edgeEffectA5 == null) {
                edgeEffectA5 = c1535g0.a(O.D0.Horizontal);
                c1535g0.f9687k = edgeEffectA5;
            }
            u2(270.0f, edgeEffectA5, recordingCanvasBeginRecording);
            edgeEffectA5.finish();
        }
        if (C1535g0.f(c1535g0.f9683g)) {
            EdgeEffect edgeEffectD = c1535g0.d();
            zU2 = u2(90.0f, edgeEffectD, recordingCanvasBeginRecording) || zU2;
            if (C1535g0.g(c1535g0.f9683g)) {
                float fIntBitsToFloat3 = Float.intBitsToFloat((int) (c1542k.b() & 4294967295L));
                EdgeEffect edgeEffectA6 = c1535g0.f9687k;
                if (edgeEffectA6 == null) {
                    edgeEffectA6 = c1535g0.a(O.D0.Horizontal);
                    c1535g0.f9687k = edgeEffectA6;
                }
                int i12 = Build.VERSION.SDK_INT;
                float fB3 = i12 >= 31 ? C1561u.b(edgeEffectD) : 0.0f;
                if (i12 >= 31) {
                    C1561u.c(edgeEffectA6, fB3, fIntBitsToFloat3);
                } else {
                    edgeEffectA6.onPull(fB3, fIntBitsToFloat3);
                }
            }
        }
        if (C1535g0.g(c1535g0.f9685i)) {
            EdgeEffect edgeEffectA7 = c1535g0.f9685i;
            if (edgeEffectA7 == null) {
                edgeEffectA7 = c1535g0.a(O.D0.Vertical);
                c1535g0.f9685i = edgeEffectA7;
            }
            f10 = 0.0f;
            u2(0.0f, edgeEffectA7, recordingCanvasBeginRecording);
            edgeEffectA7.finish();
        } else {
            f10 = 0.0f;
        }
        if (C1535g0.f(c1535g0.f9681e)) {
            EdgeEffect edgeEffectB = c1535g0.b();
            boolean z12 = u2(180.0f, edgeEffectB, recordingCanvasBeginRecording) || zU2;
            if (C1535g0.g(c1535g0.f9681e)) {
                float fIntBitsToFloat4 = Float.intBitsToFloat((int) (c1542k.b() >> c10));
                EdgeEffect edgeEffectA8 = c1535g0.f9685i;
                if (edgeEffectA8 == null) {
                    edgeEffectA8 = c1535g0.a(O.D0.Vertical);
                    c1535g0.f9685i = edgeEffectA8;
                }
                int i13 = Build.VERSION.SDK_INT;
                float fB4 = i13 >= 31 ? C1561u.b(edgeEffectB) : f10;
                float f12 = 1 - fIntBitsToFloat4;
                if (i13 >= 31) {
                    C1561u.c(edgeEffectA8, fB4, f12);
                } else {
                    edgeEffectA8.onPull(fB4, f12);
                }
            }
            zU2 = z12;
        }
        if (zU2) {
            c1542k.c();
        }
        float f13 = z11 ? 0.0f : fA1;
        if (z10) {
            fA1 = 0.0f;
        }
        O1.n layoutDirection = h3.getLayoutDirection();
        C2536b c2536bA = C2537c.a(recordingCanvasBeginRecording);
        long jC2 = aVar.c();
        O1.c cVarB = aVar.f25367b.b();
        O1.n nVarC = aVar.f25367b.c();
        InterfaceC2557x interfaceC2557xA = aVar.f25367b.a();
        long jD = aVar.f25367b.d();
        X0.a.b bVar = aVar.f25367b;
        Y0.e eVar = bVar.f25375b;
        bVar.f(h3);
        bVar.g(layoutDirection);
        bVar.e(c2536bA);
        bVar.h(jC2);
        bVar.f25375b = null;
        c2536bA.save();
        try {
            aVar.f25367b.f25374a.a(f13, fA1);
            try {
                h3.Z1();
                float f14 = -f13;
                float f15 = -fA1;
                aVar.f25367b.f25374a.a(f14, f15);
                c2536bA.g();
                X0.a.b bVar2 = aVar.f25367b;
                bVar2.f(cVarB);
                bVar2.g(nVarC);
                bVar2.e(interfaceC2557xA);
                bVar2.h(jD);
                bVar2.f25375b = eVar;
                v2().endRecording();
                int iSave = canvasB.save();
                canvasB.translate(f14, f15);
                canvasB.drawRenderNode(v2());
                canvasB.restoreToCount(iSave);
            } catch (Throwable th2) {
                aVar.f25367b.f25374a.a(-f13, -fA1);
                throw th2;
            }
        } catch (Throwable th3) {
            c2536bA.g();
            X0.a.b bVar3 = aVar.f25367b;
            bVar3.f(cVarB);
            bVar3.g(nVarC);
            bVar3.e(interfaceC2557xA);
            bVar3.h(jD);
            bVar3.f25375b = eVar;
            throw th3;
        }
    }

    public final RenderNode v2() {
        RenderNode renderNode = this.f9811U;
        if (renderNode != null) {
            return renderNode;
        }
        RenderNode renderNode2 = new RenderNode("AndroidEdgeEffectOverscrollEffect");
        this.f9811U = renderNode2;
        return renderNode2;
    }
}
