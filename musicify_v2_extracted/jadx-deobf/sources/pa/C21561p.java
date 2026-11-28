package pa;

import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.queue.LookupType;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: pa.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.remoteclient.RemoteClient", m24904f = "RemoteClient.kt", m24905l = {C13449BR.highlighted, C13449BR.hometown}, m24906m = LookupType.PLAYBACK)
public final class C21561p extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C21550e f69973a;

    /* JADX INFO: renamed from: b */
    public C21550e f69974b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f69975c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C21550e f69976d;

    /* JADX INFO: renamed from: e */
    public int f69977e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21561p(C21550e c21550e, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f69976d = c21550e;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f69975c = obj;
        this.f69977e |= Integer.MIN_VALUE;
        return this.f69976d.m28255m(this);
    }
}
