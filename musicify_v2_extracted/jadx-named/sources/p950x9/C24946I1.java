package p950x9;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: x9.I1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.okhttp.MediaApiSocialImpl", m24904f = "MediaApiSocialImpl.kt", m24905l = {C13449BR.networkBadgeUrl, 316, 319, 319}, m24906m = "findRecommendedFriends")
public final class C24946I1 extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Object f84987a;

    /* JADX INFO: renamed from: b */
    public String f84988b;

    /* JADX INFO: renamed from: c */
    public Object f84989c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f84990d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C24996Z1 f84991e;

    /* JADX INFO: renamed from: f */
    public int f84992f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24946I1(C24996Z1 c24996z1, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f84991e = c24996z1;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f84990d = obj;
        this.f84992f |= Integer.MIN_VALUE;
        return this.f84991e.mo31154k(null, null, null, null, this);
    }
}
