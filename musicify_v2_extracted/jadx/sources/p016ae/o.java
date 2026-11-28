package p016ae;

import Ee.p;
import Ei.k0;
import Ve.l;
import Zd.a;
import android.content.Context;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import org.json.JSONException;
import p221k8.V;
import p227ke.f;
import p227ke.n;
import p245le.C5410o;
import p245le.D;
import p283ne.C;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class o extends p {
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // Ee.p
    public final boolean s(int i10, Parcel parcel, Parcel parcel2) throws JSONException, RemoteException {
        BasePendingResult basePendingResult;
        BasePendingResult nVar;
        String strE;
        int i11 = 9;
        if (i10 != 1) {
            if (i10 != 2) {
                return false;
            }
            s sVar = (s) this;
            sVar.A();
            n.a(sVar.f29071f).b();
            return true;
        }
        s sVar2 = (s) this;
        sVar2.A();
        b bVarA = b.a(sVar2.f29071f);
        GoogleSignInAccount googleSignInAccountB = bVarA.b();
        GoogleSignInOptions googleSignInOptionsA0 = GoogleSignInOptions.l;
        if (googleSignInAccountB != null) {
            String strE2 = bVarA.e("defaultGoogleSignInAccount");
            if (TextUtils.isEmpty(strE2) || (strE = bVarA.e(b.f("googleSignInOptions", strE2))) == null) {
                googleSignInOptionsA0 = null;
            } else {
                try {
                    googleSignInOptionsA0 = GoogleSignInOptions.a0(strE);
                } catch (JSONException unused) {
                    googleSignInOptionsA0 = null;
                }
            }
        }
        GoogleSignInOptions googleSignInOptions = googleSignInOptionsA0;
        C5538m.h(googleSignInOptions);
        a aVar = new a(sVar2.f29071f, null, Wd.a.f24998a, googleSignInOptions, new f.a(new k0(i11), Looper.getMainLooper()));
        D d10 = aVar.f62875i;
        Context context = aVar.f62867a;
        if (googleSignInAccountB != null) {
            boolean z10 = aVar.e() == 3;
            Object[] objArr = new Object[0];
            p343qe.a aVar2 = m.f29068a;
            if (aVar2.f74294c <= 3) {
                aVar2.a("Revoking access", objArr);
            }
            String strE3 = b.a(context).e("refreshToken");
            m.a(context);
            if (!z10) {
                k kVar = new k(d10);
                d10.a(kVar);
                nVar = kVar;
            } else if (strE3 == null) {
                p343qe.a aVar3 = e.f29060c;
                Status status = new Status(4, null, null, null);
                C5538m.a("Status code must not be SUCCESS", !status.a0());
                nVar = new n(status);
                nVar.a(status);
            } else {
                e eVar = new e(strE3);
                new Thread(eVar).start();
                nVar = eVar.f29062b;
            }
            nVar.b(new C(nVar, new l(), new V(i11)));
        } else {
            boolean z11 = aVar.e() == 3;
            Object[] objArr2 = new Object[0];
            p343qe.a aVar4 = m.f29068a;
            if (aVar4.f74294c <= 3) {
                aVar4.a("Signing out", objArr2);
            }
            m.a(context);
            if (z11) {
                Status status2 = Status.f52822e;
                C5538m.i(status2, "Result must not be null");
                C5410o c5410o = new C5410o(d10);
                c5410o.a(status2);
                basePendingResult = c5410o;
            } else {
                i iVar = new i(d10);
                d10.a(iVar);
                basePendingResult = iVar;
            }
            basePendingResult.b(new C(basePendingResult, new l(), new V(i11)));
        }
        return true;
    }
}
