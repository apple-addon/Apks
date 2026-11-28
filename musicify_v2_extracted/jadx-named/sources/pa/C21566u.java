package pa;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: pa.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.remoteclient.RemoteClient", m24904f = "RemoteClient.kt", m24905l = {C13449BR.loaderMessage, C13449BR.loading}, m24906m = "setVolume")
public final class C21566u extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C21550e f69999a;

    /* JADX INFO: renamed from: b */
    public C21550e f70000b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f70001c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C21550e f70002d;

    /* JADX INFO: renamed from: e */
    public int f70003e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21566u(C21550e c21550e, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f70002d = c21550e;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f70001c = obj;
        this.f70003e |= Integer.MIN_VALUE;
        return this.f70002d.m28260r(0.0f, this);
    }
}
