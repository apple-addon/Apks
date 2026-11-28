package p264Mb;

import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.storeapi.model.responses.social.SocialProfileFollowResponse;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: Mb.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.requests.social.SocialRequestsKt", m24904f = "SocialRequests.kt", m24905l = {C13449BR.isLive}, m24906m = "profileAction")
public final class C3685h extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public SocialProfileFollowResponse.Companion f12543a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f12544b;

    /* JADX INFO: renamed from: c */
    public int f12545c;

    public C3685h() {
        throw null;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f12544b = obj;
        this.f12545c |= Integer.MIN_VALUE;
        return C3693p.m5709f(null, null, this);
    }
}
