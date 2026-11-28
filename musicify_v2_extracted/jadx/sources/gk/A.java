package gk;

import fk.K;
import fk.o0;
import java.lang.annotation.Annotation;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class A implements p044bk.c<y> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final A f58892a = new A();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f58893b = a.f58894b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p088dk.e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f58894b = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final String f58895c = "kotlinx.serialization.json.JsonObject";

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ K f58896a;

        public a() {
            o0 o0Var = o0.f58340a;
            this.f58896a = p066ck.a.a(n.f58932a).f58274c;
        }

        @Override // p088dk.e
        public final boolean b() {
            this.f58896a.getClass();
            return false;
        }

        @Override // p088dk.e
        public final int c(String name) {
            kotlin.jvm.internal.l.g(name, "name");
            return this.f58896a.c(name);
        }

        @Override // p088dk.e
        public final int d() {
            this.f58896a.getClass();
            return 2;
        }

        @Override // p088dk.e
        public final String e(int i10) {
            this.f58896a.getClass();
            return String.valueOf(i10);
        }

        @Override // p088dk.e
        public final List<Annotation> f(int i10) {
            this.f58896a.f(i10);
            return p042bi.x.f36258a;
        }

        @Override // p088dk.e
        public final p088dk.e g(int i10) {
            return this.f58896a.g(i10);
        }

        @Override // p088dk.e
        public final List<Annotation> getAnnotations() {
            this.f58896a.getClass();
            return p042bi.x.f36258a;
        }

        @Override // p088dk.e
        public final p088dk.i getKind() {
            this.f58896a.getClass();
            return dk.j.c.f56978a;
        }

        @Override // p088dk.e
        public final String h() {
            return f58895c;
        }

        @Override // p088dk.e
        public final boolean i(int i10) {
            this.f58896a.i(i10);
            return false;
        }

        @Override // p088dk.e
        public final boolean isInline() {
            this.f58896a.getClass();
            return false;
        }
    }

    @Override // p044bk.b
    public final Object deserialize(ek.c decoder) {
        kotlin.jvm.internal.l.g(decoder, "decoder");
        O2.j.b(decoder);
        o0 o0Var = o0.f58340a;
        return new y(p066ck.a.a(n.f58932a).deserialize(decoder));
    }

    @Override // p044bk.j, p044bk.b
    public final p088dk.e getDescriptor() {
        return f58893b;
    }

    @Override // p044bk.j
    public final void serialize(ek.d encoder, Object obj) {
        y value = (y) obj;
        kotlin.jvm.internal.l.g(encoder, "encoder");
        kotlin.jvm.internal.l.g(value, "value");
        O2.j.c(encoder);
        o0 o0Var = o0.f58340a;
        p066ck.a.a(n.f58932a).serialize(encoder, value);
    }
}
