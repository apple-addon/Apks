package p558b0;

import com.apple.android.music.storeapi.modelprivate.BagKey;
import com.apple.mediaservices.amskit.bindings.AnyMapReferenceWrapper;
import com.apple.mediaservices.amskit.network.HTTPResponse;
import com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher;
import com.apple.mediaservices.amsuikit.pageview.pagecontents.URLPageContentsKt;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4130u0;
import p803oi.InterfaceC21233l;
import p985z1.C25664W;

/* JADX INFO: renamed from: b0.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C9581A implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f34661a;

    public /* synthetic */ C9581A(int i10) {
        this.f34661a = i10;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f34661a) {
            case 0:
                return Unit.f64582a;
            case 1:
                ((Integer) obj).intValue();
                return Unit.f64582a;
            case 2:
                Throwable th2 = (Throwable) obj;
                if (th2 != null) {
                    th2.toString();
                }
                return Unit.f64582a;
            case 3:
                return HTTPResponse.decodedObject_delegate$lambda$3$lambda$2((AnyMapReferenceWrapper) obj);
            case 4:
                return URLPageContentsKt.handleURLPage$lambda$0((URLPatternMatcher.Type) obj);
            case 5:
                return BagKey.hashCode$lambda$0((Pair) obj);
            default:
                C19981l.m26523e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list = (List) obj;
                Object obj2 = list.get(0);
                Integer num = obj2 != null ? (Integer) obj2 : null;
                C19981l.m26522d(num);
                int iIntValue = num.intValue();
                Object obj3 = list.get(1);
                Integer num2 = obj3 != null ? (Integer) obj3 : null;
                C19981l.m26522d(num2);
                return new C25664W(C4130u0.m6260d(iIntValue, num2.intValue()));
        }
    }
}
