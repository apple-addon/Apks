package p442vf;

import p442vf.c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class h<S extends p442vf.c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public S f77705a;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f77706a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f77707b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f77708c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f77709d;

        public a() {
                r0 = this;
                r0.<init>()
                return
        }
    }

    public final void a(android.graphics.Canvas r10, android.graphics.Rect r11, float r12, boolean r13, boolean r14) {
            r9 = this;
            S extends vf.c r0 = r9.f77705a
            r0.a()
            vf.k r9 = (p442vf.k) r9
            int r0 = r11.width()
            float r0 = (float) r0
            r9.f77714b = r0
            S extends vf.c r0 = r9.f77705a
            vf.q r0 = (p442vf.q) r0
            int r1 = r0.f77680a
            float r1 = (float) r1
            int r2 = r11.left
            float r2 = (float) r2
            int r3 = r11.width()
            float r3 = (float) r3
            r4 = 1073741824(0x40000000, float:2.0)
            float r3 = r3 / r4
            float r3 = r3 + r2
            int r2 = r11.top
            float r2 = (float) r2
            int r5 = r11.height()
            float r5 = (float) r5
            float r5 = r5 / r4
            float r5 = r5 + r2
            int r11 = r11.height()
            float r11 = (float) r11
            float r11 = r11 - r1
            float r11 = r11 / r4
            r2 = 0
            float r11 = java.lang.Math.max(r2, r11)
            float r11 = r11 + r5
            r10.translate(r3, r11)
            boolean r11 = r0.f77741j
            r3 = -1082130432(0xffffffffbf800000, float:-1.0)
            r5 = 1065353216(0x3f800000, float:1.0)
            if (r11 == 0) goto L46
            r10.scale(r3, r5)
        L46:
            float r11 = r9.f77714b
            float r11 = r11 / r4
            float r1 = r1 / r4
            float r6 = -r11
            float r7 = -r1
            r10.clipRect(r6, r7, r11, r1)
            int r11 = r0.f77680a
            int r1 = r11 / 2
            int r6 = r0.f77681b
            r7 = 1
            if (r1 != r6) goto L5a
            r8 = r7
            goto L5b
        L5a:
            r8 = 0
        L5b:
            r9.f77717e = r8
            float r11 = (float) r11
            float r11 = r11 * r12
            r9.f77715c = r11
            int r11 = java.lang.Math.min(r1, r6)
            float r11 = (float) r11
            float r11 = r11 * r12
            r9.f77716d = r11
            r11 = 3
            if (r13 != 0) goto L6e
            if (r14 == 0) goto L90
        L6e:
            if (r13 == 0) goto L75
            int r1 = r0.f77684e
            r6 = 2
            if (r1 == r6) goto L7b
        L75:
            if (r14 == 0) goto L7e
            int r1 = r0.f77685f
            if (r1 != r7) goto L7e
        L7b:
            r10.scale(r5, r3)
        L7e:
            if (r13 != 0) goto L86
            if (r14 == 0) goto L90
            int r13 = r0.f77685f
            if (r13 == r11) goto L90
        L86:
            int r13 = r0.f77680a
            float r13 = (float) r13
            float r1 = r5 - r12
            float r1 = r1 * r13
            float r1 = r1 / r4
            r10.translate(r2, r1)
        L90:
            if (r14 == 0) goto L99
            int r10 = r0.f77685f
            if (r10 != r11) goto L99
            r9.f77718f = r12
            return
        L99:
            r9.f77718f = r5
            return
    }
}
