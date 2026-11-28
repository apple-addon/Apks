package p456Vi;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Vi.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7275z implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final String f24660a;

    /* JADX INFO: renamed from: b */
    public final String f24661b;

    public C7275z(String str, String str2) {
        this.f24660a = str;
        this.f24661b = str2;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        C7245Z.a.C26052a function = (C7245Z.a.C26052a) obj;
        C19981l.m26525g(function, "$this$function");
        C7257h c7257h = C7237Q.f24588b;
        String str = this.f24660a;
        function.m9707a(str, c7257h);
        C7257h c7257h2 = C7237Q.f24587a;
        function.m9707a(this.f24661b, c7257h, c7257h, c7257h2, c7257h2);
        function.m9708b(str, c7257h2);
        return Unit.f64582a;
    }
}
