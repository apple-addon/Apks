package androidx.room;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u0084\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u001c\b&\u0018\u0000 \u00ad\u00012\u00020\u0001:\n®\u0001¯\u0001°\u0001±\u0001²\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u0007\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0004*\u00020\u00012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0017¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u0007\u001a\u00028\u0000\"\b\b\u0000\u0010\u0004*\u00020\u00012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\tH\u0007¢\u0006\u0004\b\u0007\u0010\nJ#\u0010\u0010\u001a\u00020\r2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\t2\u0006\u0010\f\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0011H\u0017¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u0011H\u0000¢\u0006\u0004\b\u0016\u0010\u0017J1\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u001a\u0010\u001a\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0005\u0012\u0004\u0012\u00020\u00010\u0019H\u0017¢\u0006\u0004\b\u001d\u0010\u001eJ1\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u001a\u0010\u001a\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\t\u0012\u0004\u0012\u00020\u00010\u0019H\u0017¢\u0006\u0004\b\u001f\u0010\u001eJ\u0017\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u0011H\u0015¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0015¢\u0006\u0004\b%\u0010&J\u000f\u0010(\u001a\u00020'H$¢\u0006\u0004\b(\u0010)J\u000f\u0010+\u001a\u00020*H\u0007¢\u0006\u0004\b+\u0010,J\u000f\u0010.\u001a\u00020-H\u0007¢\u0006\u0004\b.\u0010/J\u000f\u00101\u001a\u00020-H\u0000¢\u0006\u0004\b0\u0010/J)\u00102\u001a\u001c\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u001b0\u0019H\u0015¢\u0006\u0004\b2\u00103J)\u00104\u001a\u001c\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t0\u001b0\u0019H\u0015¢\u0006\u0004\b4\u00103J\u001d\u00106\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u000505H\u0017¢\u0006\u0004\b6\u00107J\u001d\u00108\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\t05H\u0017¢\u0006\u0004\b8\u00107J\u000f\u00109\u001a\u00020\rH'¢\u0006\u0004\b9\u0010\u0003J+\u0010?\u001a\u00020\r2\u0006\u0010;\u001a\u00020:2\u0012\u0010>\u001a\n\u0012\u0006\b\u0001\u0012\u00020=0<\"\u00020=H\u0005¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020\rH\u0016¢\u0006\u0004\bA\u0010\u0003J\u000f\u0010B\u001a\u00020\rH\u0017¢\u0006\u0004\bB\u0010\u0003J\u000f\u0010C\u001a\u00020\rH\u0017¢\u0006\u0004\bC\u0010\u0003JB\u0010L\u001a\u00028\u0000\"\u0004\b\u0000\u0010D2\u0006\u0010E\u001a\u00020:2\"\u0010I\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020G\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000H\u0012\u0006\u0012\u0004\u0018\u00010\u00010FH\u0080@¢\u0006\u0004\bJ\u0010KJ\u000f\u0010O\u001a\u00020:H\u0000¢\u0006\u0004\bM\u0010NJ+\u0010P\u001a\u00020R2\u0006\u0010P\u001a\u00020=2\u0012\u0010Q\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0001\u0018\u00010<H\u0016¢\u0006\u0004\bP\u0010SJ#\u0010P\u001a\u00020R2\u0006\u0010P\u001a\u00020T2\n\b\u0002\u0010V\u001a\u0004\u0018\u00010UH\u0017¢\u0006\u0004\bP\u0010WJ\u0017\u0010Z\u001a\u00020Y2\u0006\u0010X\u001a\u00020=H\u0016¢\u0006\u0004\bZ\u0010[J\u000f\u0010\\\u001a\u00020\rH\u0017¢\u0006\u0004\b\\\u0010\u0003J\u000f\u0010]\u001a\u00020\rH\u0017¢\u0006\u0004\b]\u0010\u0003J\u000f\u0010^\u001a\u00020\rH\u0017¢\u0006\u0004\b^\u0010\u0003J\u0017\u0010a\u001a\u00020\r2\u0006\u0010`\u001a\u00020_H\u0016¢\u0006\u0004\ba\u0010bJ#\u0010a\u001a\u00028\u0000\"\u0004\b\u0000\u0010c2\f\u0010`\u001a\b\u0012\u0004\u0012\u00028\u00000dH\u0016¢\u0006\u0004\ba\u0010eJ\u0017\u0010h\u001a\u00020\r2\u0006\u0010g\u001a\u00020fH\u0015¢\u0006\u0004\bh\u0010iJ\u0017\u0010h\u001a\u00020\r2\u0006\u0010k\u001a\u00020jH\u0005¢\u0006\u0004\bh\u0010lJ\u000f\u0010m\u001a\u00020:H\u0016¢\u0006\u0004\bm\u0010NJ(\u0010o\u001a\u0004\u0018\u00018\u0000\"\n\b\u0000\u0010\u0004\u0018\u0001*\u00020!2\b\u0010n\u001a\u0004\u0018\u00010!H\u0082\b¢\u0006\u0004\bo\u0010pJ\u000f\u0010q\u001a\u00020\rH\u0002¢\u0006\u0004\bq\u0010\u0003J\u000f\u0010r\u001a\u00020\rH\u0002¢\u0006\u0004\br\u0010\u0003J\u000f\u0010s\u001a\u00020\rH\u0002¢\u0006\u0004\bs\u0010\u0003R\u001e\u0010t\u001a\u0004\u0018\u00010f8\u0004@\u0004X\u0085\u000e¢\u0006\f\n\u0004\bt\u0010u\u0012\u0004\bv\u0010\u0003R\u0016\u0010w\u001a\u00020*8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bw\u0010xR\u0016\u0010y\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\by\u0010zR\u0016\u0010|\u001a\u00020{8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b|\u0010}R\u0016\u0010~\u001a\u00020{8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b~\u0010}R\u0017\u0010\u007f\u001a\u00020\u00158\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R\u0019\u0010\u0081\u0001\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R \u0010\u0084\u0001\u001a\u00030\u0083\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u0084\u0001\u0010\u0085\u0001\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001R\u0019\u0010\u0088\u0001\u001a\u00020:8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0089\u0001R)\u0010\u008b\u0001\u001a\u000b\u0012\u0005\u0012\u00030\u008a\u0001\u0018\u00010\u001b8\u0004@\u0004X\u0085\u000e¢\u0006\u000f\n\u0006\b\u008b\u0001\u0010\u008c\u0001\u0012\u0005\b\u008d\u0001\u0010\u0003R\u001c\u0010\u008f\u0001\u001a\u0005\u0018\u00010\u008e\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R$\u0010\u0093\u0001\u001a\n\u0012\u0005\u0012\u00030\u0092\u00010\u0091\u00018G¢\u0006\u0010\n\u0006\b\u0093\u0001\u0010\u0094\u0001\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001R(\u0010\u0098\u0001\u001a\u0013\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t\u0012\u0004\u0012\u00020\u00010\u0097\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0099\u0001R(\u0010\u009a\u0001\u001a\u00020:8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b\u009a\u0001\u0010\u0089\u0001\u001a\u0005\b\u009b\u0001\u0010N\"\u0006\b\u009c\u0001\u0010\u009d\u0001R\u0017\u0010 \u0001\u001a\u00020{8VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001R\u0017\u0010¢\u0001\u001a\u00020{8VX\u0096\u0004¢\u0006\b\u001a\u0006\b¡\u0001\u0010\u009f\u0001R\u0016\u0010n\u001a\u00020!8VX\u0096\u0004¢\u0006\b\u001a\u0006\b£\u0001\u0010¤\u0001R\u0016\u0010¦\u0001\u001a\u00020'8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b¥\u0001\u0010)R0\u0010¨\u0001\u001a\u001c\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t0\u001b0\u00198@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b§\u0001\u00103R\u0016\u0010©\u0001\u001a\u00020:8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b©\u0001\u0010NR\u0013\u0010ª\u0001\u001a\u00020:8G¢\u0006\u0007\u001a\u0005\bª\u0001\u0010NR\u0016\u0010¬\u0001\u001a\u00020:8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b«\u0001\u0010N¨\u0006³\u0001"}, d2 = {"Landroidx/room/w;", "", "<init>", "()V", "T", "Ljava/lang/Class;", "klass", "getTypeConverter", "(Ljava/lang/Class;)Ljava/lang/Object;", "Lvi/d;", "(Lvi/d;)Ljava/lang/Object;", "kclass", "converter", "", "addTypeConverter$room_runtime_release", "(Lvi/d;Ljava/lang/Object;)V", "addTypeConverter", "Landroidx/room/c;", "configuration", "init", "(Landroidx/room/c;)V", "Landroidx/room/u;", "createConnectionManager$room_runtime_release", "(Landroidx/room/c;)Landroidx/room/u;", "createConnectionManager", "", "autoMigrationSpecs", "", "Lh5/a;", "getAutoMigrations", "(Ljava/util/Map;)Ljava/util/List;", "createAutoMigrations", "config", "Lp5/c;", "createOpenHelper", "(Landroidx/room/c;)Lp5/c;", "Landroidx/room/y;", "createOpenDelegate", "()Landroidx/room/y;", "Landroidx/room/j;", "createInvalidationTracker", "()Landroidx/room/j;", "LNj/G;", "getCoroutineScope", "()LNj/G;", "Lei/e;", "getQueryContext", "()Lei/e;", "getTransactionContext$room_runtime_release", "getTransactionContext", "getRequiredTypeConverters", "()Ljava/util/Map;", "getRequiredTypeConverterClasses", "", "getRequiredAutoMigrationSpecs", "()Ljava/util/Set;", "getRequiredAutoMigrationSpecClasses", "clearAllTables", "", "hasForeignKeys", "", "", "tableNames", "performClear", "(Z[Ljava/lang/String;)V", "close", "assertNotMainThread", "assertNotSuspendingTransaction", "R", "isReadOnly", "Lkotlin/Function2;", "Landroidx/room/G;", "Lkotlin/coroutines/Continuation;", "block", "useConnection$room_runtime_release", "(ZLoi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "useConnection", "inCompatibilityMode$room_runtime_release", "()Z", "inCompatibilityMode", "query", "args", "Landroid/database/Cursor;", "(Ljava/lang/String;[Ljava/lang/Object;)Landroid/database/Cursor;", "Lp5/e;", "Landroid/os/CancellationSignal;", "signal", "(Lp5/e;Landroid/os/CancellationSignal;)Landroid/database/Cursor;", "sql", "Lp5/f;", "compileStatement", "(Ljava/lang/String;)Lp5/f;", "beginTransaction", "endTransaction", "setTransactionSuccessful", "Ljava/lang/Runnable;", "body", "runInTransaction", "(Ljava/lang/Runnable;)V", "V", "Ljava/util/concurrent/Callable;", "(Ljava/util/concurrent/Callable;)Ljava/lang/Object;", "Lp5/b;", "db", "internalInitInvalidationTracker", "(Lp5/b;)V", "Lo5/a;", "connection", "(Lo5/a;)V", "inTransaction", "openHelper", "unwrapOpenHelper", "(Lp5/c;)Lp5/c;", "onClosed", "internalBeginTransaction", "internalEndTransaction", "mDatabase", "Lp5/b;", "getMDatabase$annotations", "coroutineScope", "LNj/G;", "transactionContext", "Lei/e;", "Ljava/util/concurrent/Executor;", "internalQueryExecutor", "Ljava/util/concurrent/Executor;", "internalTransactionExecutor", "connectionManager", "Landroidx/room/u;", "internalTracker", "Landroidx/room/j;", "Le5/a;", "closeBarrier", "Le5/a;", "getCloseBarrier$room_runtime_release", "()Le5/a;", "allowMainThreadQueries", "Z", "Landroidx/room/w$b;", "mCallbacks", "Ljava/util/List;", "getMCallbacks$annotations", "Li5/a;", "autoCloser", "Li5/a;", "Ljava/lang/ThreadLocal;", "", "suspendingTransactionId", "Ljava/lang/ThreadLocal;", "getSuspendingTransactionId", "()Ljava/lang/ThreadLocal;", "", "typeConverters", "Ljava/util/Map;", "useTempTrackingTable", "getUseTempTrackingTable$room_runtime_release", "setUseTempTrackingTable$room_runtime_release", "(Z)V", "getQueryExecutor", "()Ljava/util/concurrent/Executor;", "queryExecutor", "getTransactionExecutor", "transactionExecutor", "getOpenHelper", "()Lp5/c;", "getInvalidationTracker", "invalidationTracker", "getRequiredTypeConverterClassesMap$room_runtime_release", "requiredTypeConverterClassesMap", "isOpen", "isOpenInternal", "isMainThread$room_runtime_release", "isMainThread", "Companion", "d", "a", "e", "b", "c", "room-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class w {
    public static final androidx.room.w.c Companion = null;
    public static final int MAX_BIND_PARAMETER_CNT = 999;
    private boolean allowMainThreadQueries;
    private p177i5.a autoCloser;
    private final p095e5.a closeBarrier;
    private androidx.room.u connectionManager;
    private Nj.G coroutineScope;
    private java.util.concurrent.Executor internalQueryExecutor;
    private androidx.room.C2976j internalTracker;
    private java.util.concurrent.Executor internalTransactionExecutor;
    protected java.util.List<? extends androidx.room.w.b> mCallbacks;
    protected volatile p316p5.b mDatabase;
    private final java.lang.ThreadLocal<java.lang.Integer> suspendingTransactionId;
    private p108ei.e transactionContext;
    private final java.util.Map<p445vi.d<?>, java.lang.Object> typeConverters;
    private boolean useTempTrackingTable;

    /* JADX INFO: compiled from: MusicApp */
    public static class a<T extends androidx.room.w> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p445vi.d<T> f33811a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final android.content.Context f33812b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.lang.String f33813c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.util.ArrayList f33814d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final java.util.ArrayList f33815e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public java.util.concurrent.Executor f33816f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public java.util.concurrent.Executor f33817g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public J4.M0 f33818h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f33819i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final androidx.room.w.d f33820j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final long f33821k;
        public final androidx.room.w.e l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final java.util.LinkedHashSet f33822m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public final java.util.LinkedHashSet f33823n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public final java.util.ArrayList f33824o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public boolean f33825p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public boolean f33826q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public boolean f33827r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public final boolean f33828s;

        public a(android.content.Context r3, java.lang.Class<T> r4, java.lang.String r5) {
                r2 = this;
                java.lang.String r0 = "context"
                kotlin.jvm.internal.l.g(r3, r0)
                r2.<init>()
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r2.f33814d = r0
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r2.f33815e = r0
                androidx.room.w$d r0 = androidx.room.w.d.AUTOMATIC
                r2.f33820j = r0
                r0 = -1
                r2.f33821k = r0
                androidx.room.w$e r0 = new androidx.room.w$e
                r0.<init>()
                r2.l = r0
                java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
                r0.<init>()
                r2.f33822m = r0
                java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
                r0.<init>()
                r2.f33823n = r0
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                r2.f33824o = r0
                r0 = 1
                r2.f33825p = r0
                r2.f33828s = r0
                vi.d r4 = p287ni.a.k(r4)
                r2.f33811a = r4
                r2.f33812b = r3
                r2.f33813c = r5
                return
        }

        public final void a(p157h5.a... r7) {
                r6 = this;
                int r0 = r7.length
                r1 = 0
                r2 = r1
            L3:
                if (r2 >= r0) goto L1e
                r3 = r7[r2]
                java.util.LinkedHashSet r4 = r6.f33823n
                int r5 = r3.f59055a
                java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
                r4.add(r5)
                int r3 = r3.f59056b
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
                r4.add(r3)
                int r2 = r2 + 1
                goto L3
            L1e:
                int r0 = r7.length
                java.lang.Object[] r7 = java.util.Arrays.copyOf(r7, r0)
                h5.a[] r7 = (p157h5.a[]) r7
                androidx.room.w$e r6 = r6.l
                r6.getClass()
                java.lang.String r0 = "migrations"
                kotlin.jvm.internal.l.g(r7, r0)
                int r0 = r7.length
            L30:
                if (r1 >= r0) goto L3a
                r2 = r7[r1]
                r6.a(r2)
                int r1 = r1 + 1
                goto L30
            L3a:
                return
        }

        public final T b() {
                r26 = this;
                r0 = r26
                java.util.concurrent.Executor r1 = r0.f33816f
                if (r1 != 0) goto L11
                java.util.concurrent.Executor r2 = r0.f33817g
                if (r2 != 0) goto L11
                r.b r1 = p349r.c.f74651e
                r0.f33817g = r1
                r0.f33816f = r1
                goto L20
            L11:
                if (r1 == 0) goto L1a
                java.util.concurrent.Executor r2 = r0.f33817g
                if (r2 != 0) goto L1a
                r0.f33817g = r1
                goto L20
            L1a:
                if (r1 != 0) goto L20
                java.util.concurrent.Executor r1 = r0.f33817g
                r0.f33816f = r1
            L20:
                java.util.LinkedHashSet r1 = r0.f33823n
                java.util.LinkedHashSet r15 = r0.f33822m
                java.lang.String r2 = "migrationStartAndEndVersions"
                kotlin.jvm.internal.l.g(r1, r2)
                java.lang.String r2 = "migrationsNotRequiredFrom"
                kotlin.jvm.internal.l.g(r15, r2)
                boolean r2 = r1.isEmpty()
                if (r2 != 0) goto L63
                java.util.Iterator r1 = r1.iterator()
            L38:
                boolean r2 = r1.hasNext()
                if (r2 == 0) goto L63
                java.lang.Object r2 = r1.next()
                java.lang.Number r2 = (java.lang.Number) r2
                int r2 = r2.intValue()
                java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
                boolean r3 = r15.contains(r3)
                if (r3 != 0) goto L53
                goto L38
            L53:
                java.lang.String r0 = "Inconsistency detected. A Migration was supplied to addMigration() that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(). Start version is: "
                java.lang.String r0 = F9.c.a(r2, r0)
                java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                java.lang.String r0 = r0.toString()
                r1.<init>(r0)
                throw r1
            L63:
                J4.M0 r1 = r0.f33818h
                if (r1 != 0) goto L6c
                q5.g r1 = new q5.g
                r1.<init>()
            L6c:
                r5 = r1
                long r1 = r0.f33821k
                r3 = 0
                int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                r2 = 0
                r3 = 1
                if (r1 <= 0) goto L79
                r1 = r3
                goto L7a
            L79:
                r1 = r2
            L7a:
                java.lang.String r4 = "Required value was null."
                if (r1 == 0) goto L90
                java.lang.String r0 = r0.f33813c
                if (r0 == 0) goto L88
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                r0.<init>(r4)
                throw r0
            L88:
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                java.lang.String r1 = "Cannot create auto-closing database for an in-memory database."
                r0.<init>(r1)
                throw r0
            L90:
                r1 = r2
                androidx.room.c r2 = new androidx.room.c
                java.util.ArrayList r7 = r0.f33814d
                boolean r8 = r0.f33819i
                androidx.room.w$d r6 = r0.f33820j
                r6.getClass()
                r9 = r3
                android.content.Context r3 = r0.f33812b
                java.lang.String r10 = "context"
                kotlin.jvm.internal.l.g(r3, r10)
                androidx.room.w$d r10 = androidx.room.w.d.AUTOMATIC
                if (r6 == r10) goto La9
                goto Lc4
            La9:
                java.lang.String r6 = "activity"
                java.lang.Object r6 = r3.getSystemService(r6)
                boolean r10 = r6 instanceof android.app.ActivityManager
                if (r10 == 0) goto Lb6
                android.app.ActivityManager r6 = (android.app.ActivityManager) r6
                goto Lb7
            Lb6:
                r6 = 0
            Lb7:
                if (r6 == 0) goto Lc2
                boolean r6 = r6.isLowRamDevice()
                if (r6 != 0) goto Lc2
                androidx.room.w$d r6 = androidx.room.w.d.WRITE_AHEAD_LOGGING
                goto Lc4
            Lc2:
                androidx.room.w$d r6 = androidx.room.w.d.TRUNCATE
            Lc4:
                java.util.concurrent.Executor r10 = r0.f33816f
                if (r10 == 0) goto L1cc
                java.util.concurrent.Executor r11 = r0.f33817g
                if (r11 == 0) goto L1c6
                boolean r13 = r0.f33825p
                boolean r14 = r0.f33826q
                java.util.ArrayList r4 = r0.f33815e
                java.util.ArrayList r12 = r0.f33824o
                boolean r1 = r0.f33827r
                r17 = 0
                r18 = 0
                r19 = r4
                java.lang.String r4 = r0.f33813c
                r20 = r9
                r9 = r6
                androidx.room.w$e r6 = r0.l
                r21 = r20
                r20 = r12
                r12 = 0
                r22 = 0
                r16 = 0
                r23 = r22
                r22 = 0
                r24 = r23
                r23 = 0
                r25 = r21
                r21 = r1
                r1 = r25
                r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23)
                boolean r3 = r0.f33828s
                r2.f33745v = r3
                vi.d<T extends androidx.room.w> r0 = r0.f33811a
                java.lang.Class r3 = p287ni.a.h(r0)
                java.lang.Package r0 = r3.getPackage()
                if (r0 == 0) goto L113
                java.lang.String r0 = r0.getName()
                if (r0 != 0) goto L115
            L113:
                java.lang.String r0 = ""
            L115:
                java.lang.String r4 = r3.getCanonicalName()
                kotlin.jvm.internal.l.d(r4)
                int r5 = r0.length()
                if (r5 != 0) goto L123
                goto L131
            L123:
                int r5 = r0.length()
                int r5 = r5 + r1
                java.lang.String r4 = r4.substring(r5)
                java.lang.String r5 = "substring(...)"
                kotlin.jvm.internal.l.f(r4, r5)
            L131:
                r5 = 95
                r6 = 46
                java.lang.String r4 = Gj.w.C(r4, r6, r5)
                java.lang.String r5 = "_Impl"
                java.lang.String r4 = r4.concat(r5)
                int r5 = r0.length()     // Catch: java.lang.InstantiationException -> L179 java.lang.IllegalAccessException -> L17b java.lang.ClassNotFoundException -> L17d
                if (r5 != 0) goto L147
                r0 = r4
                goto L159
            L147:
                java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.InstantiationException -> L179 java.lang.IllegalAccessException -> L17b java.lang.ClassNotFoundException -> L17d
                r5.<init>()     // Catch: java.lang.InstantiationException -> L179 java.lang.IllegalAccessException -> L17b java.lang.ClassNotFoundException -> L17d
                r5.append(r0)     // Catch: java.lang.InstantiationException -> L179 java.lang.IllegalAccessException -> L17b java.lang.ClassNotFoundException -> L17d
                r5.append(r6)     // Catch: java.lang.InstantiationException -> L179 java.lang.IllegalAccessException -> L17b java.lang.ClassNotFoundException -> L17d
                r5.append(r4)     // Catch: java.lang.InstantiationException -> L179 java.lang.IllegalAccessException -> L17b java.lang.ClassNotFoundException -> L17d
                java.lang.String r0 = r5.toString()     // Catch: java.lang.InstantiationException -> L179 java.lang.IllegalAccessException -> L17b java.lang.ClassNotFoundException -> L17d
            L159:
                java.lang.ClassLoader r5 = r3.getClassLoader()     // Catch: java.lang.InstantiationException -> L179 java.lang.IllegalAccessException -> L17b java.lang.ClassNotFoundException -> L17d
                java.lang.Class r0 = java.lang.Class.forName(r0, r1, r5)     // Catch: java.lang.InstantiationException -> L179 java.lang.IllegalAccessException -> L17b java.lang.ClassNotFoundException -> L17d
                java.lang.String r1 = "null cannot be cast to non-null type java.lang.Class<T of androidx.room.util.KClassUtil.findAndInstantiateDatabaseImpl>"
                kotlin.jvm.internal.l.e(r0, r1)     // Catch: java.lang.InstantiationException -> L179 java.lang.IllegalAccessException -> L17b java.lang.ClassNotFoundException -> L17d
                r1 = 0
                java.lang.Class[] r5 = new java.lang.Class[r1]     // Catch: java.lang.InstantiationException -> L179 java.lang.IllegalAccessException -> L17b java.lang.ClassNotFoundException -> L17d
                java.lang.reflect.Constructor r0 = r0.getDeclaredConstructor(r5)     // Catch: java.lang.InstantiationException -> L179 java.lang.IllegalAccessException -> L17b java.lang.ClassNotFoundException -> L17d
                java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch: java.lang.InstantiationException -> L179 java.lang.IllegalAccessException -> L17b java.lang.ClassNotFoundException -> L17d
                java.lang.Object r0 = r0.newInstance(r1)     // Catch: java.lang.InstantiationException -> L179 java.lang.IllegalAccessException -> L17b java.lang.ClassNotFoundException -> L17d
                androidx.room.w r0 = (androidx.room.w) r0
                r0.init(r2)
                return r0
            L179:
                r0 = move-exception
                goto L17f
            L17b:
                r0 = move-exception
                goto L190
            L17d:
                r0 = move-exception
                goto L1a1
            L17f:
                java.lang.RuntimeException r1 = new java.lang.RuntimeException
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                java.lang.String r4 = "Failed to create an instance of "
                r2.<init>(r4)
                java.lang.String r2 = H.C1151a.d(r3, r2)
                r1.<init>(r2, r0)
                throw r1
            L190:
                java.lang.RuntimeException r1 = new java.lang.RuntimeException
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                java.lang.String r4 = "Cannot access the constructor "
                r2.<init>(r4)
                java.lang.String r2 = H.C1151a.d(r3, r2)
                r1.<init>(r2, r0)
                throw r1
            L1a1:
                java.lang.RuntimeException r1 = new java.lang.RuntimeException
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                java.lang.String r5 = "Cannot find implementation for "
                r2.<init>(r5)
                java.lang.String r3 = r3.getCanonicalName()
                r2.append(r3)
                java.lang.String r3 = ". "
                r2.append(r3)
                r2.append(r4)
                java.lang.String r3 = " does not exist. Is Room annotation processor correctly configured?"
                r2.append(r3)
                java.lang.String r2 = r2.toString()
                r1.<init>(r2, r0)
                throw r1
            L1c6:
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                r0.<init>(r4)
                throw r0
            L1cc:
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                r0.<init>(r4)
                throw r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b {
        public b() {
                r0 = this;
                r0.<init>()
                return
        }

        public void a(p316p5.b r1) {
                r0 = this;
                java.lang.String r0 = "db"
                kotlin.jvm.internal.l.g(r1, r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum d extends java.lang.Enum<androidx.room.w.d> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ androidx.room.w.d[] $VALUES = null;
        public static final androidx.room.w.d AUTOMATIC = null;
        public static final androidx.room.w.d TRUNCATE = null;
        public static final androidx.room.w.d WRITE_AHEAD_LOGGING = null;

        static {
                androidx.room.w$d r0 = new androidx.room.w$d
                java.lang.String r1 = "AUTOMATIC"
                r2 = 0
                r0.<init>(r1, r2)
                androidx.room.w.d.AUTOMATIC = r0
                androidx.room.w$d r1 = new androidx.room.w$d
                java.lang.String r2 = "TRUNCATE"
                r3 = 1
                r1.<init>(r2, r3)
                androidx.room.w.d.TRUNCATE = r1
                androidx.room.w$d r2 = new androidx.room.w$d
                java.lang.String r3 = "WRITE_AHEAD_LOGGING"
                r4 = 2
                r2.<init>(r3, r4)
                androidx.room.w.d.WRITE_AHEAD_LOGGING = r2
                androidx.room.w$d[] r0 = new androidx.room.w.d[]{r0, r1, r2}
                androidx.room.w.d.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                androidx.room.w.d.$ENTRIES = r0
                return
        }

        public d() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static androidx.room.w.d valueOf(java.lang.String r1) {
                java.lang.Class<androidx.room.w$d> r0 = androidx.room.w.d.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                androidx.room.w$d r1 = (androidx.room.w.d) r1
                return r1
        }

        public static androidx.room.w.d[] values() {
                androidx.room.w$d[] r0 = androidx.room.w.d.$VALUES
                java.lang.Object r0 = r0.clone()
                androidx.room.w$d[] r0 = (androidx.room.w.d[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.LinkedHashMap f33829a;

        public e() {
                r1 = this;
                r1.<init>()
                java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
                r0.<init>()
                r1.f33829a = r0
                return
        }

        public final void a(p157h5.a r3) {
                r2 = this;
                java.lang.String r0 = "migration"
                kotlin.jvm.internal.l.g(r3, r0)
                java.util.LinkedHashMap r2 = r2.f33829a
                int r0 = r3.f59055a
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                java.lang.Object r1 = r2.get(r0)
                if (r1 != 0) goto L1b
                java.util.TreeMap r1 = new java.util.TreeMap
                r1.<init>()
                r2.put(r0, r1)
            L1b:
                java.util.TreeMap r1 = (java.util.TreeMap) r1
                int r2 = r3.f59056b
                java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
                boolean r0 = r1.containsKey(r0)
                if (r0 == 0) goto L37
                java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
                java.lang.Object r0 = r1.get(r0)
                java.util.Objects.toString(r0)
                r3.toString()
            L37:
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                r1.put(r2, r3)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class f extends kotlin.jvm.internal.C5267k implements p308oi.a<kotlin.Unit> {
        @Override // p308oi.a
        public final kotlin.Unit invoke() {
                r0 = this;
                java.lang.Object r0 = r0.receiver
                androidx.room.w r0 = (androidx.room.w) r0
                androidx.room.w.access$onClosed(r0)
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.room.RoomDatabase$performClear$1", f = "RoomDatabase.android.kt", l = {502}, m = "invokeSuspend")
    public static final class g extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f33830a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ androidx.room.w f33831b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f33832c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ java.lang.String[] f33833d;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.room.RoomDatabase$performClear$1$1", f = "RoomDatabase.android.kt", l = {503, 504, 506, 512, 513, 514}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<androidx.room.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f33834a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public /* synthetic */ java.lang.Object f33835b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ androidx.room.w f33836c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ boolean f33837d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ java.lang.String[] f33838e;

            /* JADX INFO: renamed from: androidx.room.w$g$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @p150gi.e(c = "androidx.room.RoomDatabase$performClear$1$1$1", f = "RoomDatabase.android.kt", l = {508, 510}, m = "invokeSuspend")
            public static final class C0405a extends p150gi.i implements p308oi.p<androidx.room.F<kotlin.Unit>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public java.lang.String[] f33839a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public int f33840b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public int f33841c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public int f33842d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public /* synthetic */ java.lang.Object f33843e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ boolean f33844f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ java.lang.String[] f33845g;

                public C0405a(boolean r1, java.lang.String[] r2, kotlin.coroutines.Continuation<? super androidx.room.w.g.a.C0405a> r3) {
                        r0 = this;
                        r0.f33844f = r1
                        r0.f33845g = r2
                        r1 = 2
                        r0.<init>(r1, r3)
                        return
                }

                @Override // p150gi.a
                public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                        r2 = this;
                        androidx.room.w$g$a$a r0 = new androidx.room.w$g$a$a
                        boolean r1 = r2.f33844f
                        java.lang.String[] r2 = r2.f33845g
                        r0.<init>(r1, r2, r4)
                        r0.f33843e = r3
                        return r0
                }

                @Override // p308oi.p
                public final java.lang.Object invoke(androidx.room.F<kotlin.Unit> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                        r0 = this;
                        androidx.room.F r1 = (androidx.room.F) r1
                        kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                        kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                        androidx.room.w$g$a$a r0 = (androidx.room.w.g.a.C0405a) r0
                        kotlin.Unit r1 = kotlin.Unit.f62964a
                        java.lang.Object r0 = r0.invokeSuspend(r1)
                        return r0
                }

                @Override // p150gi.a
                public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                        r9 = this;
                        fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                        int r1 = r9.f33842d
                        r2 = 2
                        r3 = 1
                        if (r1 == 0) goto L2a
                        if (r1 == r3) goto L22
                        if (r1 != r2) goto L1a
                        int r1 = r9.f33841c
                        int r4 = r9.f33840b
                        java.lang.String[] r5 = r9.f33839a
                        java.lang.Object r6 = r9.f33843e
                        androidx.room.F r6 = (androidx.room.F) r6
                        p020ai.r.b(r10)
                        goto L68
                    L1a:
                        java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                        java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                        r9.<init>(r10)
                        throw r9
                    L22:
                        java.lang.Object r1 = r9.f33843e
                        androidx.room.F r1 = (androidx.room.F) r1
                        p020ai.r.b(r10)
                        goto L43
                    L2a:
                        p020ai.r.b(r10)
                        java.lang.Object r10 = r9.f33843e
                        r1 = r10
                        androidx.room.F r1 = (androidx.room.F) r1
                        boolean r10 = r9.f33844f
                        if (r10 == 0) goto L43
                        r9.f33843e = r1
                        r9.f33842d = r3
                        java.lang.String r10 = "PRAGMA defer_foreign_keys = TRUE"
                        java.lang.Object r10 = androidx.room.H.a(r1, r10, r9)
                        if (r10 != r0) goto L43
                        goto L67
                    L43:
                        java.lang.String[] r10 = r9.f33845g
                        int r4 = r10.length
                        r5 = 0
                        r6 = r1
                        r1 = r4
                        r4 = r5
                        r5 = r10
                    L4b:
                        if (r4 >= r1) goto L6a
                        r10 = r5[r4]
                        java.lang.String r7 = "DELETE FROM `"
                        r8 = 96
                        java.lang.String r10 = J3.J.c(r8, r7, r10)
                        r9.f33843e = r6
                        r9.f33839a = r5
                        r9.f33840b = r4
                        r9.f33841c = r1
                        r9.f33842d = r2
                        java.lang.Object r10 = androidx.room.H.a(r6, r10, r9)
                        if (r10 != r0) goto L68
                    L67:
                        return r0
                    L68:
                        int r4 = r4 + r3
                        goto L4b
                    L6a:
                        kotlin.Unit r9 = kotlin.Unit.f62964a
                        return r9
                }
            }

            public a(androidx.room.w r1, boolean r2, java.lang.String[] r3, kotlin.coroutines.Continuation<? super androidx.room.w.g.a> r4) {
                    r0 = this;
                    r0.f33836c = r1
                    r0.f33837d = r2
                    r0.f33838e = r3
                    r1 = 2
                    r0.<init>(r1, r4)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r4, kotlin.coroutines.Continuation<?> r5) {
                    r3 = this;
                    androidx.room.w$g$a r0 = new androidx.room.w$g$a
                    boolean r1 = r3.f33837d
                    java.lang.String[] r2 = r3.f33838e
                    androidx.room.w r3 = r3.f33836c
                    r0.<init>(r3, r1, r2, r5)
                    r0.f33835b = r4
                    return r0
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(androidx.room.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    androidx.room.G r1 = (androidx.room.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    androidx.room.w$g$a r0 = (androidx.room.w.g.a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                    r8 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r8.f33834a
                    androidx.room.w r2 = r8.f33836c
                    r3 = 0
                    switch(r1) {
                        case 0: goto L41;
                        case 1: goto L39;
                        case 2: goto L31;
                        case 3: goto L29;
                        case 4: goto L20;
                        case 5: goto L17;
                        case 6: goto L12;
                        default: goto La;
                    }
                La:
                    java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                    java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                    r8.<init>(r9)
                    throw r8
                L12:
                    p020ai.r.b(r9)
                    goto Lb6
                L17:
                    java.lang.Object r1 = r8.f33835b
                    androidx.room.G r1 = (androidx.room.G) r1
                    p020ai.r.b(r9)
                    goto La8
                L20:
                    java.lang.Object r1 = r8.f33835b
                    androidx.room.G r1 = (androidx.room.G) r1
                    p020ai.r.b(r9)
                    goto L92
                L29:
                    java.lang.Object r1 = r8.f33835b
                    androidx.room.G r1 = (androidx.room.G) r1
                    p020ai.r.b(r9)
                    goto L86
                L31:
                    java.lang.Object r1 = r8.f33835b
                    androidx.room.G r1 = (androidx.room.G) r1
                    p020ai.r.b(r9)
                    goto L6f
                L39:
                    java.lang.Object r1 = r8.f33835b
                    androidx.room.G r1 = (androidx.room.G) r1
                    p020ai.r.b(r9)
                    goto L57
                L41:
                    p020ai.r.b(r9)
                    java.lang.Object r9 = r8.f33835b
                    androidx.room.G r9 = (androidx.room.G) r9
                    r8.f33835b = r9
                    r1 = 1
                    r8.f33834a = r1
                    java.lang.Object r1 = r9.b(r8)
                    if (r1 != r0) goto L54
                    goto Lb5
                L54:
                    r7 = r1
                    r1 = r9
                    r9 = r7
                L57:
                    java.lang.Boolean r9 = (java.lang.Boolean) r9
                    boolean r9 = r9.booleanValue()
                    if (r9 != 0) goto L6f
                    androidx.room.j r9 = r2.getInvalidationTracker()
                    r8.f33835b = r1
                    r4 = 2
                    r8.f33834a = r4
                    java.lang.Object r9 = r9.c(r8)
                    if (r9 != r0) goto L6f
                    goto Lb5
                L6f:
                    androidx.room.G$a r9 = androidx.room.G.a.IMMEDIATE
                    androidx.room.w$g$a$a r4 = new androidx.room.w$g$a$a
                    java.lang.String[] r5 = r8.f33838e
                    boolean r6 = r8.f33837d
                    r4.<init>(r6, r5, r3)
                    r8.f33835b = r1
                    r5 = 3
                    r8.f33834a = r5
                    java.lang.Object r9 = r1.a(r9, r4, r8)
                    if (r9 != r0) goto L86
                    goto Lb5
                L86:
                    r8.f33835b = r1
                    r9 = 4
                    r8.f33834a = r9
                    java.lang.Object r9 = r1.b(r8)
                    if (r9 != r0) goto L92
                    goto Lb5
                L92:
                    java.lang.Boolean r9 = (java.lang.Boolean) r9
                    boolean r9 = r9.booleanValue()
                    if (r9 != 0) goto Lc3
                    r8.f33835b = r1
                    r9 = 5
                    r8.f33834a = r9
                    java.lang.String r9 = "PRAGMA wal_checkpoint(FULL)"
                    java.lang.Object r9 = androidx.room.H.a(r1, r9, r8)
                    if (r9 != r0) goto La8
                    goto Lb5
                La8:
                    r8.f33835b = r3
                    r9 = 6
                    r8.f33834a = r9
                    java.lang.String r9 = "VACUUM"
                    java.lang.Object r8 = androidx.room.H.a(r1, r9, r8)
                    if (r8 != r0) goto Lb6
                Lb5:
                    return r0
                Lb6:
                    androidx.room.j r8 = r2.getInvalidationTracker()
                    Sa.s r9 = r8.f33757g
                    androidx.room.I r0 = r8.f33753c
                    Sa.r r8 = r8.f33756f
                    r0.e(r8, r9)
                Lc3:
                    kotlin.Unit r8 = kotlin.Unit.f62964a
                    return r8
            }
        }

        public g(androidx.room.w r1, boolean r2, java.lang.String[] r3, kotlin.coroutines.Continuation<? super androidx.room.w.g> r4) {
                r0 = this;
                r0.f33831b = r1
                r0.f33832c = r2
                r0.f33833d = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                androidx.room.w$g r3 = new androidx.room.w$g
                boolean r0 = r2.f33832c
                java.lang.String[] r1 = r2.f33833d
                androidx.room.w r2 = r2.f33831b
                r3.<init>(r2, r0, r1, r4)
                return r3
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                androidx.room.w$g r0 = (androidx.room.w.g) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                r7 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r7.f33830a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r8)
                goto L36
            Ld:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L15:
                p020ai.r.b(r8)
                androidx.room.w r8 = r7.f33831b
                androidx.room.u r1 = androidx.room.w.access$getConnectionManager$p(r8)
                r3 = 0
                if (r1 == 0) goto L39
                androidx.room.w$g$a r4 = new androidx.room.w$g$a
                java.lang.String[] r5 = r7.f33833d
                boolean r6 = r7.f33832c
                r4.<init>(r8, r6, r5, r3)
                r7.f33830a = r2
                f5.b r8 = r1.f33807f
                r1 = 0
                java.lang.Object r7 = r8.F0(r1, r4, r7)
                if (r7 != r0) goto L36
                return r0
            L36:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
            L39:
                java.lang.String r7 = "connectionManager"
                kotlin.jvm.internal.l.m(r7)
                throw r3
        }
    }

    static {
            androidx.room.w$c r0 = new androidx.room.w$c
            r0.<init>()
            androidx.room.w.Companion = r0
            return
    }

    public w() {
            r8 = this;
            r8.<init>()
            e5.a r0 = new e5.a
            androidx.room.w$f r1 = new androidx.room.w$f
            java.lang.String r6 = "onClosed()V"
            r7 = 0
            r2 = 0
            java.lang.Class<androidx.room.w> r4 = androidx.room.w.class
            java.lang.String r5 = "onClosed"
            r3 = r8
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r0.<init>(r1)
            r3.closeBarrier = r0
            java.lang.ThreadLocal r8 = new java.lang.ThreadLocal
            r8.<init>()
            r3.suspendingTransactionId = r8
            java.util.LinkedHashMap r8 = new java.util.LinkedHashMap
            r8.<init>()
            r3.typeConverters = r8
            r8 = 1
            r3.useTempTrackingTable = r8
            return
    }

    public static /* synthetic */ p316p5.c a(androidx.room.w r0, androidx.room.C2969c r1) {
            p5.c r0 = createConnectionManager$lambda$1(r0, r1)
            return r0
    }

    public static final /* synthetic */ androidx.room.u access$getConnectionManager$p(androidx.room.w r0) {
            androidx.room.u r0 = r0.connectionManager
            return r0
    }

    public static final /* synthetic */ void access$onClosed(androidx.room.w r0) {
            r0.onClosed()
            return
    }

    private static final kotlin.Unit beginTransaction$lambda$8(androidx.room.w r1, p316p5.b r2) {
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.internalBeginTransaction()
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    private static final p316p5.c createConnectionManager$lambda$1(androidx.room.w r1, androidx.room.C2969c r2) {
            java.lang.String r0 = "config"
            kotlin.jvm.internal.l.g(r2, r0)
            p5.c r1 = r1.createOpenHelper(r2)
            return r1
    }

    private static final kotlin.Unit endTransaction$lambda$9(androidx.room.w r1, p316p5.b r2) {
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.internalEndTransaction()
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }

    @p020ai.InterfaceC2824d
    public static /* synthetic */ void getMCallbacks$annotations() {
            return
    }

    @p020ai.InterfaceC2824d
    public static /* synthetic */ void getMDatabase$annotations() {
            return
    }

    private final void internalBeginTransaction() {
            r3 = this;
            r3.assertNotMainThread()
            p5.c r0 = r3.getOpenHelper()
            p5.b r0 = r0.getWritableDatabase()
            boolean r1 = r0.C0()
            if (r1 != 0) goto L21
            androidx.room.j r3 = r3.getInvalidationTracker()
            r3.getClass()
            androidx.room.m r1 = new androidx.room.m
            r2 = 0
            r1.<init>(r3, r2)
            p116f5.o.a(r1)
        L21:
            boolean r3 = r0.E0()
            if (r3 == 0) goto L2b
            r0.M()
            return
        L2b:
            r0.D()
            return
    }

    private final void internalEndTransaction() {
            r2 = this;
            p5.c r0 = r2.getOpenHelper()
            p5.b r0 = r0.getWritableDatabase()
            r0.Q()
            boolean r0 = r2.inTransaction()
            if (r0 != 0) goto L1e
            androidx.room.j r2 = r2.getInvalidationTracker()
            Sa.r r0 = r2.f33756f
            Sa.s r1 = r2.f33757g
            androidx.room.I r2 = r2.f33753c
            r2.e(r0, r1)
        L1e:
            return
    }

    private final void onClosed() {
            r5 = this;
            Nj.G r0 = r5.coroutineScope
            r1 = 0
            if (r0 == 0) goto L43
            Nj.H.d(r0, r1)
            androidx.room.j r0 = r5.getInvalidationTracker()
            androidx.room.o r0 = r0.f33759i
            if (r0 == 0) goto L33
            java.util.concurrent.atomic.AtomicBoolean r2 = r0.f33779e
            r3 = 0
            r4 = 1
            boolean r2 = r2.compareAndSet(r3, r4)
            if (r2 == 0) goto L33
            androidx.room.j r2 = r0.f33776b
            androidx.room.o$b r3 = r0.f33783i
            r2.b(r3)
            androidx.room.h r2 = r0.f33781g     // Catch: android.os.RemoteException -> L2c
            if (r2 == 0) goto L2c
            androidx.room.o$a r3 = r0.f33784j     // Catch: android.os.RemoteException -> L2c
            int r4 = r0.f33780f     // Catch: android.os.RemoteException -> L2c
            r2.H3(r3, r4)     // Catch: android.os.RemoteException -> L2c
        L2c:
            androidx.room.o$c r2 = r0.f33785k
            android.content.Context r0 = r0.f33777c
            r0.unbindService(r2)
        L33:
            androidx.room.u r5 = r5.connectionManager
            if (r5 == 0) goto L3d
            f5.b r5 = r5.f33807f
            r5.close()
            return
        L3d:
            java.lang.String r5 = "connectionManager"
            kotlin.jvm.internal.l.m(r5)
            throw r1
        L43:
            java.lang.String r5 = "coroutineScope"
            kotlin.jvm.internal.l.m(r5)
            throw r1
    }

    public static /* synthetic */ android.database.Cursor query$default(androidx.room.w r0, p316p5.e r1, android.os.CancellationSignal r2, int r3, java.lang.Object r4) {
            if (r4 != 0) goto Lc
            r3 = r3 & 2
            if (r3 == 0) goto L7
            r2 = 0
        L7:
            android.database.Cursor r0 = r0.query(r1, r2)
            return r0
        Lc:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: query"
            r0.<init>(r1)
            throw r0
    }

    private final <T extends p316p5.c> T unwrapOpenHelper(p316p5.c r1) {
            r0 = this;
            r0 = 0
            if (r1 != 0) goto L4
            return r0
        L4:
            kotlin.jvm.internal.l.l()
            throw r0
    }

    public final void addTypeConverter$room_runtime_release(p445vi.d<?> r2, java.lang.Object r3) {
            r1 = this;
            java.lang.String r0 = "kclass"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "converter"
            kotlin.jvm.internal.l.g(r3, r0)
            java.util.Map<vi.d<?>, java.lang.Object> r1 = r1.typeConverters
            r1.put(r2, r3)
            return
    }

    public void assertNotMainThread() {
            r1 = this;
            boolean r0 = r1.allowMainThreadQueries
            if (r0 == 0) goto L5
            goto Lb
        L5:
            boolean r1 = r1.isMainThread$room_runtime_release()
            if (r1 != 0) goto Lc
        Lb:
            return
        Lc:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "Cannot access database on the main thread since it may potentially lock the UI for a long period of time."
            r1.<init>(r0)
            throw r1
    }

    public void assertNotSuspendingTransaction() {
            r1 = this;
            boolean r0 = r1.inCompatibilityMode$room_runtime_release()
            if (r0 == 0) goto L1d
            boolean r0 = r1.inTransaction()
            if (r0 != 0) goto L1d
            java.lang.ThreadLocal<java.lang.Integer> r1 = r1.suspendingTransactionId
            java.lang.Object r1 = r1.get()
            if (r1 != 0) goto L15
            goto L1d
        L15:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "Cannot access database on a different coroutine context inherited from a suspending transaction."
            r1.<init>(r0)
            throw r1
        L1d:
            return
    }

    @p020ai.InterfaceC2824d
    public void beginTransaction() {
            r0 = this;
            r0.assertNotMainThread()
            r0.internalBeginTransaction()
            return
    }

    public abstract void clearAllTables();

    public void close() {
            r3 = this;
            e5.a r3 = r3.closeBarrier
            monitor-enter(r3)
            java.util.concurrent.atomic.AtomicBoolean r0 = r3.f57115c     // Catch: java.lang.Throwable -> L20
            r1 = 0
            r2 = 1
            boolean r0 = r0.compareAndSet(r1, r2)     // Catch: java.lang.Throwable -> L20
            if (r0 != 0) goto Lf
            monitor-exit(r3)
            return
        Lf:
            kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L20
            monitor-exit(r3)
            java.util.concurrent.atomic.AtomicInteger r0 = r3.f57114b
        L14:
            int r1 = r0.get()
            if (r1 != 0) goto L14
            androidx.room.w$f r3 = r3.f57113a
            r3.invoke()
            return
        L20:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
    }

    public p316p5.f compileStatement(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "sql"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.assertNotMainThread()
            r1.assertNotSuspendingTransaction()
            p5.c r1 = r1.getOpenHelper()
            p5.b r1 = r1.getWritableDatabase()
            p5.f r1 = r1.g0(r2)
            return r1
    }

    public java.util.List<p157h5.a> createAutoMigrations(java.util.Map<p445vi.d<java.lang.Object>, java.lang.Object> r4) {
            r3 = this;
            java.lang.String r0 = "autoMigrationSpecs"
            kotlin.jvm.internal.l.g(r4, r0)
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            int r1 = r4.size()
            int r1 = p042bi.G.n(r1)
            r0.<init>(r1)
            java.util.Set r4 = r4.entrySet()
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
        L1c:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L3a
            java.lang.Object r1 = r4.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            vi.d r2 = (p445vi.d) r2
            java.lang.Class r2 = p287ni.a.h(r2)
            java.lang.Object r1 = r1.getValue()
            r0.put(r2, r1)
            goto L1c
        L3a:
            java.util.List r3 = r3.getAutoMigrations(r0)
            return r3
    }

    public final androidx.room.u createConnectionManager$room_runtime_release(androidx.room.C2969c r4) {
            r3 = this;
            java.lang.String r0 = "configuration"
            kotlin.jvm.internal.l.g(r4, r0)
            androidx.room.y r0 = r3.createOpenDelegate()     // Catch: p020ai.o -> L11
            java.lang.String r1 = "null cannot be cast to non-null type androidx.room.RoomOpenDelegate"
            kotlin.jvm.internal.l.e(r0, r1)     // Catch: p020ai.o -> L11
            androidx.room.x r0 = (androidx.room.x) r0     // Catch: p020ai.o -> L11
            goto L12
        L11:
            r0 = 0
        L12:
            if (r0 != 0) goto L20
            androidx.room.u r0 = new androidx.room.u
            Y9.i r1 = new Y9.i
            r2 = 1
            r1.<init>(r3, r2)
            r0.<init>(r4, r1)
            goto L26
        L20:
            androidx.room.u r3 = new androidx.room.u
            r3.<init>(r4, r0)
            r0 = r3
        L26:
            return r0
    }

    public abstract androidx.room.C2976j createInvalidationTracker();

    public androidx.room.y createOpenDelegate() {
            r0 = this;
            ai.o r0 = new ai.o
            r0.<init>()
            throw r0
    }

    @p020ai.InterfaceC2824d
    public p316p5.c createOpenHelper(androidx.room.C2969c r1) {
            r0 = this;
            java.lang.String r0 = "config"
            kotlin.jvm.internal.l.g(r1, r0)
            ai.o r0 = new ai.o
            r0.<init>()
            throw r0
    }

    @p020ai.InterfaceC2824d
    public void endTransaction() {
            r0 = this;
            r0.internalEndTransaction()
            return
    }

    @p020ai.InterfaceC2824d
    public java.util.List<p157h5.a> getAutoMigrations(java.util.Map<java.lang.Class<java.lang.Object>, java.lang.Object> r1) {
            r0 = this;
            java.lang.String r0 = "autoMigrationSpecs"
            kotlin.jvm.internal.l.g(r1, r0)
            bi.x r0 = p042bi.x.f36258a
            return r0
    }

    public final p095e5.a getCloseBarrier$room_runtime_release() {
            r0 = this;
            e5.a r0 = r0.closeBarrier
            return r0
    }

    public final Nj.G getCoroutineScope() {
            r0 = this;
            Nj.G r0 = r0.coroutineScope
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.String r0 = "coroutineScope"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
    }

    public androidx.room.C2976j getInvalidationTracker() {
            r0 = this;
            androidx.room.j r0 = r0.internalTracker
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.String r0 = "internalTracker"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
    }

    public p316p5.c getOpenHelper() {
            r1 = this;
            androidx.room.u r1 = r1.connectionManager
            if (r1 == 0) goto L13
            p5.c r1 = r1.j()
            if (r1 == 0) goto Lb
            return r1
        Lb:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "Cannot return a SupportSQLiteOpenHelper since no SupportSQLiteOpenHelper.Factory was configured with Room."
            r1.<init>(r0)
            throw r1
        L13:
            java.lang.String r1 = "connectionManager"
            kotlin.jvm.internal.l.m(r1)
            r1 = 0
            throw r1
    }

    public final p108ei.e getQueryContext() {
            r0 = this;
            Nj.G r0 = r0.coroutineScope
            if (r0 == 0) goto L9
            ei.e r0 = r0.getCoroutineContext()
            return r0
        L9:
            java.lang.String r0 = "coroutineScope"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
    }

    public java.util.concurrent.Executor getQueryExecutor() {
            r0 = this;
            java.util.concurrent.Executor r0 = r0.internalQueryExecutor
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.String r0 = "internalQueryExecutor"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
    }

    public java.util.Set<p445vi.d<java.lang.Object>> getRequiredAutoMigrationSpecClasses() {
            r2 = this;
            java.util.Set r2 = r2.getRequiredAutoMigrationSpecs()
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 10
            int r1 = p042bi.p.A(r2, r1)
            r0.<init>(r1)
            java.util.Iterator r2 = r2.iterator()
        L15:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto L29
            java.lang.Object r1 = r2.next()
            java.lang.Class r1 = (java.lang.Class) r1
            vi.d r1 = p287ni.a.k(r1)
            r0.add(r1)
            goto L15
        L29:
            java.util.Set r2 = p042bi.v.R0(r0)
            return r2
    }

    @p020ai.InterfaceC2824d
    public java.util.Set<java.lang.Class<java.lang.Object>> getRequiredAutoMigrationSpecs() {
            r0 = this;
            bi.z r0 = p042bi.z.f36260a
            return r0
    }

    public java.util.Map<p445vi.d<?>, java.util.List<p445vi.d<?>>> getRequiredTypeConverterClasses() {
            r6 = this;
            java.util.Map r6 = r6.getRequiredTypeConverters()
            java.util.Set r6 = r6.entrySet()
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            r0 = 10
            int r1 = p042bi.p.A(r6, r0)
            int r1 = p042bi.G.n(r1)
            r2 = 16
            if (r1 >= r2) goto L19
            r1 = r2
        L19:
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>(r1)
            java.util.Iterator r6 = r6.iterator()
        L22:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L72
            java.lang.Object r1 = r6.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r3 = r1.getKey()
            java.lang.Class r3 = (java.lang.Class) r3
            java.lang.Object r1 = r1.getValue()
            java.util.List r1 = (java.util.List) r1
            vi.d r3 = p287ni.a.k(r3)
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.ArrayList r4 = new java.util.ArrayList
            int r5 = p042bi.p.A(r1, r0)
            r4.<init>(r5)
            java.util.Iterator r1 = r1.iterator()
        L4d:
            boolean r5 = r1.hasNext()
            if (r5 == 0) goto L61
            java.lang.Object r5 = r1.next()
            java.lang.Class r5 = (java.lang.Class) r5
            vi.d r5 = p287ni.a.k(r5)
            r4.add(r5)
            goto L4d
        L61:
            kotlin.Pair r1 = new kotlin.Pair
            r1.<init>(r3, r4)
            java.lang.Object r3 = r1.getFirst()
            java.lang.Object r1 = r1.getSecond()
            r2.put(r3, r1)
            goto L22
        L72:
            return r2
    }

    public final java.util.Map<p445vi.d<?>, java.util.List<p445vi.d<?>>> getRequiredTypeConverterClassesMap$room_runtime_release() {
            r0 = this;
            java.util.Map r0 = r0.getRequiredTypeConverterClasses()
            return r0
    }

    public java.util.Map<java.lang.Class<?>, java.util.List<java.lang.Class<?>>> getRequiredTypeConverters() {
            r0 = this;
            bi.y r0 = p042bi.y.f36259a
            return r0
    }

    public final java.lang.ThreadLocal<java.lang.Integer> getSuspendingTransactionId() {
            r0 = this;
            java.lang.ThreadLocal<java.lang.Integer> r0 = r0.suspendingTransactionId
            return r0
    }

    public final p108ei.e getTransactionContext$room_runtime_release() {
            r0 = this;
            ei.e r0 = r0.transactionContext
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.String r0 = "transactionContext"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
    }

    public java.util.concurrent.Executor getTransactionExecutor() {
            r0 = this;
            java.util.concurrent.Executor r0 = r0.internalTransactionExecutor
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.String r0 = "internalTransactionExecutor"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
    }

    @p020ai.InterfaceC2824d
    public <T> T getTypeConverter(java.lang.Class<T> r2) {
            r1 = this;
            java.lang.String r0 = "klass"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.Map<vi.d<?>, java.lang.Object> r1 = r1.typeConverters
            vi.d r2 = p287ni.a.k(r2)
            java.lang.Object r1 = r1.get(r2)
            return r1
    }

    public final <T> T getTypeConverter(p445vi.d<T> r2) {
            r1 = this;
            java.lang.String r0 = "klass"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.Map<vi.d<?>, java.lang.Object> r1 = r1.typeConverters
            java.lang.Object r1 = r1.get(r2)
            java.lang.String r2 = "null cannot be cast to non-null type T of androidx.room.RoomDatabase.getTypeConverter"
            kotlin.jvm.internal.l.e(r1, r2)
            return r1
    }

    public final boolean getUseTempTrackingTable$room_runtime_release() {
            r0 = this;
            boolean r0 = r0.useTempTrackingTable
            return r0
    }

    public final boolean inCompatibilityMode$room_runtime_release() {
            r0 = this;
            androidx.room.u r0 = r0.connectionManager
            if (r0 == 0) goto Le
            p5.c r0 = r0.j()
            if (r0 == 0) goto Lc
            r0 = 1
            return r0
        Lc:
            r0 = 0
            return r0
        Le:
            java.lang.String r0 = "connectionManager"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
    }

    public boolean inTransaction() {
            r1 = this;
            boolean r0 = r1.isOpenInternal()
            if (r0 == 0) goto L16
            p5.c r1 = r1.getOpenHelper()
            p5.b r1 = r1.getWritableDatabase()
            boolean r1 = r1.C0()
            if (r1 == 0) goto L16
            r1 = 1
            return r1
        L16:
            r1 = 0
            return r1
    }

    public void init(androidx.room.C2969c r12) {
            r11 = this;
            java.lang.String r0 = "configuration"
            kotlin.jvm.internal.l.g(r12, r0)
            boolean r0 = r12.f33745v
            r11.useTempTrackingTable = r0
            androidx.room.u r0 = r11.createConnectionManager$room_runtime_release(r12)
            r11.connectionManager = r0
            androidx.room.j r0 = r11.createInvalidationTracker()
            r11.internalTracker = r0
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            java.util.Set r1 = r11.getRequiredAutoMigrationSpecClasses()
            int r2 = r1.size()
            boolean[] r3 = new boolean[r2]
            java.util.Iterator r1 = r1.iterator()
        L28:
            boolean r4 = r1.hasNext()
            r5 = -1
            r6 = 1
            java.util.List<java.lang.Object> r7 = r12.f33741r
            if (r4 == 0) goto L82
            java.lang.Object r4 = r1.next()
            vi.d r4 = (p445vi.d) r4
            r8 = r7
            java.util.Collection r8 = (java.util.Collection) r8
            int r8 = r8.size()
            int r8 = r8 + r5
            if (r8 < 0) goto L57
        L42:
            int r9 = r8 + (-1)
            java.lang.Object r10 = r7.get(r8)
            boolean r10 = r4.c(r10)
            if (r10 == 0) goto L52
            r3[r8] = r6
            r5 = r8
            goto L57
        L52:
            if (r9 >= 0) goto L55
            goto L57
        L55:
            r8 = r9
            goto L42
        L57:
            if (r5 < 0) goto L61
            java.lang.Object r5 = r7.get(r5)
            r0.put(r4, r5)
            goto L28
        L61:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r12 = "A required auto migration spec ("
            r11.<init>(r12)
            java.lang.String r12 = r4.h()
            r11.append(r12)
            java.lang.String r12 = ") is missing in the database configuration."
            r11.append(r12)
            java.lang.String r11 = r11.toString()
            java.lang.IllegalArgumentException r12 = new java.lang.IllegalArgumentException
            java.lang.String r11 = r11.toString()
            r12.<init>(r11)
            throw r12
        L82:
            java.util.Collection r7 = (java.util.Collection) r7
            int r1 = r7.size()
            int r1 = r1 + r5
            if (r1 < 0) goto La0
        L8b:
            int r4 = r1 + (-1)
            if (r1 >= r2) goto L98
            boolean r1 = r3[r1]
            if (r1 == 0) goto L98
            if (r4 >= 0) goto L96
            goto La0
        L96:
            r1 = r4
            goto L8b
        L98:
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            java.lang.String r12 = "Unexpected auto migration specs found. Annotate AutoMigrationSpec implementation with @ProvidedAutoMigrationSpec annotation or remove this spec from the builder."
            r11.<init>(r12)
            throw r11
        La0:
            java.util.List r0 = r11.createAutoMigrations(r0)
            java.util.Iterator r0 = r0.iterator()
        La8:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto Le4
            java.lang.Object r1 = r0.next()
            h5.a r1 = (p157h5.a) r1
            int r2 = r1.f59055a
            androidx.room.w$e r3 = r12.f33728d
            java.util.LinkedHashMap r4 = r3.f33829a
            java.lang.Integer r7 = java.lang.Integer.valueOf(r2)
            boolean r7 = r4.containsKey(r7)
            if (r7 == 0) goto Ldd
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object r2 = r4.get(r2)
            java.util.Map r2 = (java.util.Map) r2
            if (r2 != 0) goto Ld2
            bi.y r2 = p042bi.y.f36259a
        Ld2:
            int r4 = r1.f59056b
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            boolean r2 = r2.containsKey(r4)
            goto Lde
        Ldd:
            r2 = 0
        Lde:
            if (r2 != 0) goto La8
            r3.a(r1)
            goto La8
        Le4:
            java.util.Map r0 = r11.getRequiredTypeConverterClassesMap$room_runtime_release()
            int r1 = r0.size()
            boolean[] r1 = new boolean[r1]
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        Lf6:
            boolean r2 = r0.hasNext()
            java.util.List<java.lang.Object> r3 = r12.f33740q
            if (r2 == 0) goto L176
            java.lang.Object r2 = r0.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r4 = r2.getKey()
            vi.d r4 = (p445vi.d) r4
            java.lang.Object r2 = r2.getValue()
            java.util.List r2 = (java.util.List) r2
            java.util.Iterator r2 = r2.iterator()
        L114:
            boolean r7 = r2.hasNext()
            if (r7 == 0) goto Lf6
            java.lang.Object r7 = r2.next()
            vi.d r7 = (p445vi.d) r7
            r8 = r3
            java.util.Collection r8 = (java.util.Collection) r8
            int r8 = r8.size()
            int r8 = r8 + r5
            if (r8 < 0) goto L13e
        L12a:
            int r9 = r8 + (-1)
            java.lang.Object r10 = r3.get(r8)
            boolean r10 = r7.c(r10)
            if (r10 == 0) goto L139
            r1[r8] = r6
            goto L13f
        L139:
            if (r9 >= 0) goto L13c
            goto L13e
        L13c:
            r8 = r9
            goto L12a
        L13e:
            r8 = r5
        L13f:
            if (r8 < 0) goto L149
            java.lang.Object r8 = r3.get(r8)
            r11.addTypeConverter$room_runtime_release(r7, r8)
            goto L114
        L149:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r12 = "A required type converter ("
            r11.<init>(r12)
            java.lang.String r12 = r7.h()
            r11.append(r12)
            java.lang.String r12 = ") for "
            r11.append(r12)
            java.lang.String r12 = r4.h()
            r11.append(r12)
            java.lang.String r12 = " is missing in the database configuration."
            r11.append(r12)
            java.lang.String r11 = r11.toString()
            java.lang.IllegalArgumentException r12 = new java.lang.IllegalArgumentException
            java.lang.String r11 = r11.toString()
            r12.<init>(r11)
            throw r12
        L176:
            r0 = r3
            java.util.Collection r0 = (java.util.Collection) r0
            int r0 = r0.size()
            int r0 = r0 + r5
            if (r0 < 0) goto L1a8
        L180:
            int r2 = r0 + (-1)
            boolean r4 = r1[r0]
            if (r4 == 0) goto L18b
            if (r2 >= 0) goto L189
            goto L1a8
        L189:
            r0 = r2
            goto L180
        L18b:
            java.lang.Object r11 = r3.get(r0)
            java.lang.IllegalArgumentException r12 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Unexpected type converter "
            r0.<init>(r1)
            r0.append(r11)
            java.lang.String r11 = ". Annotate TypeConverter class with @ProvidedTypeConverter annotation or remove this converter from the builder."
            r0.append(r11)
            java.lang.String r11 = r0.toString()
            r12.<init>(r11)
            throw r12
        L1a8:
            r0 = 0
            java.lang.String r1 = "coroutineScope"
            ei.e r2 = r12.f33744u
            if (r2 == 0) goto L21c
            ei.d$a r3 = ei.d.a.f57340a
            ei.e$a r3 = r2.get(r3)
            java.lang.String r4 = "null cannot be cast to non-null type kotlinx.coroutines.CoroutineDispatcher"
            kotlin.jvm.internal.l.e(r3, r4)
            Nj.C r3 = (Nj.C) r3
            boolean r4 = r3 instanceof Nj.AbstractC1704i0
            if (r4 == 0) goto L1c4
            r4 = r3
            Nj.i0 r4 = (Nj.AbstractC1704i0) r4
            goto L1c5
        L1c4:
            r4 = r0
        L1c5:
            if (r4 == 0) goto L1cd
            java.util.concurrent.Executor r4 = r4.z0()
            if (r4 != 0) goto L1d2
        L1cd:
            Nj.X r4 = new Nj.X
            r4.<init>(r3)
        L1d2:
            r11.internalQueryExecutor = r4
            androidx.room.E r5 = new androidx.room.E
            r5.<init>(r4)
            r11.internalTransactionExecutor = r5
            Nj.r0$a r4 = Nj.InterfaceC1721r0.a.f13653a
            ei.e$a r4 = r2.get(r4)
            Nj.r0 r4 = (Nj.InterfaceC1721r0) r4
            Nj.L0 r5 = new Nj.L0
            r5.<init>(r4)
            ei.e r2 = r2.plus(r5)
            Uj.d r2 = Nj.H.a(r2)
            r11.coroutineScope = r2
            boolean r2 = r11.inCompatibilityMode$room_runtime_release()
            if (r2 == 0) goto L20d
            Nj.G r2 = r11.coroutineScope
            if (r2 == 0) goto L209
            ei.e r2 = r2.getCoroutineContext()
            Nj.C r3 = r3.v0(r6, r0)
            ei.e r2 = r2.plus(r3)
            goto L215
        L209:
            kotlin.jvm.internal.l.m(r1)
            throw r0
        L20d:
            Nj.G r2 = r11.coroutineScope
            if (r2 == 0) goto L218
            ei.e r2 = r2.getCoroutineContext()
        L215:
            r11.transactionContext = r2
            goto L24f
        L218:
            kotlin.jvm.internal.l.m(r1)
            throw r0
        L21c:
            java.util.concurrent.Executor r2 = r12.f33732h
            r11.internalQueryExecutor = r2
            androidx.room.E r2 = new androidx.room.E
            java.util.concurrent.Executor r3 = r12.f33733i
            r2.<init>(r3)
            r11.internalTransactionExecutor = r2
            java.util.concurrent.Executor r2 = r11.internalQueryExecutor
            if (r2 == 0) goto L2d3
            Nj.C r2 = Ei.N.d(r2)
            Nj.L0 r3 = Gj.p.c()
            ei.e r2 = r2.plus(r3)
            Uj.d r2 = Nj.H.a(r2)
            r11.coroutineScope = r2
            java.util.concurrent.Executor r3 = r11.internalTransactionExecutor
            if (r3 == 0) goto L2cd
            Nj.C r3 = Ei.N.d(r3)
            ei.e r2 = r2.f22923a
            ei.e r2 = r2.plus(r3)
            r11.transactionContext = r2
        L24f:
            boolean r2 = r12.f33730f
            r11.allowMainThreadQueries = r2
            androidx.room.u r2 = r11.connectionManager
            java.lang.String r3 = "connectionManager"
            if (r2 == 0) goto L2c9
            p5.c r2 = r2.j()
            if (r2 != 0) goto L261
        L25f:
            r2 = r0
            goto L271
        L261:
            boolean r4 = r2 instanceof p177i5.c
            if (r4 == 0) goto L266
            goto L271
        L266:
            boolean r4 = r2 instanceof androidx.room.InterfaceC2970d
            if (r4 == 0) goto L25f
            androidx.room.d r2 = (androidx.room.InterfaceC2970d) r2
            p5.c r2 = r2.getDelegate()
            goto L261
        L271:
            i5.c r2 = (p177i5.c) r2
            androidx.room.u r2 = r11.connectionManager
            if (r2 == 0) goto L2c5
            p5.c r2 = r2.j()
            if (r2 != 0) goto L27f
        L27d:
            r2 = r0
            goto L28f
        L27f:
            boolean r3 = r2 instanceof p177i5.b
            if (r3 == 0) goto L284
            goto L28f
        L284:
            boolean r3 = r2 instanceof androidx.room.InterfaceC2970d
            if (r3 == 0) goto L27d
            androidx.room.d r2 = (androidx.room.InterfaceC2970d) r2
            p5.c r2 = r2.getDelegate()
            goto L27f
        L28f:
            i5.b r2 = (p177i5.b) r2
            if (r2 == 0) goto L29c
            Nj.G r11 = r11.coroutineScope
            if (r11 != 0) goto L29b
            kotlin.jvm.internal.l.m(r1)
            throw r0
        L29b:
            throw r0
        L29c:
            android.content.Intent r0 = r12.f33734j
            if (r0 == 0) goto L2c4
            java.lang.String r1 = r12.f33726b
            if (r1 == 0) goto L2bc
            androidx.room.j r11 = r11.getInvalidationTracker()
            r11.getClass()
            android.content.Context r12 = r12.f33725a
            java.lang.String r2 = "context"
            kotlin.jvm.internal.l.g(r12, r2)
            r11.f33758h = r0
            androidx.room.o r0 = new androidx.room.o
            r0.<init>(r12, r1, r11)
            r11.f33759i = r0
            return
        L2bc:
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            java.lang.String r12 = "Required value was null."
            r11.<init>(r12)
            throw r11
        L2c4:
            return
        L2c5:
            kotlin.jvm.internal.l.m(r3)
            throw r0
        L2c9:
            kotlin.jvm.internal.l.m(r3)
            throw r0
        L2cd:
            java.lang.String r11 = "internalTransactionExecutor"
            kotlin.jvm.internal.l.m(r11)
            throw r0
        L2d3:
            java.lang.String r11 = "internalQueryExecutor"
            kotlin.jvm.internal.l.m(r11)
            throw r0
    }

    public final void internalInitInvalidationTracker(p295o5.a r6) {
            r5 = this;
            java.lang.String r0 = "connection"
            kotlin.jvm.internal.l.g(r6, r0)
            androidx.room.j r5 = r5.getInvalidationTracker()
            r5.getClass()
            androidx.room.I r0 = r5.f33753c
            r0.getClass()
            java.lang.String r1 = "PRAGMA query_only"
            o5.c r1 = r6.J0(r1)
            r1.H0()     // Catch: java.lang.Throwable -> L96
            boolean r2 = r1.p0()     // Catch: java.lang.Throwable -> L96
            r1.close()
            r1 = 1
            if (r2 != 0) goto L5e
            java.lang.String r2 = "PRAGMA temp_store = MEMORY"
            H1.a.j(r2, r6)
            java.lang.String r2 = "PRAGMA recursive_triggers = 1"
            H1.a.j(r2, r6)
            java.lang.String r2 = "DROP TABLE IF EXISTS room_table_modification_log"
            H1.a.j(r2, r6)
            boolean r2 = r0.f33625d
            if (r2 == 0) goto L3d
            java.lang.String r2 = "CREATE TEMP TABLE IF NOT EXISTS room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)"
            H1.a.j(r2, r6)
            goto L4a
        L3d:
            java.lang.String r2 = "CREATE TEMP TABLE IF NOT EXISTS room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)"
            java.lang.String r3 = "TEMP"
            java.lang.String r4 = ""
            java.lang.String r2 = Gj.w.B(r2, r3, r4)
            H1.a.j(r2, r6)
        L4a:
            androidx.room.p r6 = r0.f33629h
            java.util.concurrent.locks.ReentrantLock r0 = r6.f33793a
            r0.lock()
            r6.f33796d = r1     // Catch: java.lang.Throwable -> L59
            kotlin.Unit r6 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L59
            r0.unlock()
            goto L5e
        L59:
            r5 = move-exception
            r0.unlock()
            throw r5
        L5e:
            java.lang.Object r6 = r5.f33760j
            monitor-enter(r6)
            androidx.room.o r0 = r5.f33759i     // Catch: java.lang.Throwable -> L88
            if (r0 == 0) goto L92
            android.content.Intent r5 = r5.f33758h     // Catch: java.lang.Throwable -> L88
            if (r5 == 0) goto L8a
            java.util.concurrent.atomic.AtomicBoolean r2 = r0.f33779e     // Catch: java.lang.Throwable -> L88
            r3 = 0
            boolean r2 = r2.compareAndSet(r1, r3)     // Catch: java.lang.Throwable -> L88
            if (r2 == 0) goto L85
            androidx.room.o$c r2 = r0.f33785k     // Catch: java.lang.Throwable -> L88
            android.content.Context r3 = r0.f33777c     // Catch: java.lang.Throwable -> L88
            r3.bindService(r5, r2, r1)     // Catch: java.lang.Throwable -> L88
            androidx.room.j r5 = r0.f33776b     // Catch: java.lang.Throwable -> L88
            java.lang.String r1 = "observer"
            androidx.room.o$b r0 = r0.f33783i     // Catch: java.lang.Throwable -> L88
            kotlin.jvm.internal.l.g(r0, r1)     // Catch: java.lang.Throwable -> L88
            r5.a(r0)     // Catch: java.lang.Throwable -> L88
        L85:
            kotlin.Unit r5 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L88
            goto L92
        L88:
            r5 = move-exception
            goto L94
        L8a:
            java.lang.String r5 = "Required value was null."
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L88
            r0.<init>(r5)     // Catch: java.lang.Throwable -> L88
            throw r0     // Catch: java.lang.Throwable -> L88
        L92:
            monitor-exit(r6)
            return
        L94:
            monitor-exit(r6)
            throw r5
        L96:
            r5 = move-exception
            throw r5     // Catch: java.lang.Throwable -> L98
        L98:
            r6 = move-exception
            N5.b0.b(r1, r5)
            throw r6
    }

    @p020ai.InterfaceC2824d
    public void internalInitInvalidationTracker(p316p5.b r2) {
            r1 = this;
            java.lang.String r0 = "db"
            kotlin.jvm.internal.l.g(r2, r0)
            g5.a r0 = new g5.a
            r0.<init>(r2)
            r1.internalInitInvalidationTracker(r0)
            return
    }

    public final boolean isMainThread$room_runtime_release() {
            r1 = this;
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            java.lang.Thread r1 = r1.getThread()
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            if (r1 != r0) goto L10
            r1 = 1
            return r1
        L10:
            r1 = 0
            return r1
    }

    public boolean isOpen() {
            r0 = this;
            androidx.room.u r0 = r0.connectionManager
            if (r0 == 0) goto Lf
            p5.b r0 = r0.f33808g
            if (r0 == 0) goto Ld
            boolean r0 = r0.isOpen()
            return r0
        Ld:
            r0 = 0
            return r0
        Lf:
            java.lang.String r0 = "connectionManager"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
    }

    public final boolean isOpenInternal() {
            r0 = this;
            androidx.room.u r0 = r0.connectionManager
            if (r0 == 0) goto Lf
            p5.b r0 = r0.f33808g
            if (r0 == 0) goto Ld
            boolean r0 = r0.isOpen()
            return r0
        Ld:
            r0 = 0
            return r0
        Lf:
            java.lang.String r0 = "connectionManager"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
    }

    public final void performClear(boolean r3, java.lang.String... r4) {
            r2 = this;
            java.lang.String r0 = "tableNames"
            kotlin.jvm.internal.l.g(r4, r0)
            r2.assertNotMainThread()
            r2.assertNotSuspendingTransaction()
            androidx.room.w$g r0 = new androidx.room.w$g
            r1 = 0
            r0.<init>(r2, r3, r4, r1)
            p116f5.o.a(r0)
            return
    }

    public android.database.Cursor query(java.lang.String r2, java.lang.Object[] r3) {
            r1 = this;
            java.lang.String r0 = "query"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.assertNotMainThread()
            r1.assertNotSuspendingTransaction()
            p5.c r1 = r1.getOpenHelper()
            p5.b r1 = r1.getWritableDatabase()
            p5.a r0 = new p5.a
            r0.<init>(r2, r3)
            android.database.Cursor r1 = r1.B0(r0)
            return r1
    }

    public final android.database.Cursor query(p316p5.e r3) {
            r2 = this;
            java.lang.String r0 = "query"
            kotlin.jvm.internal.l.g(r3, r0)
            r0 = 0
            r1 = 2
            android.database.Cursor r2 = query$default(r2, r3, r0, r1, r0)
            return r2
    }

    public android.database.Cursor query(p316p5.e r2, android.os.CancellationSignal r3) {
            r1 = this;
            java.lang.String r0 = "query"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.assertNotMainThread()
            r1.assertNotSuspendingTransaction()
            if (r3 == 0) goto L1a
            p5.c r1 = r1.getOpenHelper()
            p5.b r1 = r1.getWritableDatabase()
            android.database.Cursor r1 = r1.O(r2, r3)
            return r1
        L1a:
            p5.c r1 = r1.getOpenHelper()
            p5.b r1 = r1.getWritableDatabase()
            android.database.Cursor r1 = r1.B0(r2)
            return r1
    }

    public <V> V runInTransaction(java.util.concurrent.Callable<V> r2) {
            r1 = this;
            java.lang.String r0 = "body"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.beginTransaction()
            java.lang.Object r2 = r2.call()     // Catch: java.lang.Throwable -> L13
            r1.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L13
            r1.endTransaction()
            return r2
        L13:
            r2 = move-exception
            r1.endTransaction()
            throw r2
    }

    public void runInTransaction(java.lang.Runnable r2) {
            r1 = this;
            java.lang.String r0 = "body"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.beginTransaction()
            r2.run()     // Catch: java.lang.Throwable -> L12
            r1.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L12
            r1.endTransaction()
            return
        L12:
            r2 = move-exception
            r1.endTransaction()
            throw r2
    }

    @p020ai.InterfaceC2824d
    public void setTransactionSuccessful() {
            r0 = this;
            p5.c r0 = r0.getOpenHelper()
            p5.b r0 = r0.getWritableDatabase()
            r0.K()
            return
    }

    public final void setUseTempTrackingTable$room_runtime_release(boolean r1) {
            r0 = this;
            r0.useTempTrackingTable = r1
            return
    }

    public final <R> java.lang.Object useConnection$room_runtime_release(boolean r1, p308oi.p<? super androidx.room.G, ? super kotlin.coroutines.Continuation<? super R>, ? extends java.lang.Object> r2, kotlin.coroutines.Continuation<? super R> r3) {
            r0 = this;
            androidx.room.u r0 = r0.connectionManager
            if (r0 == 0) goto Lb
            f5.b r0 = r0.f33807f
            java.lang.Object r0 = r0.F0(r1, r2, r3)
            return r0
        Lb:
            java.lang.String r0 = "connectionManager"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
    }
}
