package p456Vi;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21233l;
import p931wb.C24667r;

/* JADX INFO: renamed from: Vi.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7263n implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f24643a;

    /* JADX INFO: renamed from: b */
    public final Object f24644b;

    public /* synthetic */ C7263n(Object obj, int i10) {
        this.f24643a = i10;
        this.f24644b = obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f24643a) {
            case 0:
                C7245Z.a.C26052a function = (C7245Z.a.C26052a) obj;
                C19981l.m26525g(function, "$this$function");
                function.m9707a((String) this.f24644b, C7237Q.f24588b);
                break;
            default:
                String str = ((C24667r) this.f24644b).f84126b;
                break;
        }
        return Unit.f64582a;
    }
}
