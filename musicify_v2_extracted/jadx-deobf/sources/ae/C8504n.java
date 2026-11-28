package ae;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import java.util.concurrent.locks.ReentrantLock;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;
import org.json.JSONException;

/* JADX INFO: renamed from: ae.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C8504n {

    /* JADX INFO: renamed from: b */
    public static C8504n f29483b;

    /* JADX INFO: renamed from: a */
    public final Object f29484a;

    public C8504n(Context context) {
        String strM11015e;
        C8492b c8492bM11010a = C8492b.m11010a(context);
        this.f29484a = c8492bM11010a;
        c8492bM11010a.m11012b();
        String strM11015e2 = c8492bM11010a.m11015e("defaultGoogleSignInAccount");
        if (TextUtils.isEmpty(strM11015e2) || (strM11015e = c8492bM11010a.m11015e(C8492b.m11011f("googleSignInOptions", strM11015e2))) == null) {
            return;
        }
        try {
            GoogleSignInOptions.m20329a0(strM11015e);
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C8504n m11021a(Context context) {
        C8504n c8504n;
        Context applicationContext = context.getApplicationContext();
        synchronized (C8504n.class) {
            c8504n = f29483b;
            if (c8504n == null) {
                c8504n = new C8504n(applicationContext);
                f29483b = c8504n;
            }
        }
        return c8504n;
        return c8504n;
    }

    /* JADX INFO: renamed from: b */
    public synchronized void m11022b() {
        C8492b c8492b = (C8492b) this.f29484a;
        ReentrantLock reentrantLock = c8492b.f29472a;
        reentrantLock.lock();
        try {
            c8492b.f29473b.edit().clear().apply();
            reentrantLock.unlock();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public C8504n(WebkitToCompatConverterBoundaryInterface webkitToCompatConverterBoundaryInterface) {
        this.f29484a = webkitToCompatConverterBoundaryInterface;
    }
}
