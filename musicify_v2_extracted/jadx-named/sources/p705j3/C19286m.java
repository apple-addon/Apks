package p705j3;

import com.apple.android.music.playback.C13449BR;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import p537Zj.C8348c;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: j3.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.glance.session.SessionManagerImpl", m24904f = "SessionManager.kt", m24905l = {C13449BR.isItemSelected, C13449BR.hideEllipse}, m24906m = "runWithLock$suspendImpl", m24907v = 1)
public final class C19286m<T> extends AbstractC18775c {

    /* JADX INFO: renamed from: a */
    public Object f61657a;

    /* JADX INFO: renamed from: b */
    public InterfaceC21237p f61658b;

    /* JADX INFO: renamed from: c */
    public C8348c f61659c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ Object f61660d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C19291r f61661e;

    /* JADX INFO: renamed from: f */
    public int f61662f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19286m(C19291r c19291r, AbstractC18775c abstractC18775c) {
        super(abstractC18775c);
        this.f61661e = c19291r;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        this.f61660d = obj;
        this.f61662f |= Integer.MIN_VALUE;
        return C19291r.m25637b(this.f61661e, null, this);
    }
}
