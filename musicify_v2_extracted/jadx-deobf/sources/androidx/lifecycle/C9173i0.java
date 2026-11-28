package androidx.lifecycle;

import kotlin.Unit;
import p313Oj.AbstractC4538e;
import p371Re.RunnableC5318m3;
import p625ei.C18311f;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: androidx.lifecycle.i0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9173i0 implements InterfaceC21233l<Throwable, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC4538e f32029a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC9187u f32030b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C9175j0 f32031c;

    public C9173i0(AbstractC4538e abstractC4538e, AbstractC9187u abstractC9187u, C9175j0 c9175j0) {
        this.f32029a = abstractC4538e;
        this.f32030b = abstractC9187u;
        this.f32031c = c9175j0;
    }

    @Override // p803oi.InterfaceC21233l
    public final Unit invoke(Throwable th2) {
        C18311f c18311f = C18311f.f58862a;
        AbstractC4538e abstractC4538e = this.f32029a;
        boolean zMo6126o0 = abstractC4538e.mo6126o0(c18311f);
        C9175j0 c9175j0 = this.f32031c;
        AbstractC9187u abstractC9187u = this.f32030b;
        if (zMo6126o0) {
            abstractC4538e.mo6124c0(c18311f, new RunnableC5318m3(abstractC9187u, 1, c9175j0));
        } else {
            abstractC9187u.mo12772d(c9175j0);
        }
        return Unit.f64582a;
    }
}
