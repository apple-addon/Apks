package com.apple.android.music;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class U {
    public static android.content.Context a() {
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r0 = r0.getResources()
            android.content.res.Configuration r1 = new android.content.res.Configuration
            android.content.res.Configuration r2 = r0.getConfiguration()
            r1.<init>(r2)
            android.content.res.Configuration r2 = r0.getConfiguration()
            int r2 = r2.uiMode
            r2 = r2 & (-49)
            int r3 = p212k.f.f61552b
            r4 = 1
            if (r3 == r4) goto L2d
            r4 = 2
            if (r3 == r4) goto L2a
            android.content.res.Configuration r0 = r0.getConfiguration()
            int r0 = r0.uiMode
            goto L2f
        L2a:
            r0 = r2 | 32
            goto L2f
        L2d:
            r0 = r2 | 16
        L2f:
            r1.uiMode = r0
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.a.c()
            android.content.Context r0 = r0.createConfigurationContext(r1)
            java.lang.String r1 = "createConfigurationContext(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            return r0
    }
}
