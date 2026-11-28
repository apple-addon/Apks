package androidx.room;

import ai.C8541r;
import androidx.lifecycle.AbstractC9138H;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p625ei.C18311f;
import p625ei.InterfaceC18310e;
import p634f5.C18406o;
import p803oi.InterfaceC21237p;
import p840r.C22896c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B1\b\u0004\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u000e\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eH\u0082@¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00018\u0000H¦@¢\u0006\u0004\b\u0013\u0010\u0010J\u000f\u0010\u0014\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0014\u0010\u0012J\u000f\u0010\u0015\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0015\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u00038\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0019R\u001a\u0010\b\u001a\u00020\u00078\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\"R\u0014\u0010$\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010\"R\u0014\u0010&\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'\u0082\u0001\u0002()¨\u0006*"}, m26487d2 = {"Landroidx/room/RoomTrackingLiveData;", "T", "Landroidx/lifecycle/H;", "Landroidx/room/w;", "database", "Landroidx/room/i;", "container", "", "inTransaction", "", "", "tableNames", "<init>", "(Landroidx/room/w;Landroidx/room/i;Z[Ljava/lang/String;)V", "", "refresh", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "invalidated", "()V", "compute", "onActive", "onInactive", "Landroidx/room/w;", "getDatabase", "()Landroidx/room/w;", "Landroidx/room/i;", "Z", "getInTransaction", "()Z", "Landroidx/room/j$a;", "observer", "Landroidx/room/j$a;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "invalid", "Ljava/util/concurrent/atomic/AtomicBoolean;", "computing", "registeredObserver", "Lei/e;", "launchContext", "Lei/e;", "Landroidx/room/RoomCallableTrackingLiveData;", "Landroidx/room/RoomLambdaTrackingLiveData;", "room-runtime_release"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
public abstract class RoomTrackingLiveData<T> extends AbstractC9138H<T> {
    private final AtomicBoolean computing;
    private final C9490i container;
    private final AbstractC9504w database;
    private final boolean inTransaction;
    private final AtomicBoolean invalid;
    private final InterfaceC18310e launchContext;
    private final C9491j.a observer;
    private final AtomicBoolean registeredObserver;

    /* JADX INFO: renamed from: androidx.room.RoomTrackingLiveData$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.room.RoomTrackingLiveData$invalidated$1", m24904f = "RoomTrackingLiveData.android.kt", m24905l = {113}, m24906m = "invokeSuspend")
    public static final class C9477a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f34209a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ RoomTrackingLiveData<T> f34210b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C9477a(RoomTrackingLiveData<T> roomTrackingLiveData, Continuation<? super C9477a> continuation) {
            super(2, continuation);
            this.f34210b = roomTrackingLiveData;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C9477a(this.f34210b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C9477a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f34209a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f34209a = 1;
                if (this.f34210b.refresh(this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: androidx.room.RoomTrackingLiveData$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C9478b extends C9491j.a {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ RoomTrackingLiveData<T> f34211b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C9478b(String[] strArr, RoomTrackingLiveData<T> roomTrackingLiveData) {
            super(strArr);
            this.f34211b = roomTrackingLiveData;
        }

        @Override // androidx.room.C9491j.a
        /* JADX INFO: renamed from: a */
        public final void mo13827a(Set<String> tables) {
            C19981l.m26525g(tables, "tables");
            C22896c c22896cM29223h1 = C22896c.m29223h1();
            RunnableC9460C runnableC9460C = new RunnableC9460C(this.f34211b, 0);
            if (c22896cM29223h1.f76370b.m29225h1()) {
                runnableC9460C.run();
            } else {
                c22896cM29223h1.m29224i1(runnableC9460C);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.room.RoomTrackingLiveData$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.room.RoomTrackingLiveData", m24904f = "RoomTrackingLiveData.android.kt", m24905l = {82}, m24906m = "refresh")
    public static final class C9479c extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public RoomTrackingLiveData f34212a;

        /* JADX INFO: renamed from: b */
        public int f34213b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f34214c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ RoomTrackingLiveData<T> f34215d;

        /* JADX INFO: renamed from: e */
        public int f34216e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C9479c(RoomTrackingLiveData<T> roomTrackingLiveData, Continuation<? super C9479c> continuation) {
            super(continuation);
            this.f34215d = roomTrackingLiveData;
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f34214c = obj;
            this.f34216e |= Integer.MIN_VALUE;
            return this.f34215d.refresh(this);
        }
    }

    public /* synthetic */ RoomTrackingLiveData(AbstractC9504w abstractC9504w, C9490i c9490i, boolean z10, String[] strArr, C19976g c19976g) {
        this(abstractC9504w, c9490i, z10, strArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void invalidated() {
        boolean zHasActiveObservers = hasActiveObservers();
        if (this.invalid.compareAndSet(false, true) && zHasActiveObservers) {
            C4101g.m6221c(this.database.getCoroutineScope(), this.launchContext, null, new C9477a(this, null), 2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:27:0x0071  */
    /* JADX WARN: Code duplicated, block: B:30:0x007b A[Catch: all -> 0x002d, Exception -> 0x0030, TRY_ENTER, TRY_LEAVE, TryCatch #0 {Exception -> 0x0030, blocks: (B:12:0x0029, B:30:0x007b), top: B:49:0x0029, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0088 A[LOOP:0: B:28:0x0073->B:33:0x0088, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:37:0x0094 A[Catch: all -> 0x002d, TRY_LEAVE, TryCatch #1 {all -> 0x002d, blocks: (B:12:0x0029, B:28:0x0073, B:30:0x007b, B:37:0x0094, B:34:0x008a, B:35:0x0091), top: B:49:0x0029, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:53:0x0087 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0071 -> B:28:0x0073). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00a3 -> B:42:0x00a4). Please report as a decompilation issue!!! */
    public final Object refresh(Continuation<? super Unit> continuation) {
        C9479c c9479c;
        RoomTrackingLiveData roomTrackingLiveData;
        RoomTrackingLiveData roomTrackingLiveData2;
        int i10;
        RoomTrackingLiveData roomTrackingLiveData3;
        if (continuation instanceof C9479c) {
            c9479c = (C9479c) continuation;
            int i11 = c9479c.f34216e;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c9479c.f34216e = i11 - Integer.MIN_VALUE;
            } else {
                c9479c = new C9479c(this, continuation);
            }
        } else {
            c9479c = new C9479c(this, continuation);
        }
        Object objCompute = c9479c.f34214c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i12 = c9479c.f34216e;
        if (i12 == 0) {
            C8541r.m11034b(objCompute);
            if (this.registeredObserver.compareAndSet(false, true)) {
                C9491j invalidationTracker = this.database.getInvalidationTracker();
                C9491j.a observer = this.observer;
                invalidationTracker.getClass();
                C19981l.m26525g(observer, "observer");
                if (invalidationTracker.m13851a(new C9481T(invalidationTracker, observer))) {
                    C18406o.m24568a(new C9492k(invalidationTracker, null));
                }
            }
            roomTrackingLiveData2 = this;
            if (this.computing.compareAndSet(false, true)) {
                objCompute = null;
                i10 = 0;
                roomTrackingLiveData = roomTrackingLiveData2;
                while (roomTrackingLiveData.invalid.compareAndSet(true, false)) {
                    c9479c.f34212a = roomTrackingLiveData;
                    c9479c.f34213b = 1;
                    c9479c.f34216e = 1;
                    objCompute = roomTrackingLiveData.compute(c9479c);
                    if (objCompute == enumC18475a) {
                        return enumC18475a;
                    }
                    i10 = 1;
                }
                if (i10 != 0) {
                    roomTrackingLiveData.postValue(objCompute);
                }
                roomTrackingLiveData.computing.set(false);
                roomTrackingLiveData3 = roomTrackingLiveData;
            } else {
                i10 = 0;
                roomTrackingLiveData3 = roomTrackingLiveData2;
            }
            if (i10 != 0) {
            }
            return Unit.f64582a;
        }
        if (i12 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i10 = c9479c.f34213b;
        roomTrackingLiveData = c9479c.f34212a;
        try {
            try {
                C8541r.m11034b(objCompute);
                roomTrackingLiveData = roomTrackingLiveData;
                while (roomTrackingLiveData.invalid.compareAndSet(true, false)) {
                    c9479c.f34212a = roomTrackingLiveData;
                    c9479c.f34213b = 1;
                    c9479c.f34216e = 1;
                    objCompute = roomTrackingLiveData.compute(c9479c);
                    if (objCompute == enumC18475a) {
                        return enumC18475a;
                    }
                    i10 = 1;
                }
                if (i10 != 0) {
                    roomTrackingLiveData.postValue(objCompute);
                }
                roomTrackingLiveData.computing.set(false);
                roomTrackingLiveData3 = roomTrackingLiveData;
                if (i10 != 0 || !roomTrackingLiveData3.invalid.get()) {
                    return Unit.f64582a;
                }
                this = (RoomTrackingLiveData<T>) roomTrackingLiveData3;
                roomTrackingLiveData2 = this;
                if (this.computing.compareAndSet(false, true)) {
                    objCompute = null;
                    i10 = 0;
                    roomTrackingLiveData = roomTrackingLiveData2;
                    while (roomTrackingLiveData.invalid.compareAndSet(true, false)) {
                        c9479c.f34212a = roomTrackingLiveData;
                        c9479c.f34213b = 1;
                        c9479c.f34216e = 1;
                        objCompute = roomTrackingLiveData.compute(c9479c);
                        if (objCompute == enumC18475a) {
                            return enumC18475a;
                        }
                        i10 = 1;
                    }
                    if (i10 != 0) {
                        roomTrackingLiveData.postValue(objCompute);
                    }
                    roomTrackingLiveData.computing.set(false);
                    roomTrackingLiveData3 = roomTrackingLiveData;
                } else {
                    i10 = 0;
                    roomTrackingLiveData3 = roomTrackingLiveData2;
                }
                if (i10 != 0) {
                }
                return Unit.f64582a;
            } catch (Exception e10) {
                throw new RuntimeException("Exception while computing database live data.", e10);
            }
        } catch (Throwable th2) {
            roomTrackingLiveData.computing.set(false);
            throw th2;
        }
    }

    public abstract Object compute(Continuation<? super T> continuation);

    public final AbstractC9504w getDatabase() {
        return this.database;
    }

    public final boolean getInTransaction() {
        return this.inTransaction;
    }

    @Override // androidx.lifecycle.AbstractC9138H
    public void onActive() {
        super.onActive();
        throw null;
    }

    @Override // androidx.lifecycle.AbstractC9138H
    public void onInactive() {
        super.onInactive();
        throw null;
    }

    private RoomTrackingLiveData(AbstractC9504w abstractC9504w, C9490i c9490i, boolean z10, String[] strArr) {
        this.database = abstractC9504w;
        this.inTransaction = z10;
        this.observer = new C9478b(strArr, this);
        this.invalid = new AtomicBoolean(true);
        this.computing = new AtomicBoolean(false);
        this.registeredObserver = new AtomicBoolean(false);
        this.launchContext = abstractC9504w.inCompatibilityMode$room_runtime_release() ? z10 ? abstractC9504w.getTransactionContext$room_runtime_release() : abstractC9504w.getQueryContext() : C18311f.f58862a;
    }
}
