package p106Ei;

import dj.C18164c;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4111l;
import p456Vi.C7237Q;
import p456Vi.C7245Z;
import p515Yi.C8011p;
import p552aj.C8555f;
import p803oi.InterfaceC21233l;
import p838qj.C22843N;

/* JADX INFO: renamed from: Ei.L */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1116L implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3423a;

    /* JADX INFO: renamed from: b */
    public final Object f3424b;

    public /* synthetic */ C1116L(Object obj, int i10) {
        this.f3423a = i10;
        this.f3424b = obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        Object obj2 = this.f3424b;
        switch (this.f3423a) {
            case 0:
                C18164c it = (C18164c) obj;
                C19981l.m26525g(it, "it");
                return Boolean.valueOf(!it.f58406a.m24175c() && it.m24169b().equals((C18164c) obj2));
            case 1:
                C7245Z.a.C26052a function = (C7245Z.a.C26052a) obj;
                C19981l.m26525g(function, "$this$function");
                function.m9708b((String) obj2, C7237Q.f24588b, C7237Q.f24589c);
                return Unit.f64582a;
            case 2:
                ((C4111l) obj2).mo6231q(new RuntimeException("The request was cancelled"));
                return Unit.f64582a;
            default:
                C8011p it2 = (C8011p) obj;
                C19981l.m26525g(it2, "it");
                return C8555f.m11047a(it2, ((C22843N) obj2).f76125a.f76179d);
        }
    }
}
