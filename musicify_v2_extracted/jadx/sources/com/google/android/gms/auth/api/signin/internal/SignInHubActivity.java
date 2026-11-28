package com.google.android.gms.auth.api.signin.internal;

import F.c0;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.view.accessibility.AccessibilityEvent;
import androidx.fragment.app.ActivityC2871t;
import androidx.loader.app.LoaderManagerImpl;
import androidx.loader.app.a;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.SignInAccount;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.api.Status;
import java.lang.reflect.Modifier;
import java.util.Set;
import p016ae.b;
import p016ae.f;
import p016ae.n;
import p016ae.u;
import p227ke.g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@KeepName
public class SignInHubActivity extends ActivityC2871t {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static boolean f52735h0 = false;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f52736c0 = false;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public SignInConfiguration f52737d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public boolean f52738e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public int f52739f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public Intent f52740g0;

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
    public final void O() {
        LoaderManagerImpl loaderManagerImplA = a.a(this);
        u uVar = new u(this);
        LoaderManagerImpl.a aVar = loaderManagerImplA.f31601b;
        if (aVar.f31604b) {
            throw new IllegalStateException("Called while creating a loader");
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            throw new IllegalStateException("initLoader must be called on the main thread");
        }
        c0<LoaderManagerImpl.LoaderInfo> c0Var = aVar.f31603a;
        LoaderManagerImpl.LoaderInfo loaderInfoE = c0Var.e(0);
        ?? r10 = loaderManagerImplA.f31600a;
        if (loaderInfoE == 0) {
            try {
                aVar.f31604b = true;
                Set set = g.f62881a;
                synchronized (set) {
                }
                f fVar = new f(this, set);
                if (f.class.isMemberClass() && !Modifier.isStatic(f.class.getModifiers())) {
                    throw new IllegalArgumentException("Object returned from onCreateLoader must not be a non-static inner member class: " + fVar);
                }
                LoaderManagerImpl.LoaderInfo loaderInfo = new LoaderManagerImpl.LoaderInfo(0, null, fVar, null);
                c0Var.g(0, loaderInfo);
                aVar.f31604b = false;
                loaderInfo.setCallback(r10, uVar);
            } catch (Throwable th2) {
                aVar.f31604b = false;
                throw th2;
            }
        } else {
            loaderInfoE.setCallback(r10, uVar);
        }
        f52735h0 = false;
    }

    public final void P(int i10) {
        Status status = new Status(i10, null, null, null);
        Intent intent = new Intent();
        intent.putExtra("googleSignInStatus", status);
        setResult(0, intent);
        finish();
        f52735h0 = false;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return true;
    }

    @Override // androidx.fragment.app.ActivityC2871t, p089e.i, android.app.Activity
    public final void onActivityResult(int i10, int i11, Intent intent) {
        GoogleSignInAccount googleSignInAccount;
        if (this.f52736c0) {
            return;
        }
        setResult(0);
        if (i10 != 40962) {
            return;
        }
        if (intent != null) {
            SignInAccount signInAccount = (SignInAccount) intent.getParcelableExtra("signInAccount");
            if (signInAccount != null && (googleSignInAccount = signInAccount.f52731b) != null) {
                n nVarA = n.a(this);
                GoogleSignInOptions googleSignInOptions = this.f52737d0.f52734b;
                synchronized (nVarA) {
                    ((b) nVarA.f29070a).c(googleSignInAccount, googleSignInOptions);
                }
                intent.removeExtra("signInAccount");
                intent.putExtra("googleSignInAccount", googleSignInAccount);
                this.f52738e0 = true;
                this.f52739f0 = i11;
                this.f52740g0 = intent;
                O();
                return;
            }
            if (intent.hasExtra("errorCode")) {
                int intExtra = intent.getIntExtra("errorCode", 8);
                if (intExtra == 13) {
                    intExtra = 12501;
                }
                P(intExtra);
                return;
            }
        }
        P(8);
    }

    @Override // androidx.fragment.app.ActivityC2871t, p089e.i, p215k2.f, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        String action = intent.getAction();
        if (action == null) {
            P(12500);
            return;
        }
        if (action.equals("com.google.android.gms.auth.NO_IMPL")) {
            P(12500);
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
        this.f52737d0 = signInConfiguration;
        if (bundle != null) {
            boolean z10 = bundle.getBoolean("signingInGoogleApiClients");
            this.f52738e0 = z10;
            if (z10) {
                this.f52739f0 = bundle.getInt("signInResultCode");
                Intent intent2 = (Intent) bundle.getParcelable("signInResultData");
                if (intent2 == null) {
                    setResult(0);
                    finish();
                    return;
                } else {
                    this.f52740g0 = intent2;
                    O();
                    return;
                }
            }
            return;
        }
        if (f52735h0) {
            setResult(0);
            P(12502);
            return;
        }
        f52735h0 = true;
        Intent intent3 = new Intent(action);
        if (action.equals("com.google.android.gms.auth.GOOGLE_SIGN_IN")) {
            intent3.setPackage("com.google.android.gms");
        } else {
            intent3.setPackage(getPackageName());
        }
        intent3.putExtra("config", this.f52737d0);
        try {
            startActivityForResult(intent3, 40962);
        } catch (ActivityNotFoundException unused) {
            this.f52736c0 = true;
            P(17);
        }
    }

    @Override // androidx.fragment.app.ActivityC2871t, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        f52735h0 = false;
    }

    @Override // p089e.i, p215k2.f, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("signingInGoogleApiClients", this.f52738e0);
        if (this.f52738e0) {
            bundle.putInt("signInResultCode", this.f52739f0);
            bundle.putParcelable("signInResultData", this.f52740g0);
        }
    }
}
