package p264Mb;

import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.storeapi.model.responses.social.SocialProfileFollowResponse;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: Mb.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.requests.social.SocialRequestsKt", m24904f = "SocialRequests.kt", m24905l = {C13449BR.likeCount}, m24906m = "updateFollowRequest")
public final class C3691n extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public SocialProfileFollowResponse.Companion f12561a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f12562b;

    /* JADX INFO: renamed from: c */
    public int f12563c;

    public C3691n() {
        throw null;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f12562b = obj;
        this.f12563c |= Integer.MIN_VALUE;
        return C3693p.m5715l(null, this);
    }
}
