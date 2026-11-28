package O4;

import F7.C1131j;
import H.C1151a;
import Qj.y0;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.lifecycle.AbstractC2922u;
import androidx.navigation.NavControllerViewModel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.Unit;
import p042bi.C3148l;

/* JADX INFO: renamed from: O4.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C1812w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f14734a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final R4.m f14735b = new R4.m(this, new C1131j(this, 2));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final R4.e f14736c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Activity f14737d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f14738e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c f14739f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f14740g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p020ai.t f14741h;

    /* JADX INFO: renamed from: O4.w$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends U {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final S<? extends G> f14742g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ C1812w f14743h;

        public a(C1812w c1812w, S<? extends G> navigator) {
            kotlin.jvm.internal.l.g(navigator, "navigator");
            this.f14743h = c1812w;
            this.f14742g = navigator;
        }

        @Override // O4.U
        public final C1808s a(G g10, Bundle bundle) {
            R4.m mVar = this.f14743h.f14735b;
            mVar.getClass();
            return C1808s.a.a(mVar.f16889a.f14736c, g10, bundle, mVar.h(), mVar.f16902o);
        }

        @Override // O4.U
        public final void b(C1808s entry) {
            NavControllerViewModel navControllerViewModel;
            kotlin.jvm.internal.l.g(entry, "entry");
            R4.m mVar = this.f14743h.f14735b;
            mVar.getClass();
            LinkedHashMap linkedHashMap = mVar.w;
            boolean zC = kotlin.jvm.internal.l.c(linkedHashMap.get(entry), Boolean.TRUE);
            super.b(entry);
            Unit unit = Unit.f62964a;
            linkedHashMap.remove(entry);
            C3148l<C1808s> c3148l = mVar.f16894f;
            boolean zContains = c3148l.contains(entry);
            y0 y0Var = mVar.f16897i;
            if (zContains) {
                if (this.f14701d) {
                    return;
                }
                mVar.t();
                ArrayList arrayListO0 = p042bi.v.O0(c3148l);
                y0 y0Var2 = mVar.f16895g;
                y0Var2.getClass();
                y0Var2.j(null, arrayListO0);
                ArrayList arrayListP = mVar.p();
                y0Var.getClass();
                y0Var.j(null, arrayListP);
                return;
            }
            mVar.s(entry);
            if (entry.f14727h.f16858j.f31431d.a(AbstractC2922u.b.CREATED)) {
                entry.a(AbstractC2922u.b.DESTROYED);
            }
            boolean zIsEmpty = c3148l.isEmpty();
            String str = entry.f14725f;
            if (!zIsEmpty) {
                Iterator<C1808s> it = c3148l.iterator();
                while (it.hasNext()) {
                    if (kotlin.jvm.internal.l.c(it.next().f14725f, str)) {
                    }
                }
                if (!zC) {
                    navControllerViewModel.clear(str);
                }
            } else if (!zC && (navControllerViewModel = mVar.f16902o) != null) {
                navControllerViewModel.clear(str);
            }
            mVar.t();
            ArrayList arrayListP2 = mVar.p();
            y0Var.getClass();
            y0Var.j(null, arrayListP2);
        }

        @Override // O4.U
        public final void e(C1808s c1808s, boolean z10) {
            R4.m mVar = this.f14743h.f14735b;
            mVar.getClass();
            S sB = mVar.f16906s.b(c1808s.f14721b.f14632a);
            mVar.w.put(c1808s, Boolean.valueOf(z10));
            if (!sB.equals(this.f14742g)) {
                Object obj = mVar.f16907t.get(sB);
                kotlin.jvm.internal.l.d(obj);
                ((a) obj).e(c1808s, z10);
                return;
            }
            R4.h hVar = mVar.f16909v;
            if (hVar != null) {
                hVar.invoke(c1808s);
                super.e(c1808s, z10);
                Unit unit = Unit.f62964a;
                return;
            }
            C3148l<C1808s> c3148l = mVar.f16894f;
            int iIndexOf = c3148l.indexOf(c1808s);
            if (iIndexOf < 0) {
                String message = "Ignoring pop of " + c1808s + " as it was not found on the current back stack";
                kotlin.jvm.internal.l.g(message, "message");
                return;
            }
            int i10 = iIndexOf + 1;
            if (i10 != c3148l.f36250c) {
                mVar.m(c3148l.get(i10).f14721b.f14633b.f16919e, true, false);
            }
            R4.m.o(mVar, c1808s);
            super.e(c1808s, z10);
            Unit unit2 = Unit.f62964a;
            mVar.f16890b.invoke();
            mVar.b();
        }

        @Override // O4.U
        public final void g(C1808s c1808s) {
            super.g(c1808s);
            R4.m mVar = this.f14743h.f14735b;
            mVar.getClass();
            if (!mVar.f16894f.contains(c1808s)) {
                throw new IllegalStateException("Cannot transition entry that is not in the back stack");
            }
            c1808s.a(AbstractC2922u.b.STARTED);
        }

        @Override // O4.U
        public final void h(C1808s backStackEntry) {
            kotlin.jvm.internal.l.g(backStackEntry, "backStackEntry");
            R4.m mVar = this.f14743h.f14735b;
            mVar.getClass();
            S sB = mVar.f16906s.b(backStackEntry.f14721b.f14632a);
            if (!sB.equals(this.f14742g)) {
                Object obj = mVar.f16907t.get(sB);
                if (obj == null) {
                    throw new IllegalStateException(J3.B.a(new StringBuilder("NavigatorBackStack for "), backStackEntry.f14721b.f14632a, " should already be created").toString());
                }
                ((a) obj).h(backStackEntry);
                return;
            }
            p308oi.l<? super C1808s, Unit> lVar = mVar.f16908u;
            if (lVar != null) {
                lVar.invoke(backStackEntry);
                super.h(backStackEntry);
                return;
            }
            String message = "Ignoring add of destination " + backStackEntry.f14721b + " outside of the call to navigate(). ";
            kotlin.jvm.internal.l.g(message, "message");
        }

        public final void j(C1808s backStackEntry) {
            kotlin.jvm.internal.l.g(backStackEntry, "backStackEntry");
            super.h(backStackEntry);
        }
    }

    /* JADX INFO: renamed from: O4.w$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        void a(C1812w c1812w, G g10, Bundle bundle);
    }

    /* JADX INFO: renamed from: O4.w$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends p089e.t {
        public c() {
            super(false);
        }

        @Override // p089e.t
        public final void b() {
            R4.m mVar = C1812w.this.f14735b;
            if (mVar.f16894f.isEmpty()) {
                return;
            }
            G gF = mVar.f();
            kotlin.jvm.internal.l.d(gF);
            mVar.l(gF.f14633b.f16919e, true);
        }
    }

    public C1812w(Context context) {
        this.f14734a = context;
        this.f14736c = new R4.e(context);
        for (Object obj : Fj.p.x(new Cc.a(3), context)) {
            if (((Context) obj) instanceof Activity) {
                this.f14737d = (Activity) obj;
                this.f14739f = new c();
                this.f14740g = true;
                T t9 = this.f14735b.f16906s;
                t9.a(new I(t9));
                this.f14735b.f16906s.a(new C1792b(this.f14734a));
                this.f14741h = p020ai.l.b(new C1810u(this, 0));
            }
        }
        obj = null;
        this.f14737d = (Activity) obj;
        this.f14739f = new c();
        this.f14740g = true;
        T t10 = this.f14735b.f16906s;
        t10.a(new I(t10));
        this.f14735b.f16906s.a(new C1792b(this.f14734a));
        this.f14741h = p020ai.l.b(new C1810u(this, 0));
    }

    public final void a(b listener) {
        kotlin.jvm.internal.l.g(listener, "listener");
        R4.m mVar = this.f14735b;
        mVar.getClass();
        mVar.f16903p.add(listener);
        C3148l<C1808s> c3148l = mVar.f16894f;
        if (c3148l.isEmpty()) {
            return;
        }
        C1808s c1808sLast = c3148l.last();
        listener.a(mVar.f16889a, c1808sLast.f14721b, c1808sLast.f14727h.a());
    }

    public final int b() {
        C3148l<C1808s> c3148l = this.f14735b.f16894f;
        int i10 = 0;
        if (c3148l != null && c3148l.isEmpty()) {
            return 0;
        }
        Iterator<C1808s> it = c3148l.iterator();
        while (it.hasNext()) {
            if (!(it.next().f14721b instanceof H) && (i10 = i10 + 1) < 0) {
                p042bi.o.y();
                throw null;
            }
        }
        return i10;
    }

    public final K c() {
        return (K) this.f14741h.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean d(Intent intent) {
        int[] intArray;
        H hI;
        G.b bVarA;
        int[] iArr;
        String strA;
        G gY;
        int[] iArr2;
        String str;
        R4.e eVar;
        H h3;
        Bundle bundle;
        G gY2;
        H h10;
        C1812w c1812w = this;
        int i10 = 0;
        int i11 = 1;
        int i12 = 0;
        if (intent != null) {
            Bundle extras = intent.getExtras();
            if (extras != null) {
                try {
                    intArray = extras.getIntArray("android-support-nav:controller:deepLinkIds");
                } catch (Exception unused) {
                    intent.toString();
                    intArray = null;
                }
            } else {
                intArray = null;
            }
            ArrayList parcelableArrayList = extras != null ? extras.getParcelableArrayList("android-support-nav:controller:deepLinkArgs") : null;
            Bundle bundleA = p352r2.c.a((Pair[]) Arrays.copyOf(new Pair[0], 0));
            Bundle bundle2 = extras != null ? extras.getBundle("android-support-nav:controller:deepLinkExtras") : null;
            if (bundle2 != null) {
                bundleA.putAll(bundle2);
            }
            R4.m mVar = c1812w.f14735b;
            if ((intArray == null || intArray.length == 0) && (bVarA = (hI = mVar.i()).A(new Ei.S(intent.getData(), intent.getAction(), intent.getType(), 2), hI)) != null) {
                G g10 = bVarA.f14637a;
                int[] iArrE = g10.e(null);
                Bundle bundleD = g10.d(bVarA.f14638b);
                if (bundleD != null) {
                    bundleA.putAll(bundleD);
                }
                iArr = iArrE;
                parcelableArrayList = null;
            } else {
                iArr = intArray;
            }
            if (iArr != null && iArr.length != 0) {
                mVar.getClass();
                H h11 = mVar.f16891c;
                int length = iArr.length;
                int i13 = 0;
                while (true) {
                    if (i13 >= length) {
                        strA = null;
                        break;
                    }
                    int i14 = iArr[i13];
                    if (i13 == 0) {
                        H h12 = mVar.f16891c;
                        kotlin.jvm.internal.l.d(h12);
                        gY2 = h12.f14633b.f16919e == i14 ? mVar.f16891c : null;
                    } else {
                        kotlin.jvm.internal.l.d(h11);
                        gY2 = h11.y(i14);
                    }
                    if (gY2 == null) {
                        int i15 = G.f14631f;
                        strA = G.a.a(mVar.f16889a.f14736c, i14);
                        break;
                    }
                    if (i13 != iArr.length - 1 && (gY2 instanceof H)) {
                        while (true) {
                            h10 = (H) gY2;
                            kotlin.jvm.internal.l.d(h10);
                            R4.q qVar = h10.f14644g;
                            if (!(h10.y(qVar.f16926c) instanceof H)) {
                                break;
                            }
                            gY2 = h10.y(qVar.f16926c);
                        }
                        h11 = h10;
                    }
                    i13++;
                }
                if (strA == null) {
                    bundleA.putParcelable("android-support-nav:controller:deepLinkIntent", intent);
                    int length2 = iArr.length;
                    Bundle[] bundleArr = new Bundle[length2];
                    for (int i16 = 0; i16 < length2; i16++) {
                        Bundle bundleA2 = p352r2.c.a((Pair[]) Arrays.copyOf(new Pair[0], 0));
                        bundleA2.putAll(bundleA);
                        if (parcelableArrayList != null && (bundle = (Bundle) parcelableArrayList.get(i16)) != null) {
                            bundleA2.putAll(bundle);
                        }
                        bundleArr[i16] = bundleA2;
                    }
                    int flags = intent.getFlags();
                    int i17 = 268435456 & flags;
                    if (i17 == 0 || (flags & 32768) != 0) {
                        boolean z10 = i17 != 0;
                        String str2 = "Deep Linking failed: destination ";
                        R4.e eVar2 = c1812w.f14736c;
                        if (!z10) {
                            H h13 = mVar.f16891c;
                            int length3 = iArr.length;
                            int i18 = 0;
                            while (i18 < length3) {
                                int i19 = iArr[i18];
                                Bundle bundle3 = bundleArr[i18];
                                if (i18 == 0) {
                                    gY = mVar.f16891c;
                                } else {
                                    kotlin.jvm.internal.l.d(h13);
                                    gY = h13.y(i19);
                                }
                                if (gY == null) {
                                    int i20 = G.f14631f;
                                    throw new IllegalStateException(str2 + G.a.a(eVar2, i19) + " cannot be found in graph " + h13);
                                }
                                if (i18 == iArr.length - i11) {
                                    H h14 = mVar.f16891c;
                                    kotlin.jvm.internal.l.d(h14);
                                    iArr2 = iArr;
                                    str = str2;
                                    eVar = eVar2;
                                    mVar.k(gY, bundle3, new L(false, false, h14.f14633b.f16919e, true, false, 0, 0, -1, -1), null);
                                } else if (gY instanceof H) {
                                    while (true) {
                                        h3 = (H) gY;
                                        kotlin.jvm.internal.l.d(h3);
                                        R4.q qVar2 = h3.f14644g;
                                        if (!(h3.y(qVar2.f16926c) instanceof H)) {
                                            break;
                                        }
                                        gY = h3.y(qVar2.f16926c);
                                    }
                                    iArr2 = iArr;
                                    str = str2;
                                    eVar = eVar2;
                                    h13 = h3;
                                } else {
                                    iArr2 = iArr;
                                    str = str2;
                                    eVar = eVar2;
                                }
                                i18++;
                                c1812w = this;
                                str2 = str;
                                i11 = i11;
                                length3 = length3;
                                bundleArr = bundleArr;
                                iArr = iArr2;
                                eVar2 = eVar;
                            }
                            boolean z11 = i11;
                            c1812w.f14738e = z11;
                            return z11;
                        }
                        if (!mVar.f16894f.isEmpty()) {
                            H h15 = mVar.f16891c;
                            kotlin.jvm.internal.l.d(h15);
                            mVar.m(h15.f14633b.f16919e, true, false);
                        }
                        while (i12 < iArr.length) {
                            int i21 = iArr[i12];
                            int i22 = i12 + 1;
                            Bundle bundle4 = bundleArr[i12];
                            G gC = mVar.c(i21, null);
                            if (gC == null) {
                                int i23 = G.f14631f;
                                StringBuilder sbH = C1151a.h("Deep Linking failed: destination ", G.a.a(eVar2, i21), " cannot be found from the current destination ");
                                sbH.append(mVar.f());
                                throw new IllegalStateException(sbH.toString());
                            }
                            C1811v c1811v = new C1811v(gC, i10, c1812w);
                            M m10 = new M();
                            c1811v.invoke(m10);
                            boolean z12 = m10.f14668b;
                            L.a aVar = m10.f14667a;
                            aVar.f14658a = z12;
                            aVar.f14659b = m10.f14669c;
                            int i24 = m10.f14670d;
                            boolean z13 = m10.f14671e;
                            aVar.f14660c = i24;
                            aVar.f14661d = false;
                            aVar.f14662e = z13;
                            mVar.k(gC, bundle4, aVar.a(), null);
                            i12 = i22;
                        }
                        c1812w.f14738e = true;
                    } else {
                        intent.addFlags(32768);
                        p215k2.x xVar = new p215k2.x(c1812w.f14734a);
                        xVar.d(intent);
                        xVar.f();
                        Activity activity = c1812w.f14737d;
                        if (activity != null) {
                            activity.finish();
                            activity.overridePendingTransition(0, 0);
                        }
                    }
                    return true;
                }
                String message = "Could not find destination " + strA + " in the navigation graph, ignoring the deep link from " + intent;
                kotlin.jvm.internal.l.g(message, "message");
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0041 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x0043  */
    /* JADX WARN: Code duplicated, block: B:29:0x0066  */
    /* JADX WARN: Code duplicated, block: B:31:0x006c  */
    /* JADX WARN: Code duplicated, block: B:33:0x0078  */
    /* JADX WARN: Code duplicated, block: B:35:0x0092  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b9  */
    /* JADX WARN: Instruction removed from duplicated block: B:33:0x0078, please report this as an issue */
    public final void e(int i10, Bundle bundle, L l, S.a aVar) {
        int i11;
        Bundle bundleA;
        G gC;
        R4.e eVar;
        String strA;
        int i12;
        R4.m mVar = this.f14735b;
        G g10 = mVar.f16894f.isEmpty() ? mVar.f16891c : mVar.f16894f.last().f14721b;
        if (g10 == null) {
            throw new IllegalStateException("No current destination found. Ensure a navigation graph has been set for NavController " + this + '.');
        }
        C1807q c1807qF = g10.f(i10);
        if (c1807qF != null) {
            if (l == null) {
                l = c1807qF.f14714b;
            }
            Bundle bundle2 = c1807qF.f14715c;
            i11 = c1807qF.f14713a;
            if (bundle2 != null) {
                bundleA = p352r2.c.a((Pair[]) Arrays.copyOf(new Pair[0], 0));
                bundleA.putAll(bundle2);
            }
            if (bundle != null) {
                if (bundleA == null) {
                    bundleA = p352r2.c.a((Pair[]) Arrays.copyOf(new Pair[0], 0));
                }
                bundleA.putAll(bundle);
            }
            if (i11 != 0 && l != null && (i12 = l.f14651c) != -1) {
                if (i12 != -1) {
                    g(i12, l.f14652d);
                    return;
                }
                return;
            }
            if (i11 != 0) {
                throw new IllegalArgumentException("Destination id == 0 can only be used in conjunction with a valid navOptions.popUpTo");
            }
            gC = mVar.c(i11, null);
            if (gC == null) {
                mVar.k(gC, bundleA, l, aVar);
                return;
            }
            int i13 = G.f14631f;
            eVar = this.f14736c;
            strA = G.a.a(eVar, i11);
            if (c1807qF == null) {
                throw new IllegalArgumentException("Navigation action/destination " + strA + " cannot be found from the current destination " + g10);
            }
            StringBuilder sbH = C1151a.h("Navigation destination ", strA, " referenced from action ");
            sbH.append(G.a.a(eVar, i10));
            sbH.append(" cannot be found from the current destination ");
            sbH.append(g10);
            throw new IllegalArgumentException(sbH.toString().toString());
        }
        i11 = i10;
        bundleA = null;
        if (bundle != null) {
            if (bundleA == null) {
                bundleA = p352r2.c.a((Pair[]) Arrays.copyOf(new Pair[0], 0));
            }
            bundleA.putAll(bundle);
        }
        if (i11 != 0) {
        }
        if (i11 != 0) {
            throw new IllegalArgumentException("Destination id == 0 can only be used in conjunction with a valid navOptions.popUpTo");
        }
        gC = mVar.c(i11, null);
        if (gC == null) {
            mVar.k(gC, bundleA, l, aVar);
            return;
        }
        int i14 = G.f14631f;
        eVar = this.f14736c;
        strA = G.a.a(eVar, i11);
        if (c1807qF == null) {
            throw new IllegalArgumentException("Navigation action/destination " + strA + " cannot be found from the current destination " + g10);
        }
        StringBuilder sbH2 = C1151a.h("Navigation destination ", strA, " referenced from action ");
        sbH2.append(G.a.a(eVar, i10));
        sbH2.append(" cannot be found from the current destination ");
        sbH2.append(g10);
        throw new IllegalArgumentException(sbH2.toString().toString());
    }

    public final boolean f() {
        Bundle bundleD;
        Intent intent;
        int i10 = 2;
        int iB = b();
        int i11 = 0;
        R4.m mVar = this.f14735b;
        if (iB != 1) {
            if (mVar.f16894f.isEmpty()) {
                return false;
            }
            G gF = mVar.f();
            kotlin.jvm.internal.l.d(gF);
            return mVar.l(gF.f14633b.f16919e, true);
        }
        Activity activity = this.f14737d;
        Bundle extras = (activity == null || (intent = activity.getIntent()) == null) ? null : intent.getExtras();
        if ((extras != null ? extras.getIntArray("android-support-nav:controller:deepLinkIds") : null) == null) {
            G gF2 = mVar.f();
            kotlin.jvm.internal.l.d(gF2);
            int i12 = gF2.f14633b.f16919e;
            for (H h3 = gF2.f14634c; h3 != null; h3 = h3.f14634c) {
                int i13 = h3.f14644g.f16926c;
                R4.o oVar = h3.f14633b;
                if (i13 != i12) {
                    Bundle bundleA = p352r2.c.a((Pair[]) Arrays.copyOf(new Pair[0], 0));
                    if (activity != null && activity.getIntent() != null && activity.getIntent().getData() != null) {
                        Intent intent2 = activity.getIntent();
                        kotlin.jvm.internal.l.f(intent2, "getIntent(...)");
                        bundleA.putParcelable("android-support-nav:controller:deepLinkIntent", intent2);
                        H hI = mVar.i();
                        Intent intent3 = activity.getIntent();
                        kotlin.jvm.internal.l.f(intent3, "getIntent(...)");
                        G.b bVarA = hI.A(new Ei.S(intent3.getData(), intent3.getAction(), intent3.getType(), i10), hI);
                        if ((bVarA != null ? bVarA.f14638b : null) != null && (bundleD = bVarA.f14637a.d(bVarA.f14638b)) != null) {
                            bundleA.putAll(bundleD);
                        }
                    }
                    F f10 = new F(this);
                    int i14 = oVar.f16919e;
                    ArrayList arrayList = f10.f14628e;
                    arrayList.clear();
                    arrayList.add(new F.a(i14, null));
                    if (f10.f14627d != null) {
                        f10.c();
                    }
                    f10.f14626c.putExtra("android-support-nav:controller:deepLinkExtras", bundleA);
                    f10.a().f();
                    if (activity != null) {
                        activity.finish();
                    }
                    return true;
                }
                i12 = oVar.f16919e;
            }
        } else if (this.f14738e) {
            kotlin.jvm.internal.l.d(activity);
            Intent intent4 = activity.getIntent();
            Bundle extras2 = intent4.getExtras();
            kotlin.jvm.internal.l.d(extras2);
            int[] intArray = extras2.getIntArray("android-support-nav:controller:deepLinkIds");
            kotlin.jvm.internal.l.d(intArray);
            ArrayList arrayListO0 = p042bi.n.o0(intArray);
            ArrayList parcelableArrayList = extras2.getParcelableArrayList("android-support-nav:controller:deepLinkArgs");
            if (arrayListO0.size() >= 2) {
                int iIntValue = ((Number) p042bi.s.M(arrayListO0)).intValue();
                if (parcelableArrayList != null) {
                }
                G gD = R4.m.d(iIntValue, mVar.g(), null, false);
                if (gD instanceof H) {
                    int i15 = H.f14643h;
                    iIntValue = H.a.a((H) gD).f14633b.f16919e;
                }
                G gF3 = mVar.f();
                if (gF3 != null && iIntValue == gF3.f14633b.f16919e) {
                    F f11 = new F(this);
                    Bundle bundleA2 = p352r2.c.a((Pair[]) Arrays.copyOf(new Pair[0], 0));
                    bundleA2.putParcelable("android-support-nav:controller:deepLinkIntent", intent4);
                    Bundle bundle = extras2.getBundle("android-support-nav:controller:deepLinkExtras");
                    if (bundle != null) {
                        bundleA2.putAll(bundle);
                    }
                    f11.f14626c.putExtra("android-support-nav:controller:deepLinkExtras", bundleA2);
                    for (Object obj : arrayListO0) {
                        int i16 = i11 + 1;
                        if (i11 < 0) {
                            p042bi.o.z();
                            throw null;
                        }
                        f11.f14628e.add(new F.a(((Number) obj).intValue(), parcelableArrayList != null ? (Bundle) parcelableArrayList.get(i11) : null));
                        if (f11.f14627d != null) {
                            f11.c();
                        }
                        i11 = i16;
                    }
                    f11.a().f();
                    activity.finish();
                    return true;
                }
            }
        }
        return false;
    }

    public final void g(int i10, boolean z10) {
        this.f14735b.l(i10, z10);
    }

    public final void h(b listener) {
        kotlin.jvm.internal.l.g(listener, "listener");
        R4.m mVar = this.f14735b;
        mVar.getClass();
        mVar.f16903p.remove(listener);
    }
}
