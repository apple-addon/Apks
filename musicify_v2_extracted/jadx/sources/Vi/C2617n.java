package Vi;

import kotlin.Unit;

/* JADX INFO: renamed from: Vi.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2617n implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f24325b;

    public /* synthetic */ C2617n(Object obj, int i10) {
        this.f24324a = i10;
        this.f24325b = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f24324a) {
            case 0:
                Z.a.C0253a function = (Z.a.C0253a) obj;
                kotlin.jvm.internal.l.g(function, "$this$function");
                function.a((String) this.f24325b, Q.f24269b);
                break;
            default:
                String str = ((p457wb.r) this.f24325b).f82282b;
                break;
        }
        return Unit.f62964a;
    }
}
