package Vi;

import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class A implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24241a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f24242b;

    public A(String str, String str2) {
        this.f24241a = str;
        this.f24242b = str2;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        Z.a.C0253a function = (Z.a.C0253a) obj;
        kotlin.jvm.internal.l.g(function, "$this$function");
        C2611h c2611h = Q.f24269b;
        String str = this.f24241a;
        function.a(str, c2611h);
        function.a(this.f24242b, c2611h, c2611h, c2611h);
        function.b(str, c2611h);
        return Unit.f62964a;
    }
}
