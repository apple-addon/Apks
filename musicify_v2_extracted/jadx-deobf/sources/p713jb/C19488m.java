package p713jb;

import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.storeapi.modelprivate.BagKey;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p292Nj.InterfaceC4123r;

/* JADX INFO: renamed from: jb.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.BagOperationCoordinator", m24904f = "BagOperationCoordinator.kt", m24905l = {C13449BR.hideEndMargin, C13449BR.hideSchedule}, m24906m = "waitForNetworkBagRequest")
public final class C19488m extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C19485j f62656a;

    /* JADX INFO: renamed from: b */
    public InterfaceC4123r f62657b;

    /* JADX INFO: renamed from: c */
    public BagKey f62658c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f62659d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C19485j f62660e;

    /* JADX INFO: renamed from: f */
    public int f62661f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19488m(C19485j c19485j, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f62660e = c19485j;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f62659d = obj;
        this.f62661f |= Integer.MIN_VALUE;
        return this.f62660e.m25842c(null, null, null, null, this);
    }
}
