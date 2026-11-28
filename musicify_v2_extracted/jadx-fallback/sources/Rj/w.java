package Rj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class w<T> extends p150gi.c implements Qj.InterfaceC1833h<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Qj.InterfaceC1833h<T> f18536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p108ei.e f18537b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f18538c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p108ei.e f18539d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public kotlin.coroutines.Continuation<? super kotlin.Unit> f18540e;

    public w(Qj.InterfaceC1833h<? super T> r3, p108ei.e r4) {
            r2 = this;
            Rj.s r0 = Rj.s.f18530a
            ei.f r1 = p108ei.f.f57341a
            r2.<init>(r0, r1)
            r2.f18536a = r3
            r2.f18537b = r4
            r3 = 0
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            Rj.v r0 = new Rj.v
            r1 = 0
            r0.<init>(r1)
            java.lang.Object r3 = r4.fold(r3, r0)
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            r2.f18538c = r3
            return
    }

    public final java.lang.Object c(kotlin.coroutines.Continuation<? super kotlin.Unit> r5, T r6) {
            r4 = this;
            ei.e r0 = r5.getContext()
            Nj.C1727u0.i(r0)
            ei.e r1 = r4.f18539d
            if (r1 == r0) goto L7f
            boolean r2 = r1 instanceof Rj.o
            if (r2 != 0) goto L52
            r1 = 0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            I.N r2 = new I.N
            r3 = 3
            r2.<init>(r4, r3)
            java.lang.Object r1 = r0.fold(r1, r2)
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            int r2 = r4.f18538c
            if (r1 != r2) goto L2b
            r4.f18539d = r0
            goto L7f
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r1 = "Flow invariant is violated:\n\t\tFlow was collected in "
            r6.<init>(r1)
            ei.e r4 = r4.f18537b
            r6.append(r4)
            java.lang.String r4 = ",\n\t\tbut emission happened in "
            r6.append(r4)
            r6.append(r0)
            java.lang.String r4 = ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead"
            r6.append(r4)
            java.lang.String r4 = r6.toString()
            java.lang.String r4 = r4.toString()
            r5.<init>(r4)
            throw r5
        L52:
            Rj.o r1 = (Rj.o) r1
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r0 = "\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception "
            r5.<init>(r0)
            java.lang.Throwable r0 = r1.f18525b
            r5.append(r0)
            java.lang.String r0 = ", but then emission attempt of value '"
            r5.append(r0)
            r5.append(r6)
            java.lang.String r6 = "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            "
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            java.lang.String r5 = Gj.s.l(r5)
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
        L7f:
            r4.f18540e = r5
            Rj.x$a r5 = Rj.x.f18541a
            Qj.h<T> r0 = r4.f18536a
            java.lang.String r1 = "null cannot be cast to non-null type kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>"
            kotlin.jvm.internal.l.e(r0, r1)
            r5.getClass()
            java.lang.Object r5 = r0.emit(r6, r4)
            fi.a r6 = p129fi.a.COROUTINE_SUSPENDED
            boolean r6 = kotlin.jvm.internal.l.c(r5, r6)
            if (r6 != 0) goto L9c
            r6 = 0
            r4.f18540e = r6
        L9c:
            return r5
    }

    @Override // Qj.InterfaceC1833h
    public final java.lang.Object emit(T r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
            r1 = this;
            java.lang.Object r1 = r1.c(r3, r2)     // Catch: java.lang.Throwable -> Lc
            fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
            if (r1 != r2) goto L9
            return r1
        L9:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        Lc:
            r2 = move-exception
            Rj.o r0 = new Rj.o
            ei.e r3 = r3.getContext()
            r0.<init>(r3, r2)
            r1.f18539d = r0
            throw r2
    }

    @Override // p150gi.a, p150gi.d
    public final p150gi.d getCallerFrame() {
            r1 = this;
            kotlin.coroutines.Continuation<? super kotlin.Unit> r1 = r1.f18540e
            boolean r0 = r1 instanceof p150gi.d
            if (r0 == 0) goto L9
            gi.d r1 = (p150gi.d) r1
            return r1
        L9:
            r1 = 0
            return r1
    }

    @Override // p150gi.c, kotlin.coroutines.Continuation
    public final p108ei.e getContext() {
            r0 = this;
            ei.e r0 = r0.f18539d
            if (r0 != 0) goto L6
            ei.f r0 = p108ei.f.f57341a
        L6:
            return r0
    }

    @Override // p150gi.a
    public final java.lang.StackTraceElement getStackTraceElement() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            java.lang.Throwable r0 = p020ai.q.a(r4)
            if (r0 == 0) goto L11
            Rj.o r1 = new Rj.o
            ei.e r2 = r3.getContext()
            r1.<init>(r2, r0)
            r3.f18539d = r1
        L11:
            kotlin.coroutines.Continuation<? super kotlin.Unit> r3 = r3.f18540e
            if (r3 == 0) goto L18
            r3.resumeWith(r4)
        L18:
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            return r3
    }
}
