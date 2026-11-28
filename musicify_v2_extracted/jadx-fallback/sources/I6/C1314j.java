package I6;

/* JADX INFO: renamed from: I6.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1314j extends I6.V<com.apple.android.medialibrary.results.SVMediaError> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary.SVMediaLibraryPtr f7310f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public M6.d f7311g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f7312h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public com.apple.android.medialibrary.library.MediaLibrary.d f7313i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public java.lang.String f7314j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f7315k;
    public long l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public com.apple.android.music.model.AudioCapability f7316m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f7317n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public java.lang.Long f7318o;

    public C1314j(com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary.SVMediaLibraryPtr r2, M6.d r3, int r4, com.apple.android.medialibrary.library.MediaLibrary.d r5, com.apple.android.medialibrary.library.a r6, int r7) {
            r1 = this;
            java.lang.String r0 = "j"
            r1.<init>(r7, r0, r6)
            r1.f7310f = r2
            r1.f7311g = r3
            r1.f7312h = r4
            r1.f7313i = r5
            java.lang.String r2 = ""
            r1.f7314j = r2
            r2 = 0
            r1.f7315k = r2
            r1.l = r2
            com.apple.android.music.model.AudioCapability r4 = com.apple.android.music.model.AudioCapability.Undefined
            r1.f7316m = r4
            r4 = 0
            r1.f7317n = r4
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            r1.f7318o = r2
            return
    }

    public static Mh.g v(com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary.SVMediaLibraryPtr r2, M6.a r3, com.apple.android.medialibrary.library.MediaLibrary.d r4, com.apple.android.medialibrary.library.a r5, E6.a r6, E5.b r7) {
            I6.j r0 = new I6.j
            java.lang.Object r7 = r7.f3194a
            java.util.concurrent.atomic.AtomicInteger r7 = (java.util.concurrent.atomic.AtomicInteger) r7
            int r7 = r7.getAndIncrement()
            java.lang.String r1 = "j"
            r0.<init>(r7, r1, r5)
            r0.f7310f = r2
            M6.d r2 = r3.f12298a
            r0.f7311g = r2
            r2 = 1
            r0.f7312h = r2
            r0.f7313i = r4
            java.lang.String r4 = r3.f12299b
            r0.f7314j = r4
            long r4 = r3.f12300c
            r0.f7315k = r4
            long r4 = r3.f12301d
            r0.l = r4
            com.apple.android.music.model.AudioCapability r4 = r3.f12302e
            r0.f7316m = r4
            M6.b r4 = M6.b.LYRICS
            M6.b r5 = r3.f12303f
            if (r5 != r4) goto L31
            goto L32
        L31:
            r2 = 0
        L32:
            r0.f7317n = r2
            long r2 = r3.f12304g
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            r0.f7318o = r2
            Oh.o r2 = Wh.a.f25060a
            Oh.d r2 = new Oh.d
            java.util.concurrent.ExecutorService r3 = I6.V.f7270e
            r2.<init>(r3)
            Mh.o r2 = r0.l(r2)
            G6.i r3 = new G6.i
            r3.<init>(r0, r6)
            Mh.f r4 = new Mh.f
            r4.<init>(r2, r3)
            G6.h r2 = new G6.h
            r2.<init>(r0, r6)
            Mh.d r3 = new Mh.d
            r3.<init>(r4, r2)
            G6.j r2 = new G6.j
            r2.<init>(r0, r6)
            Mh.g r4 = new Mh.g
            r4.<init>(r3, r2)
            return r4
    }

    @Override // I6.V
    public final void u(p522zh.o<? super com.apple.android.medialibrary.results.SVMediaError> r19) {
            r18 = this;
            r0 = r18
            com.apple.android.medialibrary.results.SVMediaError r1 = new com.apple.android.medialibrary.results.SVMediaError
            r1.<init>()
            com.apple.android.medialibrary.library.MediaLibrary$d r2 = r0.f7313i
            M6.d r3 = r0.f7311g
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryPtr r4 = r0.f7310f
            int r5 = r0.f7312h
            r6 = 0
            if (r5 != 0) goto L21
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryNative r7 = r4.get()
            com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo$SVItemInfoNativePtr r8 = r3.f12307a
            int r9 = r2.a()
            com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$MediaError r7 = r7.clearItemDownloadState(r8, r9)
            goto L22
        L21:
            r7 = r6
        L22:
            r8 = 1
            if (r5 != r8) goto L47
            com.apple.android.music.model.AudioCapability r2 = r0.f7316m
            r2.getValue()
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryNative r7 = r4.get()
            com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo$SVItemInfoNativePtr r8 = r3.f12307a
            int r14 = r2.getValue()
            java.lang.Long r2 = r0.f7318o
            long r16 = r2.longValue()
            java.lang.String r9 = r0.f7314j
            long r10 = r0.f7315k
            long r12 = r0.l
            boolean r15 = r0.f7317n
            com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$MediaError r7 = r7.setItemDownloaded(r8, r9, r10, r12, r14, r15, r16)
            goto L58
        L47:
            r8 = 2
            if (r5 != r8) goto L58
            com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary$SVMediaLibraryNative r4 = r4.get()
            com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo$SVItemInfoNativePtr r3 = r3.f12307a
            int r2 = r2.a()
            com.apple.android.medialibrary.javanative.medialibrary.editLibrary.MediaErr$MediaError r7 = r4.setCollectionPartiallyDownloaded(r3, r2)
        L58:
            if (r7 == 0) goto L66
            com.apple.android.medialibrary.results.SVMediaError r1 = new com.apple.android.medialibrary.results.SVMediaError
            int r2 = r7.errorCode()
            r1.<init>(r2)
            r7.deallocate()
        L66:
            r2 = r19
            r0.r(r2, r1, r6)
            return
    }
}
