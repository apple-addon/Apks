package Mb;

import com.apple.android.music.playback.BR;
import com.apple.android.music.storeapi.model.responses.social.RecommendedFriendsResponse;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.storeapi.requests.social.SocialRequestsKt", f = "SocialRequests.kt", l = {BR.isActionDisabled}, m = "getRecommendationsAfterFollow")
public final class c extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public RecommendedFriendsResponse.Companion f12376a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f12377b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12378c;

    public c() {
        throw null;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f12377b = obj;
        this.f12378c |= Integer.MIN_VALUE;
        return p.a(null, this);
    }
}
