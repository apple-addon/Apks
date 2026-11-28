package gi;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import p625ei.C18311f;
import p625ei.InterfaceC18310e;

/* JADX INFO: renamed from: gi.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b!\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, m26487d2 = {"Lgi/g;", "Lgi/a;", "Lkotlin/coroutines/Continuation;", "", "completion", "<init>", "(Lkotlin/coroutines/Continuation;)V", "Lei/e;", "getContext", "()Lei/e;", "context", "kotlin-stdlib"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public abstract class AbstractC18779g extends AbstractC18773a {
    public AbstractC18779g(Continuation<Object> continuation) {
        super(continuation);
        if (continuation != null && continuation.getContext() != C18311f.f58862a) {
            throw new IllegalArgumentException("Coroutines with restricted suspension must have EmptyCoroutineContext");
        }
    }

    @Override // kotlin.coroutines.Continuation
    public InterfaceC18310e getContext() {
        return C18311f.f58862a;
    }
}
