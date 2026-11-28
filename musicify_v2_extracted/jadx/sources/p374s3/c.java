package p374s3;

import androidx.lifecycle.b0;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import p308oi.l;
import p445vi.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f75179a = new LinkedHashMap();

    public final <T extends b0> void a(d<T> clazz, l<? super a, ? extends T> lVar) {
        kotlin.jvm.internal.l.g(clazz, "clazz");
        LinkedHashMap linkedHashMap = this.f75179a;
        if (!linkedHashMap.containsKey(clazz)) {
            linkedHashMap.put(clazz, new e(clazz, lVar));
            return;
        }
        throw new IllegalArgumentException(("A `initializer` with the same `clazz` has already been added: " + clazz.h() + '.').toString());
    }

    public final b b() {
        Collection initializers = this.f75179a.values();
        kotlin.jvm.internal.l.g(initializers, "initializers");
        e[] eVarArr = (e[]) initializers.toArray(new e[0]);
        return new b((e[]) Arrays.copyOf(eVarArr, eVarArr.length));
    }
}
