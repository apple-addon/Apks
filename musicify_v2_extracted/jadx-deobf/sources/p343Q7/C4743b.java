package p343Q7;

import android.content.Context;
import android.widget.ImageView;
import androidx.glance.appwidget.MyPackageReplacedReceiver;
import com.apple.android.music.common.views.DancingProgressBar;
import com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment;
import com.apple.android.music.settings2.model.SettingsViewModel;
import hk.C18991Y;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p214K1.C3076h;
import p574c3.C10122b;
import p660gk.AbstractC18817l;
import p712ja.C19367B;
import p803oi.InterfaceC21233l;
import p921w1.C24249H;
import p921w1.InterfaceC24253L;

/* JADX INFO: renamed from: Q7.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4743b implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f15892a;

    public /* synthetic */ C4743b(int i10) {
        this.f15892a = i10;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f15892a) {
            case 0:
                String message = (String) obj;
                C19981l.m26525g(message, "message");
                return new C4746e(C4746e.a.MLI_PROGRESS_INDICATOR, message, null, null, Float.valueOf(0.0f), null, null, null, null, null, 2012);
            case 1:
                return SettingsViewModel.getPreferenceItems$lambda$6(((Boolean) obj).booleanValue());
            case 2:
                Context context = (Context) obj;
                C19981l.m26525g(context, "context");
                return new DancingProgressBar(context);
            case 3:
                C10122b.a aVar = (C10122b.a) obj;
                int i10 = MyPackageReplacedReceiver.f31639a;
                C10122b.d dVarM12758c = C10122b.d.m14618r().m12758c();
                aVar.m12760f();
                C10122b.m14589w((C10122b) aVar.f31850b, dVarM12758c);
                return Unit.f64582a;
            case 4:
                return Unit.f64582a;
            case 5:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                int i11 = InternalDebugSettingsFragment.f50743l0;
                C19367B.f61945B = bool;
                C19367B c19367b = C19367B.f61946a;
                C19367B.m25674b().m25683h(C19367B.f61947b, bool);
                return Unit.f64582a;
            case 6:
                InterfaceC24253L semantics = (InterfaceC24253L) obj;
                C19981l.m26525g(semantics, "$this$semantics");
                C24249H.m30463c(semantics);
                return Unit.f64582a;
            case 7:
                Map.Entry entry = (Map.Entry) obj;
                C19981l.m26525g(entry, "<destruct>");
                String str = (String) entry.getKey();
                AbstractC18817l abstractC18817l = (AbstractC18817l) entry.getValue();
                StringBuilder sb2 = new StringBuilder();
                C18991Y.m25202a(str, sb2);
                sb2.append(':');
                sb2.append(abstractC18817l);
                return sb2.toString();
            case 8:
                Context context2 = (Context) obj;
                C19981l.m26525g(context2, "context");
                ImageView imageView = new ImageView(context2);
                imageView.setScaleType(ImageView.ScaleType.FIT_XY);
                return imageView;
            default:
                C19981l.m26523e(obj, "null cannot be cast to non-null type kotlin.Int");
                return new C3076h(((Integer) obj).intValue());
        }
    }
}
