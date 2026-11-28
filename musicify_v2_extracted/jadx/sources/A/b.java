package A;

import C3.C1004w;
import D1.v;
import J3.InterfaceC1328b;
import W0.i;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.ComponentCallbacksC2867o;
import com.apple.android.music.model.SocialProfileFollowResponse;
import com.google.android.exoplayer2.metadata.id3.Id3Decoder;
import com.google.android.gms.internal.play_billing.W0;
import java.util.HashMap;
import kotlin.jvm.internal.l;
import p506z0.InterfaceC6988n;
import p509z3.I;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements C1004w.a, i, Dh.e, Id3Decoder.FramePredicate, Tf.e {
    public static int a(int i10, int i11, int i12, int i13) {
        return W0.v(i10) + i11 + i12 + i13;
    }

    public static Bundle b(View view) {
        l.d(view);
        return new Bundle();
    }

    public static Object c(InterfaceC6988n interfaceC6988n, int i10) {
        interfaceC6988n.J();
        interfaceC6988n.P(i10);
        return interfaceC6988n.A();
    }

    public static String d(String str, ComponentCallbacksC2867o componentCallbacksC2867o, String str2) {
        return str + componentCallbacksC2867o + str2;
    }

    public static String e(String str, String str2) {
        return str + str2;
    }

    public static void f(int i10, HashMap map, String str, int i11, String str2) {
        map.put(str, Integer.valueOf(i10));
        map.put(str2, Integer.valueOf(i11));
    }

    public static boolean g() {
        return v.e().a().isLoggedIn();
    }

    @Override // Dh.e
    public void accept(Object obj) {
        SocialProfileFollowResponse it = (SocialProfileFollowResponse) obj;
        l.g(it, "it");
    }

    @Override // Tf.e
    public Object apply(Object obj) {
        I i10 = (I) obj;
        i10.getClass();
        Bundle bundle = new Bundle();
        int i11 = i10.f86486a;
        if (i11 != 0) {
            bundle.putInt(I.f86483d, i11);
        }
        int i12 = i10.f86487b;
        if (i12 != 0) {
            bundle.putInt(I.f86484e, i12);
        }
        int i13 = i10.f86488c;
        if (i13 != 0) {
            bundle.putInt(I.f86485f, i13);
        }
        return bundle;
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Decoder.FramePredicate
    public boolean evaluate(int i10, int i11, int i12, int i13, int i14) {
        return Id3Decoder.lambda$static$0(i10, i11, i12, i13, i14);
    }

    @Override // W0.i
    public double h(double d10) {
        double d11 = d10 < 0.0d ? -d10 : d10;
        return Math.copySign(d11 >= 0.04045d ? Math.pow((0.9478672985781991d * d11) + 0.05213270142180095d, 2.4d) : d11 * 0.07739938080495357d, d10);
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((InterfaceC1328b) obj).getClass();
    }
}
