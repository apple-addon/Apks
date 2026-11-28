package p170I;

import android.content.Context;
import android.content.ContextWrapper;
import androidx.lifecycle.C9150U;
import com.apple.mediaservices.amskit.bindings.AnyMapReferenceWrapper;
import com.apple.mediaservices.amskit.marketing.MarketingItem;
import com.apple.mediaservices.amsuikit.pageview.sheets.VerifySMSViewKt;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p214K1.C3082n;
import p295O1.C4292f;
import p361R4.C5006c;
import p660gk.C18831z;
import p803oi.InterfaceC21233l;
import p808p1.C21394I0;
import p865s3.AbstractC23015a;
import p985z1.C25650H;
import p985z1.C25672c;

/* JADX INFO: renamed from: I.Y0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2089Y0 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6757a;

    public /* synthetic */ C2089Y0(int i10) {
        this.f6757a = i10;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f6757a) {
            case 0:
                return new C4292f(((C2134o) obj).f6875a);
            case 1:
                Context it = (Context) obj;
                C19981l.m26525g(it, "it");
                ContextWrapper contextWrapper = it instanceof ContextWrapper ? (ContextWrapper) it : null;
                if (contextWrapper != null) {
                    return contextWrapper.getBaseContext();
                }
                return null;
            case 2:
                AbstractC23015a initializer = (AbstractC23015a) obj;
                C19981l.m26525g(initializer, "$this$initializer");
                return new C5006c.a(C9150U.m12797a(initializer));
            case 3:
                ((C21394I0) obj).getClass();
                return Unit.f64582a;
            case 4:
                ((Boolean) obj).booleanValue();
                return Unit.f64582a;
            case 5:
                return MarketingItem.getRelatedContent$lambda$2((AnyMapReferenceWrapper) obj);
            case 6:
                return VerifySMSViewKt.VerifyView$lambda$1$lambda$0((C18831z) obj);
            case 7:
                C19981l.m26523e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list = (List) obj;
                Object obj2 = list.get(1);
                List list2 = (C19981l.m26521c(obj2, Boolean.FALSE) || obj2 == null) ? null : (List) ((InterfaceC21233l) C25650H.f88163b.f11483b).invoke(obj2);
                Object obj3 = list.get(0);
                String str = obj3 != null ? (String) obj3 : null;
                C19981l.m26522d(str);
                return new C25672c((List<? extends C25672c.d<? extends C25672c.a>>) list2, str);
            default:
                C19981l.m26523e(obj, "null cannot be cast to non-null type kotlin.Int");
                return new C3082n.a(((Integer) obj).intValue());
        }
    }
}
