package p242la;

/* JADX INFO: renamed from: la.v0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5382v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f64192a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f64193b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f64194c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f64195d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.String f64196e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f64197f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.lang.String f64198g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p308oi.a<kotlin.Unit> f64199h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p308oi.a<kotlin.Unit> f64200i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p308oi.a<kotlin.Unit> f64201j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f64202k;
    public final boolean l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f64203m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final java.lang.String f64204n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final p308oi.a<kotlin.Unit> f64205o;

    public C5382v0() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public C5382v0(java.lang.String r14, java.lang.String r15, java.lang.String r16, java.lang.String r17, java.lang.String r18, java.lang.String r19, p308oi.a r20, p308oi.a r21, p308oi.a r22, boolean r23, boolean r24, boolean r25, java.lang.String r26, p308oi.a r27, int r28) {
            r13 = this;
            r0 = r28
            r1 = r0 & 1
            r2 = 0
            if (r1 == 0) goto L8
            r14 = r2
        L8:
            r1 = r0 & 2
            if (r1 == 0) goto Le
            r1 = r2
            goto Lf
        Le:
            r1 = r15
        Lf:
            r3 = r0 & 4
            if (r3 == 0) goto L15
            r3 = r2
            goto L17
        L15:
            r3 = r16
        L17:
            r4 = r0 & 8
            if (r4 == 0) goto L1d
            r4 = r2
            goto L1f
        L1d:
            r4 = r17
        L1f:
            r5 = r0 & 16
            if (r5 == 0) goto L25
            r5 = r2
            goto L27
        L25:
            r5 = r18
        L27:
            r6 = r0 & 128(0x80, float:1.8E-43)
            if (r6 == 0) goto L2d
            r6 = r2
            goto L2f
        L2d:
            r6 = r20
        L2f:
            r7 = r0 & 256(0x100, float:3.59E-43)
            if (r7 == 0) goto L35
            r7 = r2
            goto L37
        L35:
            r7 = r21
        L37:
            r8 = r0 & 512(0x200, float:7.17E-43)
            if (r8 == 0) goto L3d
            r8 = r2
            goto L3f
        L3d:
            r8 = r22
        L3f:
            r9 = r0 & 1024(0x400, float:1.435E-42)
            if (r9 == 0) goto L45
            r9 = 0
            goto L47
        L45:
            r9 = r23
        L47:
            r10 = r0 & 2048(0x800, float:2.87E-42)
            r11 = 1
            if (r10 == 0) goto L4e
            r10 = r11
            goto L50
        L4e:
            r10 = r24
        L50:
            r12 = r0 & 4096(0x1000, float:5.74E-42)
            if (r12 == 0) goto L55
            goto L57
        L55:
            r11 = r25
        L57:
            r12 = r0 & 8192(0x2000, float:1.148E-41)
            if (r12 == 0) goto L5d
            r12 = r2
            goto L5f
        L5d:
            r12 = r26
        L5f:
            r0 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r0 == 0) goto L64
            goto L66
        L64:
            r2 = r27
        L66:
            r13.<init>()
            r13.f64192a = r14
            r13.f64193b = r1
            r13.f64194c = r3
            r13.f64195d = r4
            r13.f64196e = r5
            r14 = 2131232645(0x7f080785, float:1.8081405E38)
            r13.f64197f = r14
            r14 = r19
            r13.f64198g = r14
            r13.f64199h = r6
            r13.f64200i = r7
            r13.f64201j = r8
            r13.f64202k = r9
            r13.l = r10
            r13.f64203m = r11
            r13.f64204n = r12
            r13.f64205o = r2
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L4
            goto La6
        L4:
            boolean r0 = r3 instanceof p242la.C5382v0
            if (r0 != 0) goto La
            goto La4
        La:
            la.v0 r3 = (p242la.C5382v0) r3
            java.lang.String r0 = r3.f64192a
            java.lang.String r1 = r2.f64192a
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 != 0) goto L18
            goto La4
        L18:
            java.lang.String r0 = r2.f64193b
            java.lang.String r1 = r3.f64193b
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L24
            goto La4
        L24:
            java.lang.String r0 = r2.f64194c
            java.lang.String r1 = r3.f64194c
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L30
            goto La4
        L30:
            java.lang.String r0 = r2.f64195d
            java.lang.String r1 = r3.f64195d
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L3c
            goto La4
        L3c:
            java.lang.String r0 = r2.f64196e
            java.lang.String r1 = r3.f64196e
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L47
            goto La4
        L47:
            int r0 = r2.f64197f
            int r1 = r3.f64197f
            if (r0 == r1) goto L4e
            goto La4
        L4e:
            java.lang.String r0 = r2.f64198g
            java.lang.String r1 = r3.f64198g
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L59
            goto La4
        L59:
            oi.a<kotlin.Unit> r0 = r2.f64199h
            oi.a<kotlin.Unit> r1 = r3.f64199h
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L64
            goto La4
        L64:
            oi.a<kotlin.Unit> r0 = r2.f64200i
            oi.a<kotlin.Unit> r1 = r3.f64200i
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L6f
            goto La4
        L6f:
            oi.a<kotlin.Unit> r0 = r2.f64201j
            oi.a<kotlin.Unit> r1 = r3.f64201j
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L7a
            goto La4
        L7a:
            boolean r0 = r2.f64202k
            boolean r1 = r3.f64202k
            if (r0 == r1) goto L81
            goto La4
        L81:
            boolean r0 = r2.l
            boolean r1 = r3.l
            if (r0 == r1) goto L88
            goto La4
        L88:
            boolean r0 = r2.f64203m
            boolean r1 = r3.f64203m
            if (r0 == r1) goto L8f
            goto La4
        L8f:
            java.lang.String r0 = r2.f64204n
            java.lang.String r1 = r3.f64204n
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L9a
            goto La4
        L9a:
            oi.a<kotlin.Unit> r2 = r2.f64205o
            oi.a<kotlin.Unit> r3 = r3.f64205o
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 != 0) goto La6
        La4:
            r2 = 0
            return r2
        La6:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r4 = this;
            r0 = 0
            java.lang.String r1 = r4.f64192a
            if (r1 != 0) goto L7
            r1 = r0
            goto Lb
        L7:
            int r1 = r1.hashCode()
        Lb:
            r2 = 31
            int r1 = r1 * r2
            java.lang.String r3 = r4.f64193b
            if (r3 != 0) goto L14
            r3 = r0
            goto L18
        L14:
            int r3 = r3.hashCode()
        L18:
            int r1 = r1 + r3
            int r1 = r1 * r2
            java.lang.String r3 = r4.f64194c
            if (r3 != 0) goto L20
            r3 = r0
            goto L24
        L20:
            int r3 = r3.hashCode()
        L24:
            int r1 = r1 + r3
            int r1 = r1 * r2
            java.lang.String r3 = r4.f64195d
            if (r3 != 0) goto L2c
            r3 = r0
            goto L30
        L2c:
            int r3 = r3.hashCode()
        L30:
            int r1 = r1 + r3
            int r1 = r1 * r2
            java.lang.String r3 = r4.f64196e
            if (r3 != 0) goto L38
            r3 = r0
            goto L3c
        L38:
            int r3 = r3.hashCode()
        L3c:
            int r1 = r1 + r3
            int r1 = r1 * r2
            int r3 = r4.f64197f
            int r1 = I.W.a(r3, r1, r2)
            java.lang.String r3 = r4.f64198g
            if (r3 != 0) goto L4a
            r3 = r0
            goto L4e
        L4a:
            int r3 = r3.hashCode()
        L4e:
            int r1 = r1 + r3
            int r1 = r1 * r2
            oi.a<kotlin.Unit> r3 = r4.f64199h
            if (r3 != 0) goto L56
            r3 = r0
            goto L5a
        L56:
            int r3 = r3.hashCode()
        L5a:
            int r1 = r1 + r3
            int r1 = r1 * r2
            oi.a<kotlin.Unit> r3 = r4.f64200i
            if (r3 != 0) goto L62
            r3 = r0
            goto L66
        L62:
            int r3 = r3.hashCode()
        L66:
            int r1 = r1 + r3
            int r1 = r1 * r2
            oi.a<kotlin.Unit> r3 = r4.f64201j
            if (r3 != 0) goto L6e
            r3 = r0
            goto L72
        L6e:
            int r3 = r3.hashCode()
        L72:
            int r1 = r1 + r3
            int r1 = r1 * r2
            boolean r3 = r4.f64202k
            int r1 = F9.j.b(r1, r2, r3)
            boolean r3 = r4.l
            int r1 = F9.j.b(r1, r2, r3)
            boolean r3 = r4.f64203m
            int r1 = F9.j.b(r1, r2, r3)
            java.lang.String r3 = r4.f64204n
            if (r3 != 0) goto L8c
            r3 = r0
            goto L90
        L8c:
            int r3 = r3.hashCode()
        L90:
            int r1 = r1 + r3
            int r1 = r1 * r2
            oi.a<kotlin.Unit> r4 = r4.f64205o
            if (r4 != 0) goto L97
            goto L9b
        L97:
            int r0 = r4.hashCode()
        L9b:
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ArtistHeaderInfo(artistId="
            r0.<init>(r1)
            java.lang.String r1 = r2.f64192a
            r0.append(r1)
            java.lang.String r1 = ", artistImageUrl="
            r0.append(r1)
            java.lang.String r1 = r2.f64193b
            r0.append(r1)
            java.lang.String r1 = ", artistImageCropCode="
            r0.append(r1)
            java.lang.String r1 = r2.f64194c
            r0.append(r1)
            java.lang.String r1 = ", artistMotionUrl="
            r0.append(r1)
            java.lang.String r1 = r2.f64195d
            r0.append(r1)
            java.lang.String r1 = ", artistLogoUrl="
            r0.append(r1)
            java.lang.String r1 = r2.f64196e
            r0.append(r1)
            java.lang.String r1 = ", artistImagePlaceHolderId="
            r0.append(r1)
            int r1 = r2.f64197f
            r0.append(r1)
            java.lang.String r1 = ", artistTitle="
            r0.append(r1)
            java.lang.String r1 = r2.f64198g
            r0.append(r1)
            java.lang.String r1 = ", onInfoClicked="
            r0.append(r1)
            oi.a<kotlin.Unit> r1 = r2.f64199h
            r0.append(r1)
            java.lang.String r1 = ", onPlayClicked="
            r0.append(r1)
            oi.a<kotlin.Unit> r1 = r2.f64200i
            r0.append(r1)
            java.lang.String r1 = ", onFavoriteClicked="
            r0.append(r1)
            oi.a<kotlin.Unit> r1 = r2.f64201j
            r0.append(r1)
            java.lang.String r1 = ", isFavorite="
            r0.append(r1)
            boolean r1 = r2.f64202k
            r0.append(r1)
            java.lang.String r1 = ", isInfoEnabled="
            r0.append(r1)
            boolean r1 = r2.l
            r0.append(r1)
            java.lang.String r1 = ", isFavoriteEnabled="
            r0.append(r1)
            boolean r1 = r2.f64203m
            r0.append(r1)
            java.lang.String r1 = ", badgeText="
            r0.append(r1)
            java.lang.String r1 = r2.f64204n
            r0.append(r1)
            java.lang.String r1 = ", onUpcomingConcertsBadgeClicked="
            r0.append(r1)
            oi.a<kotlin.Unit> r2 = r2.f64205o
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
