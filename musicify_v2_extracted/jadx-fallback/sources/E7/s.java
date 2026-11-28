package E7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final E7.s f3251a = null;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f3252a = null;

        static {
                t8.d[] r0 = p398t8.d.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                t8.d r1 = p398t8.d.START     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                t8.d r1 = p398t8.d.COMPLETE     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                t8.d r1 = p398t8.d.CANCEL     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                t8.d r1 = p398t8.d.ERROR     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                t8.d r1 = p398t8.d.IDLE     // Catch: java.lang.NoSuchFieldError -> L34
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                t8.d r1 = p398t8.d.REQUEST_RECEIVED     // Catch: java.lang.NoSuchFieldError -> L3d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3d
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3d
            L3d:
                E7.s.a.f3252a = r0
                return
        }
    }

    static {
            E7.s r0 = new E7.s
            r0.<init>()
            E7.s.f3251a = r0
            return
    }

    public static void a(com.apple.android.music.mediaapi.models.MediaEntity r7, p398t8.d r8) {
            java.lang.String r0 = "state"
            kotlin.jvm.internal.l.g(r8, r0)
            if (r7 == 0) goto L5b
            java.util.Map r7 = r7.getRelationships()
            if (r7 == 0) goto L5b
            java.lang.String r0 = "tracks"
            java.lang.Object r7 = r7.get(r0)
            com.apple.android.music.mediaapi.models.internals.Relationship r7 = (com.apple.android.music.mediaapi.models.internals.Relationship) r7
            if (r7 == 0) goto L5b
            com.apple.android.music.mediaapi.models.MediaEntity[] r7 = r7.getEntities()
            if (r7 != 0) goto L1e
            goto L5b
        L1e:
            r8.toString()
            int r0 = r7.length
            r1 = 0
        L23:
            if (r1 >= r0) goto L5b
            r2 = r7[r1]
            E7.s r3 = E7.s.f3251a
            r3.getClass()
            java.lang.String r3 = "track"
            kotlin.jvm.internal.l.g(r2, r3)
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r3 = r2.getLibraryAttributes()
            if (r3 != 0) goto L51
            boolean r3 = r2.isAvailable()
            com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes r4 = new com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes
            java.lang.Long r5 = r2.getPersistentId()
            if (r5 == 0) goto L48
            long r5 = r5.longValue()
            goto L4a
        L48:
            r5 = 0
        L4a:
            r4.<init>(r5)
            r4.setAvailable(r3)
            r3 = r4
        L51:
            r2.setLibraryAttributes(r3)
            r3 = 1
            c(r2, r8, r3)
            int r1 = r1 + 1
            goto L23
        L5b:
            return
    }

    public static void b(com.apple.android.music.mediaapi.models.MediaEntity r4, p398t8.d r5) {
            java.lang.String r0 = "newState"
            kotlin.jvm.internal.l.g(r5, r0)
            if (r4 == 0) goto L10
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r4.getLibraryAttributes()
            if (r0 == 0) goto L10
            r0.getActionButtonState()
        L10:
            r5.toString()
            int[] r0 = E7.s.a.f3252a
            int r1 = r5.ordinal()
            r0 = r0[r1]
            r1 = 2
            r2 = 1
            if (r0 == r2) goto L68
            r3 = 3
            if (r0 == r1) goto L51
            if (r0 == r3) goto L2b
            r1 = 4
            if (r0 == r1) goto L2b
            r5.toString()
            return
        L2b:
            r5 = 0
            if (r4 == 0) goto L37
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r4.getLibraryAttributes()
            if (r0 == 0) goto L37
            r0.setDownloaded(r5)
        L37:
            if (r4 == 0) goto L73
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r4.getLibraryAttributes()
            if (r0 == 0) goto L73
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r4 = r4.getLibraryAttributes()
            if (r4 == 0) goto L4c
            boolean r4 = r4.getInMyLibrary()
            if (r4 != r2) goto L4c
            goto L4d
        L4c:
            r2 = r5
        L4d:
            r0.setActionButtonState(r2)
            return
        L51:
            if (r4 == 0) goto L5c
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r5 = r4.getLibraryAttributes()
            if (r5 == 0) goto L5c
            r5.setDownloaded(r2)
        L5c:
            if (r4 == 0) goto L73
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r4 = r4.getLibraryAttributes()
            if (r4 == 0) goto L73
            r4.setActionButtonState(r3)
            return
        L68:
            if (r4 == 0) goto L73
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r4 = r4.getLibraryAttributes()
            if (r4 == 0) goto L73
            r4.setActionButtonState(r1)
        L73:
            return
    }

    public static void c(com.apple.android.music.mediaapi.models.MediaEntity r5, p398t8.d r6, boolean r7) {
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r5 = r5.getLibraryAttributes()
            r0 = 0
            r1 = 1
            if (r5 == 0) goto L10
            boolean r2 = r5.getInMyLibrary()
            if (r2 != r1) goto L10
            r2 = r1
            goto L11
        L10:
            r2 = r0
        L11:
            int[] r3 = E7.s.a.f3252a
            int r4 = r6.ordinal()
            r3 = r3[r4]
            switch(r3) {
                case 1: goto L3b;
                case 2: goto L2b;
                case 3: goto L20;
                case 4: goto L20;
                case 5: goto L3b;
                case 6: goto L3b;
                default: goto L1c;
            }
        L1c:
            r6.toString()
            return
        L20:
            if (r5 == 0) goto L25
            r5.setDownloaded(r0)
        L25:
            if (r5 == 0) goto L4d
            r5.setActionButtonState(r2)
            return
        L2b:
            if (r7 == 0) goto L2f
            if (r2 == 0) goto L4d
        L2f:
            if (r5 == 0) goto L34
            r5.setDownloaded(r1)
        L34:
            if (r5 == 0) goto L4d
            r6 = 3
            r5.setActionButtonState(r6)
            return
        L3b:
            if (r5 == 0) goto L44
            boolean r6 = r5.isDownloaded()
            if (r6 != r1) goto L44
            goto L4d
        L44:
            if (r2 == 0) goto L4d
            if (r5 == 0) goto L4d
            r6 = 8
            r5.setActionButtonState(r6)
        L4d:
            return
    }
}
