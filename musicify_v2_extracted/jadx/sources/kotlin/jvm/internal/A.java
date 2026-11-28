package kotlin.jvm.internal;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class A extends AbstractC5259c implements p445vi.l {
    private final boolean syntheticJavaProperty;

    public A() {
        this.syntheticJavaProperty = false;
    }

    @Override // kotlin.jvm.internal.AbstractC5259c
    public p445vi.c compute() {
        return this.syntheticJavaProperty ? this : super.compute();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof A) {
            A a10 = (A) obj;
            return getOwner().equals(a10.getOwner()) && getName().equals(a10.getName()) && getSignature().equals(a10.getSignature()) && l.c(getBoundReceiver(), a10.getBoundReceiver());
        }
        if (obj instanceof p445vi.l) {
            return obj.equals(compute());
        }
        return false;
    }

    public int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner().hashCode() * 31)) * 31);
    }

    @Override // p445vi.l
    public boolean isConst() {
        return getReflected().isConst();
    }

    @Override // p445vi.l
    public boolean isLateinit() {
        return getReflected().isLateinit();
    }

    public String toString() {
        p445vi.c cVarCompute = compute();
        if (cVarCompute != this) {
            return cVarCompute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }

    @Override // kotlin.jvm.internal.AbstractC5259c
    public p445vi.l getReflected() {
        if (this.syntheticJavaProperty) {
            throw new UnsupportedOperationException("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
        }
        return (p445vi.l) super.getReflected();
    }

    public A(Object obj) {
        super(obj);
        this.syntheticJavaProperty = false;
    }

    public A(Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, (i10 & 1) == 1);
        this.syntheticJavaProperty = (i10 & 2) == 2;
    }
}
