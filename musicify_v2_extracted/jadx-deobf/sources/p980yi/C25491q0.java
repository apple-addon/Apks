package p980yi;

import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: yi.q0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25491q0 {

    /* JADX INFO: renamed from: a */
    public final WeakReference<ClassLoader> f87687a;

    /* JADX INFO: renamed from: b */
    public final int f87688b;

    public C25491q0(ClassLoader classLoader) {
        this.f87687a = new WeakReference<>(classLoader);
        this.f87688b = System.identityHashCode(classLoader);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C25491q0) && this.f87687a.get() == ((C25491q0) obj).f87687a.get();
    }

    public final int hashCode() {
        return this.f87688b;
    }

    public final String toString() {
        String string;
        ClassLoader classLoader = this.f87687a.get();
        return (classLoader == null || (string = classLoader.toString()) == null) ? "<null>" : string;
    }
}
