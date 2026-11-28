package com.apple.android.music.settings.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class h implements Dh.e<com.apple.android.medialibrary.results.SVMediaError> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.settings.fragment.e f49199a;

    public h(com.apple.android.music.settings.fragment.e r1) {
            r0 = this;
            r0.<init>()
            r0.f49199a = r1
            return
    }

    @Override // Dh.e
    public final void accept(com.apple.android.medialibrary.results.SVMediaError r3) throws java.lang.Throwable {
            r2 = this;
            com.apple.android.medialibrary.results.SVMediaError r3 = (com.apple.android.medialibrary.results.SVMediaError) r3
            int r0 = com.apple.android.music.settings.fragment.e.f49175Q
            com.apple.android.medialibrary.results.SVMediaError$a r3 = r3.code()
            r3.toString()
            com.apple.android.music.settings.fragment.e r2 = r2.f49199a
            Ka.c r3 = r2.f49185g
            r3.release()
            Ka.c r3 = new Ka.c
            android.content.Context r0 = r2.getContext()
            int r1 = r2.f49179a
            r3.<init>(r0, r1)
            r2.f49185g = r3
            r2.v1()
            return
    }
}
