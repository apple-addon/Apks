package p950x9;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: x9.y1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.okhttp.MediaApiSocialImpl", m24904f = "MediaApiSocialImpl.kt", m24905l = {C13449BR.networkBadgeUrl, 316, 319, 319}, m24906m = "approveFollowRequests")
public final class C25072y1 extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Object f85525a;

    /* JADX INFO: renamed from: b */
    public String f85526b;

    /* JADX INFO: renamed from: c */
    public Object f85527c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f85528d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C24996Z1 f85529e;

    /* JADX INFO: renamed from: f */
    public int f85530f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25072y1(C24996Z1 c24996z1, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f85529e = c24996z1;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f85528d = obj;
        this.f85530f |= Integer.MIN_VALUE;
        return this.f85529e.mo31152i(null, null, null, null, null, this);
    }
}
