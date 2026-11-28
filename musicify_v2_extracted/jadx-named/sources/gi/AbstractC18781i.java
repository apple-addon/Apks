package gi;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import kotlin.jvm.internal.InterfaceC19978i;

/* JADX INFO: renamed from: gi.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(m26486d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\b!\u0018\u00002\u00020\u00012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u00020\u0003B!\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0010\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tB\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m26487d2 = {"Lgi/i;", "Lgi/c;", "Lkotlin/jvm/internal/i;", "", "", "arity", "Lkotlin/coroutines/Continuation;", "completion", "<init>", "(ILkotlin/coroutines/Continuation;)V", "(I)V", "", "toString", "()Ljava/lang/String;", "I", "getArity", "()I", "kotlin-stdlib"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public abstract class AbstractC18781i extends AbstractC18775c implements InterfaceC19978i<Object> {
    private final int arity;

    public AbstractC18781i(int i10, Continuation<Object> continuation) {
        super(continuation);
        this.arity = i10;
    }

    @Override // kotlin.jvm.internal.InterfaceC19978i
    public int getArity() {
        return this.arity;
    }

    @Override // gi.AbstractC18773a
    public String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        String strMo26501i = C19965G.f64588a.mo26501i(this);
        C19981l.m26524f(strMo26501i, "renderLambdaToString(...)");
        return strMo26501i;
    }

    public AbstractC18781i(int i10) {
        this(i10, null);
    }
}
