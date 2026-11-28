package p264Mb;

import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.storeapi.model.responses.social.RecommendedFriendsResponse;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: Mb.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.requests.social.SocialRequestsKt", m24904f = "SocialRequests.kt", m24905l = {C13449BR.isActionDisabled}, m24906m = "getRecommendationsAfterFollow")
public final class C3680c extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public RecommendedFriendsResponse.Companion f12528a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f12529b;

    /* JADX INFO: renamed from: c */
    public int f12530c;

    public C3680c() {
        throw null;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f12529b = obj;
        this.f12530c |= Integer.MIN_VALUE;
        return C3693p.m5704a(null, this);
    }
}
