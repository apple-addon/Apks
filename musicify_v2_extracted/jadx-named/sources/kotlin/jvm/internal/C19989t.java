package kotlin.jvm.internal;

/* JADX INFO: renamed from: kotlin.jvm.internal.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19989t implements InterfaceC19973d {

    /* JADX INFO: renamed from: a */
    public final Class<?> f64606a;

    public C19989t(Class jClass) {
        C19981l.m26525g(jClass, "jClass");
        this.f64606a = jClass;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C19989t) {
            return C19981l.m26521c(this.f64606a, ((C19989t) obj).f64606a);
        }
        return false;
    }

    @Override // kotlin.jvm.internal.InterfaceC19973d
    /* JADX INFO: renamed from: g */
    public final Class<?> mo26511g() {
        return this.f64606a;
    }

    public final int hashCode() {
        return this.f64606a.hashCode();
    }

    public final String toString() {
        return this.f64606a + " (Kotlin reflection is not available)";
    }
}
