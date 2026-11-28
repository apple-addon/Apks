package com.apple.android.music.navigation.deeplink;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String[] f45626a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.apple.android.music.navigation.deeplink.y f45627b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f45628c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.apple.android.music.common.EnumC3570z f45629d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.String f45630e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.util.Set<com.apple.android.music.navigation.deeplink.EnumC3834c> f45631f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final N9.a f45632g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.util.Set<java.lang.String> f45633h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.apple.android.music.navigation.deeplink.EnumC3832a f45634i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final java.lang.Class<?> f45635j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p308oi.r<android.net.Uri, java.util.Map<java.lang.String, java.lang.String>, java.lang.String, android.os.Bundle, kotlin.Unit> f45636k;
    public final p308oi.p<android.net.Uri, android.os.Bundle, kotlin.Unit> l;

    public j() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public j(java.lang.String[] r3, com.apple.android.music.navigation.deeplink.y r4, int r5, com.apple.android.music.common.EnumC3570z r6, java.lang.String r7, java.util.Set r8, N9.a r9, java.util.Set r10, com.apple.android.music.navigation.deeplink.EnumC3832a r11, java.lang.Class r12, p308oi.r r13, D7.l r14, int r15) {
            r2 = this;
            r0 = r15 & 2
            if (r0 == 0) goto L6
            com.apple.android.music.navigation.deeplink.y r4 = com.apple.android.music.navigation.deeplink.y.APP
        L6:
            r0 = r15 & 4
            if (r0 == 0) goto Ld
            r5 = 2131362547(0x7f0a02f3, float:1.8344878E38)
        Ld:
            r0 = r15 & 8
            r1 = 0
            if (r0 == 0) goto L13
            r6 = r1
        L13:
            r0 = r15 & 16
            if (r0 == 0) goto L19
            java.lang.String r7 = "url"
        L19:
            r0 = r15 & 32
            if (r0 == 0) goto L1f
            bi.z r8 = p042bi.z.f36260a
        L1f:
            r0 = r15 & 64
            if (r0 == 0) goto L24
            r9 = r1
        L24:
            r0 = r15 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L29
            r10 = r1
        L29:
            r0 = r15 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L2e
            r11 = r1
        L2e:
            r0 = r15 & 512(0x200, float:7.17E-43)
            if (r0 == 0) goto L33
            r12 = r1
        L33:
            r0 = r15 & 1024(0x400, float:1.435E-42)
            if (r0 == 0) goto L3c
            com.apple.android.music.navigation.deeplink.i r13 = new com.apple.android.music.navigation.deeplink.i
            r13.<init>()
        L3c:
            r15 = r15 & 2048(0x800, float:2.87E-42)
            if (r15 == 0) goto L41
            r14 = r1
        L41:
            java.lang.String r15 = "paths"
            kotlin.jvm.internal.l.g(r3, r15)
            java.lang.String r15 = "type"
            kotlin.jvm.internal.l.g(r4, r15)
            r2.<init>()
            r2.f45626a = r3
            r2.f45627b = r4
            r2.f45628c = r5
            r2.f45629d = r6
            r2.f45630e = r7
            r2.f45631f = r8
            r2.f45632g = r9
            r2.f45633h = r10
            r2.f45634i = r11
            r2.f45635j = r12
            r2.f45636k = r13
            r2.l = r14
            com.apple.android.music.navigation.deeplink.y r2 = com.apple.android.music.navigation.deeplink.y.COMMERCE
            if (r4 != r2) goto L75
            if (r11 == 0) goto L6d
            goto L75
        L6d:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Commerce routes must specify a commerceAction"
            r2.<init>(r3)
            throw r2
        L75:
            boolean r2 = r8.isEmpty()
            if (r2 != 0) goto L8e
            if (r12 != 0) goto L86
            com.apple.android.music.navigation.deeplink.y r2 = com.apple.android.music.navigation.deeplink.y.APP
            if (r4 == r2) goto L8e
            com.apple.android.music.navigation.deeplink.y r2 = com.apple.android.music.navigation.deeplink.y.APP_ACTIVITY_LEVEL
            if (r4 != r2) goto L86
            goto L8e
        L86:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "gates are only checked for APP/APP_ACTIVITY_LEVEL routes without activityClass"
            r2.<init>(r3)
            throw r2
        L8e:
            if (r9 == 0) goto La3
            if (r12 != 0) goto L9b
            com.apple.android.music.navigation.deeplink.y r2 = com.apple.android.music.navigation.deeplink.y.APP
            if (r4 == r2) goto La3
            com.apple.android.music.navigation.deeplink.y r2 = com.apple.android.music.navigation.deeplink.y.APP_ACTIVITY_LEVEL
            if (r4 != r2) goto L9b
            goto La3
        L9b:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "handlerOverride is only checked for APP/APP_ACTIVITY_LEVEL routes without activityClass"
            r2.<init>(r3)
            throw r2
        La3:
            return
    }
}
