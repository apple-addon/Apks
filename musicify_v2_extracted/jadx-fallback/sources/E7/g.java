package E7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final E7.g f3220a = null;

    static {
            E7.g r0 = new E7.g
            r0.<init>()
            E7.g.f3220a = r0
            return
    }

    public static boolean a(int r2, int r3, int r4) {
            r0 = 0
            r1 = 1
            if (r3 <= 0) goto Lc
            if (r4 <= 0) goto Lc
            if (r3 >= r4) goto Lc
            if (r2 != r1) goto Lc
            r2 = r1
            goto Ld
        Lc:
            r2 = r0
        Ld:
            if (r3 <= 0) goto L15
            if (r4 <= 0) goto L15
            if (r3 < r4) goto L15
            r3 = r1
            goto L16
        L15:
            r3 = r0
        L16:
            if (r2 != 0) goto L1c
            if (r3 == 0) goto L1b
            goto L1c
        L1b:
            return r0
        L1c:
            return r1
    }

    public static D7.o b(com.apple.android.music.mediaapi.models.MediaEntity r3) {
            boolean r0 = r3 instanceof com.apple.android.music.mediaapi.models.Song
            if (r0 != 0) goto Lb
            boolean r0 = r3 instanceof com.apple.android.music.mediaapi.models.MusicVideo
            if (r0 != 0) goto Lb
            D7.o$c r3 = D7.o.c.f2730b
            return r3
        Lb:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r3.getLibraryAttributes()
            if (r0 == 0) goto L7e
            boolean r0 = r0.getInMyLibrary()
            r1 = 1
            if (r0 != r1) goto L7e
            com.apple.android.music.download.controller.a r0 = com.apple.android.music.download.controller.a.f43025a
            r0.getClass()
            int r3 = com.apple.android.music.download.controller.a.i(r3)
            if (r3 == 0) goto L76
            if (r3 == r1) goto L76
            r0 = 2
            if (r3 == r0) goto L6e
            r0 = 3
            if (r3 == r0) goto L66
            r0 = 4
            if (r3 == r0) goto L76
            switch(r3) {
                case 8: goto L5e;
                case 9: goto L56;
                case 10: goto L4e;
                default: goto L31;
            }
        L31:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Unhandled @State value "
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r3 = " in Int.toTrackLibraryState()"
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            java.lang.String r3 = r3.toString()
            r0.<init>(r3)
            throw r0
        L4e:
            D7.o$b r3 = D7.o.f2721a
            r3.getClass()
            D7.o$a r3 = D7.o.b.f2729g
            return r3
        L56:
            D7.o$b r3 = D7.o.f2721a
            r3.getClass()
            D7.o$a r3 = D7.o.b.f2727e
            return r3
        L5e:
            D7.o$b r3 = D7.o.f2721a
            r3.getClass()
            D7.o$a r3 = D7.o.b.f2725c
            return r3
        L66:
            D7.o$b r3 = D7.o.f2721a
            r3.getClass()
            D7.o$a r3 = D7.o.b.f2728f
            return r3
        L6e:
            D7.o$b r3 = D7.o.f2721a
            r3.getClass()
            D7.o$a r3 = D7.o.b.f2726d
            return r3
        L76:
            D7.o$b r3 = D7.o.f2721a
            r3.getClass()
            D7.o$a r3 = D7.o.b.f2724b
            return r3
        L7e:
            D7.o$c r3 = D7.o.c.f2730b
            return r3
    }

    public static B7.g c(com.apple.android.music.mediaapi.models.MediaEntity r4, int r5) {
            if (r4 != 0) goto L5
            B7.g$e r4 = B7.g.e.f953a
            return r4
        L5:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r4.getLibraryAttributes()
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L14
            boolean r0 = r0.getInMyLibrary()
            if (r0 != r2) goto L14
            r1 = r2
        L14:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r4.getLibraryAttributes()
            if (r0 == 0) goto L24
            int r0 = r0.getActionButtonState()
            r3 = 2
            if (r0 != r3) goto L24
            B7.g$b r5 = B7.g.b.f950a
            goto L56
        L24:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r4.getLibraryAttributes()
            if (r0 == 0) goto L34
            int r0 = r0.getActionButtonState()
            r3 = 4
            if (r0 != r3) goto L34
            B7.g$c r5 = B7.g.c.f951a
            goto L56
        L34:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r4.getLibraryAttributes()
            if (r0 == 0) goto L41
            boolean r0 = r0.isDownloaded()
            if (r0 != r2) goto L41
            goto L4c
        L41:
            com.apple.android.music.download.controller.a r0 = com.apple.android.music.download.controller.a.f43025a
            r0.getClass()
            boolean r5 = com.apple.android.music.download.controller.a.j(r4, r5)
            if (r5 == 0) goto L4f
        L4c:
            B7.g$a r5 = B7.g.a.f949a
            goto L56
        L4f:
            if (r1 == 0) goto L54
            B7.g$d r5 = B7.g.d.f952a
            goto L56
        L54:
            B7.g$e r5 = B7.g.e.f953a
        L56:
            r4.getId()
            r4.getTitle()
            java.util.Objects.toString(r5)
            return r5
    }
}
