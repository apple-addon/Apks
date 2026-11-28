package p178i6;

import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.B;
import androidx.lifecycle.C;
import androidx.lifecycle.InterfaceC2910h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f extends AbstractC2922u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f59583b = new f();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f59584c = new a();

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements C {
        @Override // androidx.lifecycle.C
        public final AbstractC2922u getLifecycle() {
            return f.f59583b;
        }
    }

    @Override // androidx.lifecycle.AbstractC2922u
    public final void a(B b10) {
        if (!(b10 instanceof InterfaceC2910h)) {
            throw new IllegalArgumentException((b10 + " must implement androidx.lifecycle.DefaultLifecycleObserver.").toString());
        }
        InterfaceC2910h interfaceC2910h = (InterfaceC2910h) b10;
        a aVar = f59584c;
        interfaceC2910h.onCreate(aVar);
        interfaceC2910h.onStart(aVar);
        interfaceC2910h.onResume(aVar);
    }

    @Override // androidx.lifecycle.AbstractC2922u
    public final AbstractC2922u.b b() {
        return AbstractC2922u.b.RESUMED;
    }

    public final String toString() {
        return "coil.request.GlobalLifecycle";
    }

    @Override // androidx.lifecycle.AbstractC2922u
    public final void d(B b10) {
    }
}
