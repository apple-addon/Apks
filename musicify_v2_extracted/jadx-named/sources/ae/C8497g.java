package ae;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import ne.AbstractC20844g;
import ne.C20838d;
import p102Ee.C1083o;
import p750le.C20385y;

/* JADX INFO: renamed from: ae.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C8497g extends AbstractC20844g {

    /* JADX INFO: renamed from: f0 */
    public final GoogleSignInOptions f29479f0;

    public C8497g(Context context, Looper looper, C20838d c20838d, GoogleSignInOptions googleSignInOptions, C20385y c20385y, C20385y c20385y2) {
        GoogleSignInOptions.C16478a c16478a;
        super(context, looper, 91, c20838d, c20385y, c20385y2);
        if (googleSignInOptions != null) {
            c16478a = new GoogleSignInOptions.C16478a();
            c16478a.f54153a = new HashSet();
            c16478a.f54160h = new HashMap();
            c16478a.f54153a = new HashSet(googleSignInOptions.f54144b);
            c16478a.f54154b = googleSignInOptions.f54147e;
            c16478a.f54155c = googleSignInOptions.f54148f;
            c16478a.f54156d = googleSignInOptions.f54146d;
            c16478a.f54157e = googleSignInOptions.f54149g;
            c16478a.f54158f = googleSignInOptions.f54145c;
            c16478a.f54159g = googleSignInOptions.f54150h;
            c16478a.f54160h = GoogleSignInOptions.m20330b0(googleSignInOptions.f54151j);
            c16478a.f54161i = googleSignInOptions.f54152k;
        } else {
            c16478a = new GoogleSignInOptions.C16478a();
            c16478a.f54153a = new HashSet();
            c16478a.f54160h = new HashMap();
        }
        c16478a.f54161i = C1083o.m1797a();
        Set<Scope> set = c20838d.f67626c;
        if (!set.isEmpty()) {
            for (Scope scope : set) {
                HashSet hashSet = c16478a.f54153a;
                hashSet.add(scope);
                hashSet.addAll(Arrays.asList(new Scope[0]));
            }
        }
        Scope scope2 = GoogleSignInOptions.f54138H;
        HashSet hashSet2 = c16478a.f54153a;
        if (hashSet2.contains(scope2)) {
            Scope scope3 = GoogleSignInOptions.f54142y;
            if (hashSet2.contains(scope3)) {
                hashSet2.remove(scope3);
            }
        }
        if (c16478a.f54156d && (c16478a.f54158f == null || !hashSet2.isEmpty())) {
            c16478a.f54153a.add(GoogleSignInOptions.f54141x);
        }
        this.f29479f0 = new GoogleSignInOptions(3, new ArrayList(hashSet2), c16478a.f54158f, c16478a.f54156d, c16478a.f54154b, c16478a.f54155c, c16478a.f54157e, c16478a.f54159g, c16478a.f54160h, c16478a.f54161i);
    }

    @Override // ne.AbstractC20834b
    /* JADX INFO: renamed from: A */
    public final String mo1500A() {
        return "com.google.android.gms.auth.api.signin.internal.ISignInService";
    }

    @Override // ne.AbstractC20834b
    /* JADX INFO: renamed from: B */
    public final String mo1501B() {
        return "com.google.android.gms.auth.api.signin.service.START";
    }

    @Override // ne.AbstractC20834b, ke.C19920a.f
    /* JADX INFO: renamed from: m */
    public final int mo1504m() {
        return 12451000;
    }

    @Override // ne.AbstractC20834b
    /* JADX INFO: renamed from: s */
    public final IInterface mo1505s(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.signin.internal.ISignInService");
        return iInterfaceQueryLocalInterface instanceof C8508r ? (C8508r) iInterfaceQueryLocalInterface : new C8508r(iBinder, "com.google.android.gms.auth.api.signin.internal.ISignInService");
    }
}
