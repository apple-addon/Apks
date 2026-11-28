package kotlin.jvm.internal;

import vi.InterfaceC23814c;
import vi.InterfaceC23823l;

/* JADX INFO: renamed from: kotlin.jvm.internal.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC19959A extends AbstractC19972c implements InterfaceC23823l {
    private final boolean syntheticJavaProperty;

    public AbstractC19959A() {
        this.syntheticJavaProperty = false;
    }

    @Override // kotlin.jvm.internal.AbstractC19972c
    public InterfaceC23814c compute() {
        return this.syntheticJavaProperty ? this : super.compute();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC19959A) {
            AbstractC19959A abstractC19959A = (AbstractC19959A) obj;
            return getOwner().equals(abstractC19959A.getOwner()) && getName().equals(abstractC19959A.getName()) && getSignature().equals(abstractC19959A.getSignature()) && C19981l.m26521c(getBoundReceiver(), abstractC19959A.getBoundReceiver());
        }
        if (obj instanceof InterfaceC23823l) {
            return obj.equals(compute());
        }
        return false;
    }

    public int hashCode() {
        return getSignature().hashCode() + ((getName().hashCode() + (getOwner().hashCode() * 31)) * 31);
    }

    @Override // vi.InterfaceC23823l
    public boolean isConst() {
        return getReflected().isConst();
    }

    @Override // vi.InterfaceC23823l
    public boolean isLateinit() {
        return getReflected().isLateinit();
    }

    public String toString() {
        InterfaceC23814c interfaceC23814cCompute = compute();
        if (interfaceC23814cCompute != this) {
            return interfaceC23814cCompute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }

    @Override // kotlin.jvm.internal.AbstractC19972c
    public InterfaceC23823l getReflected() {
        if (this.syntheticJavaProperty) {
            throw new UnsupportedOperationException("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
        }
        return (InterfaceC23823l) super.getReflected();
    }

    public AbstractC19959A(Object obj) {
        super(obj);
        this.syntheticJavaProperty = false;
    }

    public AbstractC19959A(Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, (i10 & 1) == 1);
        this.syntheticJavaProperty = (i10 & 2) == 2;
    }
}
