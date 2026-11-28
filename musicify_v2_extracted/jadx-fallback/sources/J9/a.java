package J9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface a {

    /* JADX INFO: renamed from: J9.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final enum EnumC0078a extends java.lang.Enum<J9.a.EnumC0078a> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ J9.a.EnumC0078a[] $VALUES = null;
        public static final J9.a.EnumC0078a END = null;
        public static final J9.a.EnumC0078a IDLE = null;
        public static final J9.a.EnumC0078a START = null;
        public static final J9.a.EnumC0078a STARTED = null;

        static {
                J9.a$a r0 = new J9.a$a
                java.lang.String r1 = "START"
                r2 = 0
                r0.<init>(r1, r2)
                J9.a.EnumC0078a.START = r0
                J9.a$a r1 = new J9.a$a
                java.lang.String r2 = "STARTED"
                r3 = 1
                r1.<init>(r2, r3)
                J9.a.EnumC0078a.STARTED = r1
                J9.a$a r2 = new J9.a$a
                java.lang.String r3 = "END"
                r4 = 2
                r2.<init>(r3, r4)
                J9.a.EnumC0078a.END = r2
                J9.a$a r3 = new J9.a$a
                java.lang.String r4 = "IDLE"
                r5 = 3
                r3.<init>(r4, r5)
                J9.a.EnumC0078a.IDLE = r3
                J9.a$a[] r0 = new J9.a.EnumC0078a[]{r0, r1, r2, r3}
                J9.a.EnumC0078a.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                J9.a.EnumC0078a.$ENTRIES = r0
                return
        }

        public EnumC0078a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static J9.a.EnumC0078a valueOf(java.lang.String r1) {
                java.lang.Class<J9.a$a> r0 = J9.a.EnumC0078a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                J9.a$a r1 = (J9.a.EnumC0078a) r1
                return r1
        }

        public static J9.a.EnumC0078a[] values() {
                J9.a$a[] r0 = J9.a.EnumC0078a.$VALUES
                java.lang.Object r0 = r0.clone()
                J9.a$a[] r0 = (J9.a.EnumC0078a[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum b extends java.lang.Enum<J9.a.b> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ J9.a.b[] $VALUES = null;
        public static final J9.a.b EXISTING = null;
        public static final J9.a.b NEW = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final java.lang.Enum<?> f9295e;

        static {
                J9.a$b r0 = new J9.a$b
                java.lang.String r1 = "NEW"
                r2 = 0
                r0.<init>(r1, r2)
                J9.a.b.NEW = r0
                J9.a$b r1 = new J9.a$b
                java.lang.String r2 = "EXISTING"
                r3 = 1
                r1.<init>(r2, r3)
                J9.a.b.EXISTING = r1
                J9.a$b[] r0 = new J9.a.b[]{r0, r1}
                J9.a.b.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                J9.a.b.$ENTRIES = r0
                return
        }

        public b() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public b(java.lang.String r1, int r2) {
                r0 = this;
                r0.<init>(r1, r2)
                r1 = 0
                r0.f9295e = r1
                return
        }

        public static J9.a.b valueOf(java.lang.String r1) {
                java.lang.Class<J9.a$b> r0 = J9.a.b.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                J9.a$b r1 = (J9.a.b) r1
                return r1
        }

        public static J9.a.b[] values() {
                J9.a$b[] r0 = J9.a.b.$VALUES
                java.lang.Object r0 = r0.clone()
                J9.a$b[] r0 = (J9.a.b[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum c extends java.lang.Enum<J9.a.c> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ J9.a.c[] $VALUES = null;
        public static final J9.a.c IDLE = null;
        public static final J9.a.c SAVED = null;
        public static final J9.a.c SAVING = null;

        static {
                J9.a$c r0 = new J9.a$c
                java.lang.String r1 = "IDLE"
                r2 = 0
                r0.<init>(r1, r2)
                J9.a.c.IDLE = r0
                J9.a$c r1 = new J9.a$c
                java.lang.String r2 = "SAVING"
                r3 = 1
                r1.<init>(r2, r3)
                J9.a.c.SAVING = r1
                J9.a$c r2 = new J9.a$c
                java.lang.String r3 = "SAVED"
                r4 = 2
                r2.<init>(r3, r4)
                J9.a.c.SAVED = r2
                J9.a$c[] r0 = new J9.a.c[]{r0, r1, r2}
                J9.a.c.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                J9.a.c.$ENTRIES = r0
                return
        }

        public c() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static J9.a.c valueOf(java.lang.String r1) {
                java.lang.Class<J9.a$c> r0 = J9.a.c.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                J9.a$c r1 = (J9.a.c) r1
                return r1
        }

        public static J9.a.c[] values() {
                J9.a$c[] r0 = J9.a.c.$VALUES
                java.lang.Object r0 = r0.clone()
                J9.a$c[] r0 = (J9.a.c[]) r0
                return r0
        }
    }

    static /* synthetic */ void e(J9.a r1, com.apple.android.music.mediaapi.models.MediaEntity r2, com.apple.android.music.mediaapi.models.MediaEntity r3, int r4, int r5) {
            r0 = r5 & 2
            if (r0 == 0) goto L5
            r3 = 0
        L5:
            r5 = r5 & 4
            if (r5 == 0) goto La
            r4 = -1
        La:
            r1.E(r2, r3, r4)
            return
    }

    void A(com.apple.android.music.mediaapi.repository.MediaApiResponse r1);

    boolean B();

    boolean C();

    boolean D(com.apple.android.music.mediaapi.models.MediaEntity r1);

    void E(com.apple.android.music.mediaapi.models.MediaEntity r1, com.apple.android.music.mediaapi.models.MediaEntity r2, int r3);

    void F(java.lang.String r1);

    void G();

    void a();

    kotlin.Unit b();

    kotlin.Unit c();

    java.lang.String d();

    boolean f(com.apple.android.music.mediaapi.models.MediaEntity r1);

    void g(com.apple.android.music.mediaapi.repository.MediaApiResponse r1);

    java.lang.String getPlaylistProperty(J6.f.a r1);

    java.lang.String h();

    java.lang.Long i();

    boolean isPlaylistVisible();

    kotlin.Unit j(java.lang.String r1, K9.a r2);

    com.apple.android.music.mediaapi.models.MediaEntity k(int r1);

    java.lang.Object l(com.apple.android.music.mediaapi.models.MediaEntity r1, com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.l r2);

    java.lang.Object m(java.util.ArrayList r1, com.apple.android.music.mediaapi.models.MediaEntity r2, boolean r3, int r4, int r5, boolean r6, p150gi.c r7);

    void makePlaylistVisible(boolean r1);

    void moveItemToIdx(int r1, int r2);

    void n(com.apple.android.music.mediaapi.models.MediaEntity r1, com.apple.android.music.mediaapi.models.MediaEntity r2);

    int numOfItems();

    boolean o(java.lang.String r1);

    boolean p();

    long playlistPersistentID();

    void q(java.util.List<java.lang.Integer> r1);

    kotlin.Unit r(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.m r1);

    void release();

    void removeItemAtIdx(int r1);

    java.lang.String s();

    androidx.lifecycle.MutableLiveData sessionLiveData();

    com.apple.android.medialibrary.results.SVMediaError setPlaylistProperty(J6.f.a r1, java.lang.String r2);

    void t(J9.a.EnumC0078a r1);

    kotlin.Unit u(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.s r1);

    com.apple.android.music.model.CoverArtworkRecipe v();

    void w(com.apple.android.music.model.CoverArtworkRecipe r1);

    java.lang.Object x(kotlin.coroutines.Continuation<? super com.apple.android.medialibrary.results.c> r1);

    J9.a.c y();

    K9.i z();
}
