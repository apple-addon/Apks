package p354Qi;

import dj.C18167f;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p312Oi.C4523d;
import p435Ui.InterfaceC6840a;
import p456Vi.C7237Q;
import p456Vi.C7245Z;
import p456Vi.C7257h;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Qi.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4815e implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f16096a;

    /* JADX INFO: renamed from: b */
    public final Object f16097b;

    public /* synthetic */ C4815e(Object obj, int i10) {
        this.f16096a = i10;
        this.f16097b = obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        Object obj2 = this.f16097b;
        switch (this.f16096a) {
            case 0:
                InterfaceC6840a annotation = (InterfaceC6840a) obj;
                C19981l.m26525g(annotation, "annotation");
                C18167f c18167f = C4523d.f15359a;
                C4816f c4816f = (C4816f) obj2;
                return C4523d.m6848b(c4816f.f16098a, annotation, c4816f.f16100c);
            default:
                C7245Z.a.C26052a function = (C7245Z.a.C26052a) obj;
                C19981l.m26525g(function, "$this$function");
                C7257h c7257h = C7237Q.f24588b;
                String str = (String) obj2;
                function.m9707a(str, c7257h);
                function.m9707a(str, c7257h);
                function.m9708b(str, C7237Q.f24587a);
                return Unit.f64582a;
        }
    }
}
