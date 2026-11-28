package p044bk;

import F7.C1127f;
import fk.AbstractC4957b;
import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.jvm.internal.l;
import p020ai.m;
import p042bi.x;
import p088dk.e;
import p242la.C5335f0;
import p445vi.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f<T> extends AbstractC4957b<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d<T> f36347a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<? extends Annotation> f36348b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f36349c;

    public f(d<T> baseClass) {
        l.g(baseClass, "baseClass");
        this.f36347a = baseClass;
        this.f36348b = x.f36258a;
        this.f36349c = p020ai.l.a(m.PUBLICATION, new C1127f(this, 5));
    }

    @Override // fk.AbstractC4957b
    public final d<T> c() {
        return this.f36347a;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
    @Override // p044bk.j, p044bk.b
    public final e getDescriptor() {
        return (e) this.f36349c.getValue();
    }

    public final String toString() {
        return "kotlinx.serialization.PolymorphicSerializer(baseClass: " + this.f36347a + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public f(d<T> baseClass, Annotation[] annotationArr) {
        this(baseClass);
        l.g(baseClass, "baseClass");
        this.f36348b = C5335f0.d(annotationArr);
    }
}
