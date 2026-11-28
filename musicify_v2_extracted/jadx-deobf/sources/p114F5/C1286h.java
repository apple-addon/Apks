package p114F5;

import de.AbstractC18125f;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: F5.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1286h<T> extends AbstractC18125f {

    /* JADX INFO: renamed from: b */
    public final T f3909b;

    /* JADX INFO: renamed from: c */
    public final String f3910c;

    /* JADX INFO: renamed from: d */
    public final EnumC1287i f3911d;

    /* JADX INFO: renamed from: e */
    public final C1279a f3912e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1286h(Object value, EnumC1287i verificationMode, C1279a c1279a) {
        super(2);
        C19981l.m26525g(value, "value");
        C19981l.m26525g(verificationMode, "verificationMode");
        this.f3909b = value;
        this.f3910c = "e";
        this.f3911d = verificationMode;
        this.f3912e = c1279a;
    }

    @Override // de.AbstractC18125f
    /* JADX INFO: renamed from: F0 */
    public final T mo2244F0() {
        return this.f3909b;
    }

    @Override // de.AbstractC18125f
    /* JADX INFO: renamed from: b1 */
    public final AbstractC18125f mo2245b1(String str, InterfaceC21233l<? super T, Boolean> interfaceC21233l) {
        T t9 = this.f3909b;
        return interfaceC21233l.invoke(t9).booleanValue() ? this : new C1285g(t9, this.f3910c, str, this.f3912e, this.f3911d);
    }
}
