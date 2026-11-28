package androidx.lifecycle;

/* JADX INFO: renamed from: androidx.lifecycle.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.lifecycle.FlowLiveDataConversions$asLiveData$1", f = "FlowLiveData.kt", l = {78}, m = "invokeSuspend", v = 1)
public final class C2917o extends p150gi.i implements p308oi.p<androidx.lifecycle.I<java.lang.Object>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31585a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f31586b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Qj.InterfaceC1832g<java.lang.Object> f31587c;

    /* JADX INFO: renamed from: androidx.lifecycle.o$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements Qj.InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.lifecycle.I<T> f31588a;

        public a(androidx.lifecycle.I<T> r1) {
                r0 = this;
                r0.<init>()
                r0.f31588a = r1
                return
        }

        @Override // Qj.InterfaceC1833h
        public final java.lang.Object emit(T r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                androidx.lifecycle.I<T> r0 = r0.f31588a
                java.lang.Object r0 = r0.emit(r1, r2)
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                if (r0 != r1) goto Lb
                return r0
            Lb:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    public C2917o(Qj.InterfaceC1832g<java.lang.Object> r1, kotlin.coroutines.Continuation<? super androidx.lifecycle.C2917o> r2) {
            r0 = this;
            r0.f31587c = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            androidx.lifecycle.o r0 = new androidx.lifecycle.o
            Qj.g<java.lang.Object> r1 = r1.f31587c
            r0.<init>(r1, r3)
            r0.f31586b = r2
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(androidx.lifecycle.I<java.lang.Object> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            androidx.lifecycle.I r1 = (androidx.lifecycle.I) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            androidx.lifecycle.o r0 = (androidx.lifecycle.C2917o) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            r3 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r3.f31585a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r4)
            goto L2c
        Ld:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        L15:
            p020ai.r.b(r4)
            java.lang.Object r4 = r3.f31586b
            androidx.lifecycle.I r4 = (androidx.lifecycle.I) r4
            androidx.lifecycle.o$a r1 = new androidx.lifecycle.o$a
            r1.<init>(r4)
            r3.f31585a = r2
            Qj.g<java.lang.Object> r4 = r3.f31587c
            java.lang.Object r3 = r4.collect(r1, r3)
            if (r3 != r0) goto L2c
            return r0
        L2c:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
