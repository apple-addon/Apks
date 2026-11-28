package p950x9;

import com.google.android.gms.internal.cast.C16753g0;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: x9.u1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.okhttp.MediaApiSearchLandingImpl", m24904f = "MediaApiSearchLandingImpl.kt", m24905l = {52, 67, 70, 70}, m24906m = "getSearchRecommendations")
public final class C25060u1 extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Object f85471a;

    /* JADX INFO: renamed from: b */
    public String f85472b;

    /* JADX INFO: renamed from: c */
    public Object f85473c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f85474d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C16753g0 f85475e;

    /* JADX INFO: renamed from: f */
    public int f85476f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25060u1(C16753g0 c16753g0, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f85475e = c16753g0;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f85474d = obj;
        this.f85476f |= Integer.MIN_VALUE;
        return this.f85475e.m20551a(null, null, null, null, null, this);
    }
}
