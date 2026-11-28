package p150gi;

import kotlin.coroutines.Continuation;
import p108ei.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements Continuation<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f58862a = new b();

    @Override // kotlin.coroutines.Continuation
    public final e getContext() {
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
