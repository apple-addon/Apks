package p292Nj;

import ai.C8541r;
import com.apple.android.music.library3.C12957W;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p436Uj.C6881h;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Nj.A0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4041A0 extends C4059J0 {

    /* JADX INFO: renamed from: d */
    public final Continuation<Unit> f13731d;

    public C4041A0(InterfaceC18310e interfaceC18310e, InterfaceC21237p<? super InterfaceC4052G, ? super Continuation<? super Unit>, ? extends Object> interfaceC21237p) {
        super(interfaceC18310e, false);
        this.f13731d = C12957W.m16697b(this, this, interfaceC21237p);
    }

    @Override // p292Nj.C4136x0
    /* JADX INFO: renamed from: s0 */
    public final void mo6121s0() throws Throwable {
        try {
            C6881h.m9249a(Unit.f64582a, C12957W.m16698c(this.f13731d));
        } catch (Throwable th2) {
            th = th2;
            if (th instanceof C4079U) {
                th = ((C4079U) th).f13762a;
            }
            resumeWith(C8541r.m11033a(th));
            throw th;
        }
    }
}
