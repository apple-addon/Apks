package p195J3;

import android.os.Bundle;
import com.apple.android.music.pushnotifications.PushNotificationsHandler;
import com.google.android.gms.internal.measurement.AbstractC17147e3;
import p047C3.C0549w;
import p083Dh.InterfaceC0873e;
import p413Tf.C6465g;
import p413Tf.InterfaceC6463e;
import p987z3.C25713N;
import p987z3.C25716Q;

/* JADX INFO: renamed from: J3.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2503i implements C0549w.a, InterfaceC0873e, InterfaceC6463e {
    /* JADX INFO: renamed from: a */
    public static int m3994a(int i10, int i11, int i12) {
        return AbstractC17147e3.m21425m1(i10) + i11 + i12;
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) throws Throwable {
        PushNotificationsHandler.lambda$checkNotificationsSettingsInSync$4((String) obj);
    }

    @Override // p413Tf.InterfaceC6463e
    public Object apply(Object obj) {
        Bundle bundle = (Bundle) obj;
        Bundle bundle2 = bundle.getBundle(C25716Q.a.f88603f);
        bundle2.getClass();
        C25713N c25713nM32104a = C25713N.m32104a(bundle2);
        int[] intArray = bundle.getIntArray(C25716Q.a.f88604g);
        int i10 = c25713nM32104a.f88472a;
        return new C25716Q.a(c25713nM32104a, bundle.getBoolean(C25716Q.a.f88606i, false), (int[]) C6465g.m8699a(intArray, new int[i10]), (boolean[]) C6465g.m8699a(bundle.getBooleanArray(C25716Q.a.f88605h), new boolean[i10]));
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC2489b) obj).getClass();
    }
}
