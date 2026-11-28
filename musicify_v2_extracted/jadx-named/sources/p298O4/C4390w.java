package p298O4;

import ai.C8535l;
import ai.C8543t;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.lifecycle.AbstractC9187u;
import androidx.navigation.NavControllerViewModel;
import bi.C10073l;
import bi.C10075n;
import bi.C10076o;
import bi.C10080s;
import bi.C10083v;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p056Cc.C0620a;
import p106Ei.C1122S;
import p116F7.C1327j;
import p128Fj.C1467p;
import p150H.C1787a;
import p195J3.C2446B;
import p355Qj.C4901y0;
import p361R4.C5008e;
import p361R4.C5011h;
import p361R4.C5016m;
import p361R4.C5018o;
import p361R4.C5020q;
import p609e.AbstractC18209t;
import p725k2.C19664x;
import p803oi.InterfaceC21233l;
import p843r2.C22902c;

/* JADX INFO: renamed from: O4.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C4390w {

    /* JADX INFO: renamed from: a */
    public final Context f14922a;

    /* JADX INFO: renamed from: b */
    public final C5016m f14923b = new C5016m(this, new C1327j(this, 2));

    /* JADX INFO: renamed from: c */
    public final C5008e f14924c;

    /* JADX INFO: renamed from: d */
    public final Activity f14925d;

    /* JADX INFO: renamed from: e */
    public boolean f14926e;

    /* JADX INFO: renamed from: f */
    public final c f14927f;

    /* JADX INFO: renamed from: g */
    public final boolean f14928g;

    /* JADX INFO: renamed from: h */
    public final C8543t f14929h;

    /* JADX INFO: renamed from: O4.w$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends AbstractC4363U {

        /* JADX INFO: renamed from: g */
        public final AbstractC4361S<? extends C4350G> f14930g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ C4390w f14931h;

        public a(C4390w c4390w, AbstractC4361S<? extends C4350G> navigator) {
            C19981l.m26525g(navigator, "navigator");
            this.f14931h = c4390w;
            this.f14930g = navigator;
        }

        @Override // p298O4.AbstractC4363U
        /* JADX INFO: renamed from: a */
        public final C4386s mo6699a(C4350G c4350g, Bundle bundle) {
            C5016m c5016m = this.f14931h.f14923b;
            c5016m.getClass();
            return C4386s.a.m6715a(c5016m.f17103a.f14924c, c4350g, bundle, c5016m.m7309h(), c5016m.f17117o);
        }

        @Override // p298O4.AbstractC4363U
        /* JADX INFO: renamed from: b */
        public final void mo6700b(C4386s entry) {
            NavControllerViewModel navControllerViewModel;
            C19981l.m26525g(entry, "entry");
            C5016m c5016m = this.f14931h.f14923b;
            c5016m.getClass();
            LinkedHashMap linkedHashMap = c5016m.f17125w;
            boolean zM26521c = C19981l.m26521c(linkedHashMap.get(entry), Boolean.TRUE);
            super.mo6700b(entry);
            Unit unit = Unit.f64582a;
            linkedHashMap.remove(entry);
            C10073l<C4386s> c10073l = c5016m.f17108f;
            boolean zContains = c10073l.contains(entry);
            C4901y0 c4901y0 = c5016m.f17111i;
            if (zContains) {
                if (this.f14889d) {
                    return;
                }
                c5016m.m7320t();
                ArrayList arrayListM14428O0 = C10083v.m14428O0(c10073l);
                C4901y0 c4901y1 = c5016m.f17109g;
                c4901y1.getClass();
                c4901y1.m7131j(null, arrayListM14428O0);
                ArrayList arrayListM7316p = c5016m.m7316p();
                c4901y0.getClass();
                c4901y0.m7131j(null, arrayListM7316p);
                return;
            }
            c5016m.m7319s(entry);
            if (entry.f14915h.f17071j.f31896d.m12827a(AbstractC9187u.b.CREATED)) {
                entry.m6714a(AbstractC9187u.b.DESTROYED);
            }
            boolean zIsEmpty = c10073l.isEmpty();
            String str = entry.f14913f;
            if (!zIsEmpty) {
                Iterator<C4386s> it = c10073l.iterator();
                while (it.hasNext()) {
                    if (C19981l.m26521c(it.next().f14913f, str)) {
                    }
                }
                if (!zM26521c) {
                    navControllerViewModel.clear(str);
                }
            } else if (!zM26521c && (navControllerViewModel = c5016m.f17117o) != null) {
                navControllerViewModel.clear(str);
            }
            c5016m.m7320t();
            ArrayList arrayListM7316p2 = c5016m.m7316p();
            c4901y0.getClass();
            c4901y0.m7131j(null, arrayListM7316p2);
        }

        @Override // p298O4.AbstractC4363U
        /* JADX INFO: renamed from: e */
        public final void mo6703e(C4386s c4386s, boolean z10) {
            C5016m c5016m = this.f14931h.f14923b;
            c5016m.getClass();
            AbstractC4361S abstractC4361SM6697b = c5016m.f17121s.m6697b(c4386s.f14909b.f14819a);
            c5016m.f17125w.put(c4386s, Boolean.valueOf(z10));
            if (!abstractC4361SM6697b.equals(this.f14930g)) {
                Object obj = c5016m.f17122t.get(abstractC4361SM6697b);
                C19981l.m26522d(obj);
                ((a) obj).mo6703e(c4386s, z10);
                return;
            }
            C5011h c5011h = c5016m.f17124v;
            if (c5011h != null) {
                c5011h.invoke(c4386s);
                super.mo6703e(c4386s, z10);
                Unit unit = Unit.f64582a;
                return;
            }
            C10073l<C4386s> c10073l = c5016m.f17108f;
            int iIndexOf = c10073l.indexOf(c4386s);
            if (iIndexOf < 0) {
                String message = "Ignoring pop of " + c4386s + " as it was not found on the current back stack";
                C19981l.m26525g(message, "message");
                return;
            }
            int i10 = iIndexOf + 1;
            if (i10 != c10073l.f36811c) {
                c5016m.m7314m(c10073l.get(i10).f14909b.f14820b.f17135e, true, false);
            }
            C5016m.m7302o(c5016m, c4386s);
            super.mo6703e(c4386s, z10);
            Unit unit2 = Unit.f64582a;
            c5016m.f17104b.invoke();
            c5016m.m7304b();
        }

        @Override // p298O4.AbstractC4363U
        /* JADX INFO: renamed from: g */
        public final void mo6705g(C4386s c4386s) {
            super.mo6705g(c4386s);
            C5016m c5016m = this.f14931h.f14923b;
            c5016m.getClass();
            if (!c5016m.f17108f.contains(c4386s)) {
                throw new IllegalStateException("Cannot transition entry that is not in the back stack");
            }
            c4386s.m6714a(AbstractC9187u.b.STARTED);
        }

        @Override // p298O4.AbstractC4363U
        /* JADX INFO: renamed from: h */
        public final void mo6706h(C4386s backStackEntry) {
            C19981l.m26525g(backStackEntry, "backStackEntry");
            C5016m c5016m = this.f14931h.f14923b;
            c5016m.getClass();
            AbstractC4361S abstractC4361SM6697b = c5016m.f17121s.m6697b(backStackEntry.f14909b.f14819a);
            if (!abstractC4361SM6697b.equals(this.f14930g)) {
                Object obj = c5016m.f17122t.get(abstractC4361SM6697b);
                if (obj == null) {
                    throw new IllegalStateException(C2446B.m3847a(new StringBuilder("NavigatorBackStack for "), backStackEntry.f14909b.f14819a, " should already be created").toString());
                }
                ((a) obj).mo6706h(backStackEntry);
                return;
            }
            InterfaceC21233l<? super C4386s, Unit> interfaceC21233l = c5016m.f17123u;
            if (interfaceC21233l != null) {
                interfaceC21233l.invoke(backStackEntry);
                super.mo6706h(backStackEntry);
                return;
            }
            String message = "Ignoring add of destination " + backStackEntry.f14909b + " outside of the call to navigate(). ";
            C19981l.m26525g(message, "message");
        }

        /* JADX INFO: renamed from: j */
        public final void m6724j(C4386s backStackEntry) {
            C19981l.m26525g(backStackEntry, "backStackEntry");
            super.mo6706h(backStackEntry);
        }
    }

    /* JADX INFO: renamed from: O4.w$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo5659a(C4390w c4390w, C4350G c4350g, Bundle bundle);
    }

    /* JADX INFO: renamed from: O4.w$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC18209t {
        public c() {
            super(false);
        }

        @Override // p609e.AbstractC18209t
        /* JADX INFO: renamed from: b */
        public final void mo6725b() {
            C5016m c5016m = C4390w.this.f14923b;
            if (c5016m.f17108f.isEmpty()) {
                return;
            }
            C4350G c4350gM7307f = c5016m.m7307f();
            C19981l.m26522d(c4350gM7307f);
            c5016m.m7313l(c4350gM7307f.f14820b.f17135e, true);
        }
    }

    public C4390w(Context context) {
        this.f14922a = context;
        this.f14924c = new C5008e(context);
        for (Object obj : C1467p.m2508x(new C0620a(3), context)) {
            if (((Context) obj) instanceof Activity) {
                this.f14925d = (Activity) obj;
                this.f14927f = new c();
                this.f14928g = true;
                C4362T c4362t = this.f14923b.f17121s;
                c4362t.m6696a(new C4352I(c4362t));
                this.f14923b.f17121s.m6696a(new C4369b(this.f14922a));
                this.f14929h = C8535l.m11031b(new C4388u(this, 0));
            }
        }
        obj = null;
        this.f14925d = (Activity) obj;
        this.f14927f = new c();
        this.f14928g = true;
        C4362T c4362t2 = this.f14923b.f17121s;
        c4362t2.m6696a(new C4352I(c4362t2));
        this.f14923b.f17121s.m6696a(new C4369b(this.f14922a));
        this.f14929h = C8535l.m11031b(new C4388u(this, 0));
    }

    /* JADX INFO: renamed from: a */
    public final void m6716a(b listener) {
        C19981l.m26525g(listener, "listener");
        C5016m c5016m = this.f14923b;
        c5016m.getClass();
        c5016m.f17118p.add(listener);
        C10073l<C4386s> c10073l = c5016m.f17108f;
        if (c10073l.isEmpty()) {
            return;
        }
        C4386s c4386sLast = c10073l.last();
        listener.mo5659a(c5016m.f17103a, c4386sLast.f14909b, c4386sLast.f14915h.m7299a());
    }

    /* JADX INFO: renamed from: b */
    public final int m6717b() {
        C10073l<C4386s> c10073l = this.f14923b.f17108f;
        int i10 = 0;
        if (c10073l != null && c10073l.isEmpty()) {
            return 0;
        }
        Iterator<C4386s> it = c10073l.iterator();
        while (it.hasNext()) {
            if (!(it.next().f14909b instanceof C4351H) && (i10 = i10 + 1) < 0) {
                C10076o.m14395y();
                throw null;
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: c */
    public final C4354K m6718c() {
        return (C4354K) this.f14929h.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public final boolean m6719d(Intent intent) {
        int[] intArray;
        C4351H c4351hM7310i;
        C4350G.b bVarM6671A;
        int[] iArr;
        String strM6668a;
        C4350G c4350gM6673y;
        int[] iArr2;
        String str;
        C5008e c5008e;
        C4351H c4351h;
        Bundle bundle;
        C4350G c4350gM6673y2;
        C4351H c4351h2;
        C4390w c4390w = this;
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
            Bundle bundleM29230a = C22902c.m29230a((Pair[]) Arrays.copyOf(new Pair[0], 0));
            Bundle bundle2 = extras != null ? extras.getBundle("android-support-nav:controller:deepLinkExtras") : null;
            if (bundle2 != null) {
                bundleM29230a.putAll(bundle2);
            }
            C5016m c5016m = c4390w.f14923b;
            if ((intArray == null || intArray.length == 0) && (bVarM6671A = (c4351hM7310i = c5016m.m7310i()).m6671A(new C1122S(intent.getData(), intent.getAction(), intent.getType(), 2), c4351hM7310i)) != null) {
                C4350G c4350g = bVarM6671A.f14824a;
                int[] iArrM6663e = c4350g.m6663e(null);
                Bundle bundleM6662d = c4350g.m6662d(bVarM6671A.f14825b);
                if (bundleM6662d != null) {
                    bundleM29230a.putAll(bundleM6662d);
                }
                iArr = iArrM6663e;
                parcelableArrayList = null;
            } else {
                iArr = intArray;
            }
            if (iArr != null && iArr.length != 0) {
                c5016m.getClass();
                C4351H c4351h3 = c5016m.f17105c;
                int length = iArr.length;
                int i13 = 0;
                while (true) {
                    if (i13 >= length) {
                        strM6668a = null;
                        break;
                    }
                    int i14 = iArr[i13];
                    if (i13 == 0) {
                        C4351H c4351h4 = c5016m.f17105c;
                        C19981l.m26522d(c4351h4);
                        c4350gM6673y2 = c4351h4.f14820b.f17135e == i14 ? c5016m.f17105c : null;
                    } else {
                        C19981l.m26522d(c4351h3);
                        c4350gM6673y2 = c4351h3.m6673y(i14);
                    }
                    if (c4350gM6673y2 == null) {
                        int i15 = C4350G.f14818f;
                        strM6668a = C4350G.a.m6668a(c5016m.f17103a.f14924c, i14);
                        break;
                    }
                    if (i13 != iArr.length - 1 && (c4350gM6673y2 instanceof C4351H)) {
                        while (true) {
                            c4351h2 = (C4351H) c4350gM6673y2;
                            C19981l.m26522d(c4351h2);
                            C5020q c5020q = c4351h2.f14831g;
                            if (!(c4351h2.m6673y(c5020q.f17142c) instanceof C4351H)) {
                                break;
                            }
                            c4350gM6673y2 = c4351h2.m6673y(c5020q.f17142c);
                        }
                        c4351h3 = c4351h2;
                    }
                    i13++;
                }
                if (strM6668a == null) {
                    bundleM29230a.putParcelable("android-support-nav:controller:deepLinkIntent", intent);
                    int length2 = iArr.length;
                    Bundle[] bundleArr = new Bundle[length2];
                    for (int i16 = 0; i16 < length2; i16++) {
                        Bundle bundleM29230a2 = C22902c.m29230a((Pair[]) Arrays.copyOf(new Pair[0], 0));
                        bundleM29230a2.putAll(bundleM29230a);
                        if (parcelableArrayList != null && (bundle = (Bundle) parcelableArrayList.get(i16)) != null) {
                            bundleM29230a2.putAll(bundle);
                        }
                        bundleArr[i16] = bundleM29230a2;
                    }
                    int flags = intent.getFlags();
                    int i17 = 268435456 & flags;
                    if (i17 == 0 || (flags & 32768) != 0) {
                        boolean z10 = i17 != 0;
                        String str2 = "Deep Linking failed: destination ";
                        C5008e c5008e2 = c4390w.f14924c;
                        if (!z10) {
                            C4351H c4351h5 = c5016m.f17105c;
                            int length3 = iArr.length;
                            int i18 = 0;
                            while (i18 < length3) {
                                int i19 = iArr[i18];
                                Bundle bundle3 = bundleArr[i18];
                                if (i18 == 0) {
                                    c4350gM6673y = c5016m.f17105c;
                                } else {
                                    C19981l.m26522d(c4351h5);
                                    c4350gM6673y = c4351h5.m6673y(i19);
                                }
                                if (c4350gM6673y == null) {
                                    int i20 = C4350G.f14818f;
                                    throw new IllegalStateException(str2 + C4350G.a.m6668a(c5008e2, i19) + " cannot be found in graph " + c4351h5);
                                }
                                if (i18 == iArr.length - i11) {
                                    C4351H c4351h6 = c5016m.f17105c;
                                    C19981l.m26522d(c4351h6);
                                    iArr2 = iArr;
                                    str = str2;
                                    c5008e = c5008e2;
                                    c5016m.m7312k(c4350gM6673y, bundle3, new C4355L(false, false, c4351h6.f14820b.f17135e, true, false, 0, 0, -1, -1), null);
                                } else if (c4350gM6673y instanceof C4351H) {
                                    while (true) {
                                        c4351h = (C4351H) c4350gM6673y;
                                        C19981l.m26522d(c4351h);
                                        C5020q c5020q2 = c4351h.f14831g;
                                        if (!(c4351h.m6673y(c5020q2.f17142c) instanceof C4351H)) {
                                            break;
                                        }
                                        c4350gM6673y = c4351h.m6673y(c5020q2.f17142c);
                                    }
                                    iArr2 = iArr;
                                    str = str2;
                                    c5008e = c5008e2;
                                    c4351h5 = c4351h;
                                } else {
                                    iArr2 = iArr;
                                    str = str2;
                                    c5008e = c5008e2;
                                }
                                i18++;
                                c4390w = this;
                                str2 = str;
                                i11 = i11;
                                length3 = length3;
                                bundleArr = bundleArr;
                                iArr = iArr2;
                                c5008e2 = c5008e;
                            }
                            boolean z11 = i11;
                            c4390w.f14926e = z11;
                            return z11;
                        }
                        if (!c5016m.f17108f.isEmpty()) {
                            C4351H c4351h7 = c5016m.f17105c;
                            C19981l.m26522d(c4351h7);
                            c5016m.m7314m(c4351h7.f14820b.f17135e, true, false);
                        }
                        while (i12 < iArr.length) {
                            int i21 = iArr[i12];
                            int i22 = i12 + 1;
                            Bundle bundle4 = bundleArr[i12];
                            C4350G c4350gM7305c = c5016m.m7305c(i21, null);
                            if (c4350gM7305c == null) {
                                int i23 = C4350G.f14818f;
                                StringBuilder sbM3022h = C1787a.m3022h("Deep Linking failed: destination ", C4350G.a.m6668a(c5008e2, i21), " cannot be found from the current destination ");
                                sbM3022h.append(c5016m.m7307f());
                                throw new IllegalStateException(sbM3022h.toString());
                            }
                            C4389v c4389v = new C4389v(c4350gM7305c, i10, c4390w);
                            C4356M c4356m = new C4356M();
                            c4389v.invoke(c4356m);
                            boolean z12 = c4356m.f14855b;
                            C4355L.a aVar = c4356m.f14854a;
                            aVar.f14845a = z12;
                            aVar.f14846b = c4356m.f14856c;
                            int i24 = c4356m.f14857d;
                            boolean z13 = c4356m.f14858e;
                            aVar.f14847c = i24;
                            aVar.f14848d = false;
                            aVar.f14849e = z13;
                            c5016m.m7312k(c4350gM7305c, bundle4, aVar.m6679a(), null);
                            i12 = i22;
                        }
                        c4390w.f14926e = true;
                    } else {
                        intent.addFlags(32768);
                        C19664x c19664x = new C19664x(c4390w.f14922a);
                        c19664x.m26245d(intent);
                        c19664x.m26247f();
                        Activity activity = c4390w.f14925d;
                        if (activity != null) {
                            activity.finish();
                            activity.overridePendingTransition(0, 0);
                        }
                    }
                    return true;
                }
                String message = "Could not find destination " + strM6668a + " in the navigation graph, ignoring the deep link from " + intent;
                C19981l.m26525g(message, "message");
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
    /* JADX INFO: renamed from: e */
    public final void m6720e(int i10, Bundle bundle, C4355L c4355l, AbstractC4361S.a aVar) {
        int i11;
        Bundle bundleM29230a;
        C4350G c4350gM7305c;
        C5008e c5008e;
        String strM6668a;
        int i12;
        C5016m c5016m = this.f14923b;
        C4350G c4350g = c5016m.f17108f.isEmpty() ? c5016m.f17105c : c5016m.f17108f.last().f14909b;
        if (c4350g == null) {
            throw new IllegalStateException("No current destination found. Ensure a navigation graph has been set for NavController " + this + '.');
        }
        C4384q c4384qM6664f = c4350g.m6664f(i10);
        if (c4384qM6664f != null) {
            if (c4355l == null) {
                c4355l = c4384qM6664f.f14902b;
            }
            Bundle bundle2 = c4384qM6664f.f14903c;
            i11 = c4384qM6664f.f14901a;
            if (bundle2 != null) {
                bundleM29230a = C22902c.m29230a((Pair[]) Arrays.copyOf(new Pair[0], 0));
                bundleM29230a.putAll(bundle2);
            }
            if (bundle != null) {
                if (bundleM29230a == null) {
                    bundleM29230a = C22902c.m29230a((Pair[]) Arrays.copyOf(new Pair[0], 0));
                }
                bundleM29230a.putAll(bundle);
            }
            if (i11 != 0 && c4355l != null && (i12 = c4355l.f14838c) != -1) {
                if (i12 != -1) {
                    m6722g(i12, c4355l.f14839d);
                    return;
                }
                return;
            }
            if (i11 != 0) {
                throw new IllegalArgumentException("Destination id == 0 can only be used in conjunction with a valid navOptions.popUpTo");
            }
            c4350gM7305c = c5016m.m7305c(i11, null);
            if (c4350gM7305c == null) {
                c5016m.m7312k(c4350gM7305c, bundleM29230a, c4355l, aVar);
                return;
            }
            int i13 = C4350G.f14818f;
            c5008e = this.f14924c;
            strM6668a = C4350G.a.m6668a(c5008e, i11);
            if (c4384qM6664f == null) {
                throw new IllegalArgumentException("Navigation action/destination " + strM6668a + " cannot be found from the current destination " + c4350g);
            }
            StringBuilder sbM3022h = C1787a.m3022h("Navigation destination ", strM6668a, " referenced from action ");
            sbM3022h.append(C4350G.a.m6668a(c5008e, i10));
            sbM3022h.append(" cannot be found from the current destination ");
            sbM3022h.append(c4350g);
            throw new IllegalArgumentException(sbM3022h.toString().toString());
        }
        i11 = i10;
        bundleM29230a = null;
        if (bundle != null) {
            if (bundleM29230a == null) {
                bundleM29230a = C22902c.m29230a((Pair[]) Arrays.copyOf(new Pair[0], 0));
            }
            bundleM29230a.putAll(bundle);
        }
        if (i11 != 0) {
        }
        if (i11 != 0) {
            throw new IllegalArgumentException("Destination id == 0 can only be used in conjunction with a valid navOptions.popUpTo");
        }
        c4350gM7305c = c5016m.m7305c(i11, null);
        if (c4350gM7305c == null) {
            c5016m.m7312k(c4350gM7305c, bundleM29230a, c4355l, aVar);
            return;
        }
        int i14 = C4350G.f14818f;
        c5008e = this.f14924c;
        strM6668a = C4350G.a.m6668a(c5008e, i11);
        if (c4384qM6664f == null) {
            throw new IllegalArgumentException("Navigation action/destination " + strM6668a + " cannot be found from the current destination " + c4350g);
        }
        StringBuilder sbM3022h2 = C1787a.m3022h("Navigation destination ", strM6668a, " referenced from action ");
        sbM3022h2.append(C4350G.a.m6668a(c5008e, i10));
        sbM3022h2.append(" cannot be found from the current destination ");
        sbM3022h2.append(c4350g);
        throw new IllegalArgumentException(sbM3022h2.toString().toString());
    }

    /* JADX INFO: renamed from: f */
    public final boolean m6721f() {
        Bundle bundleM6662d;
        Intent intent;
        int i10 = 2;
        int iM6717b = m6717b();
        int i11 = 0;
        C5016m c5016m = this.f14923b;
        if (iM6717b != 1) {
            if (c5016m.f17108f.isEmpty()) {
                return false;
            }
            C4350G c4350gM7307f = c5016m.m7307f();
            C19981l.m26522d(c4350gM7307f);
            return c5016m.m7313l(c4350gM7307f.f14820b.f17135e, true);
        }
        Activity activity = this.f14925d;
        Bundle extras = (activity == null || (intent = activity.getIntent()) == null) ? null : intent.getExtras();
        if ((extras != null ? extras.getIntArray("android-support-nav:controller:deepLinkIds") : null) == null) {
            C4350G c4350gM7307f2 = c5016m.m7307f();
            C19981l.m26522d(c4350gM7307f2);
            int i12 = c4350gM7307f2.f14820b.f17135e;
            for (C4351H c4351h = c4350gM7307f2.f14821c; c4351h != null; c4351h = c4351h.f14821c) {
                int i13 = c4351h.f14831g.f17142c;
                C5018o c5018o = c4351h.f14820b;
                if (i13 != i12) {
                    Bundle bundleM29230a = C22902c.m29230a((Pair[]) Arrays.copyOf(new Pair[0], 0));
                    if (activity != null && activity.getIntent() != null && activity.getIntent().getData() != null) {
                        Intent intent2 = activity.getIntent();
                        C19981l.m26524f(intent2, "getIntent(...)");
                        bundleM29230a.putParcelable("android-support-nav:controller:deepLinkIntent", intent2);
                        C4351H c4351hM7310i = c5016m.m7310i();
                        Intent intent3 = activity.getIntent();
                        C19981l.m26524f(intent3, "getIntent(...)");
                        C4350G.b bVarM6671A = c4351hM7310i.m6671A(new C1122S(intent3.getData(), intent3.getAction(), intent3.getType(), i10), c4351hM7310i);
                        if ((bVarM6671A != null ? bVarM6671A.f14825b : null) != null && (bundleM6662d = bVarM6671A.f14824a.m6662d(bVarM6671A.f14825b)) != null) {
                            bundleM29230a.putAll(bundleM6662d);
                        }
                    }
                    C4349F c4349f = new C4349F(this);
                    int i14 = c5018o.f17135e;
                    ArrayList arrayList = c4349f.f14815e;
                    arrayList.clear();
                    arrayList.add(new C4349F.a(i14, null));
                    if (c4349f.f14814d != null) {
                        c4349f.m6661c();
                    }
                    c4349f.f14813c.putExtra("android-support-nav:controller:deepLinkExtras", bundleM29230a);
                    c4349f.m6659a().m26247f();
                    if (activity != null) {
                        activity.finish();
                    }
                    return true;
                }
                i12 = c5018o.f17135e;
            }
        } else if (this.f14926e) {
            C19981l.m26522d(activity);
            Intent intent4 = activity.getIntent();
            Bundle extras2 = intent4.getExtras();
            C19981l.m26522d(extras2);
            int[] intArray = extras2.getIntArray("android-support-nav:controller:deepLinkIds");
            C19981l.m26522d(intArray);
            ArrayList arrayListM14381o0 = C10075n.m14381o0(intArray);
            ArrayList parcelableArrayList = extras2.getParcelableArrayList("android-support-nav:controller:deepLinkArgs");
            if (arrayListM14381o0.size() >= 2) {
                int iIntValue = ((Number) C10080s.m14409M(arrayListM14381o0)).intValue();
                if (parcelableArrayList != null) {
                }
                C4350G c4350gM7301d = C5016m.m7301d(iIntValue, c5016m.m7308g(), null, false);
                if (c4350gM7301d instanceof C4351H) {
                    int i15 = C4351H.f14830h;
                    iIntValue = C4351H.a.m6674a((C4351H) c4350gM7301d).f14820b.f17135e;
                }
                C4350G c4350gM7307f3 = c5016m.m7307f();
                if (c4350gM7307f3 != null && iIntValue == c4350gM7307f3.f14820b.f17135e) {
                    C4349F c4349f2 = new C4349F(this);
                    Bundle bundleM29230a2 = C22902c.m29230a((Pair[]) Arrays.copyOf(new Pair[0], 0));
                    bundleM29230a2.putParcelable("android-support-nav:controller:deepLinkIntent", intent4);
                    Bundle bundle = extras2.getBundle("android-support-nav:controller:deepLinkExtras");
                    if (bundle != null) {
                        bundleM29230a2.putAll(bundle);
                    }
                    c4349f2.f14813c.putExtra("android-support-nav:controller:deepLinkExtras", bundleM29230a2);
                    for (Object obj : arrayListM14381o0) {
                        int i16 = i11 + 1;
                        if (i11 < 0) {
                            C10076o.m14396z();
                            throw null;
                        }
                        c4349f2.f14815e.add(new C4349F.a(((Number) obj).intValue(), parcelableArrayList != null ? (Bundle) parcelableArrayList.get(i11) : null));
                        if (c4349f2.f14814d != null) {
                            c4349f2.m6661c();
                        }
                        i11 = i16;
                    }
                    c4349f2.m6659a().m26247f();
                    activity.finish();
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    public final void m6722g(int i10, boolean z10) {
        this.f14923b.m7313l(i10, z10);
    }

    /* JADX INFO: renamed from: h */
    public final void m6723h(b listener) {
        C19981l.m26525g(listener, "listener");
        C5016m c5016m = this.f14923b;
        c5016m.getClass();
        c5016m.f17118p.remove(listener);
    }
}
