package p474x9;

import com.apple.android.music.playback.BR;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.network.okhttp.MediaApiSocialImpl", f = "MediaApiSocialImpl.kt", l = {BR.networkBadgeUrl, 316, 319, 319}, m = "followSocialProfiles")
public final class K1 extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f83160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f83161b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f83162c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f83163d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Z1 f83164e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f83165f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K1(Z1 z10, c cVar) {
        super(cVar);
        this.f83164e = z10;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f83163d = obj;
        this.f83165f |= Integer.MIN_VALUE;
        return this.f83164e.j(null, null, null, null, null, this);
    }
}
