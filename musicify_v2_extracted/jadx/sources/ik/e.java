package ik;

import java.util.HashMap;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f59927a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f59928b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f59929c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f59930d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap f59931e = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f59932f;

    public static void c(e eVar, p445vi.d forClass, a aVar) {
        eVar.getClass();
        l.g(forClass, "forClass");
        HashMap map = eVar.f59927a;
        a aVar2 = (a) map.get(forClass);
        if (aVar2 != null && !aVar2.equals(aVar)) {
            throw new d("Contextual serializer or serializer provider for " + forClass + " already registered in this module");
        }
        map.put(forClass, aVar);
        l.g(forClass, "<this>");
        if (p287ni.a.h(forClass).isInterface()) {
            eVar.f59932f = true;
        }
    }

    public final c a() {
        return new c(this.f59927a, this.f59928b, this.f59929c, this.f59930d, this.f59931e, this.f59932f);
    }

    public final <T> void b(p445vi.d<T> kClass, p044bk.c<T> serializer) {
        l.g(kClass, "kClass");
        l.g(serializer, "serializer");
        c(this, kClass, new a.C0712a(serializer));
    }
}
