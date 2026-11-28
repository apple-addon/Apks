package N6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b extends N6.h {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f13141p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f13142q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final boolean f13143r;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends N6.h.a {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f13144m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public boolean f13145n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public boolean f13146o;

        public a() {
                r1 = this;
                r1.<init>()
                N6.g$c r0 = N6.g.c.MediaTypeSong
                int r0 = r0.a()
                r1.f13144m = r0
                r0 = 1
                r1.f13145n = r0
                return
        }

        @Override // N6.h.a
        public final N6.g a() {
                r1 = this;
                N6.b r0 = new N6.b
                r0.<init>(r1)
                return r0
        }
    }

    public b(N6.b.a r14) {
            r13 = this;
            N6.l r1 = r14.f13176a
            N6.j r2 = r14.f13177b
            N6.g$a r3 = r14.f13178c
            N6.g$b r4 = r14.f13179d
            N6.d r5 = r14.f13180e
            boolean r6 = r14.f13181f
            boolean r7 = r14.f13182g
            int r8 = r14.f13184i
            boolean r9 = r14.f13183h
            boolean r10 = r14.f13185j
            boolean r12 = r14.f13186k
            r11 = 0
            r0 = r13
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            int r13 = r14.f13144m
            r0.f13141p = r13
            boolean r13 = r14.f13145n
            r0.f13142q = r13
            boolean r13 = r14.f13146o
            r0.f13143r = r13
            return
    }

    @Override // N6.h
    public final void finalize() throws java.lang.Throwable {
            r0 = this;
            return
    }

    @Override // N6.g
    public final com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr i() {
            r10 = this;
            N6.l r1 = r10.f13162a
            N6.g$a r3 = r10.f13164c
            N6.d r4 = r10.f13166e
            boolean r5 = r10.f13167f
            boolean r7 = r10.l
            N6.j r2 = r10.f13163b
            boolean r8 = r10.f13143r
            boolean r9 = r10.f13174n
            int r0 = r10.f13141p
            boolean r6 = r10.f13142q
            com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr r10 = com.apple.android.medialibrary.javanative.medialibrary.query.params.SVArtistQueryParams.SVArtistQueryParamsPtr.create(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return r10
    }
}
