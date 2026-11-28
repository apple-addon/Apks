package O4;

import H.C1151a;
import I.Y0;
import I.Z0;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import p042bi.C3148l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f14624a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final R4.e f14625b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Intent f14626c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final H f14627d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f14628e;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f14629a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Bundle f14630b;

        public a(int i10, Bundle bundle) {
            this.f14629a = i10;
            this.f14630b = bundle;
        }
    }

    public F(C1812w navController) {
        Intent launchIntentForPackage;
        kotlin.jvm.internal.l.g(navController, "navController");
        Context context = navController.f14734a;
        this.f14624a = context;
        this.f14625b = new R4.e(context);
        Activity activity = (Activity) Fj.t.E(Fj.t.I(Fj.p.x(new Y0(1), context), new Z0(1)));
        if (activity != null) {
            launchIntentForPackage = new Intent(context, activity.getClass());
        } else {
            launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
            if (launchIntentForPackage == null) {
                launchIntentForPackage = new Intent();
            }
        }
        launchIntentForPackage.addFlags(268468224);
        this.f14626c = launchIntentForPackage;
        this.f14628e = new ArrayList();
        this.f14627d = navController.f14735b.g();
    }

    public final p215k2.x a() {
        H h3 = this.f14627d;
        if (h3 == null) {
            throw new IllegalStateException("You must call setGraph() before constructing the deep link");
        }
        ArrayList arrayList = this.f14628e;
        if (arrayList.isEmpty()) {
            throw new IllegalStateException("You must call setDestination() or addDestination() before constructing the deep link");
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>();
        Iterator it = arrayList.iterator();
        G g10 = null;
        while (true) {
            int i10 = 0;
            if (!it.hasNext()) {
                int[] iArrL0 = p042bi.v.L0(arrayList2);
                Intent intent = this.f14626c;
                intent.putExtra("android-support-nav:controller:deepLinkIds", iArrL0);
                intent.putParcelableArrayListExtra("android-support-nav:controller:deepLinkArgs", arrayList3);
                p215k2.x xVar = new p215k2.x(this.f14624a);
                xVar.d(new Intent(intent));
                ArrayList<Intent> arrayList4 = xVar.f61837a;
                int size = arrayList4.size();
                while (i10 < size) {
                    Intent intent2 = arrayList4.get(i10);
                    if (intent2 != null) {
                        intent2.putExtra("android-support-nav:controller:deepLinkIntent", intent);
                    }
                    i10++;
                }
                return xVar;
            }
            a aVar = (a) it.next();
            int i11 = aVar.f14629a;
            G gB = b(i11);
            if (gB == null) {
                int i12 = G.f14631f;
                throw new IllegalArgumentException("Navigation destination " + G.a.a(this.f14625b, i11) + " cannot be found in the navigation graph " + h3);
            }
            int[] iArrE = gB.e(g10);
            int length = iArrE.length;
            while (i10 < length) {
                arrayList2.add(Integer.valueOf(iArrE[i10]));
                arrayList3.add(aVar.f14630b);
                i10++;
            }
            g10 = gB;
        }
    }

    public final G b(int i10) {
        C3148l c3148l = new C3148l();
        H h3 = this.f14627d;
        kotlin.jvm.internal.l.d(h3);
        c3148l.addLast(h3);
        while (!c3148l.isEmpty()) {
            G g10 = (G) c3148l.removeFirst();
            if (g10.f14633b.f16919e == i10) {
                return g10;
            }
            if (g10 instanceof H) {
                Iterator<G> it = ((H) g10).iterator();
                while (true) {
                    R4.p pVar = (R4.p) it;
                    if (pVar.hasNext()) {
                        c3148l.addLast((G) pVar.next());
                    }
                }
            }
        }
        return null;
    }

    public final void c() {
        Iterator it = this.f14628e.iterator();
        while (it.hasNext()) {
            int i10 = ((a) it.next()).f14629a;
            if (b(i10) == null) {
                int i11 = G.f14631f;
                StringBuilder sbH = C1151a.h("Navigation destination ", G.a.a(this.f14625b, i10), " cannot be found in the navigation graph ");
                sbH.append(this.f14627d);
                throw new IllegalArgumentException(sbH.toString());
            }
        }
    }
}
