package p775n6;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import com.apple.android.music.library3.librarypin.C13017o;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import p152H1.C1878n;
import p483X5.C7675n;
import p654g6.InterfaceC18676b;
import p667h6.InterfaceC18880f;

/* JADX INFO: renamed from: n6.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ComponentCallbacks2C20763l implements ComponentCallbacks2 {

    /* JADX INFO: renamed from: a */
    public final WeakReference<C7675n> f67412a;

    /* JADX INFO: renamed from: b */
    public Context f67413b;

    /* JADX INFO: renamed from: c */
    public InterfaceC18880f f67414c;

    /* JADX INFO: renamed from: d */
    public boolean f67415d;

    /* JADX INFO: renamed from: e */
    public boolean f67416e = true;

    public ComponentCallbacks2C20763l(C7675n c7675n) {
        this.f67412a = new WeakReference<>(c7675n);
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m27355a() {
        Unit unit;
        try {
            C7675n c7675n = this.f67412a.get();
            if (c7675n != null) {
                if (this.f67414c == null) {
                    InterfaceC18880f interfaceC18880fM16728c = c7675n.f26186d.f67406b ? C13017o.m16728c(c7675n.f26183a, this, c7675n.f26187e) : new C1878n(7);
                    this.f67414c = interfaceC18880fM16728c;
                    this.f67416e = interfaceC18880fM16728c.mo3127b();
                }
                unit = Unit.f64582a;
            } else {
                unit = null;
            }
            if (unit == null) {
                m27356b();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m27356b() {
        try {
            if (this.f67415d) {
                return;
            }
            this.f67415d = true;
            Context context = this.f67413b;
            if (context != null) {
                context.unregisterComponentCallbacks(this);
            }
            InterfaceC18880f interfaceC18880f = this.f67414c;
            if (interfaceC18880f != null) {
                interfaceC18880f.shutdown();
            }
            this.f67412a.clear();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.content.ComponentCallbacks
    public final synchronized void onConfigurationChanged(Configuration configuration) {
        try {
            if ((this.f67412a.get() != null ? Unit.f64582a : null) == null) {
                m27356b();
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
            C7675n c7675n = this.f67412a.get();
            if (c7675n != null) {
                InterfaceC18676b interfaceC18676b = (InterfaceC18676b) c7675n.f26185c.getValue();
                if (interfaceC18676b != null) {
                    interfaceC18676b.mo24803a(i10);
                }
                unit = Unit.f64582a;
            } else {
                unit = null;
            }
            if (unit == null) {
                m27356b();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
