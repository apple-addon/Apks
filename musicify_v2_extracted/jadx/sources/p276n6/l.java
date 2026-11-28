package p276n6;

import X5.n;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import com.apple.android.music.library3.librarypin.o;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import p138g6.b;
import p158h6.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l implements ComponentCallbacks2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference<n> f65756a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f65757b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public f f65758c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f65759d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f65760e = true;

    public l(n nVar) {
        this.f65756a = new WeakReference<>(nVar);
    }

    public final synchronized void a() {
        Unit unit;
        try {
            n nVar = this.f65756a.get();
            if (nVar != null) {
                if (this.f65758c == null) {
                    f fVarC = nVar.f25837d.f65750b ? o.c(nVar.f25834a, this, nVar.f25838e) : new H1.n(7);
                    this.f65758c = fVarC;
                    this.f65760e = fVarC.b();
                }
                unit = Unit.f62964a;
            } else {
                unit = null;
            }
            if (unit == null) {
                b();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void b() {
        try {
            if (this.f65759d) {
                return;
            }
            this.f65759d = true;
            Context context = this.f65757b;
            if (context != null) {
                context.unregisterComponentCallbacks(this);
            }
            f fVar = this.f65758c;
            if (fVar != null) {
                fVar.shutdown();
            }
            this.f65756a.clear();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.content.ComponentCallbacks
    public final synchronized void onConfigurationChanged(Configuration configuration) {
        try {
            if ((this.f65756a.get() != null ? Unit.f62964a : null) == null) {
                b();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.content.ComponentCallbacks
    public final synchronized void onLowMemory() {
        onTrimMemory(80);
    }

    @Override // android.content.ComponentCallbacks2
    public final synchronized void onTrimMemory(int i10) {
        Unit unit;
        try {
            n nVar = this.f65756a.get();
            if (nVar != null) {
                b bVar = (b) nVar.f25836c.getValue();
                if (bVar != null) {
                    bVar.a(i10);
                }
                unit = Unit.f62964a;
            } else {
                unit = null;
            }
            if (unit == null) {
                b();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
