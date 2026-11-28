package p016ae;

import Ee.o;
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
import p245le.C5419y;
import p283ne.AbstractC5532g;
import p283ne.C5529d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends AbstractC5532g {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final GoogleSignInOptions f29065f0;

    public g(Context context, Looper looper, C5529d c5529d, GoogleSignInOptions googleSignInOptions, C5419y c5419y, C5419y c5419y2) {
        GoogleSignInOptions.a aVar;
        super(context, looper, 91, c5529d, c5419y, c5419y2);
        if (googleSignInOptions != null) {
            aVar = new GoogleSignInOptions.a();
            aVar.f52721a = new HashSet();
            aVar.f52728h = new HashMap();
            aVar.f52721a = new HashSet(googleSignInOptions.f52712b);
            aVar.f52722b = googleSignInOptions.f52715e;
            aVar.f52723c = googleSignInOptions.f52716f;
            aVar.f52724d = googleSignInOptions.f52714d;
            aVar.f52725e = googleSignInOptions.f52717g;
            aVar.f52726f = googleSignInOptions.f52713c;
            aVar.f52727g = googleSignInOptions.f52718h;
            aVar.f52728h = GoogleSignInOptions.b0(googleSignInOptions.f52719j);
            aVar.f52729i = googleSignInOptions.f52720k;
        } else {
            aVar = new GoogleSignInOptions.a();
            aVar.f52721a = new HashSet();
            aVar.f52728h = new HashMap();
        }
        aVar.f52729i = o.a();
        Set<Scope> set = c5529d.f65969c;
        if (!set.isEmpty()) {
            for (Scope scope : set) {
                HashSet hashSet = aVar.f52721a;
                hashSet.add(scope);
                hashSet.addAll(Arrays.asList(new Scope[0]));
            }
        }
        Scope scope2 = GoogleSignInOptions.f52707H;
        HashSet hashSet2 = aVar.f52721a;
        if (hashSet2.contains(scope2)) {
            Scope scope3 = GoogleSignInOptions.f52710y;
            if (hashSet2.contains(scope3)) {
                hashSet2.remove(scope3);
            }
        }
        if (aVar.f52724d && (aVar.f52726f == null || !hashSet2.isEmpty())) {
            aVar.f52721a.add(GoogleSignInOptions.f52709x);
        }
        this.f29065f0 = new GoogleSignInOptions(3, new ArrayList(hashSet2), aVar.f52726f, aVar.f52724d, aVar.f52722b, aVar.f52723c, aVar.f52725e, aVar.f52727g, aVar.f52728h, aVar.f52729i);
    }

    @Override // p283ne.AbstractC5527b
    public final String A() {
        return "com.google.android.gms.auth.api.signin.internal.ISignInService";
    }

    @Override // p283ne.AbstractC5527b
    public final String B() {
        return "com.google.android.gms.auth.api.signin.service.START";
    }

    @Override // p283ne.AbstractC5527b, ke.a.f
    public final int m() {
        return 12451000;
    }

    @Override // p283ne.AbstractC5527b
    public final IInterface s(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.signin.internal.ISignInService");
        return iInterfaceQueryLocalInterface instanceof r ? (r) iInterfaceQueryLocalInterface : new r(iBinder, "com.google.android.gms.auth.api.signin.internal.ISignInService");
    }
}
