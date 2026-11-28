package p628f;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.InterfaceC9131C;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p279N5.C3874b0;
import p609e.AbstractC18209t;
import p609e.C18214y;
import p609e.InterfaceC18185C;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.C25549S;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25546Q;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: f.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18345d {

    /* JADX INFO: renamed from: f.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21222a<Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ d f58967a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ boolean f58968b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(d dVar, boolean z10) {
            super(0);
            this.f58967a = dVar;
            this.f58968b = z10;
        }

        @Override // p803oi.InterfaceC21222a
        public final Unit invoke() {
            this.f58967a.m24230f(this.f58968b);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: f.d$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC19983n implements InterfaceC21233l<C25549S, InterfaceC25546Q> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C18214y f58969a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC9131C f58970b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ d f58971c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C18214y c18214y, InterfaceC9131C interfaceC9131C, d dVar) {
            super(1);
            this.f58969a = c18214y;
            this.f58970b = interfaceC9131C;
            this.f58971c = dVar;
        }

        @Override // p803oi.InterfaceC21233l
        public final InterfaceC25546Q invoke(C25549S c25549s) {
            C18214y c18214y = this.f58969a;
            InterfaceC9131C interfaceC9131C = this.f58970b;
            d dVar = this.f58971c;
            c18214y.m24231a(interfaceC9131C, dVar);
            return new C18346e(dVar);
        }
    }

    /* JADX INFO: renamed from: f.d$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC19983n implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ boolean f58972a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC21222a<Unit> f58973b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f58974c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ int f58975d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(boolean z10, InterfaceC21222a<Unit> interfaceC21222a, int i10, int i11) {
            super(2);
            this.f58972a = z10;
            this.f58973b = interfaceC21222a;
            this.f58974c = i10;
            this.f58975d = i11;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            num.intValue();
            int iM16738m = C13017o.m16738m(this.f58974c | 1);
            InterfaceC21222a<Unit> interfaceC21222a = this.f58973b;
            int i10 = this.f58975d;
            C18345d.m24458a(this.f58972a, interfaceC21222a, interfaceC25604n, iM16738m, i10);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: f.d$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends AbstractC18209t {

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC25623t0 f58976d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC25623t0 interfaceC25623t0, boolean z10) {
            super(z10);
            this.f58976d = interfaceC25623t0;
        }

        @Override // p609e.AbstractC18209t
        /* JADX INFO: renamed from: b */
        public final void mo6725b() {
            ((InterfaceC21222a) this.f58976d.getValue()).invoke();
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m24458a(boolean z10, InterfaceC21222a<Unit> interfaceC21222a, InterfaceC25604n interfaceC25604n, int i10, int i11) {
        int i12;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-361453782);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31813c(z10) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i14 = i12 | (c25613qMo31819i.mo31797C(interfaceC21222a) ? 32 : 16);
        if ((i14 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            if (i13 != 0) {
                z10 = true;
            }
            InterfaceC25623t0 interfaceC25623t0M1095j = C0558f.m1095j(interfaceC21222a, c25613qMo31819i);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = new d(interfaceC25623t0M1095j, z10);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            d dVar = (d) objMo31795A;
            boolean z11 = (i14 & 14) == 4;
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (z11 || objMo31795A2 == c26305a) {
                objMo31795A2 = new a(dVar, z10);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            C25549S c25549s = C25555V.f87862a;
            c25613qMo31819i.mo31798D((InterfaceC21222a) objMo31795A2);
            InterfaceC18185C interfaceC18185C = (InterfaceC18185C) c25613qMo31819i.mo31835y(C18350i.f58983a);
            Context context = null;
            if (interfaceC18185C == null) {
                c25613qMo31819i.mo31810P(544166745);
                View view = (View) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30413f);
                C19981l.m26525g(view, "<this>");
                while (true) {
                    if (view == null) {
                        interfaceC18185C = null;
                        break;
                    }
                    Object tag = view.getTag(R.id.view_tree_on_back_pressed_dispatcher_owner);
                    InterfaceC18185C interfaceC18185C2 = tag instanceof InterfaceC18185C ? (InterfaceC18185C) tag : null;
                    if (interfaceC18185C2 != null) {
                        interfaceC18185C = interfaceC18185C2;
                        break;
                    } else {
                        Object objM5961f = C3874b0.m5961f(view);
                        view = objM5961f instanceof View ? (View) objM5961f : null;
                    }
                }
                c25613qMo31819i.m31917Y(false);
            } else {
                c25613qMo31819i.mo31810P(544164296);
                c25613qMo31819i.m31917Y(false);
            }
            if (interfaceC18185C == null) {
                c25613qMo31819i.mo31810P(544168748);
                for (Context baseContext = (Context) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30409b); baseContext instanceof ContextWrapper; baseContext = ((ContextWrapper) baseContext).getBaseContext()) {
                    if (baseContext instanceof InterfaceC18185C) {
                        context = baseContext;
                        break;
                    }
                }
                interfaceC18185C = (InterfaceC18185C) context;
                c25613qMo31819i.m31917Y(false);
            } else {
                c25613qMo31819i.mo31810P(544164377);
                c25613qMo31819i.m31917Y(false);
            }
            if (interfaceC18185C == null) {
                throw new IllegalStateException("No OnBackPressedDispatcherOwner was provided via LocalOnBackPressedDispatcherOwner");
            }
            C18214y c18214yMo12349m0 = interfaceC18185C.mo12349m0();
            InterfaceC9131C interfaceC9131C = (InterfaceC9131C) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
            boolean zMo31797C = c25613qMo31819i.mo31797C(c18214yMo12349m0) | c25613qMo31819i.mo31797C(interfaceC9131C);
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            if (zMo31797C || objMo31795A3 == c26305a) {
                objMo31795A3 = new b(c18214yMo12349m0, interfaceC9131C, dVar);
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            C25555V.m31748a(interfaceC9131C, c18214yMo12349m0, (InterfaceC21233l) objMo31795A3, c25613qMo31819i);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new c(z10, interfaceC21222a, i10, i11);
        }
    }
}
