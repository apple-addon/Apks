package com.apple.android.music.utils;

/* JADX INFO: renamed from: com.apple.android.music.utils.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4141c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f51236a = 0;

    /* JADX INFO: renamed from: com.apple.android.music.utils.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends java.lang.Exception {
    }

    public C4141c() {
            r0 = this;
            r0.<init>()
            return
    }

    public final java.lang.Object a(p150gi.c r7) {
            r6 = this;
            boolean r0 = r7 instanceof com.apple.android.music.utils.C4143d
            if (r0 == 0) goto L13
            r0 = r7
            com.apple.android.music.utils.d r0 = (com.apple.android.music.utils.C4143d) r0
            int r1 = r0.f51243d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f51243d = r1
            goto L18
        L13:
            com.apple.android.music.utils.d r0 = new com.apple.android.music.utils.d
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r6 = r0.f51241b
            fi.a r7 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f51243d
            r2 = 1
            if (r1 == 0) goto L31
            if (r1 != r2) goto L29
            kotlin.jvm.internal.F r7 = r0.f51240a
            p020ai.r.b(r6)
            goto L63
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L31:
            kotlin.jvm.internal.F r6 = J3.C1367y.a(r6)
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
            boolean r1 = com.apple.android.music.utils.C4153i.w(r1)
            r3 = 0
            if (r1 != 0) goto L43
            return r3
        L43:
            int r1 = Hj.a.f6551d
            r4 = 5000(0x1388, double:2.4703E-320)
            Hj.c r1 = Hj.c.MILLISECONDS
            long r4 = Gj.C1149a.v(r4, r1)
            com.apple.android.music.utils.e r1 = new com.apple.android.music.utils.e
            r1.<init>(r6, r3)
            r0.f51240a = r6
            r0.f51243d = r2
            long r2 = Nj.S.e(r4)
            java.lang.Object r0 = Nj.S0.d(r2, r1, r0)
            if (r0 != r7) goto L61
            return r7
        L61:
            r7 = r6
            r6 = r0
        L63:
            ai.q r6 = (p020ai.q) r6
            if (r6 != 0) goto L77
            com.google.firebase.crashlytics.FirebaseCrashlytics r6 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()
            com.apple.android.music.utils.c$a r0 = new com.apple.android.music.utils.c$a
            java.lang.String r1 = "Play Integrity token request timed out after 5000ms"
            r0.<init>(r1)
            r6.recordException(r0)
            kotlin.Unit r6 = kotlin.Unit.f62964a
        L77:
            T r6 = r7.f62969a
            java.util.Objects.toString(r6)
            T r6 = r7.f62969a
            return r6
    }
}
