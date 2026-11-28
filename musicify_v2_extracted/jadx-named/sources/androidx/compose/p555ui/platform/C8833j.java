package androidx.compose.p555ui.platform;

import android.view.View;
import android.view.ViewGroup;
import bi.C10083v;
import com.apple.android.music.R;
import java.util.Collection;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1852h;
import p253M0.C3581n;
import p292Nj.C4054H;
import p292Nj.C4101g;
import p334Pj.C4677c;
import p334Pj.C4685k;
import p545a6.C8425d;
import p625ei.InterfaceC18310e;
import p786o1.C20973M0;
import p808p1.AbstractC21428a;
import p808p1.C21390G0;
import p808p1.C21414T;
import p808p1.C21498x0;
import p808p1.C21501y0;
import p984z0.AbstractC25634x;
import p984z0.C25505A;

/* JADX INFO: renamed from: androidx.compose.ui.platform.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8833j {

    /* JADX INFO: renamed from: a */
    public static final ViewGroup.LayoutParams f30614a = new ViewGroup.LayoutParams(-2, -2);

    /* JADX WARN: Code duplicated, block: B:20:0x005a  */
    /* JADX WARN: Code duplicated, block: B:23:0x0081  */
    /* JADX WARN: Code duplicated, block: B:25:0x0086  */
    /* JADX WARN: Code duplicated, block: B:28:0x00b1  */
    /* JADX INFO: renamed from: a */
    public static final C8831h m11529a(AbstractC21428a abstractC21428a, AbstractC25634x abstractC25634x, C1852h c1852h) {
        ViewTreeObserverOnGlobalLayoutListenerC8824a viewTreeObserverOnGlobalLayoutListenerC8824a;
        C8831h c8831h;
        if (C21501y0.f69745a.compareAndSet(false, true)) {
            C4677c c4677cM6971a = C4685k.m6971a(1, 6, null);
            C4101g.m6221c(C4054H.m6142a((InterfaceC18310e) C21414T.f69521x.getValue()), null, null, new C21498x0(c4677cM6971a, null), 3);
            C8425d c8425d = new C8425d(c4677cM6971a, 1);
            synchronized (C3581n.f12048c) {
                C3581n.f12054i = C10083v.m14466v0(c8425d, (Collection) C3581n.f12054i);
                Unit unit = Unit.f64582a;
            }
            C3581n.m5528a();
        }
        if (abstractC21428a.getChildCount() > 0) {
            View childAt = abstractC21428a.getChildAt(0);
            if (childAt instanceof ViewTreeObserverOnGlobalLayoutListenerC8824a) {
                viewTreeObserverOnGlobalLayoutListenerC8824a = (ViewTreeObserverOnGlobalLayoutListenerC8824a) childAt;
            }
            if (viewTreeObserverOnGlobalLayoutListenerC8824a == null) {
                viewTreeObserverOnGlobalLayoutListenerC8824a = new ViewTreeObserverOnGlobalLayoutListenerC8824a(abstractC21428a.getContext(), abstractC25634x.mo31736k());
                abstractC21428a.addView(viewTreeObserverOnGlobalLayoutListenerC8824a.getView(), f30614a);
            }
            C21390G0.a aVar = C21390G0.f69483a;
            Object tag = viewTreeObserverOnGlobalLayoutListenerC8824a.getView().getTag(R.id.wrapped_composition_tag);
            c8831h = tag instanceof C8831h ? (C8831h) tag : null;
            if (c8831h == null) {
                c8831h = new C8831h(viewTreeObserverOnGlobalLayoutListenerC8824a, new C25505A(abstractC25634x, new C20973M0(viewTreeObserverOnGlobalLayoutListenerC8824a.getRoot())));
                viewTreeObserverOnGlobalLayoutListenerC8824a.getView().setTag(R.id.wrapped_composition_tag, c8831h);
            }
            c8831h.mo11528c(c1852h);
            if (!C19981l.m26521c(viewTreeObserverOnGlobalLayoutListenerC8824a.getCoroutineContext(), abstractC25634x.mo31736k())) {
                viewTreeObserverOnGlobalLayoutListenerC8824a.setCoroutineContext(abstractC25634x.mo31736k());
            }
            viewTreeObserverOnGlobalLayoutListenerC8824a.setFrameEndScheduler$ui(new C8832i(abstractC25634x));
            return c8831h;
        }
        abstractC21428a.removeAllViews();
        viewTreeObserverOnGlobalLayoutListenerC8824a = null;
        if (viewTreeObserverOnGlobalLayoutListenerC8824a == null) {
            viewTreeObserverOnGlobalLayoutListenerC8824a = new ViewTreeObserverOnGlobalLayoutListenerC8824a(abstractC21428a.getContext(), abstractC25634x.mo31736k());
            abstractC21428a.addView(viewTreeObserverOnGlobalLayoutListenerC8824a.getView(), f30614a);
        }
        C21390G0.a aVar2 = C21390G0.f69483a;
        Object tag2 = viewTreeObserverOnGlobalLayoutListenerC8824a.getView().getTag(R.id.wrapped_composition_tag);
        if (tag2 instanceof C8831h) {
        }
        if (c8831h == null) {
            c8831h = new C8831h(viewTreeObserverOnGlobalLayoutListenerC8824a, new C25505A(abstractC25634x, new C20973M0(viewTreeObserverOnGlobalLayoutListenerC8824a.getRoot())));
            viewTreeObserverOnGlobalLayoutListenerC8824a.getView().setTag(R.id.wrapped_composition_tag, c8831h);
        }
        c8831h.mo11528c(c1852h);
        if (!C19981l.m26521c(viewTreeObserverOnGlobalLayoutListenerC8824a.getCoroutineContext(), abstractC25634x.mo31736k())) {
            viewTreeObserverOnGlobalLayoutListenerC8824a.setCoroutineContext(abstractC25634x.mo31736k());
        }
        viewTreeObserverOnGlobalLayoutListenerC8824a.setFrameEndScheduler$ui(new C8832i(abstractC25634x));
        return c8831h;
    }
}
