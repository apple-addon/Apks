package gk;

import fk.C4961d;
import fk.C4962e;
import java.lang.annotation.Annotation;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements p044bk.c<C5006d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f58905a = new f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f58906b = a.f58907b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p088dk.e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f58907b = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final String f58908c = "kotlinx.serialization.json.JsonArray";

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C4961d f58909a = new C4961d(n.f58932a.getDescriptor());

        @Override // p088dk.e
        public final boolean b() {
            this.f58909a.getClass();
            return false;
        }

        @Override // p088dk.e
        public final int c(String name) {
            kotlin.jvm.internal.l.g(name, "name");
            return this.f58909a.c(name);
        }

        @Override // p088dk.e
        public final int d() {
            this.f58909a.getClass();
            return 1;
        }

        @Override // p088dk.e
        public final String e(int i10) {
            this.f58909a.getClass();
            return String.valueOf(i10);
        }

        @Override // p088dk.e
        public final List<Annotation> f(int i10) {
            this.f58909a.f(i10);
            return p042bi.x.f36258a;
        }

        @Override // p088dk.e
        public final p088dk.e g(int i10) {
            return this.f58909a.g(i10);
        }

        @Override // p088dk.e
        public final List<Annotation> getAnnotations() {
            this.f58909a.getClass();
            return p042bi.x.f36258a;
        }

        @Override // p088dk.e
        public final p088dk.i getKind() {
            this.f58909a.getClass();
            return dk.j.b.f56977a;
        }

        @Override // p088dk.e
        public final String h() {
            return f58908c;
        }

        @Override // p088dk.e
        public final boolean i(int i10) {
            this.f58909a.i(i10);
            return false;
        }

        @Override // p088dk.e
        public final boolean isInline() {
            this.f58909a.getClass();
            return false;
        }
    }

    @Override // p044bk.b
    public final Object deserialize(ek.c decoder) {
        kotlin.jvm.internal.l.g(decoder, "decoder");
        O2.j.b(decoder);
        return new C5006d((List) new C4962e(n.f58932a).deserialize(decoder));
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
        return f58906b;
    }

    @Override // p044bk.j
    public final void serialize(ek.d encoder, Object obj) {
        C5006d value = (C5006d) obj;
        kotlin.jvm.internal.l.g(encoder, "encoder");
        kotlin.jvm.internal.l.g(value, "value");
        O2.j.c(encoder);
        n nVar = n.f58932a;
        C4961d c4961d = new C4961d(nVar.getDescriptor());
        int size = value.size();
        ek.b bVarT = encoder.t(c4961d);
        Iterator<l> it = value.iterator();
        for (int i10 = 0; i10 < size; i10++) {
            bVarT.v(c4961d, i10, nVar, it.next());
        }
        bVarT.c(c4961d);
    }
}
