package com.apple.android.music.social.fragments;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.social.fragments.SocialEditProfileFragment$SheetContent$2$1", f = "SocialEditProfileFragment.kt", l = {}, m = "invokeSuspend")
public final class d extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.social.fragments.SocialEditProfileFragment f50099a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f50100b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f50101c;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f50102a = null;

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
                com.apple.android.music.social.fragments.d.a.f50102a = r0
                return
        }
    }

    public d(com.apple.android.music.social.fragments.SocialEditProfileFragment r1, android.content.Context r2, p506z0.InterfaceC7000t0 r3, kotlin.coroutines.Continuation r4) {
            r0 = this;
            r0.f50099a = r1
            r0.f50100b = r2
            r0.f50101c = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            com.apple.android.music.social.fragments.d r3 = new com.apple.android.music.social.fragments.d
            z0.t0 r0 = r2.f50101c
            com.apple.android.music.social.fragments.SocialEditProfileFragment r1 = r2.f50099a
            android.content.Context r2 = r2.f50100b
            r3.<init>(r1, r2, r0, r4)
            return r3
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.social.fragments.d r0 = (com.apple.android.music.social.fragments.d) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r4)
            z0.t0 r4 = r3.f50101c
            java.lang.Object r0 = r4.getValue()
            com.apple.android.music.common.T0 r0 = (com.apple.android.music.common.T0) r0
            r1 = 0
            if (r0 == 0) goto L13
            com.apple.android.music.common.U0 r0 = r0.f40702a
            goto L14
        L13:
            r0 = r1
        L14:
            if (r0 != 0) goto L18
            r0 = -1
            goto L20
        L18:
            int[] r2 = com.apple.android.music.social.fragments.d.a.f50102a
            int r0 = r0.ordinal()
            r0 = r2[r0]
        L20:
            r2 = 1
            if (r0 == r2) goto L50
            r2 = 2
            if (r0 == r2) goto L2a
            r2 = 3
            if (r0 == r2) goto L2a
            goto L55
        L2a:
            java.lang.Object r4 = r4.getValue()
            com.apple.android.music.common.T0 r4 = (com.apple.android.music.common.T0) r4
            if (r4 == 0) goto L35
            T r4 = r4.f40704c
            goto L36
        L35:
            r4 = r1
        L36:
            boolean r0 = r4 instanceof p079db.f
            if (r0 == 0) goto L3d
            r1 = r4
            db.f r1 = (p079db.f) r1
        L3d:
            if (r1 == 0) goto L42
            int r4 = r1.f56713a
            goto L45
        L42:
            r4 = 2132020157(0x7f140bbd, float:1.967867E38)
        L45:
            r0 = 0
            android.content.Context r3 = r3.f50100b
            android.widget.Toast r3 = android.widget.Toast.makeText(r3, r4, r0)
            r3.show()
            goto L55
        L50:
            com.apple.android.music.social.fragments.SocialEditProfileFragment r3 = r3.f50099a
            r3.dismissAllowingStateLoss()
        L55:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
