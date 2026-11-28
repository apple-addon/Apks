package p150gi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b!\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lgi/g;", "Lgi/a;", "Lkotlin/coroutines/Continuation;", "", "completion", "<init>", "(Lkotlin/coroutines/Continuation;)V", "Lei/e;", "getContext", "()Lei/e;", "context", "kotlin-stdlib"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class g extends p150gi.a {
    public g(kotlin.coroutines.Continuation<java.lang.Object> r1) {
            r0 = this;
            r0.<init>(r1)
            if (r1 == 0) goto L16
            ei.e r0 = r1.getContext()
            ei.f r1 = p108ei.f.f57341a
            if (r0 != r1) goto Le
            goto L16
        Le:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Coroutines with restricted suspension must have EmptyCoroutineContext"
            r0.<init>(r1)
            throw r0
        L16:
            return
    }

    @Override // kotlin.coroutines.Continuation
    public p108ei.e getContext() {
            r0 = this;
            ei.f r0 = p108ei.f.f57341a
            return r0
    }
}
