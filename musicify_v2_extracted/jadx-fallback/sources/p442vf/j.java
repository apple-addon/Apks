package p442vf;

import p442vf.c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j<S extends p442vf.c> extends p442vf.g {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public p442vf.k f77712x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public p442vf.i<android.animation.ObjectAnimator> f77713y;

    public j() {
            r0 = this;
            r0 = 0
            throw r0
    }

    @Override // p442vf.g
    public final boolean d(boolean r4, boolean r5, boolean r6) {
            r3 = this;
            boolean r5 = super.d(r4, r5, r6)
            vf.a r0 = r3.f77697c
            if (r0 == 0) goto L15
            android.content.Context r0 = r3.f77695a
            android.content.ContentResolver r0 = r0.getContentResolver()
            java.lang.String r1 = "animator_duration_scale"
            r2 = 1065353216(0x3f800000, float:1.0)
            android.provider.Settings.Global.getFloat(r0, r1, r2)
        L15:
            boolean r0 = r3.isRunning()
            if (r0 != 0) goto L20
            vf.i<android.animation.ObjectAnimator> r0 = r3.f77713y
            r0.a()
        L20:
            if (r4 == 0) goto L2a
            if (r6 != 0) goto L25
            goto L2a
        L25:
            vf.i<android.animation.ObjectAnimator> r3 = r3.f77713y
            r3.e()
        L2a:
            return r5
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(android.graphics.Canvas r14) {
            r13 = this;
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            android.graphics.Rect r1 = r13.getBounds()
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L10f
            boolean r1 = r13.isVisible()
            if (r1 == 0) goto L10f
            boolean r0 = r14.getClipBounds(r0)
            if (r0 != 0) goto L1d
            goto L10f
        L1d:
            vf.a r0 = r13.f77697c
            r1 = 1065353216(0x3f800000, float:1.0)
            if (r0 == 0) goto L2e
            android.content.Context r0 = r13.f77695a
            android.content.ContentResolver r0 = r0.getContentResolver()
            java.lang.String r2 = "animator_duration_scale"
            android.provider.Settings.Global.getFloat(r0, r2, r1)
        L2e:
            r14.save()
            vf.k r2 = r13.f77712x
            android.graphics.Rect r4 = r13.getBounds()
            float r5 = r13.b()
            android.animation.ObjectAnimator r0 = r13.f77698d
            r10 = 0
            r8 = 1
            if (r0 == 0) goto L4a
            boolean r0 = r0.isRunning()
            if (r0 != 0) goto L48
            goto L4a
        L48:
            r6 = r8
            goto L4b
        L4a:
            r6 = r10
        L4b:
            android.animation.ObjectAnimator r0 = r13.f77699e
            if (r0 == 0) goto L59
            boolean r0 = r0.isRunning()
            if (r0 != 0) goto L56
            goto L59
        L56:
            r7 = r8
        L57:
            r3 = r14
            goto L5b
        L59:
            r7 = r10
            goto L57
        L5b:
            r2.a(r3, r4, r5, r6, r7)
            vf.c r0 = r13.f77696b
            int r11 = r0.f77686g
            r2 = r8
            int r8 = r13.f77704k
            android.graphics.Paint r4 = r13.f77703j
            if (r11 != 0) goto L78
            vf.k r2 = r13.f77712x
            int r7 = r0.f77683d
            r5 = 0
            r6 = 1065353216(0x3f800000, float:1.0)
            r9 = 0
            r3 = r14
            r2.d(r3, r4, r5, r6, r7, r8, r9)
            r9 = r11
            goto L109
        L78:
            vf.i<android.animation.ObjectAnimator> r3 = r13.f77713y
            java.util.ArrayList r3 = r3.f77711b
            java.lang.Object r3 = r3.get(r10)
            vf.h$a r3 = (vf.h.a) r3
            vf.i<android.animation.ObjectAnimator> r5 = r13.f77713y
            java.util.ArrayList r5 = r5.f77711b
            java.lang.Object r2 = J3.C1330c.b(r2, r5)
            r12 = r2
            vf.h$a r12 = (vf.h.a) r12
            vf.k r2 = r13.f77712x
            if (r2 == 0) goto La8
            float r6 = r3.f77706a
            int r7 = r0.f77683d
            r5 = 0
            r3 = r14
            r9 = r11
            r2.d(r3, r4, r5, r6, r7, r8, r9)
            vf.k r2 = r13.f77712x
            float r5 = r12.f77707b
            r6 = 1065353216(0x3f800000, float:1.0)
            int r7 = r0.f77683d
            r2.d(r3, r4, r5, r6, r7, r8, r9)
            goto L109
        La8:
            r9 = r11
            float r5 = r12.f77707b
            float r3 = r3.f77706a
            float r6 = r3 + r1
            int r7 = r0.f77683d
            r8 = 0
            r3 = r14
            r2.d(r3, r4, r5, r6, r7, r8, r9)
            r1 = r9
            r11 = r8
        Lb8:
            vf.i<android.animation.ObjectAnimator> r2 = r13.f77713y
            java.util.ArrayList r2 = r2.f77711b
            int r2 = r2.size()
            if (r10 >= r2) goto L10c
            vf.i<android.animation.ObjectAnimator> r2 = r13.f77713y
            java.util.ArrayList r2 = r2.f77711b
            java.lang.Object r2 = r2.get(r10)
            r12 = r2
            vf.h$a r12 = (vf.h.a) r12
            vf.k r2 = r13.f77712x
            int r3 = r13.f77704k
            r2.getClass()
            int r5 = r12.f77708c
            int r7 = F2.a.d(r5, r3)
            float r5 = r12.f77706a
            float r6 = r12.f77707b
            int r8 = r12.f77709d
            r9 = r8
            r3 = r14
            r2.b(r3, r4, r5, r6, r7, r8, r9)
            if (r10 <= 0) goto L105
            if (r1 <= 0) goto L105
            vf.i<android.animation.ObjectAnimator> r2 = r13.f77713y
            java.util.ArrayList r2 = r2.f77711b
            int r3 = r10 + (-1)
            java.lang.Object r2 = r2.get(r3)
            vf.h$a r2 = (vf.h.a) r2
            vf.k r3 = r13.f77712x
            float r5 = r2.f77707b
            float r6 = r12.f77706a
            int r7 = r0.f77683d
            r9 = r1
            r2 = r3
            r8 = r11
            r3 = r14
            r2.d(r3, r4, r5, r6, r7, r8, r9)
            goto L107
        L105:
            r9 = r1
            r8 = r11
        L107:
            int r10 = r10 + 1
        L109:
            r11 = r8
            r1 = r9
            goto Lb8
        L10c:
            r14.restore()
        L10f:
            return
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
            r0 = this;
            vf.k r0 = r0.f77712x
            S extends vf.c r0 = r0.f77705a
            vf.q r0 = (p442vf.q) r0
            int r0 = r0.f77680a
            return r0
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
            r0 = this;
            vf.k r0 = r0.f77712x
            r0.getClass()
            r0 = -1
            return r0
    }
}
