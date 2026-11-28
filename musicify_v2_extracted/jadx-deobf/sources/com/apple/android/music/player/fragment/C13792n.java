package com.apple.android.music.player.fragment;

import android.content.Context;
import androidx.mediarouter.app.C9248c;
import p278N4.C3831l;
import p278N4.C3832m;
import p582ce.C10309b;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13792n extends C3832m.a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f48125a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9248c f48126b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC13790m f48127c;

    public C13792n(AbstractC13790m abstractC13790m, Context context, C9248c c9248c) {
        this.f48127c = abstractC13790m;
        this.f48125a = context;
        this.f48126b = c9248c;
    }

    @Override // p278N4.C3832m.a
    public final void onProviderChanged(C3832m c3832m, C3832m.f fVar) {
        super.onProviderChanged(c3832m, fVar);
        AbstractC13790m abstractC13790m = this.f48127c;
        C3832m c3832m2 = abstractC13790m.f48091d;
        C3831l c3831lM14782b = C10309b.m14779e(this.f48125a).m14782b();
        c3832m2.getClass();
        this.f48126b.setVisibility((!C3832m.m5885i(c3831lM14782b, 0) || abstractC13790m.f48081M) ? 4 : 0);
    }
}
