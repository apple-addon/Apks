package p040Bi;

import bi.C10075n;
import bi.C10083v;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p168Hi.C1990N;
import p803oi.InterfaceC21222a;
import p838qj.C22858n;
import p903uj.AbstractC23575f;
import p980yi.AbstractC25488p;
import sj.C23233x;

/* JADX INFO: renamed from: Bi.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0426q implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1458a;

    /* JADX INFO: renamed from: b */
    public final Object f1459b;

    public /* synthetic */ C0426q(Object obj, int i10) {
        this.f1458a = i10;
        this.f1459b = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        Type[] lowerBounds;
        switch (this.f1458a) {
            case 0:
                return ((C1990N) this.f1459b).mo1817o0(C0428s.f1473i).mo1840l();
            case 1:
                C23233x c23233x = (C23233x) this.f1459b;
                C22858n c22858n = c23233x.f77534l;
                return C10083v.m14426M0(c22858n.f76176a.f76159e.mo9925k(c23233x.f77535x, c22858n.f76177b));
            case 2:
                return new AbstractC23575f.a(((AbstractC23575f) this.f1459b).mo1237g());
            default:
                AbstractC25488p abstractC25488p = (AbstractC25488p) this.f1459b;
                Type type = null;
                if (abstractC25488p.isSuspend()) {
                    Object objM14457m0 = C10083v.m14457m0(abstractC25488p.mo31585n().mo32298b());
                    ParameterizedType parameterizedType = objM14457m0 instanceof ParameterizedType ? (ParameterizedType) objM14457m0 : null;
                    if (C19981l.m26521c(parameterizedType != null ? parameterizedType.getRawType() : null, Continuation.class)) {
                        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                        C19981l.m26524f(actualTypeArguments, "getActualTypeArguments(...)");
                        Object objM14372f0 = C10075n.m14372f0(actualTypeArguments);
                        WildcardType wildcardType = objM14372f0 instanceof WildcardType ? (WildcardType) objM14372f0 : null;
                        if (wildcardType != null && (lowerBounds = wildcardType.getLowerBounds()) != null) {
                            type = (Type) C10075n.m14357Q(lowerBounds);
                        }
                    }
                }
                return type == null ? abstractC25488p.mo31585n().getReturnType() : type;
        }
    }
}
