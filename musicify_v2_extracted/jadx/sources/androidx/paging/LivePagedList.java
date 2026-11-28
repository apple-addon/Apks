package androidx.paging;

import Nj.C1699g;
import Nj.InterfaceC1721r0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00050\u0004B[\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00018\u0000\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u000b\u0012\u0018\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000e0\r\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J+\u0010\u001c\u001a\u00020\u00172\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00010\u00052\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0017H\u0014¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010 R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010!R\u001c\u0010\f\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\"R&\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010#R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010$R\u0014\u0010\u0012\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010$R\u001c\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010(\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00170\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010#R\u0014\u0010,\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-¨\u0006."}, d2 = {"Landroidx/paging/LivePagedList;", "", "Key", "Value", "Landroidx/lifecycle/H;", "Landroidx/paging/T;", "LNj/G;", "coroutineScope", "initialKey", "Landroidx/paging/T$d;", "config", "Landroidx/paging/T$a;", "boundaryCallback", "Lkotlin/Function0;", "Landroidx/paging/b0;", "pagingSourceFactory", "LNj/C;", "notifyDispatcher", "fetchDispatcher", "<init>", "(LNj/G;Ljava/lang/Object;Landroidx/paging/T$d;Landroidx/paging/T$a;Loi/a;LNj/C;LNj/C;)V", "", "force", "", "invalidate", "(Z)V", "previous", "next", "onItemUpdate", "(Landroidx/paging/T;Landroidx/paging/T;)V", "onActive", "()V", "LNj/G;", "Landroidx/paging/T$d;", "Landroidx/paging/T$a;", "Loi/a;", "LNj/C;", "currentData", "Landroidx/paging/T;", "LNj/r0;", "currentJob", "LNj/r0;", "callback", "Ljava/lang/Runnable;", "refreshRetryCallback", "Ljava/lang/Runnable;", "paging-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LivePagedList<Key, Value> extends androidx.lifecycle.H<T<Value>> {
    private final T.a<Value> boundaryCallback;
    private final p308oi.a<Unit> callback;
    private final T.d config;
    private final Nj.G coroutineScope;
    private T<Value> currentData;
    private InterfaceC1721r0 currentJob;
    private final Nj.C fetchDispatcher;
    private final Nj.C notifyDispatcher;
    private final p308oi.a<b0<Key, Value>> pagingSourceFactory;
    private final Runnable refreshRetryCallback;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.a<Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ LivePagedList<Key, Value> f32570a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(LivePagedList<Key, Value> livePagedList) {
            super(0);
            this.f32570a = livePagedList;
        }

        @Override // p308oi.a
        public final Unit invoke() {
            this.f32570a.invalidate(true);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.paging.LivePagedList$invalidate$1", f = "LivePagedList.kt", l = {82, 90}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public b0 f32571a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f32572b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f32573c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ LivePagedList<Key, Value> f32574d;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.paging.LivePagedList$invalidate$1$1", f = "LivePagedList.kt", l = {}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ LivePagedList<Key, Value> f32575a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(LivePagedList<Key, Value> livePagedList, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f32575a = livePagedList;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f32575a, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
                return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                p020ai.r.b(obj);
                ((LivePagedList) this.f32575a).currentData.D(T4.D.REFRESH, AbstractC2950x.b.f32875b);
                return Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(LivePagedList<Key, Value> livePagedList, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f32574d = livePagedList;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f32574d, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x00b2  */
        /* JADX WARN: Code duplicated, block: B:24:0x00b6  */
        /* JADX WARN: Code duplicated, block: B:27:0x00e3  */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            b0 b0Var;
            b0 b0Var2;
            Object obj2;
            b0.b bVar;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f32573c;
            LivePagedList<Key, Value> livePagedList = this.f32574d;
            if (i10 == 0) {
                p020ai.r.b(obj);
                b0 b0VarN = ((LivePagedList) livePagedList).currentData.n();
                p308oi.a<Unit> onInvalidatedCallback = ((LivePagedList) livePagedList).callback;
                b0VarN.getClass();
                kotlin.jvm.internal.l.g(onInvalidatedCallback, "onInvalidatedCallback");
                b0VarN.f32690a.c(onInvalidatedCallback);
                b0Var = (b0) ((LivePagedList) livePagedList).pagingSourceFactory.invoke();
                p308oi.a<Unit> onInvalidatedCallback2 = ((LivePagedList) livePagedList).callback;
                b0Var.getClass();
                kotlin.jvm.internal.l.g(onInvalidatedCallback2, "onInvalidatedCallback");
                b0Var.f32690a.b(onInvalidatedCallback2);
                if (b0Var instanceof C2947u) {
                    ((C2947u) b0Var).a(((LivePagedList) livePagedList).config.f32614a);
                }
                Nj.C c10 = ((LivePagedList) livePagedList).notifyDispatcher;
                a aVar2 = new a(livePagedList, null);
                this.f32571a = b0Var;
                this.f32573c = 1;
                if (C1699g.f(c10, aVar2, this) != aVar) {
                }
                return aVar;
            }
            if (i10 == 1) {
                b0 b0Var3 = this.f32571a;
                p020ai.r.b(obj);
                b0Var = b0Var3;
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Object obj3 = this.f32572b;
                b0 b0Var4 = this.f32571a;
                p020ai.r.b(obj);
                b0Var2 = b0Var4;
                obj2 = obj3;
            }
            bVar = (b0.b) obj;
            if (!(bVar instanceof b0.b.a)) {
                T unused = ((LivePagedList) livePagedList).currentData;
                ((b0.b.a) bVar).getClass();
                kotlin.jvm.internal.l.g(null, "error");
                throw null;
            }
            if (bVar instanceof b0.b.C0388b) {
                int i11 = T.f32604k;
                Nj.G g10 = ((LivePagedList) livePagedList).coroutineScope;
                C2934g c2934gA = T.c.a(((LivePagedList) livePagedList).notifyDispatcher, ((LivePagedList) livePagedList).fetchDispatcher, g10, ((LivePagedList) livePagedList).boundaryCallback, ((LivePagedList) livePagedList).config, (b0.b.C0388b) bVar, b0Var2, obj2);
                livePagedList.onItemUpdate(((LivePagedList) livePagedList).currentData, c2934gA);
                ((LivePagedList) livePagedList).currentData = c2934gA;
                livePagedList.postValue(c2934gA);
            }
            return Unit.f62964a;
            Object objG = ((LivePagedList) livePagedList).currentData.g();
            T.d dVar = ((LivePagedList) livePagedList).config;
            kotlin.jvm.internal.l.g(dVar, "<this>");
            b0.a.c cVar = new b0.a.c(dVar.f32617d, objG, dVar.f32616c);
            this.f32571a = b0Var;
            this.f32572b = objG;
            this.f32573c = 2;
            Object objD = b0Var.d(cVar, this);
            if (objD != aVar) {
                b0Var2 = b0Var;
                obj2 = objG;
                obj = objD;
                bVar = (b0.b) obj;
                if (!(bVar instanceof b0.b.a)) {
                    T unused2 = ((LivePagedList) livePagedList).currentData;
                    ((b0.b.a) bVar).getClass();
                    kotlin.jvm.internal.l.g(null, "error");
                    throw null;
                }
                if (bVar instanceof b0.b.C0388b) {
                    int i12 = T.f32604k;
                    Nj.G g11 = ((LivePagedList) livePagedList).coroutineScope;
                    C2934g c2934gA2 = T.c.a(((LivePagedList) livePagedList).notifyDispatcher, ((LivePagedList) livePagedList).fetchDispatcher, g11, ((LivePagedList) livePagedList).boundaryCallback, ((LivePagedList) livePagedList).config, (b0.b.C0388b) bVar, b0Var2, obj2);
                    livePagedList.onItemUpdate(((LivePagedList) livePagedList).currentData, c2934gA2);
                    ((LivePagedList) livePagedList).currentData = c2934gA2;
                    livePagedList.postValue(c2934gA2);
                }
                return Unit.f62964a;
            }
            return aVar;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LivePagedList(Nj.G coroutineScope, Key key, T.d config, T.a<Value> aVar, p308oi.a<? extends b0<Key, Value>> pagingSourceFactory, Nj.C notifyDispatcher, Nj.C fetchDispatcher) {
        kotlin.jvm.internal.l.g(coroutineScope, "coroutineScope");
        kotlin.jvm.internal.l.g(config, "config");
        kotlin.jvm.internal.l.g(pagingSourceFactory, "pagingSourceFactory");
        kotlin.jvm.internal.l.g(notifyDispatcher, "notifyDispatcher");
        kotlin.jvm.internal.l.g(fetchDispatcher, "fetchDispatcher");
        C2947u c2947u = new C2947u(notifyDispatcher, new C2943p(AbstractC2935h.d.PAGE_KEYED));
        b0.b.C0388b c0388b = b0.b.C0388b.f32696f;
        kotlin.jvm.internal.l.e(c0388b, "null cannot be cast to non-null type androidx.paging.PagingSource.LoadResult.Page<Key of androidx.paging.PagingSource.LoadResult.Page.Companion.empty, Value of androidx.paging.PagingSource.LoadResult.Page.Companion.empty>");
        super(new C2944q(notifyDispatcher, fetchDispatcher, coroutineScope, null, config, c0388b, c2947u, key));
        this.coroutineScope = coroutineScope;
        this.config = config;
        this.boundaryCallback = aVar;
        this.pagingSourceFactory = pagingSourceFactory;
        this.notifyDispatcher = notifyDispatcher;
        this.fetchDispatcher = fetchDispatcher;
        this.callback = new a(this);
        T4.C c10 = new T4.C(this, 0);
        this.refreshRetryCallback = c10;
        T<Value> value = getValue();
        kotlin.jvm.internal.l.d(value);
        T<Value> t9 = value;
        this.currentData = t9;
        t9.f32610f = c10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void invalidate(boolean force) {
        InterfaceC1721r0 interfaceC1721r0 = this.currentJob;
        if (interfaceC1721r0 == null || force) {
            if (interfaceC1721r0 != null) {
                interfaceC1721r0.a(null);
            }
            this.currentJob = C1699g.c(this.coroutineScope, this.fetchDispatcher, null, new b(this, null), 2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onItemUpdate(T<Value> previous, T<Value> next) {
        previous.getClass();
        next.f32610f = this.refreshRetryCallback;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void refreshRetryCallback$lambda$0(LivePagedList this$0) {
        kotlin.jvm.internal.l.g(this$0, "this$0");
        this$0.invalidate(true);
    }

    @Override // androidx.lifecycle.H
    public void onActive() {
        super.onActive();
        invalidate(false);
    }
}
