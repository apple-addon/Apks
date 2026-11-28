package p212K;

import android.content.Context;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment;
import com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider;
import com.apple.mediaservices.amskit.dialoghandling.DialogResult;
import com.apple.mediaservices.amskit.fairplay.AnisetteProvider;
import com.apple.mediaservices.amsuikit.pageview.PageViewStateKt;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p196J4.C2806x;
import p234L0.C3428u;
import p295O1.InterfaceC4289c;
import p803oi.InterfaceC21233l;
import p808p1.C21471o0;
import p921w1.InterfaceC24253L;
import p984z0.InterfaceC25514D;
import p985z1.C25644B;
import p985z1.C25653K;
import p985z1.C25682m;

/* JADX INFO: renamed from: K.Z0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2991Z0 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9684a;

    public /* synthetic */ C2991Z0(int i10) {
        this.f9684a = i10;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        C25682m c25682m = null;
        switch (this.f9684a) {
            case 0:
                InterfaceC25514D interfaceC25514D = (InterfaceC25514D) obj;
                int i10 = C3049t.f9911a;
                Context context = (Context) interfaceC25514D.mo31679n(AndroidCompositionLocals_androidKt.f30409b);
                InterfaceC4289c interfaceC4289c = (InterfaceC4289c) interfaceC25514D.mo31679n(C21471o0.f69651h);
                C2981U0 c2981u0 = (C2981U0) interfaceC25514D.mo31679n(C2985W0.f9669a);
                if (c2981u0 == null) {
                    return null;
                }
                return new C3025l(context, interfaceC4289c, c2981u0.f9663a, c2981u0.f9664b);
            case 1:
                InterfaceC24253L clearAndSetSemantics = (InterfaceC24253L) obj;
                HashMap<String, String> map = PlaylistEditCoverFragment.f40012g;
                C19981l.m26525g(clearAndSetSemantics, "$this$clearAndSetSemantics");
                return Unit.f64582a;
            case 2:
                return String.valueOf(((Integer) obj).intValue());
            case 3:
                return AnisetteProvider.request_4PLdz1A$lambda$0((INativeAnisetteProvider.OTPResponse) obj);
            case 4:
                return PageViewStateKt.createUIDialog$lambda$2$lambda$0((DialogResult) obj);
            case 5:
                C2806x it = (C2806x) obj;
                C19981l.m26525g(it, "it");
                it.seekTo(Math.max(0L, it.getCurrentPosition() - 30000));
                return Unit.f64582a;
            default:
                C19981l.m26523e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list = (List) obj;
                Object obj2 = list.get(0);
                Boolean bool = obj2 != null ? (Boolean) obj2 : null;
                C19981l.m26522d(bool);
                boolean zBooleanValue = bool.booleanValue();
                Object obj3 = list.get(1);
                C3428u c3428u = C25653K.f88194b;
                if (!C19981l.m26521c(obj3, Boolean.FALSE) && obj3 != null) {
                    c25682m = (C25682m) ((InterfaceC21233l) c3428u.f11483b).invoke(obj3);
                }
                C19981l.m26522d(c25682m);
                return new C25644B(c25682m.f88299a, zBooleanValue);
        }
    }
}
