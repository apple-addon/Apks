package p016ae;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import java.util.concurrent.locks.ReentrantLock;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;
import org.json.JSONException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static n f29069b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f29070a;

    public n(Context context) {
        String strE;
        b bVarA = b.a(context);
        this.f29070a = bVarA;
        bVarA.b();
        String strE2 = bVarA.e("defaultGoogleSignInAccount");
        if (TextUtils.isEmpty(strE2) || (strE = bVarA.e(b.f("googleSignInOptions", strE2))) == null) {
            return;
        }
        try {
            GoogleSignInOptions.a0(strE);
        } catch (JSONException unused) {
        }
    }

    public static synchronized n a(Context context) {
        n nVar;
        Context applicationContext = context.getApplicationContext();
        synchronized (n.class) {
            nVar = f29069b;
            if (nVar == null) {
                nVar = new n(applicationContext);
                f29069b = nVar;
            }
        }
        return nVar;
        return nVar;
    }

    public synchronized void b() {
        b bVar = (b) this.f29070a;
        ReentrantLock reentrantLock = bVar.f29058a;
        reentrantLock.lock();
        try {
            bVar.f29059b.edit().clear().apply();
            reentrantLock.unlock();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public n(WebkitToCompatConverterBoundaryInterface webkitToCompatConverterBoundaryInterface) {
        this.f29070a = webkitToCompatConverterBoundaryInterface;
    }
}
