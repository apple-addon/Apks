package Mb;

import com.apple.android.music.playback.BR;
import com.apple.android.music.storeapi.model.responses.social.SocialBadgeResponse;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.storeapi.requests.social.SocialRequestsKt", f = "SocialRequests.kt", l = {BR.topBody}, m = "getSocialBadging")
public final class d extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SocialBadgeResponse.Companion f12379a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f12380b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12381c;

    public d() {
        throw null;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f12380b = obj;
        this.f12381c |= Integer.MIN_VALUE;
        return p.b(false, this);
    }
}
