package p980yi;

import dj.C18163b;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1708A;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: yi.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25495u implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final C25499y f87694a;

    /* JADX INFO: renamed from: b */
    public final C25499y.a f87695b;

    public C25495u(C25499y.a aVar, C25499y c25499y) {
        this.f87694a = c25499y;
        this.f87695b = aVar;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        C25499y c25499y = this.f87694a;
        if (c25499y.f87702b.isAnonymousClass()) {
            return null;
        }
        C18163b c18163bM31635A = c25499y.m31635A();
        if (!c18163bM31635A.f58404c) {
            String strM24185e = c18163bM31635A.m24164f().m24185e();
            C19981l.m26524f(strM24185e, "asString(...)");
            return strM24185e;
        }
        this.f87695b.getClass();
        Class<T> cls = c25499y.f87702b;
        String simpleName = cls.getSimpleName();
        Method enclosingMethod = cls.getEnclosingMethod();
        if (enclosingMethod != null) {
            return C1708A.m2874e0(simpleName, enclosingMethod.getName() + '$');
        }
        Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
        if (enclosingConstructor == null) {
            return C1708A.m2873d0('$', simpleName, simpleName);
        }
        return C1708A.m2874e0(simpleName, enclosingConstructor.getName() + '$');
    }
}
