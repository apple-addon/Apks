package N9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final N9.l f13354a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.lang.String f13355b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.apple.android.music.navigation.deeplink.j f13356c = null;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a extends kotlin.jvm.internal.C5267k implements p308oi.p<android.net.Uri, androidx.fragment.app.ActivityC2871t, kotlin.Unit> {
        @Override // p308oi.p
        public final kotlin.Unit invoke(android.net.Uri r7, androidx.fragment.app.ActivityC2871t r8) {
                r6 = this;
                r3 = r7
                android.net.Uri r3 = (android.net.Uri) r3
                r2 = r8
                androidx.fragment.app.t r2 = (androidx.fragment.app.ActivityC2871t) r2
                java.lang.String r7 = "p0"
                kotlin.jvm.internal.l.g(r3, r7)
                java.lang.String r7 = "p1"
                kotlin.jvm.internal.l.g(r2, r7)
                java.lang.Object r6 = r6.receiver
                N9.l r6 = (N9.l) r6
                r6.getClass()
                android.os.Bundle r4 = new android.os.Bundle
                r4.<init>()
                com.apple.android.music.navigation.deeplink.I r6 = com.apple.android.music.navigation.deeplink.I.f45586a
                r6.getClass()
                com.apple.android.music.navigation.deeplink.I.c(r3, r4)
                java.lang.String r6 = "item_id"
                java.lang.String r1 = r4.getString(r6)
                if (r1 != 0) goto L38
                r3.toString()
                com.apple.android.music.navigation.deeplink.e r6 = com.apple.android.music.navigation.deeplink.C3836e.f45607a
                r6.getClass()
                com.apple.android.music.navigation.deeplink.C3836e.d(r3, r2)
                goto L47
            L38:
                androidx.lifecycle.x r6 = E.a.g(r2)
                N9.k r0 = new N9.k
                r5 = 0
                r0.<init>(r1, r2, r3, r4, r5)
                r7 = 3
                r8 = 0
                Nj.C1699g.c(r6, r8, r8, r0, r7)
            L47:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    static {
            N9.l r2 = new N9.l
            r2.<init>()
            N9.l.f13354a = r2
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<N9.l> r1 = N9.l.class
            vi.d r0 = r0.b(r1)
            java.lang.String r0 = r0.i()
            N9.l.f13355b = r0
            java.lang.String r0 = "/song/{id}"
            java.lang.String r1 = "/song/{name}/{id}"
            java.lang.String[] r7 = new java.lang.String[]{r0, r1}
            r8 = r7
            com.apple.android.music.common.z r7 = com.apple.android.music.common.EnumC3570z.NEW
            N9.a r10 = new N9.a
            N9.l$a r0 = new N9.l$a
            java.lang.String r5 = "handleSongUri(Landroid/net/Uri;Landroidx/fragment/app/FragmentActivity;)V"
            r6 = 0
            r1 = 2
            java.lang.Class<N9.l> r3 = N9.l.class
            java.lang.String r4 = "handleSongUri"
            r0.<init>(r1, r2, r3, r4, r5, r6)
            I.X0 r1 = new I.X0
            r2 = 1
            r1.<init>(r2)
            r10.<init>(r1, r0)
            com.apple.android.music.navigation.deeplink.j r3 = new com.apple.android.music.navigation.deeplink.j
            N9.j r14 = new N9.j
            r14.<init>()
            r13 = 0
            r15 = 0
            r5 = 0
            r6 = 2131361945(0x7f0a0099, float:1.8343657E38)
            r4 = r8
            r8 = 0
            r9 = 0
            r11 = 0
            r12 = 0
            r16 = 2994(0xbb2, float:4.195E-42)
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            N9.l.f13356c = r3
            return
    }

    public l() {
            r0 = this;
            r0.<init>()
            return
    }
}
