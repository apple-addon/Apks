package Yb;

import J3.C1334e;
import N8.q;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.compose.ui.platform.ComposeView;
import com.apple.android.music.R;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.figarometrics.events.PageRenderEvent;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import p020ai.l;
import p020ai.t;
import p042bi.H;
import p308oi.p;
import p312p1.i1;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"LYb/e;", "Lcom/google/android/material/bottomsheet/c;", "LN8/q;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class e extends com.google.android.material.bottomsheet.c implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final N8.d f26924a = new N8.d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f26925b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final t f26926c = l.b(new Yb.a(this, 0));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f26927d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p<InterfaceC6988n, Integer, Unit> {
        public a() {
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                p036bc.e.b(false, H0.i.c(-1642548227, true, new d(e.this), interfaceC6988n2), interfaceC6988n2, 48, 1);
            }
            return Unit.f62964a;
        }
    }

    public static Bundle f1(e eVar) {
        Bundle bundle = new Bundle();
        eVar.getClass();
        String metricPageContext = eVar.getMetricPageContext();
        if (metricPageContext != null) {
            bundle.putString(Event.PAGE_CONTEXT, metricPageContext);
        }
        return bundle;
    }

    public abstract void d1(InterfaceC6988n interfaceC6988n);

    public final void e1() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        t tVar = this.f26926c;
        ((PageRenderEvent) tVar.getValue()).setPrimaryDataResponseEndTime(jCurrentTimeMillis);
        ((PageRenderEvent) tVar.getValue()).setPageEndTime(jCurrentTimeMillis);
        if (this.f26927d || !this.f26925b) {
            return;
        }
        this.f26927d = true;
        com.apple.android.music.metrics.c.i(this, null);
    }

    @Override // N8.q
    /* JADX INFO: renamed from: getMetricImpressionLogger, reason: from getter */
    public final N8.d getF26924a() {
        return this.f26924a;
    }

    @Override // N8.q
    public final String getMetricPage() {
        String metricPageId;
        String metricPageType = getMetricPageType();
        if (metricPageType == null || (metricPageId = getMetricPageId()) == null) {
            return null;
        }
        return C1334e.a(metricPageType, "_", metricPageId);
    }

    @Override // N8.q
    public final String getMetricPageContext() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments.getString(Event.PAGE_CONTEXT);
        }
        return null;
    }

    @Override // N8.q
    public final HashMap<String, Object> getMetricPageDetails() {
        return null;
    }

    @Override // N8.q
    public String getMetricPageId() {
        return null;
    }

    @Override // N8.q
    public final String getMetricPageSearchTerm() {
        return null;
    }

    @Override // N8.q
    public String getMetricPageType() {
        return null;
    }

    @Override // N8.q
    public final String getMetricPageUrl() {
        return null;
    }

    @Override // N8.q
    public final String getRefApp() {
        return null;
    }

    @Override // N8.q
    public final String getRefUrl() {
        return null;
    }

    @Override // androidx.fragment.app.DialogFragment
    public final int getTheme() {
        return R.style.AppTheme_EdgeToEdgeBottomSheetDialog;
    }

    @Override // N8.q
    /* JADX INFO: renamed from: isMetricEnabled */
    public final boolean getF48986g0() {
        return true;
    }

    @Override // N8.q
    public final boolean isMetricImpressionEnabled() {
        return false;
    }

    @Override // N8.q
    /* JADX INFO: renamed from: isPageReadyForMetric, reason: from getter */
    public final boolean getF26925b() {
        return this.f26925b;
    }

    @Override // com.google.android.material.bottomsheet.c, p212k.s, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        kotlin.jvm.internal.l.f(dialogOnCreateDialog, "onCreateDialog(...)");
        com.google.android.material.bottomsheet.b bVar = dialogOnCreateDialog instanceof com.google.android.material.bottomsheet.b ? (com.google.android.material.bottomsheet.b) dialogOnCreateDialog : null;
        if (bVar != null) {
            if (bVar.f54440f == null) {
                bVar.e();
            }
            BottomSheetBehavior<FrameLayout> bottomSheetBehavior = bVar.f54440f;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.M(3);
                bottomSheetBehavior.f54407l0 = true;
            }
        }
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: Yb.b
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
                e eVar;
                String metricPageId;
                if (i10 != 4 || keyEvent.getAction() != 1 || (metricPageId = (eVar = this.f26921a).getMetricPageId()) == null) {
                    return false;
                }
                com.apple.android.music.metrics.b.t(eVar.requireContext(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, metricPageId, null, null, H.r(new Pair("navigateTo", "Back")));
                return false;
            }
        });
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        kotlin.jvm.internal.l.g(inflater, "inflater");
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.l.f(contextRequireContext, "requireContext(...)");
        ComposeView composeView = new ComposeView(contextRequireContext, null, 6, 0);
        composeView.setViewCompositionStrategy(i1.c.f67935a);
        composeView.setContent(new H0.h(1500038607, new a(), true));
        return composeView;
    }
}
