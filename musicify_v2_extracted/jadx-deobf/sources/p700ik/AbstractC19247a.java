package p700ik;

import java.util.List;
import kotlin.jvm.internal.C19981l;
import p569bk.InterfaceC10091c;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: ik.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC19247a {

    /* JADX INFO: renamed from: ik.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19247a {

        /* JADX INFO: renamed from: a */
        public final InterfaceC10091c<?> f61485a;

        public a(InterfaceC10091c<?> serializer) {
            C19981l.m26525g(serializer, "serializer");
            this.f61485a = serializer;
        }

        @Override // p700ik.AbstractC19247a
        /* JADX INFO: renamed from: a */
        public final InterfaceC10091c<?> mo25603a(List<? extends InterfaceC10091c<?>> typeArgumentsSerializers) {
            C19981l.m26525g(typeArgumentsSerializers, "typeArgumentsSerializers");
            return this.f61485a;
        }

        public final boolean equals(Object obj) {
            return (obj instanceof a) && C19981l.m26521c(((a) obj).f61485a, this.f61485a);
        }

        public final int hashCode() {
            return this.f61485a.hashCode();
        }
    }

    /* JADX INFO: renamed from: ik.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC19247a {

        /* JADX INFO: renamed from: a */
        public final InterfaceC21233l<List<? extends InterfaceC10091c<?>>, InterfaceC10091c<?>> f61486a;

        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC21233l<? super List<? extends InterfaceC10091c<?>>, ? extends InterfaceC10091c<?>> provider) {
            C19981l.m26525g(provider, "provider");
            this.f61486a = provider;
        }

        @Override // p700ik.AbstractC19247a
        /* JADX INFO: renamed from: a */
        public final InterfaceC10091c<?> mo25603a(List<? extends InterfaceC10091c<?>> typeArgumentsSerializers) {
            C19981l.m26525g(typeArgumentsSerializers, "typeArgumentsSerializers");
            return this.f61486a.invoke(typeArgumentsSerializers);
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract InterfaceC10091c<?> mo25603a(List<? extends InterfaceC10091c<?>> list);
}
