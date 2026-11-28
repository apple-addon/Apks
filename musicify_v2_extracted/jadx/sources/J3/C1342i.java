package J3;

import C3.C1004w;
import android.os.Bundle;
import com.apple.android.music.pushnotifications.PushNotificationsHandler;
import com.google.android.gms.internal.measurement.AbstractC4591e3;

/* JADX INFO: renamed from: J3.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1342i implements C1004w.a, Dh.e, Tf.e {
    public static int a(int i10, int i11, int i12) {
        return AbstractC4591e3.m1(i10) + i11 + i12;
    }

    @Override // Dh.e
    public void accept(Object obj) throws Throwable {
        PushNotificationsHandler.lambda$checkNotificationsSettingsInSync$4((String) obj);
    }

    @Override // Tf.e
    public Object apply(Object obj) {
        Bundle bundle = (Bundle) obj;
        Bundle bundle2 = bundle.getBundle(z3.Q.a.f86677f);
        bundle2.getClass();
        p509z3.N nA = p509z3.N.a(bundle2);
        int[] intArray = bundle.getIntArray(z3.Q.a.f86678g);
        int i10 = nA.f86550a;
        return new z3.Q.a(nA, bundle.getBoolean(z3.Q.a.f86680i, false), (int[]) Tf.g.a(intArray, new int[i10]), (boolean[]) Tf.g.a(bundle.getBooleanArray(z3.Q.a.f86679h), new boolean[i10]));
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((InterfaceC1328b) obj).getClass();
    }
}
