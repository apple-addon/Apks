package p581cb;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p253M0.C3584q;
import p602db.C18075a;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: cb.d0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C10228d0 implements InterfaceC21222a<Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C3584q<C18075a> f37534a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f37535b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C18075a f37536c;

    public C10228d0(C3584q<C18075a> c3584q, int i10, C18075a c18075a) {
        this.f37534a = c3584q;
        this.f37535b = i10;
        this.f37536c = c18075a;
    }

    @Override // p803oi.InterfaceC21222a
    public final Unit invoke() {
        C18075a c18075a = this.f37536c;
        boolean z10 = !c18075a.f58195e;
        String id2 = c18075a.f58191a;
        C19981l.m26525g(id2, "id");
        String title = c18075a.f58192b;
        C19981l.m26525g(title, "title");
        this.f37534a.set(this.f37535b, new C18075a(id2, title, c18075a.f58193c, z10, c18075a.f58194d));
        return Unit.f64582a;
    }
}
