package p110f;

import C4.f;
import N5.b0;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.C;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.o;
import kotlin.Unit;
import kotlin.jvm.internal.n;
import p089e.t;
import p089e.y;
import p308oi.l;
import p308oi.p;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.Q;
import p506z0.S;
import p506z0.S0;
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends n implements p308oi.a<Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C0679d f57446a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f57447b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C0679d c0679d, boolean z10) {
            super(0);
            this.f57446a = c0679d;
            this.f57447b = z10;
        }

        @Override // p308oi.a
        public final Unit invoke() {
            this.f57446a.f(this.f57447b);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends n implements l<S, Q> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ y f57448a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ C f57449b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ C0679d f57450c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(y yVar, C c10, C0679d c0679d) {
            super(1);
            this.f57448a = yVar;
            this.f57449b = c10;
            this.f57450c = c0679d;
        }

        @Override // p308oi.l
        public final Q invoke(S s10) {
            y yVar = this.f57448a;
            C c10 = this.f57449b;
            C0679d c0679d = this.f57450c;
            yVar.a(c10, c0679d);
            return new e(c0679d);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends n implements p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f57451a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<Unit> f57452b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f57453c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f57454d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(boolean z10, p308oi.a<Unit> aVar, int i10, int i11) {
            super(2);
            this.f57451a = z10;
            this.f57452b = aVar;
            this.f57453c = i10;
            this.f57454d = i11;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            num.intValue();
            int iM = o.m(this.f57453c | 1);
            p308oi.a<Unit> aVar = this.f57452b;
            int i10 = this.f57454d;
            d.a(this.f57451a, aVar, interfaceC6988n, iM, i10);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: f.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0679d extends t {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0 f57455d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0679d(InterfaceC7000t0 interfaceC7000t0, boolean z10) {
            super(z10);
            this.f57455d = interfaceC7000t0;
        }

        @Override // p089e.t
        public final void b() {
            ((p308oi.a) this.f57455d.getValue()).invoke();
        }
    }

    public static final void a(boolean z10, p308oi.a<Unit> aVar, InterfaceC6988n interfaceC6988n, int i10, int i11) {
        int i12;
        C6994q c6994qI = interfaceC6988n.i(-361453782);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (c6994qI.c(z10) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i14 = i12 | (c6994qI.C(aVar) ? 32 : 16);
        if ((i14 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
        } else {
            if (i13 != 0) {
                z10 = true;
            }
            InterfaceC7000t0 interfaceC7000t0J = f.j(aVar, c6994qI);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = new C0679d(interfaceC7000t0J, z10);
                c6994qI.t(objA);
            }
            C0679d c0679d = (C0679d) objA;
            boolean z11 = (i14 & 14) == 4;
            Object objA2 = c6994qI.A();
            if (z11 || objA2 == c0912a) {
                objA2 = new a(c0679d, z10);
                c6994qI.t(objA2);
            }
            S s10 = V.f85954a;
            c6994qI.D((p308oi.a) objA2);
            p089e.C c10 = (p089e.C) c6994qI.y(i.f57462a);
            Context context = null;
            if (c10 == null) {
                c6994qI.P(544166745);
                View view = (View) c6994qI.y(AndroidCompositionLocals_androidKt.f29976f);
                kotlin.jvm.internal.l.g(view, "<this>");
                while (true) {
                    if (view == null) {
                        c10 = null;
                        break;
                    }
                    Object tag = view.getTag(R.id.view_tree_on_back_pressed_dispatcher_owner);
                    p089e.C c11 = tag instanceof p089e.C ? (p089e.C) tag : null;
                    if (c11 != null) {
                        c10 = c11;
                        break;
                    } else {
                        Object objF = b0.f(view);
                        view = objF instanceof View ? (View) objF : null;
                    }
                }
                c6994qI.Y(false);
            } else {
                c6994qI.P(544164296);
                c6994qI.Y(false);
            }
            if (c10 == null) {
                c6994qI.P(544168748);
                for (Context baseContext = (Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b); baseContext instanceof ContextWrapper; baseContext = ((ContextWrapper) baseContext).getBaseContext()) {
                    if (baseContext instanceof p089e.C) {
                        context = baseContext;
                        break;
                    }
                }
                c10 = (p089e.C) context;
                c6994qI.Y(false);
            } else {
                c6994qI.P(544164377);
                c6994qI.Y(false);
            }
            if (c10 == null) {
                throw new IllegalStateException("No OnBackPressedDispatcherOwner was provided via LocalOnBackPressedDispatcherOwner");
            }
            y yVarM0 = c10.m0();
            C c12 = (C) c6994qI.y(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
            boolean zC = c6994qI.C(yVarM0) | c6994qI.C(c12);
            Object objA3 = c6994qI.A();
            if (zC || objA3 == c0912a) {
                objA3 = new b(yVarM0, c12, c0679d);
                c6994qI.t(objA3);
            }
            V.a(c12, yVarM0, (l) objA3, c6994qI);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new c(z10, aVar, i10, i11);
        }
    }
}
