package p503yi;

import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference<ClassLoader> f85784a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f85785b;

    public q0(ClassLoader classLoader) {
        this.f85784a = new WeakReference<>(classLoader);
        this.f85785b = System.identityHashCode(classLoader);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof q0) && this.f85784a.get() == ((q0) obj).f85784a.get();
    }

    public final int hashCode() {
        return this.f85785b;
    }

    public final String toString() {
        String string;
        ClassLoader classLoader = this.f85784a.get();
        return (classLoader == null || (string = classLoader.toString()) == null) ? "<null>" : string;
    }
}
