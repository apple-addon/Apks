package Ak;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f676a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Method f677b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<?> f678c;

    public p(Object obj, Method method, ArrayList arrayList) {
        this.f676a = obj;
        this.f677b = method;
        this.f678c = Collections.unmodifiableList(arrayList);
    }

    public final String toString() {
        return String.format("%s.%s() %s", A8.b.class.getName(), this.f677b.getName(), this.f678c);
    }
}
