package p000A;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.ComponentCallbacksC9028o;
import com.apple.android.music.model.SocialProfileFollowResponse;
import com.google.android.exoplayer2.metadata.id3.Id3Decoder;
import com.google.android.gms.internal.play_billing.C17387W0;
import java.util.HashMap;
import kotlin.jvm.internal.C19981l;
import p047C3.C0549w;
import p067D1.C0767v;
import p083Dh.InterfaceC0873e;
import p195J3.InterfaceC2489b;
import p413Tf.InterfaceC6463e;
import p458W0.InterfaceC7374i;
import p984z0.InterfaceC25604n;
import p987z3.C25708I;

/* JADX INFO: renamed from: A.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0001b implements C0549w.a, InterfaceC7374i, InterfaceC0873e, Id3Decoder.FramePredicate, InterfaceC6463e {
    /* JADX INFO: renamed from: a */
    public static int m1a(int i10, int i11, int i12, int i13) {
        return C17387W0.m21965v(i10) + i11 + i12 + i13;
    }

    /* JADX INFO: renamed from: b */
    public static Bundle m2b(View view) {
        C19981l.m26522d(view);
        return new Bundle();
    }

    /* JADX INFO: renamed from: c */
    public static Object m3c(InterfaceC25604n interfaceC25604n, int i10) {
        interfaceC25604n.mo31804J();
        interfaceC25604n.mo31810P(i10);
        return interfaceC25604n.mo31795A();
    }

    /* JADX INFO: renamed from: d */
    public static String m4d(String str, ComponentCallbacksC9028o componentCallbacksC9028o, String str2) {
        return str + componentCallbacksC9028o + str2;
    }

    /* JADX INFO: renamed from: e */
    public static String m5e(String str, String str2) {
        return str + str2;
    }

    /* JADX INFO: renamed from: f */
    public static void m6f(int i10, HashMap map, String str, int i11, String str2) {
        map.put(str, Integer.valueOf(i10));
        map.put(str2, Integer.valueOf(i11));
    }

    /* JADX INFO: renamed from: g */
    public static boolean m7g() {
        return C0767v.m1394e().m26791a().isLoggedIn();
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) {
        SocialProfileFollowResponse it = (SocialProfileFollowResponse) obj;
        C19981l.m26525g(it, "it");
    }

    @Override // p413Tf.InterfaceC6463e
    public Object apply(Object obj) {
        C25708I c25708i = (C25708I) obj;
        c25708i.getClass();
        Bundle bundle = new Bundle();
        int i10 = c25708i.f88405a;
        if (i10 != 0) {
            bundle.putInt(C25708I.f88402d, i10);
        }
        int i11 = c25708i.f88406b;
        if (i11 != 0) {
            bundle.putInt(C25708I.f88403e, i11);
        }
        int i12 = c25708i.f88407c;
        if (i12 != 0) {
            bundle.putInt(C25708I.f88404f, i12);
        }
        return bundle;
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Decoder.FramePredicate
    public boolean evaluate(int i10, int i11, int i12, int i13, int i14) {
        return Id3Decoder.lambda$static$0(i10, i11, i12, i13, i14);
    }

    @Override // p458W0.InterfaceC7374i
    /* JADX INFO: renamed from: h */
    public double mo8h(double d10) {
        double d11 = d10 < 0.0d ? -d10 : d10;
        return Math.copySign(d11 >= 0.04045d ? Math.pow((0.9478672985781991d * d11) + 0.05213270142180095d, 2.4d) : d11 * 0.07739938080495357d, d10);
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC2489b) obj).getClass();
    }
}
