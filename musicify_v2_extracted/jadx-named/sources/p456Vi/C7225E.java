package p456Vi;

import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4111l;
import p783nk.C20913e;
import p803oi.InterfaceC21233l;
import p974yb.C25372d;

/* JADX INFO: renamed from: Vi.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7225E implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f24568a;

    /* JADX INFO: renamed from: b */
    public final Object f24569b;

    public /* synthetic */ C7225E(Object obj, int i10) {
        this.f24568a = i10;
        this.f24569b = obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        Object obj2 = this.f24569b;
        switch (this.f24568a) {
            case 0:
                C7245Z.a.C26052a function = (C7245Z.a.C26052a) obj;
                C19981l.m26525g(function, "$this$function");
                function.m9708b((String) obj2, C7237Q.f24589c);
                break;
            case 1:
                C25372d response = (C25372d) obj;
                C19981l.m26525g(response, "response");
                C4111l c4111l = (C4111l) obj2;
                if (!c4111l.m6249w()) {
                    c4111l.resumeWith(response);
                }
                break;
            default:
                Objects.toString((Throwable) obj);
                ((C20913e) obj2).cancel();
                break;
        }
        return Unit.f64582a;
    }
}
