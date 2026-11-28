package androidx.paging;

import ai.C8541r;
import androidx.lifecycle.AbstractC9138H;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p292Nj.AbstractC4044C;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p402T4.EnumC6285D;
import p402T4.RunnableC6284C;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00050\u0004B[\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00018\u0000\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u000b\u0012\u0018\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000e0\r\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J+\u0010\u001c\u001a\u00020\u00172\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00010\u00052\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0017H\u0014¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010 R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010!R\u001c\u0010\f\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\"R&\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010#R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010$R\u0014\u0010\u0012\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010$R\u001c\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010(\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00170\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010#R\u0014\u0010,\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-¨\u0006."}, m26487d2 = {"Landroidx/paging/LivePagedList;", "", "Key", "Value", "Landroidx/lifecycle/H;", "Landroidx/paging/T;", "LNj/G;", "coroutineScope", "initialKey", "Landroidx/paging/T$d;", "config", "Landroidx/paging/T$a;", "boundaryCallback", "Lkotlin/Function0;", "Landroidx/paging/b0;", "pagingSourceFactory", "LNj/C;", "notifyDispatcher", "fetchDispatcher", "<init>", "(LNj/G;Ljava/lang/Object;Landroidx/paging/T$d;Landroidx/paging/T$a;Loi/a;LNj/C;LNj/C;)V", "", "force", "", "invalidate", "(Z)V", "previous", "next", "onItemUpdate", "(Landroidx/paging/T;Landroidx/paging/T;)V", "onActive", "()V", "LNj/G;", "Landroidx/paging/T$d;", "Landroidx/paging/T$a;", "Loi/a;", "LNj/C;", "currentData", "Landroidx/paging/T;", "LNj/r0;", "currentJob", "LNj/r0;", "callback", "Ljava/lang/Runnable;", "refreshRetryCallback", "Ljava/lang/Runnable;", "paging-runtime_release"}, m26488k = 1, m26489mv = {1, 8, 0}, m26491xi = 48)
public final class LivePagedList<Key, Value> extends AbstractC9138H<AbstractC9299T<Value>> {
    private final AbstractC9299T.a<Value> boundaryCallback;
    private final InterfaceC21222a<Unit> callback;
    private final AbstractC9299T.d config;
    private final InterfaceC4052G coroutineScope;
    private AbstractC9299T<Value> currentData;
    private InterfaceC4124r0 currentJob;
    private final AbstractC4044C fetchDispatcher;
    private final AbstractC4044C notifyDispatcher;
    private final InterfaceC21222a<AbstractC9309b0<Key, Value>> pagingSourceFactory;
    private final Runnable refreshRetryCallback;

    /* JADX INFO: renamed from: androidx.paging.LivePagedList$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C9291a extends AbstractC19983n implements InterfaceC21222a<Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ LivePagedList<Key, Value> f33065a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C9291a(LivePagedList<Key, Value> livePagedList) {
            super(0);
            this.f33065a = livePagedList;
        }

        @Override // p803oi.InterfaceC21222a
        public final Unit invoke() {
            this.f33065a.invalidate(true);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: androidx.paging.LivePagedList$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.paging.LivePagedList$invalidate$1", m24904f = "LivePagedList.kt", m24905l = {82, 90}, m24906m = "invokeSuspend")
    public static final class C9292b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public AbstractC9309b0 f33066a;

        /* JADX INFO: renamed from: b */
        public Object f33067b;

        /* JADX INFO: renamed from: c */
        public int f33068c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ LivePagedList<Key, Value> f33069d;

        /* JADX INFO: renamed from: androidx.paging.LivePagedList$b$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "androidx.paging.LivePagedList$invalidate$1$1", m24904f = "LivePagedList.kt", m24905l = {}, m24906m = "invokeSuspend")
        public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ LivePagedList<Key, Value> f33070a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(LivePagedList<Key, Value> livePagedList, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f33070a = livePagedList;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f33070a, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                C8541r.m11034b(obj);
                ((LivePagedList) this.f33070a).currentData.mo13160D(EnumC6285D.REFRESH, AbstractC9345x.b.f33375b);
                return Unit.f64582a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C9292b(LivePagedList<Key, Value> livePagedList, Continuation<? super C9292b> continuation) {
            super(2, continuation);
            this.f33069d = livePagedList;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C9292b(this.f33069d, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C9292b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x00b2  */
        /* JADX WARN: Code duplicated, block: B:24:0x00b6  */
        /* JADX WARN: Code duplicated, block: B:27:0x00e3  */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            AbstractC9309b0 abstractC9309b0;
            AbstractC9309b0 abstractC9309b1;
            Object obj2;
            AbstractC9309b0.b bVar;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f33068c;
            LivePagedList<Key, Value> livePagedList = this.f33069d;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                AbstractC9309b0 abstractC9309b0Mo13165n = ((LivePagedList) livePagedList).currentData.mo13165n();
                InterfaceC21222a<Unit> onInvalidatedCallback = ((LivePagedList) livePagedList).callback;
                abstractC9309b0Mo13165n.getClass();
                C19981l.m26525g(onInvalidatedCallback, "onInvalidatedCallback");
                abstractC9309b0Mo13165n.f33187a.m8622c(onInvalidatedCallback);
                abstractC9309b0 = (AbstractC9309b0) ((LivePagedList) livePagedList).pagingSourceFactory.invoke();
                InterfaceC21222a<Unit> onInvalidatedCallback2 = ((LivePagedList) livePagedList).callback;
                abstractC9309b0.getClass();
                C19981l.m26525g(onInvalidatedCallback2, "onInvalidatedCallback");
                abstractC9309b0.f33187a.m8621b(onInvalidatedCallback2);
                if (abstractC9309b0 instanceof C9342u) {
                    ((C9342u) abstractC9309b0).mo8640a(((LivePagedList) livePagedList).config.f33110a);
                }
                AbstractC4044C abstractC4044C = ((LivePagedList) livePagedList).notifyDispatcher;
                a aVar = new a(livePagedList, null);
                this.f33066a = abstractC9309b0;
                this.f33068c = 1;
                if (C4101g.m6224f(abstractC4044C, aVar, this) != enumC18475a) {
                }
                return enumC18475a;
            }
            if (i10 == 1) {
                AbstractC9309b0 abstractC9309b2 = this.f33066a;
                C8541r.m11034b(obj);
                abstractC9309b0 = abstractC9309b2;
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Object obj3 = this.f33067b;
                AbstractC9309b0 abstractC9309b3 = this.f33066a;
                C8541r.m11034b(obj);
                abstractC9309b1 = abstractC9309b3;
                obj2 = obj3;
            }
            bVar = (AbstractC9309b0.b) obj;
            if (!(bVar instanceof AbstractC9309b0.b.a)) {
                AbstractC9299T unused = ((LivePagedList) livePagedList).currentData;
                ((AbstractC9309b0.b.a) bVar).getClass();
                C19981l.m26525g(null, "error");
                throw null;
            }
            if (bVar instanceof AbstractC9309b0.b.C26106b) {
                int i11 = AbstractC9299T.f33100k;
                InterfaceC4052G interfaceC4052G = ((LivePagedList) livePagedList).coroutineScope;
                C9318g c9318gM13177a = AbstractC9299T.c.m13177a(((LivePagedList) livePagedList).notifyDispatcher, ((LivePagedList) livePagedList).fetchDispatcher, interfaceC4052G, ((LivePagedList) livePagedList).boundaryCallback, ((LivePagedList) livePagedList).config, (AbstractC9309b0.b.C26106b) bVar, abstractC9309b1, obj2);
                livePagedList.onItemUpdate(((LivePagedList) livePagedList).currentData, c9318gM13177a);
                ((LivePagedList) livePagedList).currentData = c9318gM13177a;
                livePagedList.postValue(c9318gM13177a);
            }
            return Unit.f64582a;
            Object objMo13164g = ((LivePagedList) livePagedList).currentData.mo13164g();
            AbstractC9299T.d dVar = ((LivePagedList) livePagedList).config;
            C19981l.m26525g(dVar, "<this>");
            AbstractC9309b0.a.c cVar = new AbstractC9309b0.a.c(dVar.f33113d, objMo13164g, dVar.f33112c);
            this.f33066a = abstractC9309b0;
            this.f33067b = objMo13164g;
            this.f33068c = 2;
            Object objMo1458d = abstractC9309b0.mo1458d(cVar, this);
            if (objMo1458d != enumC18475a) {
                abstractC9309b1 = abstractC9309b0;
                obj2 = objMo13164g;
                obj = objMo1458d;
                bVar = (AbstractC9309b0.b) obj;
                if (!(bVar instanceof AbstractC9309b0.b.a)) {
                    AbstractC9299T unused2 = ((LivePagedList) livePagedList).currentData;
                    ((AbstractC9309b0.b.a) bVar).getClass();
                    C19981l.m26525g(null, "error");
                    throw null;
                }
                if (bVar instanceof AbstractC9309b0.b.C26106b) {
                    int i12 = AbstractC9299T.f33100k;
                    InterfaceC4052G interfaceC4052G2 = ((LivePagedList) livePagedList).coroutineScope;
                    C9318g c9318gM13177a2 = AbstractC9299T.c.m13177a(((LivePagedList) livePagedList).notifyDispatcher, ((LivePagedList) livePagedList).fetchDispatcher, interfaceC4052G2, ((LivePagedList) livePagedList).boundaryCallback, ((LivePagedList) livePagedList).config, (AbstractC9309b0.b.C26106b) bVar, abstractC9309b1, obj2);
                    livePagedList.onItemUpdate(((LivePagedList) livePagedList).currentData, c9318gM13177a2);
                    ((LivePagedList) livePagedList).currentData = c9318gM13177a2;
                    livePagedList.postValue(c9318gM13177a2);
                }
                return Unit.f64582a;
            }
            return enumC18475a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LivePagedList(InterfaceC4052G coroutineScope, Key key, AbstractC9299T.d config, AbstractC9299T.a<Value> aVar, InterfaceC21222a<? extends AbstractC9309b0<Key, Value>> pagingSourceFactory, AbstractC4044C notifyDispatcher, AbstractC4044C fetchDispatcher) {
        C19981l.m26525g(coroutineScope, "coroutineScope");
        C19981l.m26525g(config, "config");
        C19981l.m26525g(pagingSourceFactory, "pagingSourceFactory");
        C19981l.m26525g(notifyDispatcher, "notifyDispatcher");
        C19981l.m26525g(fetchDispatcher, "fetchDispatcher");
        C9342u c9342u = new C9342u(notifyDispatcher, new C9336p(AbstractC9320h.d.PAGE_KEYED));
        AbstractC9309b0.b.C26106b c26106b = AbstractC9309b0.b.C26106b.f33193f;
        C19981l.m26523e(c26106b, "null cannot be cast to non-null type androidx.paging.PagingSource.LoadResult.Page<Key of androidx.paging.PagingSource.LoadResult.Page.Companion.empty, Value of androidx.paging.PagingSource.LoadResult.Page.Companion.empty>");
        super(new C9338q(notifyDispatcher, fetchDispatcher, coroutineScope, null, config, c26106b, c9342u, key));
        this.coroutineScope = coroutineScope;
        this.config = config;
        this.boundaryCallback = aVar;
        this.pagingSourceFactory = pagingSourceFactory;
        this.notifyDispatcher = notifyDispatcher;
        this.fetchDispatcher = fetchDispatcher;
        this.callback = new C9291a(this);
        RunnableC6284C runnableC6284C = new RunnableC6284C(this, 0);
        this.refreshRetryCallback = runnableC6284C;
        AbstractC9299T<Value> value = getValue();
        C19981l.m26522d(value);
        AbstractC9299T<Value> abstractC9299T = value;
        this.currentData = abstractC9299T;
        abstractC9299T.f33106f = runnableC6284C;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void invalidate(boolean force) {
        InterfaceC4124r0 interfaceC4124r0 = this.currentJob;
        if (interfaceC4124r0 == null || force) {
            if (interfaceC4124r0 != null) {
                interfaceC4124r0.mo6132a(null);
            }
            this.currentJob = C4101g.m6221c(this.coroutineScope, this.fetchDispatcher, null, new C9292b(this, null), 2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onItemUpdate(AbstractC9299T<Value> previous, AbstractC9299T<Value> next) {
        previous.getClass();
        next.f33106f = this.refreshRetryCallback;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void refreshRetryCallback$lambda$0(LivePagedList this$0) {
        C19981l.m26525g(this$0, "this$0");
        this$0.invalidate(true);
    }

    @Override // androidx.lifecycle.AbstractC9138H
    public void onActive() {
        super.onActive();
        invalidate(false);
    }
}
