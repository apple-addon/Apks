package p705j3;

import android.content.Context;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;

/* JADX INFO: renamed from: j3.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.glance.session.SessionManagerImpl$scope$1", m24904f = "SessionManager.kt", m24905l = {122, 128}, m24906m = "startSession", m24907v = 1)
public final class C19289p extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Context f61670a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f61671b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C19290q f61672c;

    /* JADX INFO: renamed from: d */
    public int f61673d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19289p(C19290q c19290q, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f61672c = c19290q;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f61671b = obj;
        this.f61673d |= Integer.MIN_VALUE;
        return this.f61672c.mo25636e(null, null, this);
    }
}
