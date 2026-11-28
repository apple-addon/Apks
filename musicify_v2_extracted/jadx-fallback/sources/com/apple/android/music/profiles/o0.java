package com.apple.android.music.profiles;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f47810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f47811b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> f47812c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final W8.c f47813d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f47814e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.lang.String f47815f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.lang.String f47816g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.lang.String f47817h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final java.lang.Integer f47818i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f47819j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f47820k;
    public final boolean l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f47821m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f47822n;

    public /* synthetic */ o0(java.lang.String r19, java.lang.String r20, java.util.List r21, W8.c r22, int r23, java.lang.String r24, java.lang.Integer r25, boolean r26, int r27) {
            r18 = this;
            r0 = r27
            r1 = r0 & 64
            r2 = 0
            if (r1 == 0) goto L9
            r10 = r2
            goto Lb
        L9:
            r10 = r24
        Lb:
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L11
            r12 = r2
            goto L13
        L11:
            r12 = r25
        L13:
            r0 = r0 & 2048(0x800, float:2.87E-42)
            if (r0 == 0) goto L1a
            r0 = 0
            r15 = r0
            goto L1c
        L1a:
            r15 = r26
        L1c:
            r17 = 0
            r9 = 0
            r11 = 0
            r13 = 0
            r14 = 0
            r16 = 0
            r3 = r18
            r4 = r19
            r5 = r20
            r6 = r21
            r7 = r22
            r8 = r23
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            return
    }

    public o0(java.lang.String r2, java.lang.String r3, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r4, W8.c r5, int r6, java.lang.String r7, java.lang.String r8, java.lang.String r9, java.lang.Integer r10, boolean r11, boolean r12, boolean r13, boolean r14, boolean r15) {
            r1 = this;
            java.lang.String r0 = "viewKey"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "entities"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "gridStyle"
            kotlin.jvm.internal.l.g(r5, r0)
            r1.<init>()
            r1.f47810a = r2
            r1.f47811b = r3
            r1.f47812c = r4
            r1.f47813d = r5
            r1.f47814e = r6
            r1.f47815f = r7
            r1.f47816g = r8
            r1.f47817h = r9
            r1.f47818i = r10
            r1.f47819j = r11
            r1.f47820k = r12
            r1.l = r13
            r1.f47821m = r14
            r1.f47822n = r15
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L4
            goto L8d
        L4:
            boolean r0 = r3 instanceof com.apple.android.music.profiles.o0
            if (r0 != 0) goto La
            goto L8b
        La:
            com.apple.android.music.profiles.o0 r3 = (com.apple.android.music.profiles.o0) r3
            java.lang.String r0 = r3.f47810a
            java.lang.String r1 = r2.f47810a
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 != 0) goto L18
            goto L8b
        L18:
            java.lang.String r0 = r2.f47811b
            java.lang.String r1 = r3.f47811b
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L24
            goto L8b
        L24:
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r0 = r2.f47812c
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r1 = r3.f47812c
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L2f
            goto L8b
        L2f:
            W8.c r0 = r2.f47813d
            W8.c r1 = r3.f47813d
            if (r0 == r1) goto L36
            goto L8b
        L36:
            int r0 = r2.f47814e
            int r1 = r3.f47814e
            if (r0 == r1) goto L3d
            goto L8b
        L3d:
            java.lang.String r0 = r2.f47815f
            java.lang.String r1 = r3.f47815f
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L48
            goto L8b
        L48:
            java.lang.String r0 = r2.f47816g
            java.lang.String r1 = r3.f47816g
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L53
            goto L8b
        L53:
            java.lang.String r0 = r2.f47817h
            java.lang.String r1 = r3.f47817h
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L5e
            goto L8b
        L5e:
            java.lang.Integer r0 = r2.f47818i
            java.lang.Integer r1 = r3.f47818i
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L69
            goto L8b
        L69:
            boolean r0 = r2.f47819j
            boolean r1 = r3.f47819j
            if (r0 == r1) goto L70
            goto L8b
        L70:
            boolean r0 = r2.f47820k
            boolean r1 = r3.f47820k
            if (r0 == r1) goto L77
            goto L8b
        L77:
            boolean r0 = r2.l
            boolean r1 = r3.l
            if (r0 == r1) goto L7e
            goto L8b
        L7e:
            boolean r0 = r2.f47821m
            boolean r1 = r3.f47821m
            if (r0 == r1) goto L85
            goto L8b
        L85:
            boolean r2 = r2.f47822n
            boolean r3 = r3.f47822n
            if (r2 == r3) goto L8d
        L8b:
            r2 = 0
            return r2
        L8d:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r4 = this;
            java.lang.String r0 = r4.f47810a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            r2 = 0
            java.lang.String r3 = r4.f47811b
            if (r3 != 0) goto L10
            r3 = r2
            goto L14
        L10:
            int r3 = r3.hashCode()
        L14:
            int r0 = r0 + r3
            int r0 = r0 * r1
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r3 = r4.f47812c
            int r0 = F9.i.d(r0, r1, r3)
            W8.c r3 = r4.f47813d
            int r3 = r3.hashCode()
            int r3 = r3 + r0
            int r3 = r3 * r1
            int r0 = r4.f47814e
            int r0 = I.W.a(r0, r3, r1)
            java.lang.String r3 = r4.f47815f
            if (r3 != 0) goto L30
            r3 = r2
            goto L34
        L30:
            int r3 = r3.hashCode()
        L34:
            int r0 = r0 + r3
            int r0 = r0 * r1
            java.lang.String r3 = r4.f47816g
            if (r3 != 0) goto L3c
            r3 = r2
            goto L40
        L3c:
            int r3 = r3.hashCode()
        L40:
            int r0 = r0 + r3
            int r0 = r0 * r1
            java.lang.String r3 = r4.f47817h
            if (r3 != 0) goto L48
            r3 = r2
            goto L4c
        L48:
            int r3 = r3.hashCode()
        L4c:
            int r0 = r0 + r3
            int r0 = r0 * r1
            java.lang.Integer r3 = r4.f47818i
            if (r3 != 0) goto L53
            goto L57
        L53:
            int r2 = r3.hashCode()
        L57:
            int r0 = r0 + r2
            int r0 = r0 * r1
            boolean r2 = r4.f47819j
            int r0 = F9.j.b(r0, r1, r2)
            boolean r2 = r4.f47820k
            int r0 = F9.j.b(r0, r1, r2)
            boolean r2 = r4.l
            int r0 = F9.j.b(r0, r1, r2)
            boolean r2 = r4.f47821m
            int r0 = F9.j.b(r0, r1, r2)
            boolean r4 = r4.f47822n
            int r4 = java.lang.Boolean.hashCode(r4)
            int r4 = r4 + r0
            return r4
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ProfileShelfData(viewKey="
            r0.<init>(r1)
            java.lang.String r1 = r2.f47810a
            r0.append(r1)
            java.lang.String r1 = ", title="
            r0.append(r1)
            java.lang.String r1 = r2.f47811b
            r0.append(r1)
            java.lang.String r1 = ", entities="
            r0.append(r1)
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r1 = r2.f47812c
            r0.append(r1)
            java.lang.String r1 = ", gridStyle="
            r0.append(r1)
            W8.c r1 = r2.f47813d
            r0.append(r1)
            java.lang.String r1 = ", numOfRows="
            r0.append(r1)
            int r1 = r2.f47814e
            r0.append(r1)
            java.lang.String r1 = ", roomUrl="
            r0.append(r1)
            java.lang.String r1 = r2.f47815f
            r0.append(r1)
            java.lang.String r1 = ", nextPageUrl="
            r0.append(r1)
            java.lang.String r1 = r2.f47816g
            r0.append(r1)
            java.lang.String r1 = ", recoId="
            r0.append(r1)
            java.lang.String r1 = r2.f47817h
            r0.append(r1)
            java.lang.String r1 = ", nextPageOffset="
            r0.append(r1)
            java.lang.Integer r1 = r2.f47818i
            r0.append(r1)
            java.lang.String r1 = ", includeRelationships="
            r0.append(r1)
            boolean r1 = r2.f47819j
            r0.append(r1)
            java.lang.String r1 = ", ignoreInterItemPadding="
            r0.append(r1)
            boolean r1 = r2.f47820k
            r0.append(r1)
            java.lang.String r1 = ", isExpandedDisplayStyle="
            r0.append(r1)
            boolean r1 = r2.l
            r0.append(r1)
            java.lang.String r1 = ", ignoreStartPadding="
            r0.append(r1)
            boolean r1 = r2.f47821m
            r0.append(r1)
            java.lang.String r1 = ", isMixedContent="
            r0.append(r1)
            boolean r2 = r2.f47822n
            java.lang.String r1 = ")"
            java.lang.String r2 = J3.C1340h.b(r0, r2, r1)
            return r2
    }
}
