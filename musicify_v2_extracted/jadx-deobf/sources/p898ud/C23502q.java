package p898ud;

import java.lang.annotation.Annotation;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;
import p035Bd.C0358g;
import p238L4.C3466h;
import p798od.AbstractC21183a;

/* JADX INFO: renamed from: ud.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C23502q {

    /* JADX INFO: renamed from: b */
    public static final C3466h[] f78565b = new C3466h[0];

    /* JADX INFO: renamed from: c */
    public static final Annotation[] f78566c = new Annotation[0];

    /* JADX INFO: renamed from: a */
    public final AbstractC21183a f78567a;

    public C23502q(AbstractC21183a abstractC21183a) {
        this.f78567a = abstractC21183a;
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC23498m m29791a(AbstractC23498m abstractC23498m, Annotation[] annotationArr) {
        for (Annotation annotation : annotationArr) {
            abstractC23498m = abstractC23498m.mo29776a(annotation);
            if (this.f78567a.mo27900X(annotation)) {
                abstractC23498m = m29794d(abstractC23498m, annotation);
            }
        }
        return abstractC23498m;
    }

    /* JADX INFO: renamed from: b */
    public final AbstractC23498m m29792b(Annotation[] annotationArr) {
        AbstractC23498m abstractC23498mMo29776a = AbstractC23498m.a.f78540b;
        for (Annotation annotation : annotationArr) {
            abstractC23498mMo29776a = abstractC23498mMo29776a.mo29776a(annotation);
            if (this.f78567a.mo27900X(annotation)) {
                abstractC23498mMo29776a = m29794d(abstractC23498mMo29776a, annotation);
            }
        }
        return abstractC23498mMo29776a;
    }

    /* JADX INFO: renamed from: c */
    public final AbstractC23498m m29793c(AbstractC23498m abstractC23498m, Annotation[] annotationArr) {
        for (Annotation annotation : annotationArr) {
            if (!abstractC23498m.mo29779d(annotation)) {
                abstractC23498m = abstractC23498m.mo29776a(annotation);
                AbstractC21183a abstractC21183a = this.f78567a;
                if (abstractC21183a.mo27900X(annotation)) {
                    for (Annotation annotation2 : C0358g.m583g(annotation.annotationType())) {
                        if (!(annotation2 instanceof Target) && !(annotation2 instanceof Retention) && !abstractC23498m.mo29779d(annotation2)) {
                            abstractC23498m = abstractC23498m.mo29776a(annotation2);
                            if (abstractC21183a.mo27900X(annotation2)) {
                                abstractC23498m = m29794d(abstractC23498m, annotation2);
                            }
                        }
                    }
                }
            }
        }
        return abstractC23498m;
    }

    /* JADX INFO: renamed from: d */
    public final AbstractC23498m m29794d(AbstractC23498m abstractC23498m, Annotation annotation) {
        for (Annotation annotation2 : C0358g.m583g(annotation.annotationType())) {
            if (!(annotation2 instanceof Target) && !(annotation2 instanceof Retention)) {
                if (!this.f78567a.mo27900X(annotation2)) {
                    abstractC23498m = abstractC23498m.mo29776a(annotation2);
                } else if (!abstractC23498m.mo29779d(annotation2)) {
                    abstractC23498m = m29794d(abstractC23498m.mo29776a(annotation2), annotation2);
                }
            }
        }
        return abstractC23498m;
    }
}
