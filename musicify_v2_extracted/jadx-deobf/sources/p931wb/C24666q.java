package p931wb;

import ai.C8541r;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4111l;
import p803oi.InterfaceC21233l;
import p952xb.InterfaceC25084d;
import p974yb.C25372d;

/* JADX INFO: renamed from: wb.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C24666q implements InterfaceC21233l<C25372d, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24667r f84123a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C4111l f84124b;

    public C24666q(C24667r c24667r, C4111l c4111l) {
        this.f84123a = c24667r;
        this.f84124b = c4111l;
    }

    @Override // p803oi.InterfaceC21233l
    public final Unit invoke(C25372d c25372d) {
        C25372d result = c25372d;
        C19981l.m26525g(result, "result");
        String str = this.f84123a.f84126b;
        C4111l c4111l = this.f84124b;
        if (!c4111l.m6249w()) {
            if (result.f87095c) {
                c4111l.resumeWith(C8541r.m11033a(new C24669t()));
            } else {
                c4111l.resumeWith(InterfaceC25084d.a.ReExecute);
            }
        }
        return Unit.f64582a;
    }
}
