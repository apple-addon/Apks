package androidx.compose.p555ui.platform;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.os.Vibrator;
import android.view.View;
import androidx.lifecycle.InterfaceC9131C;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.p586ui.modal.C15401U0;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p151H0.C1853i;
import p234L0.C3422o;
import p234L0.C3424q;
import p234L0.InterfaceC3421n;
import p592d1.C18031b;
import p592d1.InterfaceC18030a;
import p728k5.C19677c;
import p728k5.InterfaceC19679e;
import p745l5.C20127a;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p808p1.C21389G;
import p808p1.C21395J;
import p808p1.C21404N0;
import p808p1.C21418V;
import p808p1.C21471o0;
import p808p1.C21480r0;
import p808p1.C21486t0;
import p808p1.C21489u0;
import p808p1.ComponentCallbacks2C21391H;
import p808p1.ComponentCallbacks2C21397K;
import p824q3.C21845c;
import p888u1.C23397b;
import p888u1.C23399d;
import p984z0.AbstractC25543O0;
import p984z0.C25519E1;
import p984z0.C25520F;
import p984z0.C25532J;
import p984z0.C25545P0;
import p984z0.C25549S;
import p984z0.C25550S0;
import p984z0.C25551T;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25514D;
import p984z0.InterfaceC25546Q;
import p984z0.InterfaceC25604n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\" \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0007"}, m26487d2 = {"Lz0/O0;", "Landroidx/lifecycle/C;", "getLocalLifecycleOwner", "()Lz0/O0;", "getLocalLifecycleOwner$annotations", "()V", "LocalLifecycleOwner", "ui"}, m26488k = 2, m26489mv = {2, 0, 0}, m26491xi = 48)
public final class AndroidCompositionLocals_androidKt {

    /* JADX INFO: renamed from: a */
    public static final C25551T f30408a = new C25551T(C8812a.f30414a);

    /* JADX INFO: renamed from: b */
    public static final C25519E1 f30409b = new C25519E1(C8813b.f30415a);

    /* JADX INFO: renamed from: c */
    public static final C25532J f30410c = new C25532J(C8816e.f30418a);

    /* JADX INFO: renamed from: d */
    public static final C25519E1 f30411d = new C25519E1(C8814c.f30416a);

    /* JADX INFO: renamed from: e */
    public static final C25519E1 f30412e = new C25519E1(C8815d.f30417a);

    /* JADX INFO: renamed from: f */
    public static final C25519E1 f30413f = new C25519E1(C8817f.f30419a);

    /* JADX INFO: renamed from: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C8812a extends AbstractC19983n implements InterfaceC21222a<Configuration> {

        /* JADX INFO: renamed from: a */
        public static final C8812a f30414a = new C8812a(0);

        @Override // p803oi.InterfaceC21222a
        public final Configuration invoke() {
            AndroidCompositionLocals_androidKt.m11446b("LocalConfiguration");
            throw null;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C8813b extends AbstractC19983n implements InterfaceC21222a<Context> {

        /* JADX INFO: renamed from: a */
        public static final C8813b f30415a = new C8813b(0);

        @Override // p803oi.InterfaceC21222a
        public final Context invoke() {
            AndroidCompositionLocals_androidKt.m11446b("LocalContext");
            throw null;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C8814c extends AbstractC19983n implements InterfaceC21222a<C23397b> {

        /* JADX INFO: renamed from: a */
        public static final C8814c f30416a = new C8814c(0);

        @Override // p803oi.InterfaceC21222a
        public final C23397b invoke() {
            AndroidCompositionLocals_androidKt.m11446b("LocalImageVectorCache");
            throw null;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C8815d extends AbstractC19983n implements InterfaceC21222a<C23399d> {

        /* JADX INFO: renamed from: a */
        public static final C8815d f30417a = new C8815d(0);

        @Override // p803oi.InterfaceC21222a
        public final C23399d invoke() {
            AndroidCompositionLocals_androidKt.m11446b("LocalResourceIdCache");
            throw null;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C8816e extends AbstractC19983n implements InterfaceC21233l<InterfaceC25514D, Resources> {

        /* JADX INFO: renamed from: a */
        public static final C8816e f30418a = new C8816e(1);

        @Override // p803oi.InterfaceC21233l
        public final Resources invoke(InterfaceC25514D interfaceC25514D) {
            InterfaceC25514D interfaceC25514D2 = interfaceC25514D;
            interfaceC25514D2.mo31679n(AndroidCompositionLocals_androidKt.f30408a);
            return ((Context) interfaceC25514D2.mo31679n(AndroidCompositionLocals_androidKt.f30409b)).getResources();
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C8817f extends AbstractC19983n implements InterfaceC21222a<View> {

        /* JADX INFO: renamed from: a */
        public static final C8817f f30419a = new C8817f(0);

        @Override // p803oi.InterfaceC21222a
        public final View invoke() {
            AndroidCompositionLocals_androidKt.m11446b("LocalView");
            throw null;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C8818g extends AbstractC19983n implements InterfaceC21233l<C25549S, InterfaceC25546Q> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C21480r0 f30420a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C8818g(C21480r0 c21480r0) {
            super(1);
            this.f30420a = c21480r0;
        }

        @Override // p803oi.InterfaceC21233l
        public final InterfaceC25546Q invoke(C25549S c25549s) {
            return new C15401U0(this.f30420a, 1);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C8819h extends AbstractC19983n implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ViewTreeObserverOnGlobalLayoutListenerC8824a f30421a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C21418V f30422b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC21237p<InterfaceC25604n, Integer, Unit> f30423c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C8819h(ViewTreeObserverOnGlobalLayoutListenerC8824a viewTreeObserverOnGlobalLayoutListenerC8824a, C21418V c21418v, InterfaceC21237p<? super InterfaceC25604n, ? super Integer, Unit> interfaceC21237p) {
            super(2);
            this.f30421a = viewTreeObserverOnGlobalLayoutListenerC8824a;
            this.f30422b = c21418v;
            this.f30423c = interfaceC21237p;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            if (interfaceC25604n2.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
                C21471o0.m28193a(this.f30421a, this.f30422b, this.f30423c, interfaceC25604n2, 0);
            } else {
                interfaceC25604n2.mo31803I();
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C8820i extends AbstractC19983n implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ViewTreeObserverOnGlobalLayoutListenerC8824a f30424a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC21237p<InterfaceC25604n, Integer, Unit> f30425b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C8820i(ViewTreeObserverOnGlobalLayoutListenerC8824a viewTreeObserverOnGlobalLayoutListenerC8824a, InterfaceC21237p<? super InterfaceC25604n, ? super Integer, Unit> interfaceC21237p, int i10) {
            super(2);
            this.f30424a = viewTreeObserverOnGlobalLayoutListenerC8824a;
            this.f30425b = interfaceC21237p;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            num.intValue();
            int iM16738m = C13017o.m16738m(1);
            AndroidCompositionLocals_androidKt.m11445a(this.f30424a, this.f30425b, interfaceC25604n, iM16738m);
            return Unit.f64582a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0138  */
    /* JADX INFO: renamed from: a */
    public static final void m11445a(ViewTreeObserverOnGlobalLayoutListenerC8824a viewTreeObserverOnGlobalLayoutListenerC8824a, InterfaceC21237p<? super InterfaceC25604n, ? super Integer, Unit> interfaceC21237p, InterfaceC25604n interfaceC25604n, int i10) {
        boolean z10;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-520299287);
        int i11 = (c25613qMo31819i.mo31797C(viewTreeObserverOnGlobalLayoutListenerC8824a) ? 4 : 2) | i10 | (c25613qMo31819i.mo31797C(interfaceC21237p) ? 32 : 16);
        if (c25613qMo31819i.mo31829s(i11 & 1, (i11 & 19) != 18)) {
            Context context = viewTreeObserverOnGlobalLayoutListenerC8824a.getContext();
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = new C21418V(context);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            C21418V c21418v = (C21418V) objMo31795A;
            ViewTreeObserverOnGlobalLayoutListenerC8824a.b viewTreeOwners = viewTreeObserverOnGlobalLayoutListenerC8824a.getViewTreeOwners();
            if (viewTreeOwners == null) {
                throw new IllegalStateException("Called when the ViewTreeOwnersAvailability is not yet in Available state");
            }
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            InterfaceC19679e interfaceC19679e = viewTreeOwners.f30529b;
            if (objMo31795A2 == c26305a) {
                Object parent = viewTreeObserverOnGlobalLayoutListenerC8824a.getParent();
                C19981l.m26523e(parent, "null cannot be cast to non-null type android.view.View");
                View view = (View) parent;
                Object tag = view.getTag(R.id.compose_view_saveable_id_tag);
                LinkedHashMap linkedHashMap = null;
                String strValueOf = tag instanceof String ? (String) tag : null;
                if (strValueOf == null) {
                    strValueOf = String.valueOf(view.getId());
                }
                String str = InterfaceC3421n.class.getSimpleName() + ':' + strValueOf;
                C19677c savedStateRegistry = interfaceC19679e.getSavedStateRegistry();
                Bundle bundleM26258a = savedStateRegistry.m26258a(str);
                if (bundleM26258a != null) {
                    linkedHashMap = new LinkedHashMap();
                    for (String str2 : bundleM26258a.keySet()) {
                        ArrayList parcelableArrayList = bundleM26258a.getParcelableArrayList(str2);
                        C19981l.m26523e(parcelableArrayList, "null cannot be cast to non-null type java.util.ArrayList<kotlin.Any?>");
                        linkedHashMap.put(str2, parcelableArrayList);
                    }
                }
                C25519E1 c25519e1 = C3424q.f11477a;
                final C3422o c3422o = new C3422o(linkedHashMap, C21489u0.f69728a);
                try {
                    savedStateRegistry.m26260c(str, new C19677c.b() { // from class: p1.s0
                        @Override // p728k5.C19677c.b
                        /* JADX INFO: renamed from: a */
                        public final Bundle mo12148a() {
                            Map<String, List<Object>> mapMo5329c = c3422o.mo5329c();
                            Bundle bundle = new Bundle();
                            for (Map.Entry<String, List<Object>> entry : mapMo5329c.entrySet()) {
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
                C21480r0 c21480r0 = new C21480r0(c3422o, new C21486t0(z10, savedStateRegistry, str));
                c25613qMo31819i.mo31830t(c21480r0);
                objMo31795A2 = c21480r0;
            }
            C21480r0 c21480r1 = (C21480r0) objMo31795A2;
            Unit unit = Unit.f64582a;
            boolean zMo31797C = c25613qMo31819i.mo31797C(c21480r1);
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            if (zMo31797C || objMo31795A3 == c26305a) {
                objMo31795A3 = new C8818g(c21480r1);
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            C25555V.m31750c(unit, (InterfaceC21233l) objMo31795A3, c25613qMo31819i);
            Object objMo31795A4 = c25613qMo31819i.mo31795A();
            if (objMo31795A4 == c26305a) {
                if (Build.VERSION.SDK_INT >= 31) {
                    int i12 = 1;
                    if (((Vibrator) context.getSystemService(Vibrator.class)).areAllPrimitivesSupported(1, 7, 2)) {
                        objMo31795A4 = new C18031b(viewTreeObserverOnGlobalLayoutListenerC8824a.getView(), i12);
                    } else {
                        objMo31795A4 = new C21404N0();
                    }
                } else {
                    objMo31795A4 = new C21404N0();
                }
                c25613qMo31819i.mo31830t(objMo31795A4);
            }
            InterfaceC18030a interfaceC18030a = (InterfaceC18030a) objMo31795A4;
            Configuration configuration = viewTreeObserverOnGlobalLayoutListenerC8824a.getConfiguration();
            Object objMo31795A5 = c25613qMo31819i.mo31795A();
            if (objMo31795A5 == c26305a) {
                objMo31795A5 = new C23397b();
                c25613qMo31819i.mo31830t(objMo31795A5);
            }
            C23397b c23397b = (C23397b) objMo31795A5;
            Object objMo31795A6 = c25613qMo31819i.mo31795A();
            Object obj = objMo31795A6;
            if (objMo31795A6 == c26305a) {
                Configuration configuration2 = new Configuration();
                if (configuration != null) {
                    configuration2.setTo(configuration);
                }
                c25613qMo31819i.mo31830t(configuration2);
                obj = configuration2;
            }
            Configuration configuration3 = (Configuration) obj;
            Object objMo31795A7 = c25613qMo31819i.mo31795A();
            if (objMo31795A7 == c26305a) {
                objMo31795A7 = new ComponentCallbacks2C21391H(configuration3, c23397b);
                c25613qMo31819i.mo31830t(objMo31795A7);
            }
            ComponentCallbacks2C21391H componentCallbacks2C21391H = (ComponentCallbacks2C21391H) objMo31795A7;
            boolean zMo31797C2 = c25613qMo31819i.mo31797C(context);
            Object objMo31795A8 = c25613qMo31819i.mo31795A();
            if (zMo31797C2 || objMo31795A8 == c26305a) {
                objMo31795A8 = new C21389G(context, componentCallbacks2C21391H);
                c25613qMo31819i.mo31830t(objMo31795A8);
            }
            C25555V.m31750c(c23397b, (InterfaceC21233l) objMo31795A8, c25613qMo31819i);
            Object objMo31795A9 = c25613qMo31819i.mo31795A();
            if (objMo31795A9 == c26305a) {
                objMo31795A9 = new C23399d();
                c25613qMo31819i.mo31830t(objMo31795A9);
            }
            C23399d c23399d = (C23399d) objMo31795A9;
            Object objMo31795A10 = c25613qMo31819i.mo31795A();
            if (objMo31795A10 == c26305a) {
                objMo31795A10 = new ComponentCallbacks2C21397K(c23399d);
                c25613qMo31819i.mo31830t(objMo31795A10);
            }
            ComponentCallbacks2C21397K componentCallbacks2C21397K = (ComponentCallbacks2C21397K) objMo31795A10;
            boolean zMo31797C3 = c25613qMo31819i.mo31797C(context);
            Object objMo31795A11 = c25613qMo31819i.mo31795A();
            if (zMo31797C3 || objMo31795A11 == c26305a) {
                objMo31795A11 = new C21395J(context, componentCallbacks2C21397K);
                c25613qMo31819i.mo31830t(objMo31795A11);
            }
            C25555V.m31750c(c23399d, (InterfaceC21233l) objMo31795A11, c25613qMo31819i);
            C25551T c25551t = C21471o0.f69665v;
            C25520F.m31682b(new C25545P0[]{f30408a.mo31680b(viewTreeObserverOnGlobalLayoutListenerC8824a.getConfiguration()), f30409b.mo31680b(context), C21845c.f71070a.mo31680b(viewTreeOwners.f30528a), C20127a.f65053a.mo31680b(interfaceC19679e), C3424q.f11477a.mo31680b(c21480r1), f30413f.mo31680b(viewTreeObserverOnGlobalLayoutListenerC8824a.getView()), f30411d.mo31680b(c23397b), f30412e.mo31680b(c23399d), c25551t.mo31680b(Boolean.valueOf(((Boolean) c25613qMo31819i.mo31835y(c25551t)).booleanValue() | viewTreeObserverOnGlobalLayoutListenerC8824a.getScrollCaptureInProgress$ui())), C21471o0.f69655l.mo31680b(interfaceC18030a)}, C1853i.m3073c(1059770793, true, new C8819h(viewTreeObserverOnGlobalLayoutListenerC8824a, c21418v, interfaceC21237p), c25613qMo31819i), c25613qMo31819i, 56);
        } else {
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C8820i(viewTreeObserverOnGlobalLayoutListenerC8824a, interfaceC21237p, i10);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m11446b(String str) {
        throw new IllegalStateException(("CompositionLocal " + str + " not present").toString());
    }

    public static final AbstractC25543O0<InterfaceC9131C> getLocalLifecycleOwner() {
        return C21845c.f71070a;
    }
}
