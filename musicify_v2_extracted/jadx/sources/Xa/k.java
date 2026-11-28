package Xa;

import Nj.C1699g;
import Nj.G;
import Nj.H;
import Nj.J0;
import Nj.Y;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class k<T> implements p522zh.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p150gi.i f26138a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f26139b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f26140c;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.SocialProfileActions$mutate$$inlined$singleFromCoroutine$1$1", f = "SocialProfileActions.kt", l = {41, 49}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f26141a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Mh.a.C0120a f26142b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p150gi.i f26143c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f26144d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ String f26145e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Mh.a.C0120a c0120a, Continuation continuation, p308oi.p pVar, String str, String str2) {
            super(2, continuation);
            this.f26142b = c0120a;
            this.f26143c = (p150gi.i) pVar;
            this.f26144d = str;
            this.f26145e = str2;
        }

        /* JADX WARN: Type inference failed for: r3v0, types: [gi.i, oi.p] */
        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f26142b, continuation, this.f26143c, this.f26144d, this.f26145e);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0048, code lost:
        
            if (r6 == r1) goto L21;
         */
        /* JADX WARN: Type inference failed for: r2v1, types: [gi.i, oi.p] */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.String r0 = "Social "
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r5.f26141a
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L21
                if (r2 == r4) goto L1d
                if (r2 != r3) goto L15
                p020ai.r.b(r6)     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L9c
                goto L4b
            L12:
                r6 = move-exception
                goto L8f
            L15:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L1d:
                p020ai.r.b(r6)     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L9c
                goto L35
            L21:
                p020ai.r.b(r6)
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r6 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.INSTANCE     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L9c
                w9.a r6 = r6.getMediaApi()     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L9c
                gi.i r2 = r5.f26143c     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L9c
                r5.f26141a = r4     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L9c
                java.lang.Object r6 = r2.invoke(r6, r5)     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L9c
                if (r6 != r1) goto L35
                goto L4a
            L35:
                if (r6 == 0) goto L62
                Xa.q r6 = Xa.q.f26161a     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L9c
                r6.getClass()     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L9c
                Xa.q.f26167g = r4     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L9c
                Xa.p r6 = Xa.p.f26160a     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L9c
                java.lang.String r0 = r5.f26145e     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L9c
                r5.f26141a = r3     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L9c
                java.lang.Enum r6 = r6.a(r0, r5)     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L9c
                if (r6 != r1) goto L4b
            L4a:
                return r1
            L4b:
                com.apple.android.music.model.SocialProfileStatus r6 = (com.apple.android.music.model.SocialProfileStatus) r6     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L9c
                Xa.p r0 = Xa.p.f26160a     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L9c
                java.lang.String r1 = "<this>"
                kotlin.jvm.internal.l.g(r0, r1)     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L9c
                Mh.a$a r0 = r5.f26142b     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L9c
                boolean r0 = r0.e()     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L9c
                if (r0 != 0) goto L9c
                Mh.a$a r0 = r5.f26142b     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L9c
                r0.a(r6)     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L9c
                goto L9c
            L62:
                Xa.p r6 = Xa.p.f26160a     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L9c
                Xa.l r1 = new Xa.l     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L9c
                java.lang.String r2 = r5.f26144d     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L9c
                java.lang.String r3 = r5.f26145e     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L9c
                r4 = 0
                r1.<init>(r2, r4, r3)     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L9c
                C3.C0984b.i(r6, r1)     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L9c
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L9c
                java.lang.String r1 = r5.f26144d     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L9c
                java.lang.String r2 = r5.f26145e     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L9c
                java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L9c
                r3.<init>(r0)     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L9c
                r3.append(r1)     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L9c
                java.lang.String r0 = " was rejected for "
                r3.append(r0)     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L9c
                r3.append(r2)     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L9c
                java.lang.String r0 = r3.toString()     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L9c
                r6.<init>(r0)     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L9c
                throw r6     // Catch: java.lang.Exception -> L12 java.util.concurrent.CancellationException -> L9c
            L8f:
                Mh.a$a r0 = r5.f26142b
                boolean r0 = r0.e()
                if (r0 != 0) goto L9c
                Mh.a$a r5 = r5.f26142b
                r5.c(r6)
            L9c:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: Xa.k.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements Dh.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ J0 f26146a;

        public b(J0 j10) {
            this.f26146a = j10;
        }

        @Override // Dh.d
        public final void cancel() {
            this.f26146a.a(null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public k(p308oi.p pVar, String str, String str2) {
        this.f26138a = (p150gi.i) pVar;
        this.f26139b = str;
        this.f26140c = str2;
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [gi.i, oi.p] */
    @Override // p522zh.p
    public final void subscribe(p522zh.n<T> nVar) {
        Xj.c cVar = Y.f13596a;
        Mh.a.C0120a c0120a = (Mh.a.C0120a) nVar;
        c0120a.b(new b(C1699g.c(H.a(Xj.b.f26480b), null, null, new a(c0120a, null, this.f26138a, this.f26139b, this.f26140c), 3)));
    }
}
