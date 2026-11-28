package p456Vi;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Vi.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7221A implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final String f24560a;

    /* JADX INFO: renamed from: b */
    public final String f24561b;

    public C7221A(String str, String str2) {
        this.f24560a = str;
        this.f24561b = str2;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        C7245Z.a.C26052a function = (C7245Z.a.C26052a) obj;
        C19981l.m26525g(function, "$this$function");
        C7257h c7257h = C7237Q.f24588b;
        String str = this.f24560a;
        function.m9707a(str, c7257h);
        function.m9707a(this.f24561b, c7257h, c7257h, c7257h);
        function.m9708b(str, c7257h);
        return Unit.f64582a;
    }
}
