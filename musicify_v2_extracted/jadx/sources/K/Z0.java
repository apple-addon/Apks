package K;

import J4.C1483x;
import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment;
import com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider;
import com.apple.mediaservices.amskit.dialoghandling.DialogResult;
import com.apple.mediaservices.amskit.fairplay.AnisetteProvider;
import com.apple.mediaservices.amsuikit.pageview.PageViewStateKt;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import p312p1.C5675o0;
import p507z1.C7025m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Z0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9572a;

    public /* synthetic */ Z0(int i10) {
        this.f9572a = i10;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        C7025m c7025m = null;
        switch (this.f9572a) {
            case 0:
                p506z0.D d10 = (p506z0.D) obj;
                int i10 = C1559t.f9799a;
                Context context = (Context) d10.n(AndroidCompositionLocals_androidKt.f29972b);
                O1.c cVar = (O1.c) d10.n(C5675o0.f67966h);
                U0 u9 = (U0) d10.n(W0.f9557a);
                if (u9 == null) {
                    return null;
                }
                return new C1544l(context, cVar, u9.f9551a, u9.f9552b);
            case 1:
                p447w1.L clearAndSetSemantics = (p447w1.L) obj;
                HashMap<String, String> map = PlaylistEditCoverFragment.f38841g;
                kotlin.jvm.internal.l.g(clearAndSetSemantics, "$this$clearAndSetSemantics");
                return Unit.f62964a;
            case 2:
                return String.valueOf(((Integer) obj).intValue());
            case 3:
                return AnisetteProvider.request_4PLdz1A$lambda$0((INativeAnisetteProvider.OTPResponse) obj);
            case 4:
                return PageViewStateKt.createUIDialog$lambda$2$lambda$0((DialogResult) obj);
            case 5:
                C1483x it = (C1483x) obj;
                kotlin.jvm.internal.l.g(it, "it");
                it.seekTo(Math.max(0L, it.getCurrentPosition() - 30000));
                return Unit.f62964a;
            default:
                kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list = (List) obj;
                Object obj2 = list.get(0);
                Boolean bool = obj2 != null ? (Boolean) obj2 : null;
                kotlin.jvm.internal.l.d(bool);
                boolean zBooleanValue = bool.booleanValue();
                Object obj3 = list.get(1);
                L0.u uVar = p507z1.K.f86277b;
                if (!kotlin.jvm.internal.l.c(obj3, Boolean.FALSE) && obj3 != null) {
                    c7025m = (C7025m) ((p308oi.l) uVar.f11357b).invoke(obj3);
                }
                kotlin.jvm.internal.l.d(c7025m);
                return new p507z1.B(c7025m.f86381a, zBooleanValue);
        }
    }
}
