package p980yi;

import ai.C8537n;
import dj.C18163b;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p106Ei.C1167u;
import p106Ei.InterfaceC1138e;
import p210Ji.C2934f;
import p210Ji.C2938j;
import p495Xi.C7849a;
import p803oi.InterfaceC21222a;
import p838qj.C22856l;
import vi.InterfaceC23823l;

/* JADX INFO: renamed from: yi.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25492r implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final C25499y f87689a;

    public C25492r(C25499y c25499y) {
        this.f87689a = c25499y;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [ai.k, java.lang.Object] */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() throws InvocationTargetException {
        C7849a c7849a;
        int i10 = C25499y.f87701d;
        C25499y c25499y = this.f87689a;
        C18163b c18163bM31635A = c25499y.m31635A();
        C25499y.a aVar = (C25499y.a) c25499y.f87703c.getValue();
        aVar.getClass();
        InterfaceC23823l<Object> interfaceC23823l = AbstractC25437E.a.f87549b[0];
        Object objInvoke = aVar.f87550a.invoke();
        C19981l.m26524f(objInvoke, "getValue(...)");
        C2938j c2938j = (C2938j) objInvoke;
        C22856l c22856l = c2938j.f9530a;
        boolean z10 = c18163bM31635A.f58404c;
        Class<T> cls = c25499y.f87702b;
        InterfaceC1138e interfaceC1138eM29163b = (z10 && cls.isAnnotationPresent(Metadata.class)) ? c22856l.m29163b(c18163bM31635A) : C1167u.m1964a(c22856l.f76156b, c18163bM31635A);
        if (interfaceC1138eM29163b != null) {
            return interfaceC1138eM29163b;
        }
        if (cls.isSynthetic()) {
            return C25499y.m31634z(c18163bM31635A, c2938j);
        }
        C2934f c2934fM4769a = C2934f.a.m4769a(cls);
        C7849a.a aVar2 = (c2934fM4769a == null || (c7849a = c2934fM4769a.f9525b) == null) ? null : c7849a.f26786a;
        switch (aVar2 == null ? -1 : C25499y.b.f87716a[aVar2.ordinal()]) {
            case -1:
            case 6:
                throw new C25473h0("Unresolved class: " + cls + " (kind = " + aVar2 + ')');
            case 0:
            default:
                throw new C8537n();
            case 1:
            case 2:
            case 3:
            case 4:
                return C25499y.m31634z(c18163bM31635A, c2938j);
            case 5:
                throw new C25473h0("Unknown class: " + cls + " (kind = " + aVar2 + ')');
        }
    }
}
