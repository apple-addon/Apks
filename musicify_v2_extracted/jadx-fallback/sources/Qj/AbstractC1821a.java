package Qj;

/* JADX INFO: renamed from: Qj.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC1821a<T> implements Qj.InterfaceC1832g<T> {

    /* JADX INFO: renamed from: Qj.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "kotlinx.coroutines.flow.AbstractFlow", f = "Flow.kt", l = {226}, m = "collect")
    public static final class C0173a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Rj.w f16055a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f16056b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Qj.AbstractC1821a<T> f16057c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f16058d;

        public C0173a(Qj.AbstractC1821a<T> r1, kotlin.coroutines.Continuation<? super Qj.AbstractC1821a.C0173a> r2) {
                r0 = this;
                r0.f16057c = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f16056b = r2
                int r2 = r1.f16058d
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f16058d = r2
                Qj.a<T> r2 = r1.f16057c
                r0 = 0
                java.lang.Object r1 = r2.collect(r0, r1)
                return r1
        }
    }

    @Override // Qj.InterfaceC1832g
    public final java.lang.Object collect(Qj.InterfaceC1833h<? super T> r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
            r4 = this;
            boolean r0 = r6 instanceof Qj.AbstractC1821a.C0173a
            if (r0 == 0) goto L13
            r0 = r6
            Qj.a$a r0 = (Qj.AbstractC1821a.C0173a) r0
            int r1 = r0.f16058d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f16058d = r1
            goto L18
        L13:
            Qj.a$a r0 = new Qj.a$a
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f16056b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f16058d
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            Rj.w r4 = r0.f16055a
            p020ai.r.b(r6)     // Catch: java.lang.Throwable -> L29
            goto L54
        L29:
            r5 = move-exception
            goto L62
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            p020ai.r.b(r6)
            Rj.w r6 = new Rj.w
            ei.e r2 = r0.getContext()
            r6.<init>(r5, r2)
            r0.f16055a = r6     // Catch: java.lang.Throwable -> L60
            r0.f16058d = r3     // Catch: java.lang.Throwable -> L60
            Qj.m0 r4 = (Qj.m0) r4     // Catch: java.lang.Throwable -> L5c
            gi.i r4 = r4.f16139a     // Catch: java.lang.Throwable -> L5c
            java.lang.Object r4 = r4.invoke(r6, r0)     // Catch: java.lang.Throwable -> L5c
            if (r4 != r1) goto L4e
            goto L50
        L4e:
            kotlin.Unit r4 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L5c
        L50:
            if (r4 != r1) goto L53
            return r1
        L53:
            r4 = r6
        L54:
            r4.releaseIntercepted()
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L5a:
            r5 = r4
            goto L5e
        L5c:
            r4 = move-exception
            goto L5a
        L5e:
            r4 = r6
            goto L62
        L60:
            r5 = move-exception
            goto L5e
        L62:
            r4.releaseIntercepted()
            throw r5
    }
}
