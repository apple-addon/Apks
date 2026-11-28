package p020Ak;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p008A8.InterfaceC0091b;

/* JADX INFO: renamed from: Ak.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0198p {

    /* JADX INFO: renamed from: a */
    public final Object f653a;

    /* JADX INFO: renamed from: b */
    public final Method f654b;

    /* JADX INFO: renamed from: c */
    public final List<?> f655c;

    public C0198p(Object obj, Method method, ArrayList arrayList) {
        this.f653a = obj;
        this.f654b = method;
        this.f655c = Collections.unmodifiableList(arrayList);
    }

    public final String toString() {
        return String.format("%s.%s() %s", InterfaceC0091b.class.getName(), this.f654b.getName(), this.f655c);
    }
}
