package pa;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: pa.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.remoteclient.RemoteClient", m24904f = "RemoteClient.kt", m24905l = {C13449BR.menuItem, C13449BR.message}, m24906m = "moveFromQueue")
public final class C21558m extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C21550e f69958a;

    /* JADX INFO: renamed from: b */
    public C21550e f69959b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f69960c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C21550e f69961d;

    /* JADX INFO: renamed from: e */
    public int f69962e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21558m(C21550e c21550e, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f69961d = c21550e;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f69960c = obj;
        this.f69962e |= Integer.MIN_VALUE;
        return this.f69961d.m28251i(null, null, this);
    }
}
