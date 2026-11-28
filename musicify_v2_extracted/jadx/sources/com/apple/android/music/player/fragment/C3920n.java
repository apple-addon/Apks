package com.apple.android.music.player.fragment;

import android.content.Context;
import p060ce.C3202b;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3920n extends N4.m.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f46852a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.mediarouter.app.c f46853b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AbstractC3918m f46854c;

    public C3920n(AbstractC3918m abstractC3918m, Context context, androidx.mediarouter.app.c cVar) {
        this.f46854c = abstractC3918m;
        this.f46852a = context;
        this.f46853b = cVar;
    }

    @Override // N4.m.a
    public final void onProviderChanged(N4.m mVar, N4.m.f fVar) {
        super.onProviderChanged(mVar, fVar);
        AbstractC3918m abstractC3918m = this.f46854c;
        N4.m mVar2 = abstractC3918m.f46819d;
        N4.l lVarB = C3202b.e(this.f46852a).b();
        mVar2.getClass();
        this.f46853b.setVisibility((!N4.m.i(lVarB, 0) || abstractC3918m.f46809M) ? 4 : 0);
    }
}
