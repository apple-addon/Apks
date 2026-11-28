package p031b7;

import M6.d;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.androidauto.MediaItemGenerator", f = "MediaItemGenerator.kt", l = {74}, m = "getArtworkUrlByCloudId")
public final class F extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f35134a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f35135b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ H f35136c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f35137d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F(H h3, c cVar) {
        super(cVar);
        this.f35136c = h3;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f35135b = obj;
        this.f35137d |= Integer.MIN_VALUE;
        return this.f35136c.h(null, null, this);
    }
}
