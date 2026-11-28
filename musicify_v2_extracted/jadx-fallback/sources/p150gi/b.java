package p150gi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements kotlin.coroutines.Continuation<java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p150gi.b f58862a = null;

    static {
            gi.b r0 = new gi.b
            r0.<init>()
            p150gi.b.f58862a = r0
            return
    }

    @Override // kotlin.coroutines.Continuation
    public final p108ei.e getContext() {
            r1 = this;
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "This continuation is already complete"
            r1.<init>(r0)
            throw r1
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(java.lang.Object r1) {
            r0 = this;
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "This continuation is already complete"
            r0.<init>(r1)
            throw r0
    }

    public final java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = "This continuation is already complete"
            return r0
    }
}
