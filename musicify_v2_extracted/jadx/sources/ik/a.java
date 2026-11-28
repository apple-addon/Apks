package ik;

import java.util.List;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a {

    /* JADX INFO: renamed from: ik.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0712a extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p044bk.c<?> f59917a;

        public C0712a(p044bk.c<?> serializer) {
            l.g(serializer, "serializer");
            this.f59917a = serializer;
        }

        @Override // ik.a
        public final p044bk.c<?> a(List<? extends p044bk.c<?>> typeArgumentsSerializers) {
            l.g(typeArgumentsSerializers, "typeArgumentsSerializers");
            return this.f59917a;
        }

        public final boolean equals(Object obj) {
            return (obj instanceof C0712a) && l.c(((C0712a) obj).f59917a, this.f59917a);
        }

        public final int hashCode() {
            return this.f59917a.hashCode();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p308oi.l<List<? extends p044bk.c<?>>, p044bk.c<?>> f59918a;

        /* JADX WARN: Multi-variable type inference failed */
        public b(p308oi.l<? super List<? extends p044bk.c<?>>, ? extends p044bk.c<?>> provider) {
            l.g(provider, "provider");
            this.f59918a = provider;
        }

        @Override // ik.a
        public final p044bk.c<?> a(List<? extends p044bk.c<?>> typeArgumentsSerializers) {
            l.g(typeArgumentsSerializers, "typeArgumentsSerializers");
            return this.f59918a.invoke(typeArgumentsSerializers);
        }
    }

    public abstract p044bk.c<?> a(List<? extends p044bk.c<?>> list);
}
