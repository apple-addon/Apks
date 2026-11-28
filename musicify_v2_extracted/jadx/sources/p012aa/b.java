package p012aa;

import Z9.a;
import java.util.ArrayList;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f28929a = new ArrayList();

    @Override // Z9.a
    public final void a(a.InterfaceC0318a interfaceC0318a) {
        this.f28929a.add(interfaceC0318a);
    }

    @Override // Z9.a
    public final String c() {
        return null;
    }

    @Override // Z9.a
    public final p458wc.a[] d() {
        return new p458wc.a[0];
    }

    @Override // Z9.a
    public final String e() {
        return "";
    }

    @Override // Z9.a
    public final void f(a.InterfaceC0318a listener) {
        l.g(listener, "listener");
        this.f28929a.remove(listener);
    }

    @Override // Z9.a
    public final boolean k() {
        return false;
    }

    @Override // Z9.a
    public final void b() {
    }

    @Override // Z9.a
    public final void setVolume(float f10) {
    }
}
