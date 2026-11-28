package gi;

import kotlin.coroutines.Continuation;
import p625ei.InterfaceC18310e;

/* JADX INFO: renamed from: gi.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18774b implements Continuation<Object> {

    /* JADX INFO: renamed from: a */
    public static final C18774b f60422a = new C18774b();

    @Override // kotlin.coroutines.Continuation
    public final InterfaceC18310e getContext() {
        throw new IllegalStateException("This continuation is already complete");
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        throw new IllegalStateException("This continuation is already complete");
    }

    public final String toString() {
        return "This continuation is already complete";
    }
}
