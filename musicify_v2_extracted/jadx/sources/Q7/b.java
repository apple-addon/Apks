package Q7;

import android.content.Context;
import android.widget.ImageView;
import androidx.glance.appwidget.MyPackageReplacedReceiver;
import com.apple.android.music.common.views.DancingProgressBar;
import com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment;
import com.apple.android.music.settings2.model.SettingsViewModel;
import hk.Y;
import java.util.Map;
import kotlin.Unit;
import p202ja.B;
import p447w1.H;
import p447w1.L;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15696a;

    public /* synthetic */ b(int i10) {
        this.f15696a = i10;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f15696a) {
            case 0:
                String message = (String) obj;
                kotlin.jvm.internal.l.g(message, "message");
                return new e(e.a.MLI_PROGRESS_INDICATOR, message, null, null, Float.valueOf(0.0f), null, null, null, null, null, 2012);
            case 1:
                return SettingsViewModel.getPreferenceItems$lambda$6(((Boolean) obj).booleanValue());
            case 2:
                Context context = (Context) obj;
                kotlin.jvm.internal.l.g(context, "context");
                return new DancingProgressBar(context);
            case 3:
                c3.b.a aVar = (c3.b.a) obj;
                int i10 = MyPackageReplacedReceiver.f31176a;
                c3.b.d dVarC = c3.b.d.r().c();
                aVar.f();
                p049c3.b.w((p049c3.b) aVar.f31385b, dVarC);
                return Unit.f62964a;
            case 4:
                return Unit.f62964a;
            case 5:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                int i11 = InternalDebugSettingsFragment.f49374l0;
                B.f60374B = bool;
                B b10 = B.f60375a;
                B.b().h(B.f60376b, bool);
                return Unit.f62964a;
            case 6:
                L semantics = (L) obj;
                kotlin.jvm.internal.l.g(semantics, "$this$semantics");
                H.c(semantics);
                return Unit.f62964a;
            case 7:
                Map.Entry entry = (Map.Entry) obj;
                kotlin.jvm.internal.l.g(entry, "<destruct>");
                String str = (String) entry.getKey();
                gk.l lVar = (gk.l) entry.getValue();
                StringBuilder sb2 = new StringBuilder();
                Y.a(str, sb2);
                sb2.append(':');
                sb2.append(lVar);
                return sb2.toString();
            case 8:
                Context context2 = (Context) obj;
                kotlin.jvm.internal.l.g(context2, "context");
                ImageView imageView = new ImageView(context2);
                imageView.setScaleType(ImageView.ScaleType.FIT_XY);
                return imageView;
            default:
                kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type kotlin.Int");
                return new K1.h(((Integer) obj).intValue());
        }
    }
}
