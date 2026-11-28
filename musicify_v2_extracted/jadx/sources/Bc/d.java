package Bc;

import O1.p;
import O1.q;
import O1.r;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.bindings.Session;
import com.apple.mediaservices.amskit.datastorage.AMSAnyVectorImpl;
import com.apple.mediaservices.amskit.purchase.commerceapi.CommerceBaseResponseKt;
import gk.g;
import java.util.List;
import p308oi.l;
import p507z1.H;
import p507z1.I;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1236a;

    public /* synthetic */ d(int i10) {
        this.f1236a = i10;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f1236a) {
            case 0:
                return ((AMSAnyVectorImpl) obj).wrap();
            case 1:
                return AMSKit._get_mescalProvider_$lambda$14((Session) obj);
            case 2:
                return CommerceBaseResponseKt.commerceJson$lambda$0((g) obj);
            default:
                Boolean bool = Boolean.FALSE;
                if (kotlin.jvm.internal.l.c(obj, bool)) {
                    return new p(p.f14409c);
                }
                kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list = (List) obj;
                Object obj2 = list.get(0);
                Float f10 = obj2 != null ? (Float) obj2 : null;
                kotlin.jvm.internal.l.d(f10);
                float fFloatValue = f10.floatValue();
                Object obj3 = list.get(1);
                I i10 = H.f86269y;
                kotlin.jvm.internal.l.c(obj3, bool);
                r rVar = obj3 != null ? (r) i10.f86275b.invoke(obj3) : null;
                kotlin.jvm.internal.l.d(rVar);
                return new p(q.p(rVar.f14412a, fFloatValue));
        }
    }
}
