package U1;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f21758a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f21759b = new LinkedHashMap();

    public D(Object obj) {
        this.f21758a = obj;
    }

    public Object a() {
        return this.f21758a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof D) && kotlin.jvm.internal.l.c(a(), ((D) obj).a());
    }

    public final int hashCode() {
        return a().hashCode();
    }
}
