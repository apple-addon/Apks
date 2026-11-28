package androidx.lifecycle;

import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class O implements A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final B f31463a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C2906d.a f31464b;

    public O(B b10) {
        this.f31463a = b10;
        C2906d c2906d = C2906d.f31537c;
        Class<?> cls = b10.getClass();
        C2906d.a aVar = (C2906d.a) c2906d.f31538a.get(cls);
        this.f31464b = aVar == null ? c2906d.a(cls, null) : aVar;
    }

    @Override // androidx.lifecycle.A
    public final void i(C c10, AbstractC2922u.a aVar) {
        HashMap map = this.f31464b.f31540a;
        List list = (List) map.get(aVar);
        B b10 = this.f31463a;
        C2906d.a.a(list, c10, aVar, b10);
        C2906d.a.a((List) map.get(AbstractC2922u.a.ON_ANY), c10, aVar, b10);
    }
}
