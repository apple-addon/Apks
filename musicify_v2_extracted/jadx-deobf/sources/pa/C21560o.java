package pa;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: pa.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.remoteclient.RemoteClient", m24904f = "RemoteClient.kt", m24905l = {188, 189}, m24906m = "pause")
public final class C21560o extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C21550e f69968a;

    /* JADX INFO: renamed from: b */
    public C21550e f69969b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f69970c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C21550e f69971d;

    /* JADX INFO: renamed from: e */
    public int f69972e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21560o(C21550e c21550e, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f69971d = c21550e;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f69970c = obj;
        this.f69972e |= Integer.MIN_VALUE;
        return this.f69971d.m28254l(this);
    }
}
