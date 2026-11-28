package p024b0;

import Nj.C1727u0;
import com.apple.android.music.storeapi.modelprivate.BagKey;
import com.apple.mediaservices.amskit.bindings.AnyMapReferenceWrapper;
import com.apple.mediaservices.amskit.network.HTTPResponse;
import com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher;
import com.apple.mediaservices.amsuikit.pageview.pagecontents.URLPageContentsKt;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import p308oi.l;
import p507z1.W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class A implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34140a;

    public /* synthetic */ A(int i10) {
        this.f34140a = i10;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f34140a) {
            case 0:
                return Unit.f62964a;
            case 1:
                ((Integer) obj).intValue();
                return Unit.f62964a;
            case 2:
                Throwable th2 = (Throwable) obj;
                if (th2 != null) {
                    th2.toString();
                }
                return Unit.f62964a;
            case 3:
                return HTTPResponse.decodedObject_delegate$lambda$3$lambda$2((AnyMapReferenceWrapper) obj);
            case 4:
                return URLPageContentsKt.handleURLPage$lambda$0((URLPatternMatcher.Type) obj);
            case 5:
                return BagKey.hashCode$lambda$0((Pair) obj);
            default:
                kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list = (List) obj;
                Object obj2 = list.get(0);
                Integer num = obj2 != null ? (Integer) obj2 : null;
                kotlin.jvm.internal.l.d(num);
                int iIntValue = num.intValue();
                Object obj3 = list.get(1);
                Integer num2 = obj3 != null ? (Integer) obj3 : null;
                kotlin.jvm.internal.l.d(num2);
                return new W(C1727u0.d(iIntValue, num2.intValue()));
        }
    }
}
