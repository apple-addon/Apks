package com.apple.android.music.social.fragments;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.social.fragments.SocialEditProfileFragment$SheetContent$3$1", f = "SocialEditProfileFragment.kt", l = {}, m = "invokeSuspend")
public final class e extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f50103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f50104b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.Boolean> f50105c;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f50106a = null;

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
                com.apple.android.music.social.fragments.e.a.f50106a = r0
                return
        }
    }

    public e(android.content.Context r1, kotlin.coroutines.Continuation r2, p506z0.InterfaceC7000t0 r3, p506z0.InterfaceC7000t0 r4) {
            r0 = this;
            r0.f50103a = r1
            r0.f50104b = r3
            r0.f50105c = r4
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            com.apple.android.music.social.fragments.e r3 = new com.apple.android.music.social.fragments.e
            z0.t0 r0 = r2.f50104b
            z0.t0<java.lang.Boolean> r1 = r2.f50105c
            android.content.Context r2 = r2.f50103a
            r3.<init>(r2, r4, r0, r1)
            return r3
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.social.fragments.e r0 = (com.apple.android.music.social.fragments.e) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r2)
            z0.t0 r2 = r1.f50104b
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
            int[] r0 = com.apple.android.music.social.fragments.e.a.f50106a
            int r2 = r2.ordinal()
            r2 = r0[r2]
        L1f:
            r0 = 1
            if (r2 == r0) goto L37
            r0 = 2
            if (r2 == r0) goto L29
            r0 = 3
            if (r2 == r0) goto L29
            goto L3e
        L29:
            r2 = 0
            android.content.Context r1 = r1.f50103a
            r0 = 2132020157(0x7f140bbd, float:1.967867E38)
            android.widget.Toast r1 = android.widget.Toast.makeText(r1, r0, r2)
            r1.show()
            goto L3e
        L37:
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            z0.t0<java.lang.Boolean> r1 = r1.f50105c
            r1.setValue(r2)
        L3e:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
