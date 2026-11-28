package p442vf;

import p442vf.c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d<S extends p442vf.c> extends p442vf.g {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static final vf.d.a f77687Q = null;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final Q2.d f77688H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final vf.h.a f77689L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f77690M;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final p442vf.k f77691x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Q2.e f77692y;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends p082de.AbstractC4927f {
        @Override // p082de.AbstractC4927f
        public final float W0(java.lang.Object r1) {
                r0 = this;
                vf.d r1 = (p442vf.d) r1
                vf.h$a r0 = r1.f77689L
                float r0 = r0.f77707b
                r1 = 1176256512(0x461c4000, float:10000.0)
                float r0 = r0 * r1
                return r0
        }

        @Override // p082de.AbstractC4927f
        public final void e1(java.lang.Object r1, float r2) {
                r0 = this;
                vf.d r1 = (p442vf.d) r1
                r0 = 1176256512(0x461c4000, float:10000.0)
                float r2 = r2 / r0
                vf.h$a r0 = r1.f77689L
                r0.f77707b = r2
                r1.invalidateSelf()
                return
        }
    }

    static {
            vf.d$a r0 = new vf.d$a
            r1 = 5
            r0.<init>(r1)
            p442vf.d.f77687Q = r0
            return
    }

    public d(android.content.Context r2, p442vf.c r3, p442vf.k r4) {
            r1 = this;
            r1.<init>(r2, r3)
            r2 = 0
            r1.f77690M = r2
            r1.f77691x = r4
            vf.h$a r2 = new vf.h$a
            r2.<init>()
            r1.f77689L = r2
            Q2.e r2 = new Q2.e
            r2.<init>()
            r1.f77692y = r2
            r3 = 1065353216(0x3f800000, float:1.0)
            r2.a(r3)
            r4 = 1112014848(0x42480000, float:50.0)
            r2.b(r4)
            Q2.d r4 = new Q2.d
            vf.d$a r0 = p442vf.d.f77687Q
            r4.<init>(r0, r1)
            r1.f77688H = r4
            r4.f15643s = r2
            float r2 = r1.f77702h
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 == 0) goto L36
            r1.f77702h = r3
            r1.invalidateSelf()
        L36:
            return
    }

    @Override // p442vf.g
    public final boolean d(boolean r2, boolean r3, boolean r4) {
            r1 = this;
            boolean r2 = super.d(r2, r3, r4)
            vf.a r3 = r1.f77697c
            android.content.Context r4 = r1.f77695a
            android.content.ContentResolver r4 = r4.getContentResolver()
            r3.getClass()
            java.lang.String r3 = "animator_duration_scale"
            r0 = 1065353216(0x3f800000, float:1.0)
            float r3 = android.provider.Settings.Global.getFloat(r4, r3, r0)
            r4 = 0
            int r4 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r4 != 0) goto L20
            r3 = 1
            r1.f77690M = r3
            return r2
        L20:
            r4 = 0
            r1.f77690M = r4
            r4 = 1112014848(0x42480000, float:50.0)
            float r4 = r4 / r3
            Q2.e r1 = r1.f77692y
            r1.b(r4)
            return r2
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(android.graphics.Canvas r15) {
            r14 = this;
            android.graphics.Rect r1 = new android.graphics.Rect
            r1.<init>()
            android.graphics.Rect r2 = r14.getBounds()
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto Le8
            boolean r2 = r14.isVisible()
            if (r2 == 0) goto Le8
            boolean r1 = r15.getClipBounds(r1)
            if (r1 != 0) goto L1d
            goto Le8
        L1d:
            r15.save()
            vf.k r3 = r14.f77691x
            android.graphics.Rect r5 = r14.getBounds()
            float r6 = r14.b()
            android.animation.ObjectAnimator r1 = r14.f77698d
            r2 = 0
            r9 = 1
            if (r1 == 0) goto L39
            boolean r1 = r1.isRunning()
            if (r1 != 0) goto L37
            goto L39
        L37:
            r7 = r9
            goto L3a
        L39:
            r7 = r2
        L3a:
            android.animation.ObjectAnimator r1 = r14.f77699e
            if (r1 == 0) goto L48
            boolean r1 = r1.isRunning()
            if (r1 != 0) goto L45
            goto L48
        L45:
            r8 = r9
        L46:
            r4 = r15
            goto L4a
        L48:
            r8 = r2
            goto L46
        L4a:
            r3.a(r4, r5, r6, r7, r8)
            android.graphics.Paint r5 = r14.f77703j
            android.graphics.Paint$Style r1 = android.graphics.Paint.Style.FILL
            r5.setStyle(r1)
            r5.setAntiAlias(r9)
            vf.c r11 = r14.f77696b
            int[] r3 = r11.f77682c
            r3 = r3[r2]
            vf.h$a r12 = r14.f77689L
            r12.f77708c = r3
            int r3 = r11.f77686g
            r13 = 0
            if (r3 <= 0) goto L89
            vf.k r4 = r14.f77691x
            if (r4 == 0) goto L6c
        L6a:
            r10 = r3
            goto L7a
        L6c:
            float r3 = (float) r3
            float r4 = r12.f77707b
            r6 = 1008981770(0x3c23d70a, float:0.01)
            float r4 = Bd.c.e(r4, r13, r6)
            float r4 = r4 * r3
            float r4 = r4 / r6
            int r3 = (int) r4
            goto L6a
        L7a:
            vf.k r3 = r14.f77691x
            float r6 = r12.f77707b
            int r8 = r11.f77683d
            int r9 = r14.f77704k
            r7 = 1065353216(0x3f800000, float:1.0)
            r4 = r15
            r3.d(r4, r5, r6, r7, r8, r9, r10)
            goto L97
        L89:
            vf.k r3 = r14.f77691x
            int r8 = r11.f77683d
            int r9 = r14.f77704k
            r6 = 0
            r7 = 1065353216(0x3f800000, float:1.0)
            r10 = 0
            r4 = r15
            r3.d(r4, r5, r6, r7, r8, r9, r10)
        L97:
            vf.k r3 = r14.f77691x
            int r4 = r14.f77704k
            r3.getClass()
            int r6 = r12.f77708c
            int r8 = F2.a.d(r6, r4)
            float r6 = r12.f77706a
            float r7 = r12.f77707b
            int r9 = r12.f77709d
            r10 = r9
            r4 = r15
            r3.b(r4, r5, r6, r7, r8, r9, r10)
            vf.k r3 = r14.f77691x
            int[] r4 = r11.f77682c
            r2 = r4[r2]
            int r0 = r14.f77704k
            r3.getClass()
            int r0 = F2.a.d(r2, r0)
            S extends vf.c r2 = r3.f77705a
            vf.q r2 = (p442vf.q) r2
            int r4 = r2.f77742k
            if (r4 <= 0) goto Le5
            if (r0 == 0) goto Le5
            r5.setStyle(r1)
            r5.setColor(r0)
            android.graphics.PointF r6 = new android.graphics.PointF
            float r0 = r3.f77714b
            r1 = 1073741824(0x40000000, float:2.0)
            float r0 = r0 / r1
            float r4 = r3.f77715c
            float r4 = r4 / r1
            float r0 = r0 - r4
            r6.<init>(r0, r13)
            int r0 = r2.f77742k
            float r8 = (float) r0
            r7 = 0
            r9 = r8
            r4 = r15
            r3.c(r4, r5, r6, r7, r8, r9)
        Le5:
            r15.restore()
        Le8:
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
            r0 = this;
            vf.k r0 = r0.f77691x
            S extends vf.c r0 = r0.f77705a
            vf.q r0 = (p442vf.q) r0
            int r0 = r0.f77680a
            return r0
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
            r0 = this;
            vf.k r0 = r0.f77691x
            r0.getClass()
            r0 = -1
            return r0
    }

    @Override // android.graphics.drawable.Drawable
    public final void jumpToCurrentState() {
            r2 = this;
            Q2.d r0 = r2.f77688H
            r0.e()
            int r0 = r2.getLevel()
            float r0 = (float) r0
            r1 = 1176256512(0x461c4000, float:10000.0)
            float r0 = r0 / r1
            vf.h$a r1 = r2.f77689L
            r1.f77707b = r0
            r2.invalidateSelf()
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int r6) {
            r5 = this;
            boolean r0 = r5.f77690M
            r1 = 1
            vf.h$a r2 = r5.f77689L
            r3 = 1176256512(0x461c4000, float:10000.0)
            Q2.d r4 = r5.f77688H
            if (r0 == 0) goto L17
            r4.e()
            float r6 = (float) r6
            float r6 = r6 / r3
            r2.f77707b = r6
            r5.invalidateSelf()
            goto L39
        L17:
            float r5 = r2.f77707b
            float r5 = r5 * r3
            r4.f15629b = r5
            r4.f15630c = r1
            float r5 = (float) r6
            boolean r6 = r4.f15633f
            if (r6 == 0) goto L26
            r4.f15644t = r5
            goto L39
        L26:
            Q2.e r6 = r4.f15643s
            if (r6 != 0) goto L31
            Q2.e r6 = new Q2.e
            r6.<init>(r5)
            r4.f15643s = r6
        L31:
            Q2.e r6 = r4.f15643s
            double r2 = (double) r5
            r6.f15654i = r2
            r4.f()
        L39:
            return r1
    }
}
