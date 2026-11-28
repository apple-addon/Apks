package pa;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: pa.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.remoteclient.RemoteClient", m24904f = "RemoteClient.kt", m24905l = {134}, m24906m = "getQueue")
public final class C21555j extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C21550e f69944a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f69945b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C21550e f69946c;

    /* JADX INFO: renamed from: d */
    public int f69947d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21555j(C21550e c21550e, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f69946c = c21550e;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f69945b = obj;
        this.f69947d |= Integer.MIN_VALUE;
        return this.f69946c.m28247e(0, this);
    }
}
