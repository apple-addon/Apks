package androidx.datastore.preferences.protobuf;

import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class J<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a<K, V> f30615a;

    /* JADX INFO: compiled from: MusicApp */
    public static class a<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final q0 f30616a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final q0 f30617b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final N2.g f30618c;

        public a(q0 q0Var, q0 q0Var2, N2.g gVar) {
            this.f30616a = q0Var;
            this.f30617b = q0Var2;
            this.f30618c = gVar;
        }
    }

    public J(q0 q0Var, q0 q0Var2, N2.g gVar) {
        this.f30615a = new a<>(q0Var, q0Var2, gVar);
    }

    public static <K, V> int a(a<K, V> aVar, K k10, V v9) {
        return C2845s.b(aVar.f30617b, 2, v9) + C2845s.b(aVar.f30616a, 1, k10);
    }

    public static <K, V> void b(AbstractC2838k abstractC2838k, a<K, V> aVar, K k10, V v9) throws IOException {
        C2845s.k(abstractC2838k, aVar.f30616a, 1, k10);
        C2845s.k(abstractC2838k, aVar.f30617b, 2, v9);
    }
}
