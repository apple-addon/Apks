package p422ud;

import Bd.g;
import L4.h;
import java.lang.annotation.Annotation;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;
import p303od.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h[] f76813b = new h[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Annotation[] f76814c = new Annotation[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f76815a;

    public q(a aVar) {
        this.f76815a = aVar;
    }

    public final m a(m mVar, Annotation[] annotationArr) {
        for (Annotation annotation : annotationArr) {
            mVar = mVar.a(annotation);
            if (this.f76815a.X(annotation)) {
                mVar = d(mVar, annotation);
            }
        }
        return mVar;
    }

    public final m b(Annotation[] annotationArr) {
        m mVarA = m.a.f76788b;
        for (Annotation annotation : annotationArr) {
            mVarA = mVarA.a(annotation);
            if (this.f76815a.X(annotation)) {
                mVarA = d(mVarA, annotation);
            }
        }
        return mVarA;
    }

    public final m c(m mVar, Annotation[] annotationArr) {
        for (Annotation annotation : annotationArr) {
            if (!mVar.d(annotation)) {
                mVar = mVar.a(annotation);
                a aVar = this.f76815a;
                if (aVar.X(annotation)) {
                    for (Annotation annotation2 : g.g(annotation.annotationType())) {
                        if (!(annotation2 instanceof Target) && !(annotation2 instanceof Retention) && !mVar.d(annotation2)) {
                            mVar = mVar.a(annotation2);
                            if (aVar.X(annotation2)) {
                                mVar = d(mVar, annotation2);
                            }
                        }
                    }
                }
            }
        }
        return mVar;
    }

    public final m d(m mVar, Annotation annotation) {
        for (Annotation annotation2 : g.g(annotation.annotationType())) {
            if (!(annotation2 instanceof Target) && !(annotation2 instanceof Retention)) {
                if (!this.f76815a.X(annotation2)) {
                    mVar = mVar.a(annotation2);
                } else if (!mVar.d(annotation2)) {
                    mVar = d(mVar.a(annotation2), annotation2);
                }
            }
        }
        return mVar;
    }
}
