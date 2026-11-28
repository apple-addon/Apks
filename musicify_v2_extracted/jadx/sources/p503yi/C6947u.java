package p503yi;

import Gj.A;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import kotlin.jvm.internal.l;
import p087dj.b;
import p308oi.a;

/* JADX INFO: renamed from: yi.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6947u implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C6951y f85791a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C6951y.a f85792b;

    public C6947u(C6951y.a aVar, C6951y c6951y) {
        this.f85791a = c6951y;
        this.f85792b = aVar;
    }

    @Override // p308oi.a
    public final Object invoke() {
        C6951y c6951y = this.f85791a;
        if (c6951y.f85799b.isAnonymousClass()) {
            return null;
        }
        b bVarA = c6951y.A();
        if (!bVarA.f56895c) {
            String strE = bVarA.f().e();
            l.f(strE, "asString(...)");
            return strE;
        }
        this.f85792b.getClass();
        Class<T> cls = c6951y.f85799b;
        String simpleName = cls.getSimpleName();
        Method enclosingMethod = cls.getEnclosingMethod();
        if (enclosingMethod != null) {
            return A.e0(simpleName, enclosingMethod.getName() + '$');
        }
        Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
        if (enclosingConstructor == null) {
            return A.d0('$', simpleName, simpleName);
        }
        return A.e0(simpleName, enclosingConstructor.getName() + '$');
    }
}
