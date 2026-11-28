package U4;

import Nj.G;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.compose.LazyPagingItemsKt$collectAsLazyPagingItems$2$1", f = "LazyPagingItems.kt", l = {BR.isEnabled, BR.isExplanationVisible}, m = "invokeSuspend")
public final class g extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f22075a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p108ei.e f22076b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e<Object> f22077c;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.paging.compose.LazyPagingItemsKt$collectAsLazyPagingItems$2$1$1", f = "LazyPagingItems.kt", l = {BR.isExplicit}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f22078a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ e<Object> f22079b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(e<Object> eVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f22079b = eVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f22079b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f22078a;
            if (i10 == 0) {
                r.b(obj);
                this.f22078a = 1;
                if (this.f22079b.a(this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(p108ei.e eVar, e<Object> eVar2, Continuation<? super g> continuation) {
        super(2, continuation);
        this.f22076b = eVar;
        this.f22077c = eVar2;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new g(this.f22076b, this.f22077c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((g) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002e, code lost:
    
        if (r4.a(r5) == r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003d, code lost:
    
        if (Nj.C1699g.f(r1, r6, r5) == r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003f, code lost:
    
        return r0;
     */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r5.f22075a
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L19
            if (r1 == r3) goto L15
            if (r1 != r2) goto Ld
            goto L15
        Ld:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L15:
            p020ai.r.b(r6)
            goto L40
        L19:
            p020ai.r.b(r6)
            ei.f r6 = p108ei.f.f57341a
            ei.e r1 = r5.f22076b
            boolean r6 = kotlin.jvm.internal.l.c(r1, r6)
            U4.e<java.lang.Object> r4 = r5.f22077c
            if (r6 == 0) goto L31
            r5.f22075a = r3
            java.lang.Object r5 = r4.a(r5)
            if (r5 != r0) goto L40
            goto L3f
        L31:
            U4.g$a r6 = new U4.g$a
            r3 = 0
            r6.<init>(r4, r3)
            r5.f22075a = r2
            java.lang.Object r5 = Nj.C1699g.f(r1, r6, r5)
            if (r5 != r0) goto L40
        L3f:
            return r0
        L40:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: U4.g.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
