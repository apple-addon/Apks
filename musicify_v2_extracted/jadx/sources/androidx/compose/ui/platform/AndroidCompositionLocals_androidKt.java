package androidx.compose.ui.platform;

import L0.q;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.os.Vibrator;
import android.view.View;
import androidx.lifecycle.C;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.ui.modal.U0;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.n;
import p308oi.l;
import p308oi.p;
import p312p1.C5675o0;
import p312p1.C5680r0;
import p312p1.C5684t0;
import p312p1.C5686u0;
import p312p1.G;
import p312p1.H;
import p312p1.K;
import p312p1.N0;
import p312p1.V;
import p506z0.C6994q;
import p506z0.D;
import p506z0.E1;
import p506z0.F;
import p506z0.InterfaceC6988n;
import p506z0.J;
import p506z0.O0;
import p506z0.P0;
import p506z0.Q;
import p506z0.S;
import p506z0.S0;
import p506z0.T;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\" \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0007"}, d2 = {"Lz0/O0;", "Landroidx/lifecycle/C;", "getLocalLifecycleOwner", "()Lz0/O0;", "getLocalLifecycleOwner$annotations", "()V", "LocalLifecycleOwner", "ui"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class AndroidCompositionLocals_androidKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final T f29971a = new T(a.f29977a);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final E1 f29972b = new E1(b.f29978a);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final J f29973c = new J(e.f29981a);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final E1 f29974d = new E1(c.f29979a);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final E1 f29975e = new E1(d.f29980a);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final E1 f29976f = new E1(f.f29982a);

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends n implements p308oi.a<Configuration> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f29977a = new a(0);

        @Override // p308oi.a
        public final Configuration invoke() {
            AndroidCompositionLocals_androidKt.b("LocalConfiguration");
            throw null;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends n implements p308oi.a<Context> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f29978a = new b(0);

        @Override // p308oi.a
        public final Context invoke() {
            AndroidCompositionLocals_androidKt.b("LocalContext");
            throw null;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends n implements p308oi.a<p411u1.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f29979a = new c(0);

        @Override // p308oi.a
        public final p411u1.b invoke() {
            AndroidCompositionLocals_androidKt.b("LocalImageVectorCache");
            throw null;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends n implements p308oi.a<p411u1.d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f29980a = new d(0);

        @Override // p308oi.a
        public final p411u1.d invoke() {
            AndroidCompositionLocals_androidKt.b("LocalResourceIdCache");
            throw null;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends n implements l<D, Resources> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f29981a = new e(1);

        @Override // p308oi.l
        public final Resources invoke(D d10) {
            D d11 = d10;
            d11.n(AndroidCompositionLocals_androidKt.f29971a);
            return ((Context) d11.n(AndroidCompositionLocals_androidKt.f29972b)).getResources();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends n implements p308oi.a<View> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f29982a = new f(0);

        @Override // p308oi.a
        public final View invoke() {
            AndroidCompositionLocals_androidKt.b("LocalView");
            throw null;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends n implements l<S, Q> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C5680r0 f29983a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(C5680r0 c5680r0) {
            super(1);
            this.f29983a = c5680r0;
        }

        @Override // p308oi.l
        public final Q invoke(S s10) {
            return new U0(this.f29983a, 1);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends n implements p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.compose.ui.platform.a f29984a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ V f29985b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p<InterfaceC6988n, Integer, Unit> f29986c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public h(androidx.compose.ui.platform.a aVar, V v9, p<? super InterfaceC6988n, ? super Integer, Unit> pVar) {
            super(2);
            this.f29984a = aVar;
            this.f29985b = v9;
            this.f29986c = pVar;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
                C5675o0.a(this.f29984a, this.f29985b, this.f29986c, interfaceC6988n2, 0);
            } else {
                interfaceC6988n2.I();
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends n implements p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.compose.ui.platform.a f29987a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p<InterfaceC6988n, Integer, Unit> f29988b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public i(androidx.compose.ui.platform.a aVar, p<? super InterfaceC6988n, ? super Integer, Unit> pVar, int i10) {
            super(2);
            this.f29987a = aVar;
            this.f29988b = pVar;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            num.intValue();
            int iM = o.m(1);
            AndroidCompositionLocals_androidKt.a(this.f29987a, this.f29988b, interfaceC6988n, iM);
            return Unit.f62964a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0138  */
    public static final void a(androidx.compose.ui.platform.a aVar, p<? super InterfaceC6988n, ? super Integer, Unit> pVar, InterfaceC6988n interfaceC6988n, int i10) {
        boolean z10;
        C6994q c6994qI = interfaceC6988n.i(-520299287);
        int i11 = (c6994qI.C(aVar) ? 4 : 2) | i10 | (c6994qI.C(pVar) ? 32 : 16);
        if (c6994qI.s(i11 & 1, (i11 & 19) != 18)) {
            Context context = aVar.getContext();
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = new V(context);
                c6994qI.t(objA);
            }
            V v9 = (V) objA;
            androidx.compose.ui.platform.a.b viewTreeOwners = aVar.getViewTreeOwners();
            if (viewTreeOwners == null) {
                throw new IllegalStateException("Called when the ViewTreeOwnersAvailability is not yet in Available state");
            }
            Object objA2 = c6994qI.A();
            p218k5.e eVar = viewTreeOwners.f30090b;
            if (objA2 == c0912a) {
                Object parent = aVar.getParent();
                kotlin.jvm.internal.l.e(parent, "null cannot be cast to non-null type android.view.View");
                View view = (View) parent;
                Object tag = view.getTag(R.id.compose_view_saveable_id_tag);
                LinkedHashMap linkedHashMap = null;
                String strValueOf = tag instanceof String ? (String) tag : null;
                if (strValueOf == null) {
                    strValueOf = String.valueOf(view.getId());
                }
                String str = L0.n.class.getSimpleName() + ':' + strValueOf;
                p218k5.c savedStateRegistry = eVar.getSavedStateRegistry();
                Bundle bundleA = savedStateRegistry.a(str);
                if (bundleA != null) {
                    linkedHashMap = new LinkedHashMap();
                    for (String str2 : bundleA.keySet()) {
                        ArrayList parcelableArrayList = bundleA.getParcelableArrayList(str2);
                        kotlin.jvm.internal.l.e(parcelableArrayList, "null cannot be cast to non-null type java.util.ArrayList<kotlin.Any?>");
                        linkedHashMap.put(str2, parcelableArrayList);
                    }
                }
                E1 e10 = q.f11351a;
                final L0.o oVar = new L0.o(linkedHashMap, C5686u0.f68041a);
                try {
                    savedStateRegistry.c(str, new k5.c.b() { // from class: p1.s0
                        @Override // k5.c.b
                        public final Bundle a() {
                            Map<String, List<Object>> mapC = oVar.c();
                            Bundle bundle = new Bundle();
                            for (Map.Entry<String, List<Object>> entry : mapC.entrySet()) {
                                String key = entry.getKey();
                                List<Object> value = entry.getValue();
                                bundle.putParcelableArrayList(key, value instanceof ArrayList ? (ArrayList) value : new ArrayList<>(value));
                            }
                            return bundle;
                        }
                    });
                    z10 = true;
                } catch (IllegalArgumentException unused) {
                    z10 = false;
                }
                C5680r0 c5680r0 = new C5680r0(oVar, new C5684t0(z10, savedStateRegistry, str));
                c6994qI.t(c5680r0);
                objA2 = c5680r0;
            }
            C5680r0 c5680r1 = (C5680r0) objA2;
            Unit unit = Unit.f62964a;
            boolean zC = c6994qI.C(c5680r1);
            Object objA3 = c6994qI.A();
            if (zC || objA3 == c0912a) {
                objA3 = new g(c5680r1);
                c6994qI.t(objA3);
            }
            p506z0.V.c(unit, (l) objA3, c6994qI);
            Object objA4 = c6994qI.A();
            if (objA4 == c0912a) {
                if (Build.VERSION.SDK_INT >= 31) {
                    int i12 = 1;
                    if (((Vibrator) context.getSystemService(Vibrator.class)).areAllPrimitivesSupported(1, 7, 2)) {
                        objA4 = new p069d1.b(aVar.getView(), i12);
                    } else {
                        objA4 = new N0();
                    }
                } else {
                    objA4 = new N0();
                }
                c6994qI.t(objA4);
            }
            p069d1.a aVar2 = (p069d1.a) objA4;
            Configuration configuration = aVar.getConfiguration();
            Object objA5 = c6994qI.A();
            if (objA5 == c0912a) {
                objA5 = new p411u1.b();
                c6994qI.t(objA5);
            }
            p411u1.b bVar = (p411u1.b) objA5;
            Object objA6 = c6994qI.A();
            Object obj = objA6;
            if (objA6 == c0912a) {
                Configuration configuration2 = new Configuration();
                if (configuration != null) {
                    configuration2.setTo(configuration);
                }
                c6994qI.t(configuration2);
                obj = configuration2;
            }
            Configuration configuration3 = (Configuration) obj;
            Object objA7 = c6994qI.A();
            if (objA7 == c0912a) {
                objA7 = new H(configuration3, bVar);
                c6994qI.t(objA7);
            }
            H h3 = (H) objA7;
            boolean zC2 = c6994qI.C(context);
            Object objA8 = c6994qI.A();
            if (zC2 || objA8 == c0912a) {
                objA8 = new G(context, h3);
                c6994qI.t(objA8);
            }
            p506z0.V.c(bVar, (l) objA8, c6994qI);
            Object objA9 = c6994qI.A();
            if (objA9 == c0912a) {
                objA9 = new p411u1.d();
                c6994qI.t(objA9);
            }
            p411u1.d dVar = (p411u1.d) objA9;
            Object objA10 = c6994qI.A();
            if (objA10 == c0912a) {
                objA10 = new K(dVar);
                c6994qI.t(objA10);
            }
            K k10 = (K) objA10;
            boolean zC3 = c6994qI.C(context);
            Object objA11 = c6994qI.A();
            if (zC3 || objA11 == c0912a) {
                objA11 = new p312p1.J(context, k10);
                c6994qI.t(objA11);
            }
            p506z0.V.c(dVar, (l) objA11, c6994qI);
            T t9 = C5675o0.f67979v;
            F.b(new P0[]{f29971a.b(aVar.getConfiguration()), f29972b.b(context), p333q3.c.f69365a.b(viewTreeOwners.f30089a), l5.a.f63429a.b(eVar), q.f11351a.b(c5680r1), f29976f.b(aVar.getView()), f29974d.b(bVar), f29975e.b(dVar), t9.b(Boolean.valueOf(((Boolean) c6994qI.y(t9)).booleanValue() | aVar.getScrollCaptureInProgress$ui())), C5675o0.l.b(aVar2)}, H0.i.c(1059770793, true, new h(aVar, v9, pVar), c6994qI), c6994qI, 56);
        } else {
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new i(aVar, pVar, i10);
        }
    }

    public static final void b(String str) {
        throw new IllegalStateException(("CompositionLocal " + str + " not present").toString());
    }

    public static final O0<C> getLocalLifecycleOwner() {
        return p333q3.c.f69365a;
    }
}
