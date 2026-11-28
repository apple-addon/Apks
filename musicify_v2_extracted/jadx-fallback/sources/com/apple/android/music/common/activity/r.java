package com.apple.android.music.common.activity;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class r implements android.view.View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.activity.BaseActivity f41330a;

    public r(com.apple.android.music.common.activity.BaseActivity r1) {
            r0 = this;
            r0.<init>()
            r0.f41330a = r1
            return
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(android.view.View r8) {
            r7 = this;
            com.apple.android.music.common.activity.BaseActivity r7 = r7.f41330a
            java.lang.String r8 = "android.permission.WRITE_EXTERNAL_STORAGE"
            p235l2.a.a(r7, r8)     // Catch: java.lang.Exception -> L51
            W6.a r8 = R6.b.f16945b     // Catch: java.lang.Exception -> L51
            if (r8 == 0) goto L1f
            V6.a r0 = new V6.a     // Catch: java.lang.Exception -> L51
            java.lang.String r5 = ""
            java.lang.String r4 = "flush"
            r3 = 0
            r6 = 0
            r2 = 0
            r1 = -1
            r0.<init>(r1, r2, r3, r4, r5, r6)     // Catch: java.lang.Exception -> L51
            java.lang.Object r8 = r8.f24791a     // Catch: java.lang.Exception -> L51
            Xh.a r8 = (Xh.a) r8     // Catch: java.lang.Exception -> L51
            r8.c(r0)     // Catch: java.lang.Exception -> L51
        L1f:
            com.apple.android.music.AppleMusicApplication r8 = com.apple.android.music.AppleMusicApplication.f37873Q     // Catch: java.lang.Exception -> L51
            android.content.Context r8 = com.apple.android.music.AppleMusicApplication.a.a()     // Catch: java.lang.Exception -> L51
            java.io.File r8 = r8.getFilesDir()     // Catch: java.lang.Exception -> L51
            java.io.File r0 = new java.io.File     // Catch: java.lang.Exception -> L51
            java.lang.String r1 = "apple_music_logcat.txt"
            r0.<init>(r8, r1)     // Catch: java.lang.Exception -> L51
            java.lang.String r8 = r0.getAbsolutePath()     // Catch: java.lang.Exception -> L51
            com.apple.android.music.common.activity.t r0 = new com.apple.android.music.common.activity.t     // Catch: java.lang.Exception -> L51
            r0.<init>()     // Catch: java.lang.Exception -> L51
            com.apple.android.music.utils.i r1 = com.apple.android.music.utils.C4153i.f51285a     // Catch: java.lang.Exception -> L51
            Xj.c r1 = Nj.Y.f13596a     // Catch: java.lang.Exception -> L51
            Xj.b r1 = Xj.b.f26480b     // Catch: java.lang.Exception -> L51
            com.apple.android.music.utils.p r2 = new com.apple.android.music.utils.p     // Catch: java.lang.Exception -> L51
            r3 = 0
            r2.<init>(r7, r8, r3)     // Catch: java.lang.Exception -> L51
            java.lang.Object r7 = Nj.C1699g.f(r1, r2, r0)     // Catch: java.lang.Exception -> L51
            fi.a r8 = p129fi.a.COROUTINE_SUSPENDED     // Catch: java.lang.Exception -> L51
            if (r7 != r8) goto L4e
            goto L56
        L4e:
            kotlin.Unit r7 = kotlin.Unit.f62964a     // Catch: java.lang.Exception -> L51
            goto L56
        L51:
            r0 = move-exception
            r7 = r0
            r7.toString()
        L56:
            ja.c r7 = p202ja.C5107c.f60731a
            r7.getClass()
            ja.E0 r7 = p202ja.C5107c.f()
            java.lang.Boolean r8 = java.lang.Boolean.FALSE
            O2.e$a<java.lang.Boolean> r0 = p202ja.C5107c.f60717M
            r7.h(r0, r8)
            return
    }
}
