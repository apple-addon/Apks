package H6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a extends Sh.b {
    @Override // p522zh.o
    public final void onError(java.lang.Throwable r1) {
            r0 = this;
            r1.toString()
            return
    }

    @Override // p522zh.o, Ve.g
    public final void onSuccess(java.lang.Object r2) {
            r1 = this;
            com.apple.android.medialibrary.results.SVMediaError r2 = (com.apple.android.medialibrary.results.SVMediaError) r2
            com.apple.android.medialibrary.library.MediaLibrary r1 = com.apple.android.medialibrary.library.a.d0()
            com.apple.android.medialibrary.library.a r1 = (com.apple.android.medialibrary.library.a) r1
            com.apple.android.music.AppleMusicApplication$d r1 = r1.f37773b
            r1.getClass()
            I8.b r1 = new I8.b
            r1.<init>()
            Mh.j r2 = new Mh.j
            r2.<init>(r1)
            Fh.a$e r1 = Fh.a.f4431d
            Fh.a$j r0 = Fh.a.f4432e
            r2.j(r1, r0)
            return
    }
}
