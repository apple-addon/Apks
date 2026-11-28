package pa;

import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: pa.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.remoteclient.RemoteClient", m24904f = "RemoteClient.kt", m24905l = {327}, m24906m = "didNegotiateSession")
public final class C21554i extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public C21550e f69940a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f69941b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C21550e f69942c;

    /* JADX INFO: renamed from: d */
    public int f69943d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21554i(C21550e c21550e, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f69942c = c21550e;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f69941b = obj;
        this.f69943d |= Integer.MIN_VALUE;
        return C21550e.m28243a(this.f69942c, this);
    }
}
