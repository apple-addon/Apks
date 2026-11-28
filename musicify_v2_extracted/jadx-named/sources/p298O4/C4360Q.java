package p298O4;

import android.view.View;
import kotlin.jvm.internal.C19981l;
import p089E1.C0951K;
import p128Fj.C1467p;
import p128Fj.C1471t;
import p170I.C2103d1;

/* JADX INFO: renamed from: O4.Q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4360Q {

    /* JADX INFO: renamed from: a */
    public static final C4360Q f14881a = new C4360Q();

    /* JADX INFO: renamed from: a */
    public static final C4390w m6690a(View view) {
        C19981l.m26525g(view, "view");
        f14881a.getClass();
        C4390w c4390w = (C4390w) C1471t.m2513E(C1471t.m2517I(C1467p.m2508x(new C0951K(2), view), new C2103d1(2)));
        if (c4390w != null) {
            return c4390w;
        }
        throw new IllegalStateException("View " + view + " does not have a NavController set");
    }
}
