package Vi;

import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class D implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24247a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f24248b;

    public D(String str, String str2) {
        this.f24247a = str;
        this.f24248b = str2;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        Z.a.C0253a function = (Z.a.C0253a) obj;
        kotlin.jvm.internal.l.g(function, "$this$function");
        C2611h c2611h = Q.f24270c;
        function.a(this.f24247a, c2611h);
        function.b(this.f24248b, Q.f24269b, c2611h);
        return Unit.f62964a;
    }
}
