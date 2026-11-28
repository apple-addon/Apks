package p202ja;

/* JADX INFO: renamed from: ja.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5105b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p202ja.C5105b f60694a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final O2.e.a<java.lang.Integer> f60695b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final O2.e.a<java.lang.Integer> f60696c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final O2.e.a<java.lang.String> f60697d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final O2.e.a<java.lang.Integer> f60698e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final O2.e.a<java.lang.Integer> f60699f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final O2.e.a<java.lang.Integer> f60700g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final O2.e.a<java.lang.Integer> f60701h = null;

    static {
            ja.b r0 = new ja.b
            r0.<init>()
            p202ja.C5105b.f60694a = r0
            java.lang.String r0 = "key_age_signal_age_lower"
            O2.e$a r0 = O2.h.b(r0)
            p202ja.C5105b.f60695b = r0
            java.lang.String r0 = "key_age_signal_age_upper"
            O2.e$a r0 = O2.h.b(r0)
            p202ja.C5105b.f60696c = r0
            java.lang.String r0 = "key_age_signal_install_id"
            O2.e$a r0 = O2.h.d(r0)
            p202ja.C5105b.f60697d = r0
            java.lang.String r0 = "key_age_signal_signal_result"
            O2.e$a r0 = O2.h.b(r0)
            p202ja.C5105b.f60698e = r0
            java.lang.String r0 = "key_age_signal_status"
            O2.e$a r0 = O2.h.b(r0)
            p202ja.C5105b.f60699f = r0
            java.lang.String r0 = "key_age_signal_significant_change_status"
            O2.e$a r0 = O2.h.b(r0)
            p202ja.C5105b.f60700g = r0
            java.lang.String r0 = "key_age_signal_age_range_source"
            O2.e$a r0 = O2.h.b(r0)
            p202ja.C5105b.f60701h = r0
            java.lang.String r0 = "is_age_verification_enabled"
            O2.h.a(r0)
            return
    }

    public static p202ja.E0 a() {
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.a.c()
            ja.E0 r0 = r0.e()
            return r0
    }

    public final java.lang.Object b(p150gi.c r10) {
            r9 = this;
            boolean r0 = r10 instanceof p202ja.C5103a
            if (r0 == 0) goto L13
            r0 = r10
            ja.a r0 = (p202ja.C5103a) r0
            int r1 = r0.f60642e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f60642e = r1
            goto L18
        L13:
            ja.a r0 = new ja.a
            r0.<init>(r9, r10)
        L18:
            java.lang.Object r10 = r0.f60640c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f60642e
            O2.e$a<java.lang.Integer> r3 = p202ja.C5105b.f60699f
            r4 = 4
            r5 = 1
            r6 = 3
            r7 = 2
            if (r2 == 0) goto L51
            if (r2 == r5) goto L4b
            if (r2 == r7) goto L44
            if (r2 == r6) goto L3b
            if (r2 != r4) goto L33
            p020ai.r.b(r10)
            goto Lcd
        L33:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3b:
            int r9 = r0.f60639b
            ja.b r2 = r0.f60638a
            p020ai.r.b(r10)
            goto Lb3
        L44:
            ja.b r9 = r0.f60638a
            p020ai.r.b(r10)
        L49:
            r2 = r9
            goto L7d
        L4b:
            ja.b r9 = r0.f60638a
            p020ai.r.b(r10)
            goto L64
        L51:
            p020ai.r.b(r10)
            ja.E0 r10 = a()
            r0.f60638a = r9
            r0.f60642e = r5
            java.lang.Object r10 = r10.f(r3, r0)
            if (r10 != r1) goto L64
            goto Lcc
        L64:
            if (r10 == 0) goto L69
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L69:
            r9.getClass()
            ja.E0 r10 = a()
            r0.f60638a = r9
            r0.f60642e = r7
            O2.e$a<java.lang.Integer> r2 = p202ja.C5105b.f60698e
            java.lang.Object r10 = r10.f(r2, r0)
            if (r10 != r1) goto L49
            goto Lcc
        L7d:
            java.lang.Integer r10 = (java.lang.Integer) r10
            if (r10 == 0) goto Ld0
            int r9 = r10.intValue()
            r10 = 0
            if (r9 == 0) goto L92
            if (r9 == r5) goto L92
            if (r9 == r7) goto L92
            if (r9 == r6) goto L92
            r8 = 5
            if (r9 == r8) goto L92
            r5 = r10
        L92:
            if (r9 == r7) goto L99
            if (r9 == r6) goto L98
            r7 = r10
            goto L99
        L98:
            r7 = r6
        L99:
            r2.getClass()
            ja.E0 r9 = a()
            java.lang.Integer r10 = new java.lang.Integer
            r10.<init>(r5)
            r0.f60638a = r2
            r0.f60639b = r7
            r0.f60642e = r6
            java.lang.Object r9 = r9.g(r3, r10, r0)
            if (r9 != r1) goto Lb2
            goto Lcc
        Lb2:
            r9 = r7
        Lb3:
            r2.getClass()
            ja.E0 r10 = a()
            java.lang.Integer r2 = new java.lang.Integer
            r2.<init>(r9)
            r9 = 0
            r0.f60638a = r9
            r0.f60642e = r4
            O2.e$a<java.lang.Integer> r9 = p202ja.C5105b.f60700g
            java.lang.Object r9 = r10.g(r9, r2, r0)
            if (r9 != r1) goto Lcd
        Lcc:
            return r1
        Lcd:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        Ld0:
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
    }
}
