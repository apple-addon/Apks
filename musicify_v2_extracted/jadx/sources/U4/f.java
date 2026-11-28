package U4;

import Nj.G;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.compose.LazyPagingItemsKt$collectAsLazyPagingItems$1$1", f = "LazyPagingItems.kt", l = {BR.isCollaborative, BR.isDarkBG}, m = "invokeSuspend")
public final class f extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f22070a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p108ei.e f22071b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e<Object> f22072c;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.paging.compose.LazyPagingItemsKt$collectAsLazyPagingItems$1$1$1", f = "LazyPagingItems.kt", l = {BR.isDarkBackground}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f22073a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ e<Object> f22074b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(e<Object> eVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f22074b = eVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f22074b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            Object obj2 = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f22073a;
            if (i10 == 0) {
                r.b(obj);
                this.f22073a = 1;
                e<Object> eVar = this.f22074b;
                eVar.getClass();
                Object objK = Q0.k(eVar.f22064a, new d(eVar, null), this);
                if (objK != obj2) {
                    objK = Unit.f62964a;
                }
                if (objK == obj2) {
                    return obj2;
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
    public f(p108ei.e eVar, e<Object> eVar2, Continuation<? super f> continuation) {
        super(2, continuation);
        this.f22071b = eVar;
        this.f22072c = eVar2;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new f(this.f22071b, this.f22072c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((f) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x003e, code lost:
    
        if (r6 == r0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004c, code lost:
    
        if (Nj.C1699g.f(r1, r7, r6) == r0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004e, code lost:
    
        return r0;
     */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f22070a
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L19
            if (r1 == r3) goto L15
            if (r1 != r2) goto Ld
            goto L15
        Ld:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L15:
            p020ai.r.b(r7)
            goto L4f
        L19:
            p020ai.r.b(r7)
            ei.f r7 = p108ei.f.f57341a
            ei.e r1 = r6.f22071b
            boolean r7 = kotlin.jvm.internal.l.c(r1, r7)
            r4 = 0
            U4.e<java.lang.Object> r5 = r6.f22072c
            if (r7 == 0) goto L41
            r6.f22070a = r3
            r5.getClass()
            U4.d r7 = new U4.d
            r7.<init>(r5, r4)
            Qj.g<androidx.paging.W<T>> r1 = r5.f22064a
            java.lang.Object r6 = com.apple.android.music.library3.Q0.k(r1, r7, r6)
            if (r6 != r0) goto L3c
            goto L3e
        L3c:
            kotlin.Unit r6 = kotlin.Unit.f62964a
        L3e:
            if (r6 != r0) goto L4f
            goto L4e
        L41:
            U4.f$a r7 = new U4.f$a
            r7.<init>(r5, r4)
            r6.f22070a = r2
            java.lang.Object r6 = Nj.C1699g.f(r1, r7, r6)
            if (r6 != r0) goto L4f
        L4e:
            return r0
        L4f:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: U4.f.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
