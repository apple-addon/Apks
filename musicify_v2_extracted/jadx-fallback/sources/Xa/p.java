package Xa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Xa.p f26160a = null;

    static {
            Xa.p r0 = new Xa.p
            r0.<init>()
            Xa.p.f26160a = r0
            return
    }

    public final java.lang.Enum a(java.lang.String r5, p150gi.c r6) {
            r4 = this;
            boolean r0 = r6 instanceof Xa.m
            if (r0 == 0) goto L13
            r0 = r6
            Xa.m r0 = (Xa.m) r0
            int r1 = r0.f26153d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f26153d = r1
            goto L18
        L13:
            Xa.m r0 = new Xa.m
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f26151b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f26153d
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            Xa.p r4 = r0.f26150a
            p020ai.r.b(r6)
            goto L51
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            p020ai.r.b(r6)
            lb.b r6 = D1.v.e()
            com.apple.android.music.storeapi.stores.ConfigurationStore r6 = r6.d()
            java.lang.String r6 = r6.storeFrontLanguageOrDefault()
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r2 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
            w9.a r2 = r2.getMediaApi()
            r0.f26150a = r4
            r0.f26153d = r3
            java.lang.Object r6 = r2.u(r5, r6, r0)
            if (r6 != r1) goto L51
            return r1
        L51:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r6 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r6
            if (r6 == 0) goto L6e
            com.apple.android.music.mediaapi.models.MediaEntity[] r5 = r6.getData()
            if (r5 == 0) goto L6e
            java.lang.Object r5 = p042bi.n.S(r5)
            com.apple.android.music.mediaapi.models.MediaEntity r5 = (com.apple.android.music.mediaapi.models.MediaEntity) r5
            if (r5 == 0) goto L6e
            com.apple.android.music.mediaapi.models.internals.Attributes r5 = r5.getAttributes()
            if (r5 == 0) goto L6e
            java.lang.String r5 = r5.getFollowState()
            goto L6f
        L6e:
            r5 = 0
        L6f:
            if (r5 != 0) goto L79
            java.lang.String r5 = "<this>"
            kotlin.jvm.internal.l.g(r4, r5)
            com.apple.android.music.model.SocialProfileStatus r4 = com.apple.android.music.model.SocialProfileStatus.PROFILE_NONE
            return r4
        L79:
            com.apple.android.music.model.SocialProfileStatus r6 = com.apple.android.music.model.SocialProfileStatus.fromString(r5)     // Catch: java.lang.IllegalArgumentException -> L81
            kotlin.jvm.internal.l.d(r6)     // Catch: java.lang.IllegalArgumentException -> L81
            return r6
        L81:
            Ck.G r6 = new Ck.G
            r0 = 3
            r6.<init>(r5, r0)
            C3.C0984b.i(r4, r6)
            com.apple.android.music.model.SocialProfileStatus r4 = com.apple.android.music.model.SocialProfileStatus.PROFILE_NONE
            return r4
    }
}
