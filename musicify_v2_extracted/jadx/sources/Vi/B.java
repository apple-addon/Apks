package Vi;

import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class B implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24243a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f24244b;

    public B(String str, String str2) {
        this.f24243a = str;
        this.f24244b = str2;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        Z.a.C0253a function = (Z.a.C0253a) obj;
        kotlin.jvm.internal.l.g(function, "$this$function");
        C2611h c2611h = Q.f24269b;
        String str = this.f24243a;
        function.a(str, c2611h);
        C2611h c2611h2 = Q.f24270c;
        C2611h c2611h3 = Q.f24268a;
        function.a(this.f24244b, c2611h, c2611h, c2611h2, c2611h3);
        function.b(str, c2611h3);
        return Unit.f62964a;
    }
}
