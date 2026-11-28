package kotlin.jvm.internal;

/* JADX INFO: renamed from: kotlin.jvm.internal.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C5266j extends AbstractC5259c implements InterfaceC5265i, p445vi.g {
    private final int arity;
    private final int flags;

    public C5266j(int i10) {
        this(i10, AbstractC5259c.NO_RECEIVER, null, null, null, 0);
    }

    @Override // kotlin.jvm.internal.AbstractC5259c
    public p445vi.c computeReflected() {
        return G.f62970a.a(this);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C5266j) {
            C5266j c5266j = (C5266j) obj;
            return getName().equals(c5266j.getName()) && getSignature().equals(c5266j.getSignature()) && this.flags == c5266j.flags && this.arity == c5266j.arity && l.c(getBoundReceiver(), c5266j.getBoundReceiver()) && l.c(getOwner(), c5266j.getOwner());
        }
        if (obj instanceof p445vi.g) {
            return obj.equals(compute());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.InterfaceC5265i
    public int getArity() {
        return this.arity;
    }

    public int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner() == null ? 0 : getOwner().hashCode() * 31)) * 31);
    }

    @Override // p445vi.g
    public boolean isExternal() {
        return getReflected().isExternal();
    }

    @Override // p445vi.g
    public boolean isInfix() {
        return getReflected().isInfix();
    }

    @Override // p445vi.g
    public boolean isInline() {
        return getReflected().isInline();
    }

    @Override // p445vi.g
    public boolean isOperator() {
        return getReflected().isOperator();
    }

    @Override // kotlin.jvm.internal.AbstractC5259c, p445vi.c
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public String toString() {
        p445vi.c cVarCompute = compute();
        if (cVarCompute != this) {
            return cVarCompute.toString();
        }
        if ("<init>".equals(getName())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + getName() + " (Kotlin reflection is not available)";
    }

    public C5266j(int i10, Object obj) {
        this(i10, obj, null, null, null, 0);
    }

    @Override // kotlin.jvm.internal.AbstractC5259c
    public p445vi.g getReflected() {
        return (p445vi.g) super.getReflected();
    }

    public C5266j(int i10, Object obj, Class cls, String str, String str2, int i11) {
        super(obj, cls, str, str2, (i11 & 1) == 1);
        this.arity = i10;
        this.flags = i11 >> 1;
    }
}
