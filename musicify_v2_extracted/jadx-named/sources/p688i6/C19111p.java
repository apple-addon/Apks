package p688i6;

import bi.C10086y;
import java.util.Map;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: i6.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19111p {

    /* JADX INFO: renamed from: b */
    public static final C19111p f61232b = new C19111p(C10086y.f36820a);

    /* JADX INFO: renamed from: a */
    public final Map<Class<?>, Object> f61233a;

    public C19111p(Map<Class<?>, ? extends Object> map) {
        this.f61233a = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19111p) {
            return C19981l.m26521c(this.f61233a, ((C19111p) obj).f61233a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f61233a.hashCode();
    }

    public final String toString() {
        return "Tags(tags=" + this.f61233a + ')';
    }
}
