package kotlin.jvm.internal;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class t implements InterfaceC5260d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class<?> f62988a;

    public t(Class jClass) {
        l.g(jClass, "jClass");
        this.f62988a = jClass;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof t) {
            return l.c(this.f62988a, ((t) obj).f62988a);
        }
        return false;
    }

    @Override // kotlin.jvm.internal.InterfaceC5260d
    public final Class<?> g() {
        return this.f62988a;
    }

    public final int hashCode() {
        return this.f62988a.hashCode();
    }

    public final String toString() {
        return this.f62988a + " (Kotlin reflection is not available)";
    }
}
