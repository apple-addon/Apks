package kotlin.jvm.internal;

import vi.InterfaceC23814c;
import vi.InterfaceC23818g;

/* JADX INFO: renamed from: kotlin.jvm.internal.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C19979j extends AbstractC19972c implements InterfaceC19978i, InterfaceC23818g {
    private final int arity;
    private final int flags;

    public C19979j(int i10) {
        this(i10, AbstractC19972c.NO_RECEIVER, null, null, null, 0);
    }

    @Override // kotlin.jvm.internal.AbstractC19972c
    public InterfaceC23814c computeReflected() {
        return C19965G.f64588a.mo26493a(this);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C19979j) {
            C19979j c19979j = (C19979j) obj;
            return getName().equals(c19979j.getName()) && getSignature().equals(c19979j.getSignature()) && this.flags == c19979j.flags && this.arity == c19979j.arity && C19981l.m26521c(getBoundReceiver(), c19979j.getBoundReceiver()) && C19981l.m26521c(getOwner(), c19979j.getOwner());
        }
        if (obj instanceof InterfaceC23818g) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.InterfaceC19978i
    public int getArity() {
        return this.arity;
    }

    public int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner() == null ? 0 : getOwner().hashCode() * 31)) * 31);
    }

    @Override // vi.InterfaceC23818g
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // vi.InterfaceC23818g
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // vi.InterfaceC23818g
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // vi.InterfaceC23818g
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // kotlin.jvm.internal.AbstractC19972c, vi.InterfaceC23814c
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        InterfaceC23814c interfaceC23814cCompute = compute();
        if (interfaceC23814cCompute != this) {
            return interfaceC23814cCompute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }

    public C19979j(int i10, Object obj) {
        this(i10, obj, null, null, null, 0);
    }

    @Override // kotlin.jvm.internal.AbstractC19972c
    public InterfaceC23818g getReflected() {
        return (InterfaceC23818g) super.getReflected();
    }

    public C19979j(int i10, Object obj, Class cls, String str, String str2, int i11) {
        super(obj, cls, str, str2, (i11 & 1) == 1);
        this.arity = i10;
        this.flags = i11 >> 1;
    }
}
