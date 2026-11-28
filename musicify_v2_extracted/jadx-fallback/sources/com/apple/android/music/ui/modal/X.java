package com.apple.android.music.ui.modal;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Integer f50809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f50810b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.io.File f50811c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final O0.i f50812d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f50813e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f50814f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f50815g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.lang.String f50816h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final java.lang.Float f50817i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f50818j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f50819k;
    public final O0.i l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final p252m1.InterfaceC5453k f50820m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final com.apple.android.music.mediaapi.models.MediaEntity f50821n;

    public X() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public X(java.lang.Integer r18, java.lang.String r19, java.io.File r20, O0.i r21, long r22, float r24, float r25, java.lang.String r26, java.lang.Float r27, boolean r28, O0.i r29, p252m1.InterfaceC5453k r30, com.apple.android.music.mediaapi.models.MediaEntity r31, int r32) {
            r17 = this;
            r0 = r17
            r1 = r32
            r2 = r1 & 1
            r3 = 0
            if (r2 == 0) goto Lb
            r2 = r3
            goto Ld
        Lb:
            r2 = r18
        Ld:
            r4 = r1 & 2
            if (r4 == 0) goto L13
            r4 = r3
            goto L15
        L13:
            r4 = r19
        L15:
            r5 = r1 & 4
            if (r5 == 0) goto L1b
            r5 = r3
            goto L1d
        L1b:
            r5 = r20
        L1d:
            r6 = r1 & 8
            O0.i$a r7 = O0.i.a.f14365a
            if (r6 == 0) goto L25
            r6 = r7
            goto L27
        L25:
            r6 = r21
        L27:
            r8 = r1 & 16
            if (r8 == 0) goto L2e
            long r8 = V0.C2558y.f23311i
            goto L30
        L2e:
            r8 = r22
        L30:
            r10 = r1 & 32
            if (r10 == 0) goto L38
            r10 = 16
            float r10 = (float) r10
            goto L3a
        L38:
            r10 = r24
        L3a:
            r11 = r1 & 64
            if (r11 == 0) goto L42
            r11 = 80
            float r11 = (float) r11
            goto L44
        L42:
            r11 = r25
        L44:
            r12 = r1 & 128(0x80, float:1.8E-43)
            if (r12 == 0) goto L4a
            r12 = r3
            goto L4c
        L4a:
            r12 = r26
        L4c:
            r13 = r1 & 512(0x200, float:7.17E-43)
            if (r13 == 0) goto L52
            r13 = r3
            goto L54
        L52:
            r13 = r27
        L54:
            r14 = 32768(0x8000, float:4.5918E-41)
            r14 = r14 & r1
            if (r14 == 0) goto L5c
            r14 = 0
            goto L5e
        L5c:
            r14 = r28
        L5e:
            r15 = 65536(0x10000, float:9.1835E-41)
            r15 = r15 & r1
            if (r15 == 0) goto L64
            goto L66
        L64:
            r7 = r29
        L66:
            r15 = 262144(0x40000, float:3.67342E-40)
            r15 = r15 & r1
            if (r15 == 0) goto L6d
            r15 = r3
            goto L6f
        L6d:
            r15 = r30
        L6f:
            r16 = 524288(0x80000, float:7.34684E-40)
            r1 = r1 & r16
            if (r1 == 0) goto L76
            goto L78
        L76:
            r3 = r31
        L78:
            java.lang.String r1 = "modifier"
            kotlin.jvm.internal.l.g(r6, r1)
            java.lang.String r1 = "playButtonModifier"
            kotlin.jvm.internal.l.g(r7, r1)
            r0.<init>()
            r0.f50809a = r2
            r0.f50810b = r4
            r0.f50811c = r5
            r0.f50812d = r6
            r0.f50813e = r8
            r0.f50814f = r10
            r0.f50815g = r11
            r0.f50816h = r12
            r0.f50817i = r13
            r1 = 1
            r0.f50818j = r1
            r0.f50819k = r14
            r0.l = r7
            r0.f50820m = r15
            r0.f50821n = r3
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            if (r4 != r5) goto L4
            goto La3
        L4:
            boolean r0 = r5 instanceof com.apple.android.music.ui.modal.X
            if (r0 != 0) goto La
            goto La1
        La:
            com.apple.android.music.ui.modal.X r5 = (com.apple.android.music.ui.modal.X) r5
            java.lang.Integer r0 = r5.f50809a
            java.lang.Integer r1 = r4.f50809a
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 != 0) goto L18
            goto La1
        L18:
            java.lang.String r0 = r4.f50810b
            java.lang.String r1 = r5.f50810b
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L24
            goto La1
        L24:
            java.io.File r0 = r4.f50811c
            java.io.File r1 = r5.f50811c
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L30
            goto La1
        L30:
            O0.i r0 = r4.f50812d
            O0.i r1 = r5.f50812d
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L3c
            goto La1
        L3c:
            long r0 = r4.f50813e
            long r2 = r5.f50813e
            boolean r0 = V0.C2558y.c(r0, r2)
            if (r0 != 0) goto L47
            goto La1
        L47:
            float r0 = r4.f50814f
            float r1 = r5.f50814f
            boolean r0 = O1.f.e(r0, r1)
            if (r0 != 0) goto L52
            goto La1
        L52:
            float r0 = r4.f50815g
            float r1 = r5.f50815g
            boolean r0 = O1.f.e(r0, r1)
            if (r0 != 0) goto L5d
            goto La1
        L5d:
            java.lang.String r0 = r4.f50816h
            java.lang.String r1 = r5.f50816h
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L68
            goto La1
        L68:
            java.lang.Float r0 = r4.f50817i
            java.lang.Float r1 = r5.f50817i
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L73
            goto La1
        L73:
            boolean r0 = r4.f50818j
            boolean r1 = r5.f50818j
            if (r0 == r1) goto L7a
            goto La1
        L7a:
            boolean r0 = r4.f50819k
            boolean r1 = r5.f50819k
            if (r0 == r1) goto L81
            goto La1
        L81:
            O0.i r0 = r4.l
            O0.i r1 = r5.l
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L8c
            goto La1
        L8c:
            m1.k r0 = r4.f50820m
            m1.k r1 = r5.f50820m
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L97
            goto La1
        L97:
            com.apple.android.music.mediaapi.models.MediaEntity r4 = r4.f50821n
            com.apple.android.music.mediaapi.models.MediaEntity r5 = r5.f50821n
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto La3
        La1:
            r4 = 0
            return r4
        La3:
            r4 = 1
            return r4
    }

    public final int hashCode() {
            r6 = this;
            r0 = 0
            java.lang.Integer r1 = r6.f50809a
            if (r1 != 0) goto L7
            r1 = r0
            goto Lb
        L7:
            int r1 = r1.hashCode()
        Lb:
            r2 = 31
            int r1 = r1 * r2
            java.lang.String r3 = r6.f50810b
            if (r3 != 0) goto L14
            r3 = r0
            goto L18
        L14:
            int r3 = r3.hashCode()
        L18:
            int r1 = r1 + r3
            int r1 = r1 * r2
            java.io.File r3 = r6.f50811c
            if (r3 != 0) goto L20
            r3 = r0
            goto L24
        L20:
            int r3 = r3.hashCode()
        L24:
            int r1 = r1 + r3
            int r1 = r1 * r2
            O0.i r3 = r6.f50812d
            int r3 = r3.hashCode()
            int r3 = r3 + r1
            int r3 = r3 * r2
            int r1 = V0.C2558y.f23312j
            long r4 = r6.f50813e
            int r1 = F9.h.b(r3, r2, r4)
            float r3 = r6.f50814f
            int r1 = F9.g.b(r3, r1, r2)
            float r3 = r6.f50815g
            int r1 = F9.g.b(r3, r1, r2)
            java.lang.String r3 = r6.f50816h
            if (r3 != 0) goto L48
            r3 = r0
            goto L4c
        L48:
            int r3 = r3.hashCode()
        L4c:
            int r1 = r1 + r3
            r3 = 961(0x3c1, float:1.347E-42)
            int r1 = r1 * r3
            java.lang.Float r4 = r6.f50817i
            if (r4 != 0) goto L56
            r4 = r0
            goto L5a
        L56:
            int r4 = r4.hashCode()
        L5a:
            int r1 = r1 + r4
            int r1 = r1 * 29791
            int r1 = F9.j.b(r1, r2, r0)
            boolean r4 = r6.f50818j
            int r1 = F9.j.b(r1, r3, r4)
            boolean r4 = r6.f50819k
            int r1 = F9.j.b(r1, r2, r4)
            O0.i r4 = r6.l
            int r4 = r4.hashCode()
            int r4 = r4 + r1
            int r4 = r4 * r3
            m1.k r1 = r6.f50820m
            if (r1 != 0) goto L7b
            r1 = r0
            goto L7f
        L7b:
            int r1 = r1.hashCode()
        L7f:
            int r4 = r4 + r1
            int r4 = r4 * r2
            com.apple.android.music.mediaapi.models.MediaEntity r6 = r6.f50821n
            if (r6 != 0) goto L86
            goto L8a
        L86:
            int r0 = r6.hashCode()
        L8a:
            int r4 = r4 + r0
            return r4
    }

    public final java.lang.String toString() {
            r5 = this;
            long r0 = r5.f50813e
            java.lang.String r0 = V0.C2558y.i(r0)
            float r1 = r5.f50814f
            java.lang.String r1 = O1.f.g(r1)
            float r2 = r5.f50815g
            java.lang.String r2 = O1.f.g(r2)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "ContextMenuImageState(drawableId="
            r3.<init>(r4)
            java.lang.Integer r4 = r5.f50809a
            r3.append(r4)
            java.lang.String r4 = ", imageData="
            r3.append(r4)
            java.lang.String r4 = r5.f50810b
            r3.append(r4)
            java.lang.String r4 = ", file="
            r3.append(r4)
            java.io.File r4 = r5.f50811c
            r3.append(r4)
            java.lang.String r4 = ", modifier="
            r3.append(r4)
            O0.i r4 = r5.f50812d
            r3.append(r4)
            java.lang.String r4 = ", iconColor="
            r3.append(r4)
            r3.append(r0)
            java.lang.String r0 = ", iconSize="
            r3.append(r0)
            java.lang.String r0 = ", imageSize="
            java.lang.String r4 = ", cropCode="
            G4.A.c(r3, r1, r0, r2, r4)
            java.lang.String r0 = r5.f50816h
            r3.append(r0)
            java.lang.String r0 = ", format=null, iconAspectRatio="
            r3.append(r0)
            java.lang.Float r0 = r5.f50817i
            r3.append(r0)
            java.lang.String r0 = ", imageRatio=null, colorFilter=null, ignoreAspectRatio=false, ignoreBackgroundColor="
            r3.append(r0)
            boolean r0 = r5.f50818j
            r3.append(r0)
            java.lang.String r0 = ", contentDescription=null, isPlayableContent="
            r3.append(r0)
            boolean r0 = r5.f50819k
            r3.append(r0)
            java.lang.String r0 = ", playButtonModifier="
            r3.append(r0)
            O0.i r0 = r5.l
            r3.append(r0)
            java.lang.String r0 = ", onStateCallback=null, contentScale="
            r3.append(r0)
            m1.k r0 = r5.f50820m
            r3.append(r0)
            java.lang.String r0 = ", mediaEntity="
            r3.append(r0)
            com.apple.android.music.mediaapi.models.MediaEntity r5 = r5.f50821n
            r3.append(r5)
            java.lang.String r5 = ")"
            r3.append(r5)
            java.lang.String r5 = r3.toString()
            return r5
    }
}
