package ae;

import android.content.Context;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import ke.AbstractC19925f;
import ke.C19933n;
import ne.C20809C;
import ne.C20856m;
import org.json.JSONException;
import p102Ee.BinderC1084p;
import p106Ei.C1151k0;
import p452Ve.C7202l;
import p471Wd.C7469a;
import p531Zd.C8273a;
import p731k8.C19754V;
import p750le.C20330D;
import p750le.C20375o;
import p833qe.C22804a;

/* JADX INFO: renamed from: ae.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractBinderC8505o extends BinderC1084p {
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
    @Override // p102Ee.BinderC1084p
    /* JADX INFO: renamed from: s */
    public final boolean mo1798s(int i10, Parcel parcel, Parcel parcel2) throws JSONException, RemoteException {
        BasePendingResult basePendingResult;
        BasePendingResult c19933n;
        String strM11015e;
        int i11 = 9;
        if (i10 != 1) {
            if (i10 != 2) {
                return false;
            }
            BinderC8509s binderC8509s = (BinderC8509s) this;
            binderC8509s.m11023A();
            C8504n.m11021a(binderC8509s.f29485f).m11022b();
            return true;
        }
        BinderC8509s binderC8509s2 = (BinderC8509s) this;
        binderC8509s2.m11023A();
        C8492b c8492bM11010a = C8492b.m11010a(binderC8509s2.f29485f);
        GoogleSignInAccount googleSignInAccountM11012b = c8492bM11010a.m11012b();
        GoogleSignInOptions googleSignInOptionsM20329a0 = GoogleSignInOptions.f54140l;
        if (googleSignInAccountM11012b != null) {
            String strM11015e2 = c8492bM11010a.m11015e("defaultGoogleSignInAccount");
            if (TextUtils.isEmpty(strM11015e2) || (strM11015e = c8492bM11010a.m11015e(C8492b.m11011f("googleSignInOptions", strM11015e2))) == null) {
                googleSignInOptionsM20329a0 = null;
            } else {
                try {
                    googleSignInOptionsM20329a0 = GoogleSignInOptions.m20329a0(strM11015e);
                } catch (JSONException unused) {
                    googleSignInOptionsM20329a0 = null;
                }
            }
        }
        GoogleSignInOptions googleSignInOptions = googleSignInOptionsM20329a0;
        C20856m.m27427h(googleSignInOptions);
        C8273a c8273a = new C8273a(binderC8509s2.f29485f, null, C7469a.f25333a, googleSignInOptions, new AbstractC19925f.a(new C1151k0(i11), Looper.getMainLooper()));
        C20330D c20330d = c8273a.f64491i;
        Context context = c8273a.f64483a;
        if (googleSignInAccountM11012b != null) {
            boolean z10 = c8273a.m10811e() == 3;
            Object[] objArr = new Object[0];
            C22804a c22804a = C8503m.f29482a;
            if (c22804a.f76007c <= 3) {
                c22804a.m29127a("Revoking access", objArr);
            }
            String strM11015e3 = C8492b.m11010a(context).m11015e("refreshToken");
            C8503m.m11020a(context);
            if (!z10) {
                C8501k c8501k = new C8501k(c20330d);
                c20330d.m26802a(c8501k);
                c19933n = c8501k;
            } else if (strM11015e3 == null) {
                C22804a c22804a2 = RunnableC8495e.f29474c;
                Status status = new Status(4, null, null, null);
                C20856m.m27420a("Status code must not be SUCCESS", !status.m20342a0());
                c19933n = new C19933n(status);
                c19933n.m20344a(status);
            } else {
                RunnableC8495e runnableC8495e = new RunnableC8495e(strM11015e3);
                new Thread(runnableC8495e).start();
                c19933n = runnableC8495e.f29476b;
            }
            c19933n.m20345b(new C20809C(c19933n, new C7202l(), new C19754V(i11)));
        } else {
            boolean z11 = c8273a.m10811e() == 3;
            Object[] objArr2 = new Object[0];
            C22804a c22804a3 = C8503m.f29482a;
            if (c22804a3.f76007c <= 3) {
                c22804a3.m29127a("Signing out", objArr2);
            }
            C8503m.m11020a(context);
            if (z11) {
                Status status2 = Status.f54256e;
                C20856m.m27428i(status2, "Result must not be null");
                C20375o c20375o = new C20375o(c20330d);
                c20375o.m20344a(status2);
                basePendingResult = c20375o;
            } else {
                C8499i c8499i = new C8499i(c20330d);
                c20330d.m26802a(c8499i);
                basePendingResult = c8499i;
            }
            basePendingResult.m20345b(new C20809C(basePendingResult, new C7202l(), new C19754V(i11)));
        }
        return true;
    }
}
