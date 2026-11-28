package pa;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: pa.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.remoteclient.RemoteClient", m24904f = "RemoteClient.kt", m24905l = {C13449BR.isDownloading, 219}, m24906m = "previous")
public final class C21562q extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C21550e f69978a;

    /* JADX INFO: renamed from: b */
    public C21550e f69979b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f69980c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C21550e f69981d;

    /* JADX INFO: renamed from: e */
    public int f69982e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21562q(C21550e c21550e, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f69981d = c21550e;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f69980c = obj;
        this.f69982e |= Integer.MIN_VALUE;
        return this.f69981d.m28256n(this);
    }
}
