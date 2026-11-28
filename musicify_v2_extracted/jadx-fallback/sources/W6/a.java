package W6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements Dh.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f24791a;

    public a() {
            r1 = this;
            r1.<init>()
            Xh.a r0 = new Xh.a
            r0.<init>()
            r1.f24791a = r0
            Oh.f r1 = Wh.a.f25062c
            r0.l(r1)
            return
    }

    public a(com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment r1) {
            r0 = this;
            r0.<init>()
            r0.f24791a = r1
            return
    }

    public int a(int r8, java.lang.String r9, java.lang.String r10, java.lang.Throwable r11, boolean r12) {
            r7 = this;
            if (r11 == 0) goto L15
            if (r10 == 0) goto L15
            java.lang.String r0 = " : "
            java.lang.StringBuilder r10 = A.e.e(r10, r0)
            java.lang.String r0 = android.util.Log.getStackTraceString(r11)
            r10.append(r0)
            java.lang.String r10 = r10.toString()
        L15:
            if (r11 == 0) goto L1d
            if (r10 != 0) goto L1d
            java.lang.String r10 = android.util.Log.getStackTraceString(r11)
        L1d:
            if (r10 == 0) goto L28
            int r11 = r10.length()
            if (r11 != 0) goto L26
            goto L28
        L26:
            r5 = r10
            goto L2b
        L28:
            java.lang.String r10 = ""
            goto L26
        L2b:
            V6.a r0 = new V6.a
            int r2 = android.os.Process.myTid()
            int r3 = android.os.Process.myPid()
            r1 = r8
            r4 = r9
            r6 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6)
            java.lang.Object r7 = r7.f24791a
            Xh.a r7 = (Xh.a) r7
            r7.c(r0)
            byte[] r7 = r5.getBytes()
            int r7 = r7.length
            return r7
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public java.lang.Object mo3apply(java.lang.Object r2) {
            r1 = this;
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            int r0 = com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment.f48885o0
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L2e
            com.apple.android.medialibrary.library.MediaLibrary r2 = com.apple.android.medialibrary.library.a.d0()
            java.lang.Object r1 = r1.f24791a
            com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment r1 = (com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment) r1
            com.apple.android.music.search.fragments.viewpager.c r0 = new com.apple.android.music.search.fragments.viewpager.c
            r0.<init>(r1)
            r1.f48887g0 = r0
            if (r2 == 0) goto L2c
            com.apple.android.medialibrary.library.a r2 = (com.apple.android.medialibrary.library.a) r2
            Xh.c r1 = r2.f37787q
            if (r1 == 0) goto L2c
            zh.l r2 = p502yh.a.a()
            Kh.p r1 = r1.i(r2)
            r1.d(r0)
        L2c:
            r1 = 1
            goto L2f
        L2e:
            r1 = 0
        L2f:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            return r1
    }
}
