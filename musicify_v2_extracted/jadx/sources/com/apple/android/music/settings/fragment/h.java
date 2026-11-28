package com.apple.android.music.settings.fragment;

import com.apple.android.medialibrary.results.SVMediaError;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class h implements Dh.e<SVMediaError> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f49199a;

    public h(e eVar) {
        this.f49199a = eVar;
    }

    @Override // Dh.e
    public final void accept(SVMediaError sVMediaError) throws Throwable {
        int i10 = e.f49175Q;
        sVMediaError.code().toString();
        e eVar = this.f49199a;
        eVar.f49185g.release();
        eVar.f49185g = new Ka.c(eVar.getContext(), eVar.f49179a);
        eVar.v1();
    }
}
