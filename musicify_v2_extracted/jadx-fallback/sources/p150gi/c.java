package p150gi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\b\b!\u0018\u00002\u00020\u0001B#\u0012\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bB\u001b\b\u0016\u0012\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\tJ\u0015\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000fR \u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lgi/c;", "Lgi/a;", "Lkotlin/coroutines/Continuation;", "", "completion", "Lei/e;", "_context", "<init>", "(Lkotlin/coroutines/Continuation;Lei/e;)V", "(Lkotlin/coroutines/Continuation;)V", "intercepted", "()Lkotlin/coroutines/Continuation;", "", "releaseIntercepted", "()V", "Lei/e;", "Lkotlin/coroutines/Continuation;", "getContext", "()Lei/e;", "context", "kotlin-stdlib"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class c extends p150gi.a {
    private final p108ei.e _context;
    private transient kotlin.coroutines.Continuation<java.lang.Object> intercepted;

    public c(kotlin.coroutines.Continuation<java.lang.Object> r2) {
            r1 = this;
            if (r2 == 0) goto L7
            ei.e r0 = r2.getContext()
            goto L8
        L7:
            r0 = 0
        L8:
            r1.<init>(r2, r0)
            return
    }

    public c(kotlin.coroutines.Continuation<java.lang.Object> r1, p108ei.e r2) {
            r0 = this;
            r0.<init>(r1)
            r0._context = r2
            return
    }

    @Override // kotlin.coroutines.Continuation
    public p108ei.e getContext() {
            r0 = this;
            ei.e r0 = r0._context
            kotlin.jvm.internal.l.d(r0)
            return r0
    }

    public final kotlin.coroutines.Continuation<java.lang.Object> intercepted() {
            r2 = this;
            kotlin.coroutines.Continuation<java.lang.Object> r0 = r2.intercepted
            if (r0 != 0) goto L1a
            ei.e r0 = r2.getContext()
            ei.d$a r1 = ei.d.a.f57340a
            ei.e$a r0 = r0.get(r1)
            ei.d r0 = (p108ei.d) r0
            if (r0 == 0) goto L17
            Uj.g r0 = r0.x(r2)
            goto L18
        L17:
            r0 = r2
        L18:
            r2.intercepted = r0
        L1a:
            return r0
    }

    @Override // p150gi.a
    public void releaseIntercepted() {
            r3 = this;
            kotlin.coroutines.Continuation<java.lang.Object> r0 = r3.intercepted
            if (r0 == 0) goto L18
            if (r0 == r3) goto L18
            ei.e r1 = r3.getContext()
            ei.d$a r2 = ei.d.a.f57340a
            ei.e$a r1 = r1.get(r2)
            kotlin.jvm.internal.l.d(r1)
            ei.d r1 = (p108ei.d) r1
            r1.b(r0)
        L18:
            gi.b r0 = p150gi.b.f58862a
            r3.intercepted = r0
            return
    }
}
