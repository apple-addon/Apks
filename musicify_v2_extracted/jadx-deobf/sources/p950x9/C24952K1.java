package p950x9;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: x9.K1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.okhttp.MediaApiSocialImpl", m24904f = "MediaApiSocialImpl.kt", m24905l = {C13449BR.networkBadgeUrl, 316, 319, 319}, m24906m = "followSocialProfiles")
public final class C24952K1 extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Object f85014a;

    /* JADX INFO: renamed from: b */
    public String f85015b;

    /* JADX INFO: renamed from: c */
    public Object f85016c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f85017d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C24996Z1 f85018e;

    /* JADX INFO: renamed from: f */
    public int f85019f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24952K1(C24996Z1 c24996z1, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f85018e = c24996z1;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f85017d = obj;
        this.f85019f |= Integer.MIN_VALUE;
        return this.f85018e.mo31153j(null, null, null, null, null, this);
    }
}
