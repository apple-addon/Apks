package androidx.compose.ui.platform;

import M0.n;
import Nj.C1699g;
import Nj.H;
import Pj.k;
import android.view.View;
import android.view.ViewGroup;
import com.apple.android.music.R;
import java.util.Collection;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p042bi.v;
import p291o1.M0;
import p312p1.AbstractC5643a;
import p312p1.C5692x0;
import p312p1.C5694y0;
import p312p1.G0;
import p312p1.T;
import p506z0.A;
import p506z0.AbstractC7007x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ViewGroup.LayoutParams f30174a = new ViewGroup.LayoutParams(-2, -2);

    /* JADX WARN: Code duplicated, block: B:20:0x005a  */
    /* JADX WARN: Code duplicated, block: B:23:0x0081  */
    /* JADX WARN: Code duplicated, block: B:25:0x0086  */
    /* JADX WARN: Code duplicated, block: B:28:0x00b1  */
    public static final h a(AbstractC5643a abstractC5643a, AbstractC7007x abstractC7007x, H0.h hVar) {
        a aVar;
        h hVar2;
        if (C5694y0.f68058a.compareAndSet(false, true)) {
            Pj.c cVarA = k.a(1, 6, null);
            C1699g.c(H.a((p108ei.e) T.f67837x.getValue()), null, null, new C5692x0(cVarA, null), 3);
            p008a6.d dVar = new p008a6.d(cVarA, 1);
            synchronized (n.f11908c) {
                n.f11914i = v.v0(dVar, (Collection) n.f11914i);
                Unit unit = Unit.f62964a;
            }
            n.a();
        }
        if (abstractC5643a.getChildCount() > 0) {
            View childAt = abstractC5643a.getChildAt(0);
            if (childAt instanceof a) {
                aVar = (a) childAt;
            }
            if (aVar == null) {
                aVar = new a(abstractC5643a.getContext(), abstractC7007x.k());
                abstractC5643a.addView(aVar.getView(), f30174a);
            }
            G0.a aVar2 = G0.f67799a;
            Object tag = aVar.getView().getTag(R.id.wrapped_composition_tag);
            hVar2 = tag instanceof h ? (h) tag : null;
            if (hVar2 == null) {
                hVar2 = new h(aVar, new A(abstractC7007x, new M0(aVar.getRoot())));
                aVar.getView().setTag(R.id.wrapped_composition_tag, hVar2);
            }
            hVar2.c(hVar);
            if (!l.c(aVar.getCoroutineContext(), abstractC7007x.k())) {
                aVar.setCoroutineContext(abstractC7007x.k());
            }
            aVar.setFrameEndScheduler$ui(new i(abstractC7007x));
            return hVar2;
        }
        abstractC5643a.removeAllViews();
        aVar = null;
        if (aVar == null) {
            aVar = new a(abstractC5643a.getContext(), abstractC7007x.k());
            abstractC5643a.addView(aVar.getView(), f30174a);
        }
        G0.a aVar3 = G0.f67799a;
        Object tag2 = aVar.getView().getTag(R.id.wrapped_composition_tag);
        if (tag2 instanceof h) {
        }
        if (hVar2 == null) {
            hVar2 = new h(aVar, new A(abstractC7007x, new M0(aVar.getRoot())));
            aVar.getView().setTag(R.id.wrapped_composition_tag, hVar2);
        }
        hVar2.c(hVar);
        if (!l.c(aVar.getCoroutineContext(), abstractC7007x.k())) {
            aVar.setCoroutineContext(abstractC7007x.k());
        }
        aVar.setFrameEndScheduler$ui(new i(abstractC7007x));
        return hVar2;
    }
}
