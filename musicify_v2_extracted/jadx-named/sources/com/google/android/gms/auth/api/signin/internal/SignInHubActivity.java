package com.google.android.gms.auth.api.signin.internal;

import ae.C8492b;
import ae.C8496f;
import ae.C8504n;
import ae.C8511u;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.view.accessibility.AccessibilityEvent;
import androidx.fragment.app.ActivityC9033t;
import androidx.loader.app.AbstractC9194a;
import androidx.loader.app.LoaderManagerImpl;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.SignInAccount;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.api.Status;
import java.lang.reflect.Modifier;
import java.util.Set;
import ke.AbstractC19926g;
import p108F.C1204c0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@KeepName
public class SignInHubActivity extends ActivityC9033t {

    /* JADX INFO: renamed from: h0 */
    public static boolean f54167h0 = false;

    /* JADX INFO: renamed from: c0 */
    public boolean f54168c0 = false;

    /* JADX INFO: renamed from: d0 */
    public SignInConfiguration f54169d0;

    /* JADX INFO: renamed from: e0 */
    public boolean f54170e0;

    /* JADX INFO: renamed from: f0 */
    public int f54171f0;

    /* JADX INFO: renamed from: g0 */
    public Intent f54172g0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [androidx.lifecycle.C, java.lang.Object] */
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
    /* JADX INFO: renamed from: O */
    public final void m20331O() {
        LoaderManagerImpl loaderManagerImplM12829a = AbstractC9194a.m12829a(this);
        C8511u c8511u = new C8511u(this);
        LoaderManagerImpl.C9193a c9193a = loaderManagerImplM12829a.f32066b;
        if (c9193a.f32069b) {
            throw new IllegalStateException("Called while creating a loader");
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            throw new IllegalStateException("initLoader must be called on the main thread");
        }
        C1204c0<LoaderManagerImpl.LoaderInfo> c1204c0 = c9193a.f32068a;
        LoaderManagerImpl.LoaderInfo loaderInfoM2104e = c1204c0.m2104e(0);
        ?? r10 = loaderManagerImplM12829a.f32065a;
        if (loaderInfoM2104e == 0) {
            try {
                c9193a.f32069b = true;
                Set set = AbstractC19926g.f64497a;
                synchronized (set) {
                }
                C8496f c8496f = new C8496f(this, set);
                if (C8496f.class.isMemberClass() && !Modifier.isStatic(C8496f.class.getModifiers())) {
                    throw new IllegalArgumentException("Object returned from onCreateLoader must not be a non-static inner member class: " + c8496f);
                }
                LoaderManagerImpl.LoaderInfo loaderInfo = new LoaderManagerImpl.LoaderInfo(0, null, c8496f, null);
                c1204c0.m2106g(0, loaderInfo);
                c9193a.f32069b = false;
                loaderInfo.setCallback(r10, c8511u);
            } catch (Throwable th2) {
                c9193a.f32069b = false;
                throw th2;
            }
        } else {
            loaderInfoM2104e.setCallback(r10, c8511u);
        }
        f54167h0 = false;
    }

    /* JADX INFO: renamed from: P */
    public final void m20332P(int i10) {
        Status status = new Status(i10, null, null, null);
        Intent intent = new Intent();
        intent.putExtra("googleSignInStatus", status);
        setResult(0, intent);
        finish();
        f54167h0 = false;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return true;
    }

    @Override // androidx.fragment.app.ActivityC9033t, p609e.ActivityC18198i, android.app.Activity
    public final void onActivityResult(int i10, int i11, Intent intent) {
        GoogleSignInAccount googleSignInAccount;
        if (this.f54168c0) {
            return;
        }
        setResult(0);
        if (i10 != 40962) {
            return;
        }
        if (intent != null) {
            SignInAccount signInAccount = (SignInAccount) intent.getParcelableExtra("signInAccount");
            if (signInAccount != null && (googleSignInAccount = signInAccount.f54163b) != null) {
                C8504n c8504nM11021a = C8504n.m11021a(this);
                GoogleSignInOptions googleSignInOptions = this.f54169d0.f54166b;
                synchronized (c8504nM11021a) {
                    ((C8492b) c8504nM11021a.f29484a).m11013c(googleSignInAccount, googleSignInOptions);
                }
                intent.removeExtra("signInAccount");
                intent.putExtra("googleSignInAccount", googleSignInAccount);
                this.f54170e0 = true;
                this.f54171f0 = i11;
                this.f54172g0 = intent;
                m20331O();
                return;
            }
            if (intent.hasExtra("errorCode")) {
                int intExtra = intent.getIntExtra("errorCode", 8);
                if (intExtra == 13) {
                    intExtra = 12501;
                }
                m20332P(intExtra);
                return;
            }
        }
        m20332P(8);
    }

    @Override // androidx.fragment.app.ActivityC9033t, p609e.ActivityC18198i, p725k2.ActivityC19646f, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        String action = intent.getAction();
        if (action == null) {
            m20332P(12500);
            return;
        }
        if (action.equals("com.google.android.gms.auth.NO_IMPL")) {
            m20332P(12500);
            return;
        }
        if (!action.equals("com.google.android.gms.auth.GOOGLE_SIGN_IN") && !action.equals("com.google.android.gms.auth.APPAUTH_SIGN_IN")) {
            "Unknown action: ".concat(String.valueOf(intent.getAction()));
            finish();
            return;
        }
        Bundle bundleExtra = intent.getBundleExtra("config");
        if (bundleExtra == null) {
            setResult(0);
            finish();
            return;
        }
        SignInConfiguration signInConfiguration = (SignInConfiguration) bundleExtra.getParcelable("config");
        if (signInConfiguration == null) {
            setResult(0);
            finish();
            return;
        }
        this.f54169d0 = signInConfiguration;
        if (bundle != null) {
            boolean z10 = bundle.getBoolean("signingInGoogleApiClients");
            this.f54170e0 = z10;
            if (z10) {
                this.f54171f0 = bundle.getInt("signInResultCode");
                Intent intent2 = (Intent) bundle.getParcelable("signInResultData");
                if (intent2 == null) {
                    setResult(0);
                    finish();
                    return;
                } else {
                    this.f54172g0 = intent2;
                    m20331O();
                    return;
                }
            }
            return;
        }
        if (f54167h0) {
            setResult(0);
            m20332P(12502);
            return;
        }
        f54167h0 = true;
        Intent intent3 = new Intent(action);
        if (action.equals("com.google.android.gms.auth.GOOGLE_SIGN_IN")) {
            intent3.setPackage("com.google.android.gms");
        } else {
            intent3.setPackage(getPackageName());
        }
        intent3.putExtra("config", this.f54169d0);
        try {
            startActivityForResult(intent3, 40962);
        } catch (ActivityNotFoundException unused) {
            this.f54168c0 = true;
            m20332P(17);
        }
    }

    @Override // androidx.fragment.app.ActivityC9033t, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        f54167h0 = false;
    }

    @Override // p609e.ActivityC18198i, p725k2.ActivityC19646f, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("signingInGoogleApiClients", this.f54170e0);
        if (this.f54170e0) {
            bundle.putInt("signInResultCode", this.f54171f0);
            bundle.putParcelable("signInResultData", this.f54172g0);
        }
    }
}
