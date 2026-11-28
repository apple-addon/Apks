package Vi;

import kotlin.Unit;

/* JADX INFO: renamed from: Vi.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2621s implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f24332b;

    public /* synthetic */ C2621s(Object obj, int i10) {
        this.f24331a = i10;
        this.f24332b = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f24331a) {
            case 0:
                Z.a.C0253a function = (Z.a.C0253a) obj;
                kotlin.jvm.internal.l.g(function, "$this$function");
                function.b((String) this.f24332b, Q.f24269b);
                return Unit.f62964a;
            default:
                p087dj.b it = (p087dj.b) obj;
                kotlin.jvm.internal.l.g(it, "it");
                ((p348qj.p) this.f24332b).getClass();
                return Ei.b0.f3431a;
        }
    }
}
