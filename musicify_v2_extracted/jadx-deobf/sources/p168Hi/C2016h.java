package p168Hi;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p456Vi.C7237Q;
import p456Vi.C7245Z;
import p456Vi.C7257h;
import p803oi.InterfaceC21233l;
import p918vj.AbstractC23843g;
import sj.C23232w;

/* JADX INFO: renamed from: Hi.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2016h implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6564a;

    /* JADX INFO: renamed from: b */
    public final Object f6565b;

    public /* synthetic */ C2016h(Object obj, int i10) {
        this.f6564a = i10;
        this.f6565b = obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f6564a) {
            case 0:
                ((AbstractC23843g) obj).mo30240f((C23232w) this.f6565b);
                return null;
            default:
                C7245Z.a.C26052a function = (C7245Z.a.C26052a) obj;
                C19981l.m26525g(function, "$this$function");
                C7257h c7257h = C7237Q.f24588b;
                String str = (String) this.f6565b;
                function.m9707a(str, c7257h);
                function.m9707a(str, c7257h);
                function.m9708b(str, C7237Q.f24587a);
                return Unit.f64582a;
        }
    }
}
