package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class U1<T> implements Qj.InterfaceC1833h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.ArrayList f78637a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p446w0.T1 f78638b;

    public U1(java.util.ArrayList r1, p446w0.T1 r2) {
            r0 = this;
            r0.<init>()
            r0.f78637a = r1
            r0.f78638b = r2
            return
    }

    @Override // Qj.InterfaceC1833h
    public final java.lang.Object emit(java.lang.Object r2, kotlin.coroutines.Continuation r3) {
            r1 = this;
            Q.j r2 = (Q.j) r2
            boolean r3 = r2 instanceof Q.d
            java.util.ArrayList r0 = r1.f78637a
            if (r3 == 0) goto Lc
            r0.add(r2)
            goto L17
        Lc:
            boolean r3 = r2 instanceof Q.e
            if (r3 == 0) goto L17
            Q.e r2 = (Q.e) r2
            Q.d r2 = r2.f15563a
            r0.remove(r2)
        L17:
            boolean r2 = r0.isEmpty()
            r2 = r2 ^ 1
            w0.T1 r1 = r1.f78638b
            boolean r3 = r1.f78592X
            if (r2 == r3) goto L28
            r1.f78592X = r2
            r1.v2()
        L28:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
