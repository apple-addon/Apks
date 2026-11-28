package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import p276N2.C3810g;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8900J<K, V> {

    /* JADX INFO: renamed from: a */
    public final a<K, V> f31069a;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.J$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a<K, V> {

        /* JADX INFO: renamed from: a */
        public final EnumC8949q0 f31070a;

        /* JADX INFO: renamed from: b */
        public final EnumC8949q0 f31071b;

        /* JADX INFO: renamed from: c */
        public final C3810g f31072c;

        public a(EnumC8949q0 enumC8949q0, EnumC8949q0 enumC8949q1, C3810g c3810g) {
            this.f31070a = enumC8949q0;
            this.f31071b = enumC8949q1;
            this.f31072c = c3810g;
        }
    }

    public C8900J(EnumC8949q0 enumC8949q0, EnumC8949q0 enumC8949q1, C3810g c3810g) {
        this.f31069a = new a<>(enumC8949q0, enumC8949q1, c3810g);
    }

    /* JADX INFO: renamed from: a */
    public static <K, V> int m11736a(a<K, V> aVar, K k10, V v9) {
        return C8952s.m12054b(aVar.f31071b, 2, v9) + C8952s.m12054b(aVar.f31070a, 1, k10);
    }

    /* JADX INFO: renamed from: b */
    public static <K, V> void m11737b(AbstractC8936k abstractC8936k, a<K, V> aVar, K k10, V v9) throws IOException {
        C8952s.m12058k(abstractC8936k, aVar.f31070a, 1, k10);
        C8952s.m12058k(abstractC8936k, aVar.f31071b, 2, v9);
    }
}
