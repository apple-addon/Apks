package androidx.lifecycle;

import com.apple.android.music.library3.C12957W;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import p292Nj.C4111l;
import p313Oj.AbstractC4538e;
import p625ei.C18311f;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: androidx.lifecycle.k0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9177k0 {
    /* JADX INFO: renamed from: a */
    public static final Object m12817a(AbstractC9187u abstractC9187u, AbstractC9187u.b bVar, boolean z10, AbstractC4538e abstractC4538e, InterfaceC21222a interfaceC21222a, AbstractC18781i abstractC18781i) throws Throwable {
        C4111l c4111l = new C4111l(1, C12957W.m16698c(abstractC18781i));
        c4111l.m6245s();
        C9175j0 c9175j0 = new C9175j0(bVar, abstractC9187u, c4111l, interfaceC21222a);
        if (z10) {
            abstractC4538e.mo6124c0(C18311f.f58862a, new RunnableC9171h0(abstractC9187u, c9175j0));
        } else {
            abstractC9187u.mo12769a(c9175j0);
        }
        c4111l.m6247u(new C9173i0(abstractC4538e, abstractC9187u, c9175j0));
        Object objM6244r = c4111l.m6244r();
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        return objM6244r;
    }
}
