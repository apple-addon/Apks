package p298O4;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import bi.C10073l;
import bi.C10083v;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.C19981l;
import p128Fj.C1467p;
import p128Fj.C1471t;
import p150H.C1787a;
import p170I.C2089Y0;
import p170I.C2091Z0;
import p361R4.C5008e;
import p361R4.C5019p;
import p725k2.C19664x;

/* JADX INFO: renamed from: O4.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4349F {

    /* JADX INFO: renamed from: a */
    public final Context f14811a;

    /* JADX INFO: renamed from: b */
    public final C5008e f14812b;

    /* JADX INFO: renamed from: c */
    public final Intent f14813c;

    /* JADX INFO: renamed from: d */
    public final C4351H f14814d;

    /* JADX INFO: renamed from: e */
    public final ArrayList f14815e;

    /* JADX INFO: renamed from: O4.F$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final int f14816a;

        /* JADX INFO: renamed from: b */
        public final Bundle f14817b;

        public a(int i10, Bundle bundle) {
            this.f14816a = i10;
            this.f14817b = bundle;
        }
    }

    public C4349F(C4390w navController) {
        Intent launchIntentForPackage;
        C19981l.m26525g(navController, "navController");
        Context context = navController.f14922a;
        this.f14811a = context;
        this.f14812b = new C5008e(context);
        Activity activity = (Activity) C1471t.m2513E(C1471t.m2517I(C1467p.m2508x(new C2089Y0(1), context), new C2091Z0(1)));
        if (activity != null) {
            launchIntentForPackage = new Intent(context, activity.getClass());
        } else {
            launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
            if (launchIntentForPackage == null) {
                launchIntentForPackage = new Intent();
            }
        }
        launchIntentForPackage.addFlags(268468224);
        this.f14813c = launchIntentForPackage;
        this.f14815e = new ArrayList();
        this.f14814d = navController.f14923b.m7308g();
    }

    /* JADX INFO: renamed from: a */
    public final C19664x m6659a() {
        C4351H c4351h = this.f14814d;
        if (c4351h == null) {
            throw new IllegalStateException("You must call setGraph() before constructing the deep link");
        }
        ArrayList arrayList = this.f14815e;
        if (arrayList.isEmpty()) {
            throw new IllegalStateException("You must call setDestination() or addDestination() before constructing the deep link");
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>();
        Iterator it = arrayList.iterator();
        C4350G c4350g = null;
        while (true) {
            int i10 = 0;
            if (!it.hasNext()) {
                int[] iArrM14425L0 = C10083v.m14425L0(arrayList2);
                Intent intent = this.f14813c;
                intent.putExtra("android-support-nav:controller:deepLinkIds", iArrM14425L0);
                intent.putParcelableArrayListExtra("android-support-nav:controller:deepLinkArgs", arrayList3);
                C19664x c19664x = new C19664x(this.f14811a);
                c19664x.m26245d(new Intent(intent));
                ArrayList<Intent> arrayList4 = c19664x.f63441a;
                int size = arrayList4.size();
                while (i10 < size) {
                    Intent intent2 = arrayList4.get(i10);
                    if (intent2 != null) {
                        intent2.putExtra("android-support-nav:controller:deepLinkIntent", intent);
                    }
                    i10++;
                }
                return c19664x;
            }
            a aVar = (a) it.next();
            int i11 = aVar.f14816a;
            C4350G c4350gM6660b = m6660b(i11);
            if (c4350gM6660b == null) {
                int i12 = C4350G.f14818f;
                throw new IllegalArgumentException("Navigation destination " + C4350G.a.m6668a(this.f14812b, i11) + " cannot be found in the navigation graph " + c4351h);
            }
            int[] iArrM6663e = c4350gM6660b.m6663e(c4350g);
            int length = iArrM6663e.length;
            while (i10 < length) {
                arrayList2.add(Integer.valueOf(iArrM6663e[i10]));
                arrayList3.add(aVar.f14817b);
                i10++;
            }
            c4350g = c4350gM6660b;
        }
    }

    /* JADX INFO: renamed from: b */
    public final C4350G m6660b(int i10) {
        C10073l c10073l = new C10073l();
        C4351H c4351h = this.f14814d;
        C19981l.m26522d(c4351h);
        c10073l.addLast(c4351h);
        while (!c10073l.isEmpty()) {
            C4350G c4350g = (C4350G) c10073l.removeFirst();
            if (c4350g.f14820b.f17135e == i10) {
                return c4350g;
            }
            if (c4350g instanceof C4351H) {
                Iterator<C4350G> it = ((C4351H) c4350g).iterator();
                while (true) {
                    C5019p c5019p = (C5019p) it;
                    if (c5019p.hasNext()) {
                        c10073l.addLast((C4350G) c5019p.next());
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final void m6661c() {
        Iterator it = this.f14815e.iterator();
        while (it.hasNext()) {
            int i10 = ((a) it.next()).f14816a;
            if (m6660b(i10) == null) {
                int i11 = C4350G.f14818f;
                StringBuilder sbM3022h = C1787a.m3022h("Navigation destination ", C4350G.a.m6668a(this.f14812b, i10), " cannot be found in the navigation graph ");
                sbM3022h.append(this.f14814d);
                throw new IllegalArgumentException(sbM3022h.toString());
            }
        }
    }
}
