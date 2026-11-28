package Bi;

import Hi.N;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import kotlin.coroutines.Continuation;
import p348qj.C6251n;
import p388sj.x;
import p426uj.AbstractC6314f;
import p503yi.AbstractC6943p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class q implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1470a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f1471b;

    public /* synthetic */ q(Object obj, int i10) {
        this.f1470a = i10;
        this.f1471b = obj;
    }

    @Override // p308oi.a
    public final Object invoke() {
        Type[] lowerBounds;
        switch (this.f1470a) {
            case 0:
                return ((N) this.f1471b).o0(s.f1485i).l();
            case 1:
                x xVar = (x) this.f1471b;
                C6251n c6251n = xVar.l;
                return p042bi.v.M0(c6251n.f74461a.f74445e.k(xVar.f75798x, c6251n.f74462b));
            case 2:
                return new AbstractC6314f.a(((AbstractC6314f) this.f1471b).g());
            default:
                AbstractC6943p abstractC6943p = (AbstractC6943p) this.f1471b;
                Type type = null;
                if (abstractC6943p.isSuspend()) {
                    Object objM0 = p042bi.v.m0(abstractC6943p.n().b());
                    ParameterizedType parameterizedType = objM0 instanceof ParameterizedType ? (ParameterizedType) objM0 : null;
                    if (kotlin.jvm.internal.l.c(parameterizedType != null ? parameterizedType.getRawType() : null, Continuation.class)) {
                        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                        kotlin.jvm.internal.l.f(actualTypeArguments, "getActualTypeArguments(...)");
                        Object objF0 = p042bi.n.f0(actualTypeArguments);
                        WildcardType wildcardType = objF0 instanceof WildcardType ? (WildcardType) objF0 : null;
                        if (wildcardType != null && (lowerBounds = wildcardType.getLowerBounds()) != null) {
                            type = (Type) p042bi.n.Q(lowerBounds);
                        }
                    }
                }
                return type == null ? abstractC6943p.n().getReturnType() : type;
        }
    }
}
