package p047C3;

import android.view.View;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10423g0;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.music.C12565k1;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController;
import com.apple.android.music.shows.ShowsFragment;
import com.google.android.exoplayer2.util.Log;
import com.google.android.gms.internal.play_billing.C17387W0;
import java.util.ArrayList;
import kotlin.jvm.internal.C19981l;
import p083Dh.InterfaceC0873e;
import p083Dh.InterfaceC0875g;
import p195J3.InterfaceC2489b;
import p295O1.C4303q;
import p458W0.InterfaceC7374i;
import p865s3.AbstractC23015a;
import p890u3.C23411d;
import p943x2.C24861E;
import p943x2.C24877V;
import p943x2.InterfaceC24895q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: C3.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0532k implements InterfaceC0875g, C0549w.a, InterfaceC7374i, InterfaceC10423g0, InterfaceC24895q, InterfaceC0873e {
    /* JADX INFO: renamed from: a */
    public static int m1025a(int i10, int i11, int i12) {
        return C17387W0.m21965v(i10) + i11 + i12;
    }

    /* JADX INFO: renamed from: b */
    public static String m1026b(InterfaceC25604n interfaceC25604n, int i10, int i11, InterfaceC25604n interfaceC25604n2) {
        interfaceC25604n.mo31810P(i10);
        String strM6520s = C4303q.m6520s(interfaceC25604n2, i11);
        interfaceC25604n.mo31804J();
        return strM6520s;
    }

    /* JADX INFO: renamed from: c */
    public static C23411d m1027c(C9165e0.c cVar, String str, C9167f0 c9167f0, C9165e0.c cVar2, AbstractC23015a abstractC23015a) {
        C19981l.m26525g(cVar, str);
        return new C23411d(c9167f0, cVar2, abstractC23015a);
    }

    /* JADX INFO: renamed from: e */
    public static void m1028e() {
        new Throwable().fillInStackTrace();
    }

    /* JADX INFO: renamed from: g */
    public static void m1029g(String str, String str2) {
        C0550x.m1062g(str + str2);
    }

    /* JADX INFO: renamed from: i */
    public static void m1030i(String str, String str2, String str3) {
        Log.m20256w(str3, str + str2);
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) {
        C19981l.m26525g((Boolean) obj, "it");
    }

    @Override // p083Dh.InterfaceC0875g
    /* JADX INFO: renamed from: apply */
    public Object mo32311apply(Object obj) {
        AbstractC10525l abstractC10525l = (AbstractC10525l) obj;
        if (abstractC10525l == null) {
            return 0;
        }
        int itemCount = abstractC10525l.getItemCount();
        abstractC10525l.release();
        return Integer.valueOf(itemCount);
    }

    @Override // com.airbnb.epoxy.InterfaceC10423g0
    /* JADX INFO: renamed from: d */
    public void mo220d(AbstractC10469w abstractC10469w, Object obj) {
        ManageCollabEpoxyController.buildModels$lambda$35$lambda$34((C12565k1) abstractC10469w, (AbstractC10432l.a) obj);
    }

    @Override // p943x2.InterfaceC24895q
    /* JADX INFO: renamed from: f */
    public C24877V mo223f(View view, C24877V c24877v) {
        ArrayList arrayList = ShowsFragment.f51378f;
        if (view.getResources().getBoolean(R.bool.draws_under_system_bars)) {
            C24861E.m30922g(view, c24877v.m30983f(c24877v.m30980b(), c24877v.m30982d(), c24877v.m30981c(), 0));
            return c24877v;
        }
        C24861E.m30922g(view, c24877v);
        return c24877v;
    }

    @Override // p458W0.InterfaceC7374i
    /* JADX INFO: renamed from: h */
    public double mo8h(double d10) {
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

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC2489b) obj).getClass();
    }
}
