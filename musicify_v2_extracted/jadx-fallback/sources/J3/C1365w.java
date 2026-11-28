package J3;

/* JADX INFO: renamed from: J3.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1365w implements C3.C1004w.a, Dh.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7975a;

    public /* synthetic */ C1365w(int r1) {
            r0 = this;
            r0.f7975a = r1
            r0.<init>()
            return
    }

    public /* synthetic */ C1365w(J3.InterfaceC1328b.a r1) {
            r0 = this;
            r1 = 0
            r0.f7975a = r1
            r0.<init>()
            return
    }

    public static void a(z3.r.a r1, Z3.M r2) {
            z3.r r0 = new z3.r
            r0.<init>(r1)
            r2.f(r0)
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r2) {
            r1 = this;
            int r1 = r1.f7975a
            switch(r1) {
                case 2: goto L10;
                case 3: goto Lb;
                default: goto L5;
            }
        L5:
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            com.apple.android.music.library.LibraryBaseViewModel.c(r2)
            return
        Lb:
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            boolean r1 = com.apple.android.music.common.activity.TopNavigationActivity.f41292a1
            return
        L10:
            com.apple.android.medialibrary.library.MediaLibrary$b r2 = (com.apple.android.medialibrary.library.MediaLibrary.b) r2
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            if (r2 != 0) goto L19
            com.apple.android.medialibrary.library.MediaLibrary$b r1 = com.apple.android.medialibrary.library.MediaLibrary.b.AddToPlaylistBehaviorUndecided
            goto L1a
        L19:
            r1 = r2
        L1a:
            p202ja.Y.q(r1)
            com.apple.android.medialibrary.library.MediaLibrary$b r1 = com.apple.android.medialibrary.library.MediaLibrary.b.AddToPlaylistBehaviorAddToLibrary
            if (r2 == r1) goto L25
            com.apple.android.medialibrary.library.MediaLibrary$b r1 = com.apple.android.medialibrary.library.MediaLibrary.b.AddToPlaylistBehaviorAddToPlaylistOnly
            if (r2 != r1) goto L30
        L25:
            ja.E0 r1 = p202ja.L0.a()
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            O2.e$a<java.lang.Boolean> r0 = p202ja.L0.l
            r1.h(r0, r2)
        L30:
            return
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r1) {
            r0 = this;
            J3.b r1 = (J3.InterfaceC1328b) r1
            r1.getClass()
            return
    }
}
