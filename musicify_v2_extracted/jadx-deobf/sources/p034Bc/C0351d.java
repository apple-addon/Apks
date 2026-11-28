package p034Bc;

import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.bindings.Session;
import com.apple.mediaservices.amskit.datastorage.AMSAnyVectorImpl;
import com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponseKt;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p295O1.C4302p;
import p295O1.C4303q;
import p295O1.C4304r;
import p660gk.C18812g;
import p803oi.InterfaceC21233l;
import p985z1.C25650H;
import p985z1.C25651I;

/* JADX INFO: renamed from: Bc.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0351d implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1218a;

    public /* synthetic */ C0351d(int i10) {
        this.f1218a = i10;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f1218a) {
            case 0:
                return ((AMSAnyVectorImpl) obj).wrap();
            case 1:
                return AMSKit._get_mescalProvider_$lambda$14((Session) obj);
            case 2:
                return CommerceBaseResponseKt.commerceJson$lambda$0((C18812g) obj);
            default:
                Boolean bool = Boolean.FALSE;
                if (C19981l.m26521c(obj, bool)) {
                    return new C4302p(C4302p.f14592c);
                }
                C19981l.m26523e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list = (List) obj;
                Object obj2 = list.get(0);
                Float f10 = obj2 != null ? (Float) obj2 : null;
                C19981l.m26522d(f10);
                float fFloatValue = f10.floatValue();
                Object obj3 = list.get(1);
                C25651I c25651i = C25650H.f88186y;
                C19981l.m26521c(obj3, bool);
                C4304r c4304r = obj3 != null ? (C4304r) c25651i.f88192b.invoke(obj3) : null;
                C19981l.m26522d(c4304r);
                return new C4302p(C4303q.m6517p(c4304r.f14595a, fFloatValue));
        }
    }
}
