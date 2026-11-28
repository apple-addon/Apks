package C3;

import J3.InterfaceC1328b;
import android.view.View;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.C3614k1;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController;
import com.apple.android.music.shows.ShowsFragment;
import com.google.android.exoplayer2.util.Log;
import com.google.android.gms.internal.play_billing.W0;
import java.util.ArrayList;
import p468x2.InterfaceC6773q;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: C3.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0993k implements Dh.g, C1004w.a, W0.i, com.airbnb.epoxy.g0, InterfaceC6773q, Dh.e {
    public static int a(int i10, int i11, int i12) {
        return W0.v(i10) + i11 + i12;
    }

    public static String b(InterfaceC6988n interfaceC6988n, int i10, int i11, InterfaceC6988n interfaceC6988n2) {
        interfaceC6988n.P(i10);
        String strS = O1.q.s(interfaceC6988n2, i11);
        interfaceC6988n.J();
        return strS;
    }

    public static p413u3.d c(androidx.lifecycle.e0.c cVar, String str, androidx.lifecycle.f0 f0Var, androidx.lifecycle.e0.c cVar2, p374s3.a aVar) {
        kotlin.jvm.internal.l.g(cVar, str);
        return new p413u3.d(f0Var, cVar2, aVar);
    }

    public static void e() {
        new Throwable().fillInStackTrace();
    }

    public static void g(String str, String str2) {
        C1005x.g(str + str2);
    }

    public static void i(String str, String str2, String str3) {
        Log.w(str3, str + str2);
    }

    @Override // Dh.e
    public void accept(Object obj) {
        kotlin.jvm.internal.l.g((Boolean) obj, "it");
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public Object mo3apply(Object obj) {
        com.apple.android.medialibrary.results.l lVar = (com.apple.android.medialibrary.results.l) obj;
        if (lVar == null) {
            return 0;
        }
        int itemCount = lVar.getItemCount();
        lVar.release();
        return Integer.valueOf(itemCount);
    }

    @Override // com.airbnb.epoxy.g0
    public void d(AbstractC3245w abstractC3245w, Object obj) {
        ManageCollabEpoxyController.buildModels$lambda$35$lambda$34((C3614k1) abstractC3245w, (AbstractC3235l.a) obj);
    }

    @Override // p468x2.InterfaceC6773q
    public p468x2.V f(View view, p468x2.V v9) {
        ArrayList arrayList = ShowsFragment.f50007f;
        if (view.getResources().getBoolean(R.bool.draws_under_system_bars)) {
            p468x2.E.g(view, v9.f(v9.b(), v9.d(), v9.c(), 0));
            return v9;
        }
        p468x2.E.g(view, v9);
        return v9;
    }

    @Override // W0.i
    public double h(double d10) {
        double d11;
        double dPow = d10 < 0.0d ? -d10 : d10;
        if (dPow >= 0.0031308049535603718d) {
            dPow = Math.pow(dPow, 0.4166666666666667d) - 0.05213270142180095d;
            d11 = 0.9478672985781991d;
        } else {
            d11 = 0.07739938080495357d;
        }
        return Math.copySign(dPow / d11, d10);
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((InterfaceC1328b) obj).getClass();
    }
}
