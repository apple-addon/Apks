package B3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Tf.e, C3.C1004w.a, Dh.e, Dh.h, Ve.InterfaceC2603f {
    public static java.lang.String a(java.lang.String r1, int r2, java.lang.String r3, int r4, java.lang.String r5) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r1)
            r0.append(r2)
            r0.append(r3)
            r0.append(r4)
            r0.append(r5)
            java.lang.String r1 = r0.toString()
            return r1
    }

    public static p413u3.d b(p374s3.a r0, java.lang.String r1, androidx.lifecycle.f0 r2, androidx.lifecycle.e0.c r3, p374s3.a r4) {
            kotlin.jvm.internal.l.g(r0, r1)
            u3.d r0 = new u3.d
            r0.<init>(r2, r3, r4)
            return r0
    }

    @Override // Dh.e
    public void accept(java.lang.Object r2) {
            r1 = this;
            com.apple.android.medialibrary.library.MediaLibrary$a r2 = (com.apple.android.medialibrary.library.MediaLibrary.a) r2
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            if (r2 != 0) goto L8
            com.apple.android.medialibrary.library.MediaLibrary$a r2 = com.apple.android.medialibrary.library.MediaLibrary.a.AddToFavoritesBehaviorUndecided
        L8:
            ja.Y r1 = p202ja.Y.f60604a
            java.lang.String r1 = "behavior"
            kotlin.jvm.internal.l.g(r2, r1)
            ja.Y r1 = p202ja.Y.f60604a
            r1.getClass()
            ja.E0 r1 = p202ja.Y.j()
            int r2 = r2.ordinal()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            O2.e$a<java.lang.Integer> r0 = p202ja.Y.f60592D
            r1.h(r0, r2)
            return
    }

    @Override // Tf.e
    public java.lang.Object apply(java.lang.Object r1) {
            r0 = this;
            B3.a r1 = (B3.a) r1
            int r0 = r1.f850r
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r1) {
            r0 = this;
            J3.b r1 = (J3.InterfaceC1328b) r1
            r1.getClass()
            return
    }

    @Override // Ve.InterfaceC2603f
    public void onFailure(java.lang.Exception r1) {
            r0 = this;
            return
    }

    @Override // Dh.h
    public boolean test(java.lang.Object r1) {
            r0 = this;
            java.util.List r1 = (java.util.List) r1
            boolean r0 = r1.isEmpty()
            r0 = r0 ^ 1
            return r0
    }
}
