package p688i6;

import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.InterfaceC9130B;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9170h;

/* JADX INFO: renamed from: i6.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19101f extends AbstractC9187u {

    /* JADX INFO: renamed from: b */
    public static final C19101f f61146b = new C19101f();

    /* JADX INFO: renamed from: c */
    public static final a f61147c = new a();

    /* JADX INFO: renamed from: i6.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC9131C {
        @Override // androidx.lifecycle.InterfaceC9131C
        public final AbstractC9187u getLifecycle() {
            return C19101f.f61146b;
        }
    }

    @Override // androidx.lifecycle.AbstractC9187u
    /* JADX INFO: renamed from: a */
    public final void mo12769a(InterfaceC9130B interfaceC9130B) {
        if (!(interfaceC9130B instanceof InterfaceC9170h)) {
            throw new IllegalArgumentException((interfaceC9130B + " must implement androidx.lifecycle.DefaultLifecycleObserver.").toString());
        }
        InterfaceC9170h interfaceC9170h = (InterfaceC9170h) interfaceC9130B;
        a aVar = f61147c;
        interfaceC9170h.onCreate(aVar);
        interfaceC9170h.onStart(aVar);
        interfaceC9170h.onResume(aVar);
    }

    @Override // androidx.lifecycle.AbstractC9187u
    /* JADX INFO: renamed from: b */
    public final AbstractC9187u.b mo12770b() {
        return AbstractC9187u.b.RESUMED;
    }

    public final String toString() {
        return "coil.request.GlobalLifecycle";
    }

    @Override // androidx.lifecycle.AbstractC9187u
    /* JADX INFO: renamed from: d */
    public final void mo12772d(InterfaceC9130B interfaceC9130B) {
    }
}
