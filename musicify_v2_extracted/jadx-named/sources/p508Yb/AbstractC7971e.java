package p508Yb;

import ai.C8535l;
import ai.C8543t;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.compose.p555ui.platform.ComposeView;
import bi.C10056H;
import com.apple.android.music.R;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.figarometrics.events.PageRenderEvent;
import com.apple.android.music.metrics.C13332c;
import com.apple.android.music.metrics.EnumC13331b;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.C17563c;
import com.google.android.material.bottomsheet.DialogC17562b;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1852h;
import p151H0.C1853i;
import p195J3.C2495e;
import p282N8.C3932d;
import p282N8.InterfaceC3945q;
import p568bc.C9920e;
import p803oi.InterfaceC21237p;
import p808p1.InterfaceC21454i1;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Yb.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m26487d2 = {"LYb/e;", "Lcom/google/android/material/bottomsheet/c;", "LN8/q;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public abstract class AbstractC7971e extends C17563c implements InterfaceC3945q {

    /* JADX INFO: renamed from: a */
    public final C3932d f27290a = new C3932d();

    /* JADX INFO: renamed from: b */
    public final boolean f27291b = true;

    /* JADX INFO: renamed from: c */
    public final C8543t f27292c = C8535l.m11031b(new C7967a(this, 0));

    /* JADX INFO: renamed from: d */
    public boolean f27293d;

    /* JADX INFO: renamed from: Yb.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {
        public a() {
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C9920e.m14195b(false, C1853i.m3073c(-1642548227, true, new C7970d(AbstractC7971e.this), interfaceC25604n2), interfaceC25604n2, 48, 1);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: f1 */
    public static Bundle m10417f1(AbstractC7971e abstractC7971e) {
        Bundle bundle = new Bundle();
        abstractC7971e.getClass();
        String metricPageContext = abstractC7971e.getMetricPageContext();
        if (metricPageContext != null) {
            bundle.putString(Event.PAGE_CONTEXT, metricPageContext);
        }
        return bundle;
    }

    /* JADX INFO: renamed from: d1 */
    public abstract void mo10418d1(InterfaceC25604n interfaceC25604n);

    /* JADX INFO: renamed from: e1 */
    public final void m10419e1() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        C8543t c8543t = this.f27292c;
        ((PageRenderEvent) c8543t.getValue()).setPrimaryDataResponseEndTime(jCurrentTimeMillis);
        ((PageRenderEvent) c8543t.getValue()).setPageEndTime(jCurrentTimeMillis);
        if (this.f27293d || !this.f27291b) {
            return;
        }
        this.f27293d = true;
        C13332c.m16938i(this, null);
    }

    @Override // p282N8.InterfaceC3945q
    /* JADX INFO: renamed from: getMetricImpressionLogger, reason: from getter */
    public final C3932d getF27290a() {
        return this.f27290a;
    }

    @Override // p282N8.InterfaceC3945q
    public final String getMetricPage() {
        String metricPageId;
        String metricPageType = getMetricPageType();
        if (metricPageType == null || (metricPageId = getMetricPageId()) == null) {
            return null;
        }
        return C2495e.m3980a(metricPageType, "_", metricPageId);
    }

    @Override // p282N8.InterfaceC3945q
    public final String getMetricPageContext() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments.getString(Event.PAGE_CONTEXT);
        }
        return null;
    }

    @Override // p282N8.InterfaceC3945q
    public final HashMap<String, Object> getMetricPageDetails() {
        return null;
    }

    @Override // p282N8.InterfaceC3945q
    public String getMetricPageId() {
        return null;
    }

    @Override // p282N8.InterfaceC3945q
    public final String getMetricPageSearchTerm() {
        return null;
    }

    @Override // p282N8.InterfaceC3945q
    public String getMetricPageType() {
        return null;
    }

    @Override // p282N8.InterfaceC3945q
    public final String getMetricPageUrl() {
        return null;
    }

    @Override // p282N8.InterfaceC3945q
    public final String getRefApp() {
        return null;
    }

    @Override // p282N8.InterfaceC3945q
    public final String getRefUrl() {
        return null;
    }

    @Override // androidx.fragment.app.DialogFragment
    public final int getTheme() {
        return R.style.AppTheme_EdgeToEdgeBottomSheetDialog;
    }

    @Override // p282N8.InterfaceC3945q
    /* JADX INFO: renamed from: isMetricEnabled */
    public final boolean getF50353g0() {
        return true;
    }

    @Override // p282N8.InterfaceC3945q
    public final boolean isMetricImpressionEnabled() {
        return false;
    }

    @Override // p282N8.InterfaceC3945q
    /* JADX INFO: renamed from: isPageReadyForMetric, reason: from getter */
    public final boolean getF27291b() {
        return this.f27291b;
    }

    @Override // com.google.android.material.bottomsheet.C17563c, p722k.C19624s, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        C19981l.m26524f(dialogOnCreateDialog, "onCreateDialog(...)");
        DialogC17562b dialogC17562b = dialogOnCreateDialog instanceof DialogC17562b ? (DialogC17562b) dialogOnCreateDialog : null;
        if (dialogC17562b != null) {
            if (dialogC17562b.f55890f == null) {
                dialogC17562b.m22256e();
            }
            BottomSheetBehavior<FrameLayout> bottomSheetBehavior = dialogC17562b.f55890f;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.m22239M(3);
                bottomSheetBehavior.f55857l0 = true;
            }
        }
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: Yb.b
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
                AbstractC7971e abstractC7971e;
                String metricPageId;
                if (i10 != 4 || keyEvent.getAction() != 1 || (metricPageId = (abstractC7971e = this.f27287a).getMetricPageId()) == null) {
                    return false;
                }
                EnumC13331b.m16921t(abstractC7971e.requireContext(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, metricPageId, null, null, C10056H.m14323r(new Pair("navigateTo", "Back")));
                return false;
            }
        });
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        C19981l.m26525g(inflater, "inflater");
        Context contextRequireContext = requireContext();
        C19981l.m26524f(contextRequireContext, "requireContext(...)");
        ComposeView composeView = new ComposeView(contextRequireContext, null, 6, 0);
        composeView.setViewCompositionStrategy(InterfaceC21454i1.c.f69620a);
        composeView.setContent(new C1852h(1500038607, new a(), true));
        return composeView;
    }
}
