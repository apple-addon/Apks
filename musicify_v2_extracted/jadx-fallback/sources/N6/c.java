package N6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c extends N6.h {

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends N6.h.a {
        @Override // N6.h.a
        public final N6.g a() {
                r13 = this;
                N6.c r0 = new N6.c
                N6.l r1 = r13.f13176a
                N6.j r2 = r13.f13177b
                N6.g$a r3 = r13.f13178c
                N6.g$b r4 = r13.f13179d
                N6.d r5 = r13.f13180e
                boolean r6 = r13.f13181f
                boolean r7 = r13.f13182g
                int r8 = r13.f13184i
                boolean r9 = r13.f13183h
                r10 = 0
                r11 = 0
                r12 = 0
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
                return r0
        }
    }

    @Override // N6.h
    public final void finalize() throws java.lang.Throwable {
            r0 = this;
            return
    }

    @Override // N6.g
    public final com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr i() {
            r8 = this;
            N6.g$d r0 = N6.g.d.SVComposerQueryParams
            N6.g$c r1 = N6.g.c.MediaTypeSong
            int r1 = r1.a()
            N6.l r2 = r8.f13162a
            N6.g$a r4 = r8.f13164c
            N6.d r6 = r8.f13166e
            boolean r7 = r8.f13167f
            N6.j r3 = r8.f13163b
            N6.g$b r5 = r8.f13165d
            com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams$SVMediaLibraryQueryParamsPtr r8 = com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParamsBase.SVMediaLibraryQueryParamsBasePtr.create(r0, r1, r2, r3, r4, r5, r6, r7)
            return r8
    }
}
