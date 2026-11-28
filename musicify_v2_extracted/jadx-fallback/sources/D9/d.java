package D9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d implements Dh.e<com.apple.android.medialibrary.results.SVMediaError> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ D9.e f2804a;

    public d(D9.e r1) {
            r0 = this;
            r0.<init>()
            r0.f2804a = r1
            return
    }

    @Override // Dh.e
    public final void accept(com.apple.android.medialibrary.results.SVMediaError r2) throws java.lang.Throwable {
            r1 = this;
            com.apple.android.medialibrary.results.SVMediaError r2 = (com.apple.android.medialibrary.results.SVMediaError) r2
            com.apple.android.medialibrary.results.SVMediaError$a r2 = r2.code()
            com.apple.android.medialibrary.results.SVMediaError$a r0 = com.apple.android.medialibrary.results.SVMediaError.a.NoError
            D9.e r1 = r1.f2804a
            if (r2 != r0) goto L10
            r1.c()
            return
        L10:
            r1.a()
            return
    }
}
