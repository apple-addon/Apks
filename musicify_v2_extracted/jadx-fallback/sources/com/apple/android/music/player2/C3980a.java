package com.apple.android.music.player2;

/* JADX INFO: renamed from: com.apple.android.music.player2.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3980a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f47358a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f47359b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f47360c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f47361d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f47362e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f47363f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f47364g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f47365h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f47366i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f47367j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final android.graphics.Typeface f47368k;
    public final float l;

    public C3980a() {
            r2 = this;
            r0 = 4095(0xfff, float:5.738E-42)
            r1 = 0
            r2.<init>(r1, r0)
            return
    }

    public /* synthetic */ C3980a(float r14, int r15) {
            r13 = this;
            r15 = r15 & 2048(0x800, float:2.87E-42)
            if (r15 == 0) goto L6
            r14 = 1065353216(0x3f800000, float:1.0)
        L6:
            r12 = r14
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r0 = r13
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return
    }

    public C3980a(int r1, boolean r2, int r3, boolean r4, int r5, boolean r6, int r7, boolean r8, int r9, boolean r10, android.graphics.Typeface r11, float r12) {
            r0 = this;
            r0.<init>()
            r0.f47358a = r1
            r0.f47359b = r2
            r0.f47360c = r3
            r0.f47361d = r4
            r0.f47362e = r5
            r0.f47363f = r6
            r0.f47364g = r7
            r0.f47365h = r8
            r0.f47366i = r9
            r0.f47367j = r10
            r0.f47368k = r11
            r0.l = r12
            return
    }

    public C3980a(android.view.accessibility.CaptioningManager.CaptionStyle r14, float r15) {
            r13 = this;
            int r1 = r14.foregroundColor
            boolean r2 = r14.hasForegroundColor()
            int r3 = r14.backgroundColor
            boolean r4 = r14.hasBackgroundColor()
            int r5 = r14.edgeType
            boolean r6 = r14.hasEdgeType()
            int r7 = r14.edgeColor
            boolean r8 = r14.hasEdgeColor()
            int r9 = r14.windowColor
            boolean r10 = r14.hasWindowColor()
            android.graphics.Typeface r11 = r14.getTypeface()
            r0 = r13
            r12 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return
    }

    public final boolean a() {
            r1 = this;
            boolean r0 = r1.f47359b
            if (r0 != 0) goto L22
            boolean r0 = r1.f47361d
            if (r0 != 0) goto L22
            boolean r0 = r1.f47363f
            if (r0 != 0) goto L22
            boolean r0 = r1.f47365h
            if (r0 != 0) goto L22
            boolean r0 = r1.f47367j
            if (r0 != 0) goto L22
            android.graphics.Typeface r0 = r1.f47368k
            if (r0 != 0) goto L22
            float r1 = r1.l
            r0 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r1 != 0) goto L22
            r1 = 1
            return r1
        L22:
            r1 = 0
            return r1
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.player2.C3980a
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.player2.a r5 = (com.apple.android.music.player2.C3980a) r5
            int r1 = r5.f47358a
            int r3 = r4.f47358a
            if (r3 == r1) goto L13
            return r2
        L13:
            boolean r1 = r4.f47359b
            boolean r3 = r5.f47359b
            if (r1 == r3) goto L1a
            return r2
        L1a:
            int r1 = r4.f47360c
            int r3 = r5.f47360c
            if (r1 == r3) goto L21
            return r2
        L21:
            boolean r1 = r4.f47361d
            boolean r3 = r5.f47361d
            if (r1 == r3) goto L28
            return r2
        L28:
            int r1 = r4.f47362e
            int r3 = r5.f47362e
            if (r1 == r3) goto L2f
            return r2
        L2f:
            boolean r1 = r4.f47363f
            boolean r3 = r5.f47363f
            if (r1 == r3) goto L36
            return r2
        L36:
            int r1 = r4.f47364g
            int r3 = r5.f47364g
            if (r1 == r3) goto L3d
            return r2
        L3d:
            boolean r1 = r4.f47365h
            boolean r3 = r5.f47365h
            if (r1 == r3) goto L44
            return r2
        L44:
            int r1 = r4.f47366i
            int r3 = r5.f47366i
            if (r1 == r3) goto L4b
            return r2
        L4b:
            boolean r1 = r4.f47367j
            boolean r3 = r5.f47367j
            if (r1 == r3) goto L52
            return r2
        L52:
            android.graphics.Typeface r1 = r4.f47368k
            android.graphics.Typeface r3 = r5.f47368k
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L5d
            return r2
        L5d:
            float r4 = r4.l
            float r5 = r5.l
            int r4 = java.lang.Float.compare(r4, r5)
            if (r4 == 0) goto L68
            return r2
        L68:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            int r0 = r3.f47358a
            int r0 = java.lang.Integer.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            boolean r2 = r3.f47359b
            int r0 = F9.j.b(r0, r1, r2)
            int r2 = r3.f47360c
            int r0 = I.W.a(r2, r0, r1)
            boolean r2 = r3.f47361d
            int r0 = F9.j.b(r0, r1, r2)
            int r2 = r3.f47362e
            int r0 = I.W.a(r2, r0, r1)
            boolean r2 = r3.f47363f
            int r0 = F9.j.b(r0, r1, r2)
            int r2 = r3.f47364g
            int r0 = I.W.a(r2, r0, r1)
            boolean r2 = r3.f47365h
            int r0 = F9.j.b(r0, r1, r2)
            int r2 = r3.f47366i
            int r0 = I.W.a(r2, r0, r1)
            boolean r2 = r3.f47367j
            int r0 = F9.j.b(r0, r1, r2)
            android.graphics.Typeface r2 = r3.f47368k
            if (r2 != 0) goto L45
            r2 = 0
            goto L49
        L45:
            int r2 = r2.hashCode()
        L49:
            int r0 = r0 + r2
            int r0 = r0 * r1
            float r3 = r3.l
            int r3 = java.lang.Float.hashCode(r3)
            int r3 = r3 + r0
            return r3
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "CaptionStyleInfo(foregroundColor="
            r0.<init>(r1)
            int r1 = r2.f47358a
            r0.append(r1)
            java.lang.String r1 = ", hasForegroundColor="
            r0.append(r1)
            boolean r1 = r2.f47359b
            r0.append(r1)
            java.lang.String r1 = ", backgroundColor="
            r0.append(r1)
            int r1 = r2.f47360c
            r0.append(r1)
            java.lang.String r1 = ", hasBackgroundColor="
            r0.append(r1)
            boolean r1 = r2.f47361d
            r0.append(r1)
            java.lang.String r1 = ", edgeType="
            r0.append(r1)
            int r1 = r2.f47362e
            r0.append(r1)
            java.lang.String r1 = ", hasEdgeType="
            r0.append(r1)
            boolean r1 = r2.f47363f
            r0.append(r1)
            java.lang.String r1 = ", edgeColor="
            r0.append(r1)
            int r1 = r2.f47364g
            r0.append(r1)
            java.lang.String r1 = ", hasEdgeColor="
            r0.append(r1)
            boolean r1 = r2.f47365h
            r0.append(r1)
            java.lang.String r1 = ", windowColor="
            r0.append(r1)
            int r1 = r2.f47366i
            r0.append(r1)
            java.lang.String r1 = ", hasWindowColor="
            r0.append(r1)
            boolean r1 = r2.f47367j
            r0.append(r1)
            java.lang.String r1 = ", typeface="
            r0.append(r1)
            android.graphics.Typeface r1 = r2.f47368k
            r0.append(r1)
            java.lang.String r1 = ", fontScale="
            r0.append(r1)
            float r2 = r2.l
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
