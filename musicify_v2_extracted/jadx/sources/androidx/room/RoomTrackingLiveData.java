package androidx.room;

import Nj.C1699g;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5263g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B1\b\u0004\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u000e\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eH\u0082@¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00018\u0000H¦@¢\u0006\u0004\b\u0013\u0010\u0010J\u000f\u0010\u0014\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0014\u0010\u0012J\u000f\u0010\u0015\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0015\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u00038\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0019R\u001a\u0010\b\u001a\u00020\u00078\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\"R\u0014\u0010$\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010\"R\u0014\u0010&\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'\u0082\u0001\u0002()¨\u0006*"}, d2 = {"Landroidx/room/RoomTrackingLiveData;", "T", "Landroidx/lifecycle/H;", "Landroidx/room/w;", "database", "Landroidx/room/i;", "container", "", "inTransaction", "", "", "tableNames", "<init>", "(Landroidx/room/w;Landroidx/room/i;Z[Ljava/lang/String;)V", "", "refresh", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "invalidated", "()V", "compute", "onActive", "onInactive", "Landroidx/room/w;", "getDatabase", "()Landroidx/room/w;", "Landroidx/room/i;", "Z", "getInTransaction", "()Z", "Landroidx/room/j$a;", "observer", "Landroidx/room/j$a;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "invalid", "Ljava/util/concurrent/atomic/AtomicBoolean;", "computing", "registeredObserver", "Lei/e;", "launchContext", "Lei/e;", "Landroidx/room/RoomCallableTrackingLiveData;", "Landroidx/room/RoomLambdaTrackingLiveData;", "room-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class RoomTrackingLiveData<T> extends androidx.lifecycle.H<T> {
    private final AtomicBoolean computing;
    private final C2975i container;
    private final w database;
    private final boolean inTransaction;
    private final AtomicBoolean invalid;
    private final p108ei.e launchContext;
    private final C2976j.a observer;
    private final AtomicBoolean registeredObserver;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.room.RoomTrackingLiveData$invalidated$1", f = "RoomTrackingLiveData.android.kt", l = {113}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f33695a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ RoomTrackingLiveData<T> f33696b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(RoomTrackingLiveData<T> roomTrackingLiveData, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f33696b = roomTrackingLiveData;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f33696b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f33695a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                this.f33695a = 1;
                if (this.f33696b.refresh(this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends C2976j.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ RoomTrackingLiveData<T> f33697b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String[] strArr, RoomTrackingLiveData<T> roomTrackingLiveData) {
            super(strArr);
            this.f33697b = roomTrackingLiveData;
        }

        @Override // androidx.room.C2976j.a
        public final void a(Set<String> tables) {
            kotlin.jvm.internal.l.g(tables, "tables");
            p349r.c cVarH1 = p349r.c.h1();
            C c10 = new C(this.f33697b, 0);
            if (cVarH1.f74652b.h1()) {
                c10.run();
            } else {
                cVarH1.i1(c10);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.room.RoomTrackingLiveData", f = "RoomTrackingLiveData.android.kt", l = {82}, m = "refresh")
    public static final class c extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public RoomTrackingLiveData f33698a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f33699b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f33700c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ RoomTrackingLiveData<T> f33701d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f33702e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(RoomTrackingLiveData<T> roomTrackingLiveData, Continuation<? super c> continuation) {
            super(continuation);
            this.f33701d = roomTrackingLiveData;
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f33700c = obj;
            this.f33702e |= Integer.MIN_VALUE;
            return this.f33701d.refresh(this);
        }
    }

    public /* synthetic */ RoomTrackingLiveData(w wVar, C2975i c2975i, boolean z10, String[] strArr, C5263g c5263g) {
        this(wVar, c2975i, z10, strArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void invalidated() {
        boolean zHasActiveObservers = hasActiveObservers();
        if (this.invalid.compareAndSet(false, true) && zHasActiveObservers) {
            C1699g.c(this.database.getCoroutineScope(), this.launchContext, null, new a(this, null), 2);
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
        c cVar;
        RoomTrackingLiveData roomTrackingLiveData;
        RoomTrackingLiveData roomTrackingLiveData2;
        int i10;
        RoomTrackingLiveData roomTrackingLiveData3;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i11 = cVar.f33702e;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                cVar.f33702e = i11 - Integer.MIN_VALUE;
            } else {
                cVar = new c(this, continuation);
            }
        } else {
            cVar = new c(this, continuation);
        }
        Object objCompute = cVar.f33700c;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i12 = cVar.f33702e;
        if (i12 == 0) {
            p020ai.r.b(objCompute);
            if (this.registeredObserver.compareAndSet(false, true)) {
                C2976j invalidationTracker = this.database.getInvalidationTracker();
                C2976j.a observer = this.observer;
                invalidationTracker.getClass();
                kotlin.jvm.internal.l.g(observer, "observer");
                if (invalidationTracker.a(new T(invalidationTracker, observer))) {
                    p116f5.o.a(new C2977k(invalidationTracker, null));
                }
            }
            roomTrackingLiveData2 = this;
            if (this.computing.compareAndSet(false, true)) {
                objCompute = null;
                i10 = 0;
                roomTrackingLiveData = roomTrackingLiveData2;
                while (roomTrackingLiveData.invalid.compareAndSet(true, false)) {
                    cVar.f33698a = roomTrackingLiveData;
                    cVar.f33699b = 1;
                    cVar.f33702e = 1;
                    objCompute = roomTrackingLiveData.compute(cVar);
                    if (objCompute == aVar) {
                        return aVar;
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
            return Unit.f62964a;
        }
        if (i12 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i10 = cVar.f33699b;
        roomTrackingLiveData = cVar.f33698a;
        try {
            try {
                p020ai.r.b(objCompute);
                roomTrackingLiveData = roomTrackingLiveData;
                while (roomTrackingLiveData.invalid.compareAndSet(true, false)) {
                    cVar.f33698a = roomTrackingLiveData;
                    cVar.f33699b = 1;
                    cVar.f33702e = 1;
                    objCompute = roomTrackingLiveData.compute(cVar);
                    if (objCompute == aVar) {
                        return aVar;
                    }
                    i10 = 1;
                }
                if (i10 != 0) {
                    roomTrackingLiveData.postValue(objCompute);
                }
                roomTrackingLiveData.computing.set(false);
                roomTrackingLiveData3 = roomTrackingLiveData;
                if (i10 != 0 || !roomTrackingLiveData3.invalid.get()) {
                    return Unit.f62964a;
                }
                this = (RoomTrackingLiveData<T>) roomTrackingLiveData3;
                roomTrackingLiveData2 = this;
                if (this.computing.compareAndSet(false, true)) {
                    objCompute = null;
                    i10 = 0;
                    roomTrackingLiveData = roomTrackingLiveData2;
                    while (roomTrackingLiveData.invalid.compareAndSet(true, false)) {
                        cVar.f33698a = roomTrackingLiveData;
                        cVar.f33699b = 1;
                        cVar.f33702e = 1;
                        objCompute = roomTrackingLiveData.compute(cVar);
                        if (objCompute == aVar) {
                            return aVar;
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
                return Unit.f62964a;
            } catch (Exception e10) {
                throw new RuntimeException("Exception while computing database live data.", e10);
            }
        } catch (Throwable th2) {
            roomTrackingLiveData.computing.set(false);
            throw th2;
        }
    }

    public abstract Object compute(Continuation<? super T> continuation);

    public final w getDatabase() {
        return this.database;
    }

    public final boolean getInTransaction() {
        return this.inTransaction;
    }

    @Override // androidx.lifecycle.H
    public void onActive() {
        super.onActive();
        throw null;
    }

    @Override // androidx.lifecycle.H
    public void onInactive() {
        super.onInactive();
        throw null;
    }

    private RoomTrackingLiveData(w wVar, C2975i c2975i, boolean z10, String[] strArr) {
        this.database = wVar;
        this.inTransaction = z10;
        this.observer = new b(strArr, this);
        this.invalid = new AtomicBoolean(true);
        this.computing = new AtomicBoolean(false);
        this.registeredObserver = new AtomicBoolean(false);
        this.launchContext = wVar.inCompatibilityMode$room_runtime_release() ? z10 ? wVar.getTransactionContext$room_runtime_release() : wVar.getQueryContext() : p108ei.f.f57341a;
    }
}
