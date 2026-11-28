package com.apple.android.music.social.fragments;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.social.fragments.SocialPrivacyConsentFragment$SheetContent$3$1", f = "SocialPrivacyConsentFragment.kt", l = {}, m = "invokeSuspend")
public final class k extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.social.fragments.SocialPrivacyConsentFragment f50124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f50125b;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f50126a = null;

        static {
                com.apple.android.music.common.U0[] r0 = com.apple.android.music.common.U0.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.SUCCESS     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.FAIL     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.NETWORK_FAIL     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                com.apple.android.music.social.fragments.k.a.f50126a = r0
                return
        }
    }

    public k(com.apple.android.music.social.fragments.SocialPrivacyConsentFragment r1, p506z0.InterfaceC7000t0 r2, kotlin.coroutines.Continuation r3) {
            r0 = this;
            r0.f50124a = r1
            r0.f50125b = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            com.apple.android.music.social.fragments.k r2 = new com.apple.android.music.social.fragments.k
            z0.t0 r0 = r1.f50125b
            com.apple.android.music.social.fragments.SocialPrivacyConsentFragment r1 = r1.f50124a
            r2.<init>(r1, r0, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.social.fragments.k r0 = (com.apple.android.music.social.fragments.k) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r2)
            z0.t0 r2 = r1.f50125b
            java.lang.Object r2 = r2.getValue()
            com.apple.android.music.common.T0 r2 = (com.apple.android.music.common.T0) r2
            if (r2 == 0) goto L12
            com.apple.android.music.common.U0 r2 = r2.f40702a
            goto L13
        L12:
            r2 = 0
        L13:
            if (r2 != 0) goto L17
            r2 = -1
            goto L1f
        L17:
            int[] r0 = com.apple.android.music.social.fragments.k.a.f50126a
            int r2 = r2.ordinal()
            r2 = r0[r2]
        L1f:
            r0 = 1
            if (r2 == r0) goto L29
            r0 = 2
            if (r2 == r0) goto L29
            r0 = 3
            if (r2 == r0) goto L29
            goto L2e
        L29:
            com.apple.android.music.social.fragments.SocialPrivacyConsentFragment r1 = r1.f50124a
            r1.dismissAllowingStateLoss()
        L2e:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
