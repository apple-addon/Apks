package p808p1;

import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p728k5.C19677c;
import p761m5.C20577b;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: p1.t0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21486t0 extends AbstractC19983n implements InterfaceC21222a<Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f69723a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C19677c f69724b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f69725c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21486t0(boolean z10, C19677c c19677c, String str) {
        super(0);
        this.f69723a = z10;
        this.f69724b = c19677c;
        this.f69725c = str;
    }

    @Override // p803oi.InterfaceC21222a
    public final Unit invoke() {
        if (this.f69723a) {
            C19677c c19677c = this.f69724b;
            String str = this.f69725c;
            C20577b c20577b = c19677c.f63478a;
            synchronized (c20577b.f66750c) {
            }
        }
        return Unit.f64582a;
    }
}
