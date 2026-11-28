package kotlin.jvm.internal;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\b&\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\u00020\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lkotlin/jvm/internal/n;", "R", "Lkotlin/jvm/internal/i;", "Ljava/io/Serializable;", "", "arity", "<init>", "(I)V", "", "toString", "()Ljava/lang/String;", "I", "getArity", "()I", "kotlin-stdlib"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class n<R> implements kotlin.jvm.internal.InterfaceC5265i<R>, java.io.Serializable {
    private final int arity;

    public n(int r1) {
            r0 = this;
            r0.<init>()
            r0.arity = r1
            return
    }

    @Override // kotlin.jvm.internal.InterfaceC5265i
    public int getArity() {
            r0 = this;
            int r0 = r0.arity
            return r0
    }

    public java.lang.String toString() {
            r1 = this;
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.String r1 = r0.j(r1)
            java.lang.String r0 = "renderLambdaToString(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }
}
