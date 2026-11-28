package p212K;

import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.os.Build;
import android.widget.EdgeEffect;
import p293O.EnumC4150D0;
import p295O1.EnumC4300n;
import p295O1.InterfaceC4289c;
import p419U0.C6546f;
import p438V0.C6982b;
import p438V0.C6984c;
import p438V0.InterfaceC7016x;
import p478X0.C7564a;
import p498Y0.C7880e;
import p683i1.C19057T;
import p786o1.AbstractC21012m;
import p786o1.C20962H;
import p786o1.InterfaceC21022r;
import p837qi.C22829a;

/* JADX INFO: renamed from: K.u1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3054u1 extends AbstractC21012m implements InterfaceC21022r {

    /* JADX INFO: renamed from: Q */
    public final C3022k f9921Q;

    /* JADX INFO: renamed from: T */
    public final C3011g0 f9922T;

    /* JADX INFO: renamed from: U */
    public RenderNode f9923U;

    public C3054u1(C19057T c19057t, C3022k c3022k, C3011g0 c3011g0) {
        this.f9921Q = c3022k;
        this.f9922T = c3011g0;
        m27774r2(c19057t);
    }

    /* JADX INFO: renamed from: u2 */
    public static boolean m4880u2(float f10, EdgeEffect edgeEffect, RecordingCanvas recordingCanvas) {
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
    @Override // p786o1.InterfaceC21022r
    /* JADX INFO: renamed from: i */
    public final void mo4790i(C20962H c20962h) {
        boolean zM4880u2;
        char c10;
        float f10;
        C7564a c7564a = c20962h.f68192a;
        long jMo10050c = c7564a.mo10050c();
        C3022k c3022k = this.f9921Q;
        c3022k.m4858l(jMo10050c);
        Canvas canvasM9427b = C6984c.m9427b(c7564a.f25710b.m10019a());
        c3022k.f9826d.getValue();
        if (C6546f.m8836e(c7564a.mo10050c())) {
            c20962h.mo10035Z1();
            return;
        }
        boolean zIsHardwareAccelerated = canvasM9427b.isHardwareAccelerated();
        C3011g0 c3011g0 = this.f9922T;
        if (!zIsHardwareAccelerated) {
            EdgeEffect edgeEffect = c3011g0.f9792d;
            if (edgeEffect != null) {
                edgeEffect.finish();
            }
            EdgeEffect edgeEffect2 = c3011g0.f9793e;
            if (edgeEffect2 != null) {
                edgeEffect2.finish();
            }
            EdgeEffect edgeEffect3 = c3011g0.f9794f;
            if (edgeEffect3 != null) {
                edgeEffect3.finish();
            }
            EdgeEffect edgeEffect4 = c3011g0.f9795g;
            if (edgeEffect4 != null) {
                edgeEffect4.finish();
            }
            EdgeEffect edgeEffect5 = c3011g0.f9796h;
            if (edgeEffect5 != null) {
                edgeEffect5.finish();
            }
            EdgeEffect edgeEffect6 = c3011g0.f9797i;
            if (edgeEffect6 != null) {
                edgeEffect6.finish();
            }
            EdgeEffect edgeEffect7 = c3011g0.f9798j;
            if (edgeEffect7 != null) {
                edgeEffect7.finish();
            }
            EdgeEffect edgeEffect8 = c3011g0.f9799k;
            if (edgeEffect8 != null) {
                edgeEffect8.finish();
            }
            c20962h.mo10035Z1();
            return;
        }
        float fMo6312A1 = c20962h.mo6312A1(C2986X.f9670a);
        boolean z10 = C3011g0.m4839f(c3011g0.f9792d) || C3011g0.m4840g(c3011g0.f9796h) || C3011g0.m4839f(c3011g0.f9793e) || C3011g0.m4840g(c3011g0.f9797i);
        boolean z11 = C3011g0.m4839f(c3011g0.f9794f) || C3011g0.m4840g(c3011g0.f9798j) || C3011g0.m4839f(c3011g0.f9795g) || C3011g0.m4840g(c3011g0.f9799k);
        if (z10 && z11) {
            m4881v2().setPosition(0, 0, canvasM9427b.getWidth(), canvasM9427b.getHeight());
        } else if (z10) {
            m4881v2().setPosition(0, 0, (C22829a.m29134b(fMo6312A1) * 2) + canvasM9427b.getWidth(), canvasM9427b.getHeight());
        } else {
            if (!z11) {
                c20962h.mo10035Z1();
                return;
            }
            m4881v2().setPosition(0, 0, canvasM9427b.getWidth(), (C22829a.m29134b(fMo6312A1) * 2) + canvasM9427b.getHeight());
        }
        RecordingCanvas recordingCanvasBeginRecording = m4881v2().beginRecording();
        if (C3011g0.m4840g(c3011g0.f9798j)) {
            EdgeEffect edgeEffectM4841a = c3011g0.f9798j;
            if (edgeEffectM4841a == null) {
                edgeEffectM4841a = c3011g0.m4841a(EnumC4150D0.Horizontal);
                c3011g0.f9798j = edgeEffectM4841a;
            }
            m4880u2(90.0f, edgeEffectM4841a, recordingCanvasBeginRecording);
            edgeEffectM4841a.finish();
        }
        if (C3011g0.m4839f(c3011g0.f9794f)) {
            EdgeEffect edgeEffectM4843c = c3011g0.m4843c();
            zM4880u2 = m4880u2(270.0f, edgeEffectM4843c, recordingCanvasBeginRecording);
            if (C3011g0.m4840g(c3011g0.f9794f)) {
                float fIntBitsToFloat = Float.intBitsToFloat((int) (c3022k.m4852b() & 4294967295L));
                EdgeEffect edgeEffectM4841a2 = c3011g0.f9798j;
                if (edgeEffectM4841a2 == null) {
                    edgeEffectM4841a2 = c3011g0.m4841a(EnumC4150D0.Horizontal);
                    c3011g0.f9798j = edgeEffectM4841a2;
                }
                int i10 = Build.VERSION.SDK_INT;
                float fM4878b = i10 >= 31 ? C3052u.m4878b(edgeEffectM4843c) : 0.0f;
                float f11 = 1 - fIntBitsToFloat;
                if (i10 >= 31) {
                    C3052u.m4879c(edgeEffectM4841a2, fM4878b, f11);
                } else {
                    edgeEffectM4841a2.onPull(fM4878b, f11);
                }
            }
        } else {
            zM4880u2 = false;
        }
        if (C3011g0.m4840g(c3011g0.f9796h)) {
            EdgeEffect edgeEffectM4841a3 = c3011g0.f9796h;
            if (edgeEffectM4841a3 == null) {
                edgeEffectM4841a3 = c3011g0.m4841a(EnumC4150D0.Vertical);
                c3011g0.f9796h = edgeEffectM4841a3;
            }
            m4880u2(180.0f, edgeEffectM4841a3, recordingCanvasBeginRecording);
            edgeEffectM4841a3.finish();
        }
        if (C3011g0.m4839f(c3011g0.f9792d)) {
            EdgeEffect edgeEffectM4845e = c3011g0.m4845e();
            zM4880u2 = m4880u2(0.0f, edgeEffectM4845e, recordingCanvasBeginRecording) || zM4880u2;
            if (C3011g0.m4840g(c3011g0.f9792d)) {
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (c3022k.m4852b() >> 32));
                EdgeEffect edgeEffectM4841a4 = c3011g0.f9796h;
                if (edgeEffectM4841a4 == null) {
                    edgeEffectM4841a4 = c3011g0.m4841a(EnumC4150D0.Vertical);
                    c3011g0.f9796h = edgeEffectM4841a4;
                }
                c10 = ' ';
                int i11 = Build.VERSION.SDK_INT;
                float fM4878b2 = i11 >= 31 ? C3052u.m4878b(edgeEffectM4845e) : 0.0f;
                if (i11 >= 31) {
                    C3052u.m4879c(edgeEffectM4841a4, fM4878b2, fIntBitsToFloat2);
                } else {
                    edgeEffectM4841a4.onPull(fM4878b2, fIntBitsToFloat2);
                }
            } else {
                c10 = ' ';
            }
        } else {
            c10 = ' ';
        }
        if (C3011g0.m4840g(c3011g0.f9799k)) {
            EdgeEffect edgeEffectM4841a5 = c3011g0.f9799k;
            if (edgeEffectM4841a5 == null) {
                edgeEffectM4841a5 = c3011g0.m4841a(EnumC4150D0.Horizontal);
                c3011g0.f9799k = edgeEffectM4841a5;
            }
            m4880u2(270.0f, edgeEffectM4841a5, recordingCanvasBeginRecording);
            edgeEffectM4841a5.finish();
        }
        if (C3011g0.m4839f(c3011g0.f9795g)) {
            EdgeEffect edgeEffectM4844d = c3011g0.m4844d();
            zM4880u2 = m4880u2(90.0f, edgeEffectM4844d, recordingCanvasBeginRecording) || zM4880u2;
            if (C3011g0.m4840g(c3011g0.f9795g)) {
                float fIntBitsToFloat3 = Float.intBitsToFloat((int) (c3022k.m4852b() & 4294967295L));
                EdgeEffect edgeEffectM4841a6 = c3011g0.f9799k;
                if (edgeEffectM4841a6 == null) {
                    edgeEffectM4841a6 = c3011g0.m4841a(EnumC4150D0.Horizontal);
                    c3011g0.f9799k = edgeEffectM4841a6;
                }
                int i12 = Build.VERSION.SDK_INT;
                float fM4878b3 = i12 >= 31 ? C3052u.m4878b(edgeEffectM4844d) : 0.0f;
                if (i12 >= 31) {
                    C3052u.m4879c(edgeEffectM4841a6, fM4878b3, fIntBitsToFloat3);
                } else {
                    edgeEffectM4841a6.onPull(fM4878b3, fIntBitsToFloat3);
                }
            }
        }
        if (C3011g0.m4840g(c3011g0.f9797i)) {
            EdgeEffect edgeEffectM4841a7 = c3011g0.f9797i;
            if (edgeEffectM4841a7 == null) {
                edgeEffectM4841a7 = c3011g0.m4841a(EnumC4150D0.Vertical);
                c3011g0.f9797i = edgeEffectM4841a7;
            }
            f10 = 0.0f;
            m4880u2(0.0f, edgeEffectM4841a7, recordingCanvasBeginRecording);
            edgeEffectM4841a7.finish();
        } else {
            f10 = 0.0f;
        }
        if (C3011g0.m4839f(c3011g0.f9793e)) {
            EdgeEffect edgeEffectM4842b = c3011g0.m4842b();
            boolean z12 = m4880u2(180.0f, edgeEffectM4842b, recordingCanvasBeginRecording) || zM4880u2;
            if (C3011g0.m4840g(c3011g0.f9793e)) {
                float fIntBitsToFloat4 = Float.intBitsToFloat((int) (c3022k.m4852b() >> c10));
                EdgeEffect edgeEffectM4841a8 = c3011g0.f9797i;
                if (edgeEffectM4841a8 == null) {
                    edgeEffectM4841a8 = c3011g0.m4841a(EnumC4150D0.Vertical);
                    c3011g0.f9797i = edgeEffectM4841a8;
                }
                int i13 = Build.VERSION.SDK_INT;
                float fM4878b4 = i13 >= 31 ? C3052u.m4878b(edgeEffectM4842b) : f10;
                float f12 = 1 - fIntBitsToFloat4;
                if (i13 >= 31) {
                    C3052u.m4879c(edgeEffectM4841a8, fM4878b4, f12);
                } else {
                    edgeEffectM4841a8.onPull(fM4878b4, f12);
                }
            }
            zM4880u2 = z12;
        }
        if (zM4880u2) {
            c3022k.m4853c();
        }
        float f13 = z11 ? 0.0f : fMo6312A1;
        if (z10) {
            fMo6312A1 = 0.0f;
        }
        EnumC4300n layoutDirection = c20962h.getLayoutDirection();
        C6982b c6982bM9426a = C6984c.m9426a(recordingCanvasBeginRecording);
        long jMo10050c2 = c7564a.mo10050c();
        InterfaceC4289c interfaceC4289cM10020b = c7564a.f25710b.m10020b();
        EnumC4300n enumC4300nM10021c = c7564a.f25710b.m10021c();
        InterfaceC7016x interfaceC7016xM10019a = c7564a.f25710b.m10019a();
        long jM10022d = c7564a.f25710b.m10022d();
        C7564a.b bVar = c7564a.f25710b;
        C7880e c7880e = bVar.f25718b;
        bVar.m10024f(c20962h);
        bVar.m10025g(layoutDirection);
        bVar.m10023e(c6982bM9426a);
        bVar.m10026h(jMo10050c2);
        bVar.f25718b = null;
        c6982bM9426a.save();
        try {
            c7564a.f25710b.f25717a.mo10027a(f13, fMo6312A1);
            try {
                c20962h.mo10035Z1();
                float f14 = -f13;
                float f15 = -fMo6312A1;
                c7564a.f25710b.f25717a.mo10027a(f14, f15);
                c6982bM9426a.mo9412g();
                C7564a.b bVar2 = c7564a.f25710b;
                bVar2.m10024f(interfaceC4289cM10020b);
                bVar2.m10025g(enumC4300nM10021c);
                bVar2.m10023e(interfaceC7016xM10019a);
                bVar2.m10026h(jM10022d);
                bVar2.f25718b = c7880e;
                m4881v2().endRecording();
                int iSave = canvasM9427b.save();
                canvasM9427b.translate(f14, f15);
                canvasM9427b.drawRenderNode(m4881v2());
                canvasM9427b.restoreToCount(iSave);
            } catch (Throwable th2) {
                c7564a.f25710b.f25717a.mo10027a(-f13, -fMo6312A1);
                throw th2;
            }
        } catch (Throwable th3) {
            c6982bM9426a.mo9412g();
            C7564a.b bVar3 = c7564a.f25710b;
            bVar3.m10024f(interfaceC4289cM10020b);
            bVar3.m10025g(enumC4300nM10021c);
            bVar3.m10023e(interfaceC7016xM10019a);
            bVar3.m10026h(jM10022d);
            bVar3.f25718b = c7880e;
            throw th3;
        }
    }

    /* JADX INFO: renamed from: v2 */
    public final RenderNode m4881v2() {
        RenderNode renderNode = this.f9923U;
        if (renderNode != null) {
            return renderNode;
        }
        RenderNode renderNode2 = new RenderNode("AndroidEdgeEffectOverscrollEffect");
        this.f9923U = renderNode2;
        return renderNode2;
    }
}
