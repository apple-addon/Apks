package p263mc;

import H0.h;
import H0.i;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.ComponentCallbacksC2867o;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p036bc.e;
import p308oi.p;
import p312p1.i1;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: mc.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lmc/v;", "Landroidx/fragment/app/o;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AbstractC5502v extends ComponentCallbacksC2867o {

    /* JADX INFO: renamed from: mc.v$a */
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
                e.b(false, i.c(355039395, true, new C5501u(AbstractC5502v.this), interfaceC6988n2), interfaceC6988n2, 48, 1);
            }
            return Unit.f62964a;
        }
    }

    public abstract void PageContent(InterfaceC6988n interfaceC6988n, int i10);

    public final void d1() {
        if (isAdded() && !getParentFragmentManager().Q()) {
            getParentFragmentManager().T();
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        l.g(inflater, "inflater");
        Context contextRequireContext = requireContext();
        l.f(contextRequireContext, "requireContext(...)");
        ComposeView composeView = new ComposeView(contextRequireContext, null, 6, 0);
        composeView.setViewCompositionStrategy(i1.c.f67935a);
        composeView.setContent(new h(82197777, new a(), true));
        return composeView;
    }
}
