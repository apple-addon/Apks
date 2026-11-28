package gi;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p625ei.InterfaceC18309d;
import p625ei.InterfaceC18310e;

/* JADX INFO: renamed from: gi.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(m26486d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\b\b!\u0018\u00002\u00020\u0001B#\u0012\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bB\u001b\b\u0016\u0012\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\tJ\u0015\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000fR \u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m26487d2 = {"Lgi/c;", "Lgi/a;", "Lkotlin/coroutines/Continuation;", "", "completion", "Lei/e;", "_context", "<init>", "(Lkotlin/coroutines/Continuation;Lei/e;)V", "(Lkotlin/coroutines/Continuation;)V", "intercepted", "()Lkotlin/coroutines/Continuation;", "", "releaseIntercepted", "()V", "Lei/e;", "Lkotlin/coroutines/Continuation;", "getContext", "()Lei/e;", "context", "kotlin-stdlib"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public abstract class AbstractC18775c extends AbstractC18773a {
    private final InterfaceC18310e _context;
    private transient Continuation<Object> intercepted;

    public AbstractC18775c(Continuation<Object> continuation, InterfaceC18310e interfaceC18310e) {
        super(continuation);
        this._context = interfaceC18310e;
    }

    @Override // kotlin.coroutines.Continuation
    public InterfaceC18310e getContext() {
        InterfaceC18310e interfaceC18310e = this._context;
        C19981l.m26522d(interfaceC18310e);
        return interfaceC18310e;
    }

    public final Continuation<Object> intercepted() {
        Continuation<Object> continuationMo6128x = this.intercepted;
        if (continuationMo6128x == null) {
            InterfaceC18309d interfaceC18309d = (InterfaceC18309d) getContext().get(InterfaceC18309d.a.f58861a);
            continuationMo6128x = interfaceC18309d != null ? interfaceC18309d.mo6128x(this) : this;
            this.intercepted = continuationMo6128x;
        }
        return continuationMo6128x;
    }

    @Override // gi.AbstractC18773a
    public void releaseIntercepted() {
        Continuation<?> continuation = this.intercepted;
        if (continuation != null && continuation != this) {
            InterfaceC18310e.a aVar = getContext().get(InterfaceC18309d.a.f58861a);
            C19981l.m26522d(aVar);
            ((InterfaceC18309d) aVar).mo6123b(continuation);
        }
        this.intercepted = C18774b.f60422a;
    }

    public AbstractC18775c(Continuation<Object> continuation) {
        this(continuation, continuation != null ? continuation.getContext() : null);
    }
}
