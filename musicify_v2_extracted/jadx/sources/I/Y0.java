package I;

import android.content.Context;
import android.content.ContextWrapper;
import com.apple.mediaservices.amskit.bindings.AnyMapReferenceWrapper;
import com.apple.mediaservices.amskit.marketing.MarketingItem;
import com.apple.mediaservices.amsuikit.pageview.sheets.VerifySMSViewKt;
import java.util.List;
import kotlin.Unit;
import p507z1.C7015c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Y0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6692a;

    public /* synthetic */ Y0(int i10) {
        this.f6692a = i10;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f6692a) {
            case 0:
                return new O1.f(((C1255o) obj).f6810a);
            case 1:
                Context it = (Context) obj;
                kotlin.jvm.internal.l.g(it, "it");
                ContextWrapper contextWrapper = it instanceof ContextWrapper ? (ContextWrapper) it : null;
                if (contextWrapper != null) {
                    return contextWrapper.getBaseContext();
                }
                return null;
            case 2:
                p374s3.a initializer = (p374s3.a) obj;
                kotlin.jvm.internal.l.g(initializer, "$this$initializer");
                return new R4.c.a(androidx.lifecycle.U.a(initializer));
            case 3:
                ((p312p1.I0) obj).getClass();
                return Unit.f62964a;
            case 4:
                ((Boolean) obj).booleanValue();
                return Unit.f62964a;
            case 5:
                return MarketingItem.getRelatedContent$lambda$2((AnyMapReferenceWrapper) obj);
            case 6:
                return VerifySMSViewKt.VerifyView$lambda$1$lambda$0((gk.z) obj);
            case 7:
                kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list = (List) obj;
                Object obj2 = list.get(1);
                List list2 = (kotlin.jvm.internal.l.c(obj2, Boolean.FALSE) || obj2 == null) ? null : (List) ((p308oi.l) p507z1.H.f86248b.f11357b).invoke(obj2);
                Object obj3 = list.get(0);
                String str = obj3 != null ? (String) obj3 : null;
                kotlin.jvm.internal.l.d(str);
                return new C7015c((List<? extends C7015c.d<? extends C7015c.a>>) list2, str);
            default:
                kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type kotlin.Int");
                return new K1.n.a(((Integer) obj).intValue());
        }
    }
}
