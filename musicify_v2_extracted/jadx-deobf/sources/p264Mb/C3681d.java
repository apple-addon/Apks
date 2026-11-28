package p264Mb;

import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.storeapi.model.responses.social.SocialBadgeResponse;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: Mb.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.requests.social.SocialRequestsKt", m24904f = "SocialRequests.kt", m24905l = {C13449BR.topBody}, m24906m = "getSocialBadging")
public final class C3681d extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public SocialBadgeResponse.Companion f12531a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f12532b;

    /* JADX INFO: renamed from: c */
    public int f12533c;

    public C3681d() {
        throw null;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f12532b = obj;
        this.f12533c |= Integer.MIN_VALUE;
        return C3693p.m5705b(false, this);
    }
}
