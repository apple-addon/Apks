package pa;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: pa.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.remoteclient.RemoteClient", m24904f = "RemoteClient.kt", m24905l = {C13449BR.isInitialized, C13449BR.isItemSelected}, m24906m = "seekToPosition")
public final class C21565t extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C21550e f69994a;

    /* JADX INFO: renamed from: b */
    public C21550e f69995b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f69996c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C21550e f69997d;

    /* JADX INFO: renamed from: e */
    public int f69998e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21565t(C21550e c21550e, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f69997d = c21550e;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f69996c = obj;
        this.f69998e |= Integer.MIN_VALUE;
        return this.f69997d.m28259q(0.0d, this);
    }
}
