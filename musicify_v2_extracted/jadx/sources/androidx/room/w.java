package androidx.room;

import H.C1151a;
import J4.M0;
import N5.b0;
import Nj.AbstractC1704i0;
import Nj.InterfaceC1721r0;
import Nj.L0;
import Nj.X;
import Uj.C2505d;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.os.CancellationSignal;
import android.os.Looper;
import android.os.RemoteException;
import com.apple.android.mediaservices.javanative.common.CFTypes;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5267k;
import p020ai.InterfaceC2824d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0084\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u001c\b&\u0018\u0000 \u00ad\u00012\u00020\u0001:\n®\u0001¯\u0001°\u0001±\u0001²\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u0007\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0004*\u00020\u00012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0017¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u0007\u001a\u00028\u0000\"\b\b\u0000\u0010\u0004*\u00020\u00012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\tH\u0007¢\u0006\u0004\b\u0007\u0010\nJ#\u0010\u0010\u001a\u00020\r2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\t2\u0006\u0010\f\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0011H\u0017¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u0011H\u0000¢\u0006\u0004\b\u0016\u0010\u0017J1\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u001a\u0010\u001a\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0005\u0012\u0004\u0012\u00020\u00010\u0019H\u0017¢\u0006\u0004\b\u001d\u0010\u001eJ1\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u001a\u0010\u001a\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\t\u0012\u0004\u0012\u00020\u00010\u0019H\u0017¢\u0006\u0004\b\u001f\u0010\u001eJ\u0017\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u0011H\u0015¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0015¢\u0006\u0004\b%\u0010&J\u000f\u0010(\u001a\u00020'H$¢\u0006\u0004\b(\u0010)J\u000f\u0010+\u001a\u00020*H\u0007¢\u0006\u0004\b+\u0010,J\u000f\u0010.\u001a\u00020-H\u0007¢\u0006\u0004\b.\u0010/J\u000f\u00101\u001a\u00020-H\u0000¢\u0006\u0004\b0\u0010/J)\u00102\u001a\u001c\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u001b0\u0019H\u0015¢\u0006\u0004\b2\u00103J)\u00104\u001a\u001c\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t0\u001b0\u0019H\u0015¢\u0006\u0004\b4\u00103J\u001d\u00106\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u000505H\u0017¢\u0006\u0004\b6\u00107J\u001d\u00108\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\t05H\u0017¢\u0006\u0004\b8\u00107J\u000f\u00109\u001a\u00020\rH'¢\u0006\u0004\b9\u0010\u0003J+\u0010?\u001a\u00020\r2\u0006\u0010;\u001a\u00020:2\u0012\u0010>\u001a\n\u0012\u0006\b\u0001\u0012\u00020=0<\"\u00020=H\u0005¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020\rH\u0016¢\u0006\u0004\bA\u0010\u0003J\u000f\u0010B\u001a\u00020\rH\u0017¢\u0006\u0004\bB\u0010\u0003J\u000f\u0010C\u001a\u00020\rH\u0017¢\u0006\u0004\bC\u0010\u0003JB\u0010L\u001a\u00028\u0000\"\u0004\b\u0000\u0010D2\u0006\u0010E\u001a\u00020:2\"\u0010I\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020G\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000H\u0012\u0006\u0012\u0004\u0018\u00010\u00010FH\u0080@¢\u0006\u0004\bJ\u0010KJ\u000f\u0010O\u001a\u00020:H\u0000¢\u0006\u0004\bM\u0010NJ+\u0010P\u001a\u00020R2\u0006\u0010P\u001a\u00020=2\u0012\u0010Q\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0001\u0018\u00010<H\u0016¢\u0006\u0004\bP\u0010SJ#\u0010P\u001a\u00020R2\u0006\u0010P\u001a\u00020T2\n\b\u0002\u0010V\u001a\u0004\u0018\u00010UH\u0017¢\u0006\u0004\bP\u0010WJ\u0017\u0010Z\u001a\u00020Y2\u0006\u0010X\u001a\u00020=H\u0016¢\u0006\u0004\bZ\u0010[J\u000f\u0010\\\u001a\u00020\rH\u0017¢\u0006\u0004\b\\\u0010\u0003J\u000f\u0010]\u001a\u00020\rH\u0017¢\u0006\u0004\b]\u0010\u0003J\u000f\u0010^\u001a\u00020\rH\u0017¢\u0006\u0004\b^\u0010\u0003J\u0017\u0010a\u001a\u00020\r2\u0006\u0010`\u001a\u00020_H\u0016¢\u0006\u0004\ba\u0010bJ#\u0010a\u001a\u00028\u0000\"\u0004\b\u0000\u0010c2\f\u0010`\u001a\b\u0012\u0004\u0012\u00028\u00000dH\u0016¢\u0006\u0004\ba\u0010eJ\u0017\u0010h\u001a\u00020\r2\u0006\u0010g\u001a\u00020fH\u0015¢\u0006\u0004\bh\u0010iJ\u0017\u0010h\u001a\u00020\r2\u0006\u0010k\u001a\u00020jH\u0005¢\u0006\u0004\bh\u0010lJ\u000f\u0010m\u001a\u00020:H\u0016¢\u0006\u0004\bm\u0010NJ(\u0010o\u001a\u0004\u0018\u00018\u0000\"\n\b\u0000\u0010\u0004\u0018\u0001*\u00020!2\b\u0010n\u001a\u0004\u0018\u00010!H\u0082\b¢\u0006\u0004\bo\u0010pJ\u000f\u0010q\u001a\u00020\rH\u0002¢\u0006\u0004\bq\u0010\u0003J\u000f\u0010r\u001a\u00020\rH\u0002¢\u0006\u0004\br\u0010\u0003J\u000f\u0010s\u001a\u00020\rH\u0002¢\u0006\u0004\bs\u0010\u0003R\u001e\u0010t\u001a\u0004\u0018\u00010f8\u0004@\u0004X\u0085\u000e¢\u0006\f\n\u0004\bt\u0010u\u0012\u0004\bv\u0010\u0003R\u0016\u0010w\u001a\u00020*8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bw\u0010xR\u0016\u0010y\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\by\u0010zR\u0016\u0010|\u001a\u00020{8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b|\u0010}R\u0016\u0010~\u001a\u00020{8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b~\u0010}R\u0017\u0010\u007f\u001a\u00020\u00158\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R\u0019\u0010\u0081\u0001\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R \u0010\u0084\u0001\u001a\u00030\u0083\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u0084\u0001\u0010\u0085\u0001\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001R\u0019\u0010\u0088\u0001\u001a\u00020:8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0089\u0001R)\u0010\u008b\u0001\u001a\u000b\u0012\u0005\u0012\u00030\u008a\u0001\u0018\u00010\u001b8\u0004@\u0004X\u0085\u000e¢\u0006\u000f\n\u0006\b\u008b\u0001\u0010\u008c\u0001\u0012\u0005\b\u008d\u0001\u0010\u0003R\u001c\u0010\u008f\u0001\u001a\u0005\u0018\u00010\u008e\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R$\u0010\u0093\u0001\u001a\n\u0012\u0005\u0012\u00030\u0092\u00010\u0091\u00018G¢\u0006\u0010\n\u0006\b\u0093\u0001\u0010\u0094\u0001\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001R(\u0010\u0098\u0001\u001a\u0013\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t\u0012\u0004\u0012\u00020\u00010\u0097\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0099\u0001R(\u0010\u009a\u0001\u001a\u00020:8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b\u009a\u0001\u0010\u0089\u0001\u001a\u0005\b\u009b\u0001\u0010N\"\u0006\b\u009c\u0001\u0010\u009d\u0001R\u0017\u0010 \u0001\u001a\u00020{8VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001R\u0017\u0010¢\u0001\u001a\u00020{8VX\u0096\u0004¢\u0006\b\u001a\u0006\b¡\u0001\u0010\u009f\u0001R\u0016\u0010n\u001a\u00020!8VX\u0096\u0004¢\u0006\b\u001a\u0006\b£\u0001\u0010¤\u0001R\u0016\u0010¦\u0001\u001a\u00020'8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b¥\u0001\u0010)R0\u0010¨\u0001\u001a\u001c\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t0\u001b0\u00198@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b§\u0001\u00103R\u0016\u0010©\u0001\u001a\u00020:8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b©\u0001\u0010NR\u0013\u0010ª\u0001\u001a\u00020:8G¢\u0006\u0007\u001a\u0005\bª\u0001\u0010NR\u0016\u0010¬\u0001\u001a\u00020:8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b«\u0001\u0010N¨\u0006³\u0001"}, d2 = {"Landroidx/room/w;", "", "<init>", "()V", "T", "Ljava/lang/Class;", "klass", "getTypeConverter", "(Ljava/lang/Class;)Ljava/lang/Object;", "Lvi/d;", "(Lvi/d;)Ljava/lang/Object;", "kclass", "converter", "", "addTypeConverter$room_runtime_release", "(Lvi/d;Ljava/lang/Object;)V", "addTypeConverter", "Landroidx/room/c;", "configuration", "init", "(Landroidx/room/c;)V", "Landroidx/room/u;", "createConnectionManager$room_runtime_release", "(Landroidx/room/c;)Landroidx/room/u;", "createConnectionManager", "", "autoMigrationSpecs", "", "Lh5/a;", "getAutoMigrations", "(Ljava/util/Map;)Ljava/util/List;", "createAutoMigrations", "config", "Lp5/c;", "createOpenHelper", "(Landroidx/room/c;)Lp5/c;", "Landroidx/room/y;", "createOpenDelegate", "()Landroidx/room/y;", "Landroidx/room/j;", "createInvalidationTracker", "()Landroidx/room/j;", "LNj/G;", "getCoroutineScope", "()LNj/G;", "Lei/e;", "getQueryContext", "()Lei/e;", "getTransactionContext$room_runtime_release", "getTransactionContext", "getRequiredTypeConverters", "()Ljava/util/Map;", "getRequiredTypeConverterClasses", "", "getRequiredAutoMigrationSpecs", "()Ljava/util/Set;", "getRequiredAutoMigrationSpecClasses", "clearAllTables", "", "hasForeignKeys", "", "", "tableNames", "performClear", "(Z[Ljava/lang/String;)V", "close", "assertNotMainThread", "assertNotSuspendingTransaction", "R", "isReadOnly", "Lkotlin/Function2;", "Landroidx/room/G;", "Lkotlin/coroutines/Continuation;", "block", "useConnection$room_runtime_release", "(ZLoi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "useConnection", "inCompatibilityMode$room_runtime_release", "()Z", "inCompatibilityMode", "query", "args", "Landroid/database/Cursor;", "(Ljava/lang/String;[Ljava/lang/Object;)Landroid/database/Cursor;", "Lp5/e;", "Landroid/os/CancellationSignal;", "signal", "(Lp5/e;Landroid/os/CancellationSignal;)Landroid/database/Cursor;", "sql", "Lp5/f;", "compileStatement", "(Ljava/lang/String;)Lp5/f;", "beginTransaction", "endTransaction", "setTransactionSuccessful", "Ljava/lang/Runnable;", TtmlNode.TAG_BODY, "runInTransaction", "(Ljava/lang/Runnable;)V", "V", "Ljava/util/concurrent/Callable;", "(Ljava/util/concurrent/Callable;)Ljava/lang/Object;", "Lp5/b;", "db", "internalInitInvalidationTracker", "(Lp5/b;)V", "Lo5/a;", "connection", "(Lo5/a;)V", "inTransaction", "openHelper", "unwrapOpenHelper", "(Lp5/c;)Lp5/c;", "onClosed", "internalBeginTransaction", "internalEndTransaction", "mDatabase", "Lp5/b;", "getMDatabase$annotations", "coroutineScope", "LNj/G;", "transactionContext", "Lei/e;", "Ljava/util/concurrent/Executor;", "internalQueryExecutor", "Ljava/util/concurrent/Executor;", "internalTransactionExecutor", "connectionManager", "Landroidx/room/u;", "internalTracker", "Landroidx/room/j;", "Le5/a;", "closeBarrier", "Le5/a;", "getCloseBarrier$room_runtime_release", "()Le5/a;", "allowMainThreadQueries", "Z", "Landroidx/room/w$b;", "mCallbacks", "Ljava/util/List;", "getMCallbacks$annotations", "Li5/a;", "autoCloser", "Li5/a;", "Ljava/lang/ThreadLocal;", "", "suspendingTransactionId", "Ljava/lang/ThreadLocal;", "getSuspendingTransactionId", "()Ljava/lang/ThreadLocal;", "", "typeConverters", "Ljava/util/Map;", "useTempTrackingTable", "getUseTempTrackingTable$room_runtime_release", "setUseTempTrackingTable$room_runtime_release", "(Z)V", "getQueryExecutor", "()Ljava/util/concurrent/Executor;", "queryExecutor", "getTransactionExecutor", "transactionExecutor", "getOpenHelper", "()Lp5/c;", "getInvalidationTracker", "invalidationTracker", "getRequiredTypeConverterClassesMap$room_runtime_release", "requiredTypeConverterClassesMap", "isOpen", "isOpenInternal", "isMainThread$room_runtime_release", "isMainThread", "Companion", "d", CarrierLinkQueryParameters.ADAM_ID, "e", "b", "c", "room-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class w {
    public static final int MAX_BIND_PARAMETER_CNT = 999;
    private boolean allowMainThreadQueries;
    private p177i5.a autoCloser;
    private u connectionManager;
    private Nj.G coroutineScope;
    private Executor internalQueryExecutor;
    private C2976j internalTracker;
    private Executor internalTransactionExecutor;
    protected List<? extends b> mCallbacks;
    protected volatile p316p5.b mDatabase;
    private p108ei.e transactionContext;
    private final p095e5.a closeBarrier = new p095e5.a(new f(0, this, w.class, "onClosed", "onClosed()V", 0));
    private final ThreadLocal<Integer> suspendingTransactionId = new ThreadLocal<>();
    private final Map<p445vi.d<?>, Object> typeConverters = new LinkedHashMap();
    private boolean useTempTrackingTable = true;

    /* JADX INFO: compiled from: MusicApp */
    public static class a<T extends w> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p445vi.d<T> f33811a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Context f33812b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f33813c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final ArrayList f33814d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final ArrayList f33815e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Executor f33816f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Executor f33817g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public M0 f33818h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f33819i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final d f33820j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final long f33821k;
        public final e l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final LinkedHashSet f33822m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public final LinkedHashSet f33823n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public final ArrayList f33824o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public boolean f33825p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public boolean f33826q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public boolean f33827r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public final boolean f33828s;

        public a(Context context, Class<T> cls, String str) {
            kotlin.jvm.internal.l.g(context, "context");
            this.f33814d = new ArrayList();
            this.f33815e = new ArrayList();
            this.f33820j = d.AUTOMATIC;
            this.f33821k = -1L;
            this.l = new e();
            this.f33822m = new LinkedHashSet();
            this.f33823n = new LinkedHashSet();
            this.f33824o = new ArrayList();
            this.f33825p = true;
            this.f33828s = true;
            this.f33811a = p287ni.a.k(cls);
            this.f33812b = context;
            this.f33813c = str;
        }

        public final void a(p157h5.a... aVarArr) {
            for (p157h5.a aVar : aVarArr) {
                LinkedHashSet linkedHashSet = this.f33823n;
                linkedHashSet.add(Integer.valueOf(aVar.f59055a));
                linkedHashSet.add(Integer.valueOf(aVar.f59056b));
            }
            p157h5.a[] migrations = (p157h5.a[]) Arrays.copyOf(aVarArr, aVarArr.length);
            e eVar = this.l;
            eVar.getClass();
            kotlin.jvm.internal.l.g(migrations, "migrations");
            for (p157h5.a aVar2 : migrations) {
                eVar.a(aVar2);
            }
        }

        public final T b() {
            String name;
            String str;
            Executor executor = this.f33816f;
            if (executor == null && this.f33817g == null) {
                p349r.b bVar = p349r.c.f74651e;
                this.f33817g = bVar;
                this.f33816f = bVar;
            } else if (executor != null && this.f33817g == null) {
                this.f33817g = executor;
            } else if (executor == null) {
                this.f33816f = this.f33817g;
            }
            LinkedHashSet migrationStartAndEndVersions = this.f33823n;
            LinkedHashSet migrationsNotRequiredFrom = this.f33822m;
            kotlin.jvm.internal.l.g(migrationStartAndEndVersions, "migrationStartAndEndVersions");
            kotlin.jvm.internal.l.g(migrationsNotRequiredFrom, "migrationsNotRequiredFrom");
            if (!migrationStartAndEndVersions.isEmpty()) {
                Iterator it = migrationStartAndEndVersions.iterator();
                while (it.hasNext()) {
                    int iIntValue = ((Number) it.next()).intValue();
                    if (migrationsNotRequiredFrom.contains(Integer.valueOf(iIntValue))) {
                        throw new IllegalArgumentException(F9.c.a(iIntValue, "Inconsistency detected. A Migration was supplied to addMigration() that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(). Start version is: ").toString());
                    }
                }
            }
            p316p5.c.InterfaceC0799c gVar = this.f33818h;
            if (gVar == null) {
                gVar = new p335q5.g();
            }
            p316p5.c.InterfaceC0799c interfaceC0799c = gVar;
            if (this.f33821k > 0) {
                if (this.f33813c != null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                throw new IllegalArgumentException("Cannot create auto-closing database for an in-memory database.");
            }
            ArrayList arrayList = this.f33814d;
            boolean z10 = this.f33819i;
            d dVar = this.f33820j;
            dVar.getClass();
            Context context = this.f33812b;
            kotlin.jvm.internal.l.g(context, "context");
            if (dVar == d.AUTOMATIC) {
                Object systemService = context.getSystemService("activity");
                ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
                dVar = (activityManager == null || activityManager.isLowRamDevice()) ? d.TRUNCATE : d.WRITE_AHEAD_LOGGING;
            }
            Executor executor2 = this.f33816f;
            if (executor2 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            Executor executor3 = this.f33817g;
            if (executor3 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            C2969c c2969c = new C2969c(context, this.f33813c, interfaceC0799c, this.l, arrayList, z10, dVar, executor2, executor3, null, this.f33825p, this.f33826q, migrationsNotRequiredFrom, null, null, null, this.f33815e, this.f33824o, this.f33827r, null, null);
            c2969c.f33745v = this.f33828s;
            Class clsH = p287ni.a.h(this.f33811a);
            Package r10 = clsH.getPackage();
            if (r10 == null || (name = r10.getName()) == null) {
                name = "";
            }
            String canonicalName = clsH.getCanonicalName();
            kotlin.jvm.internal.l.d(canonicalName);
            if (name.length() != 0) {
                canonicalName = canonicalName.substring(name.length() + 1);
                kotlin.jvm.internal.l.f(canonicalName, "substring(...)");
            }
            String strConcat = Gj.w.C(canonicalName, '.', '_').concat("_Impl");
            try {
                if (name.length() == 0) {
                    str = strConcat;
                } else {
                    str = name + '.' + strConcat;
                }
                Class<?> cls = Class.forName(str, true, clsH.getClassLoader());
                kotlin.jvm.internal.l.e(cls, "null cannot be cast to non-null type java.lang.Class<T of androidx.room.util.KClassUtil.findAndInstantiateDatabaseImpl>");
                T t9 = (T) cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                t9.init(c2969c);
                return t9;
            } catch (ClassNotFoundException e10) {
                throw new RuntimeException("Cannot find implementation for " + clsH.getCanonicalName() + ". " + strConcat + " does not exist. Is Room annotation processor correctly configured?", e10);
            } catch (IllegalAccessException e11) {
                throw new RuntimeException(C1151a.d(clsH, new StringBuilder("Cannot access the constructor ")), e11);
            } catch (InstantiationException e12) {
                throw new RuntimeException(C1151a.d(clsH, new StringBuilder("Failed to create an instance of ")), e12);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b {
        public void a(p316p5.b db2) {
            kotlin.jvm.internal.l.g(db2, "db");
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d {
        private static final /* synthetic */ p169hi.a $ENTRIES;
        private static final /* synthetic */ d[] $VALUES;
        public static final d AUTOMATIC;
        public static final d TRUNCATE;
        public static final d WRITE_AHEAD_LOGGING;

        static {
            d dVar = new d("AUTOMATIC", 0);
            AUTOMATIC = dVar;
            d dVar2 = new d("TRUNCATE", 1);
            TRUNCATE = dVar2;
            d dVar3 = new d("WRITE_AHEAD_LOGGING", 2);
            WRITE_AHEAD_LOGGING = dVar3;
            d[] dVarArr = {dVar, dVar2, dVar3};
            $VALUES = dVarArr;
            $ENTRIES = C4609h0.e(dVarArr);
        }

        public d() {
            throw null;
        }

        public static d valueOf(String str) {
            return (d) Enum.valueOf(d.class, str);
        }

        public static d[] values() {
            return (d[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final LinkedHashMap f33829a = new LinkedHashMap();

        public final void a(p157h5.a migration) {
            kotlin.jvm.internal.l.g(migration, "migration");
            LinkedHashMap linkedHashMap = this.f33829a;
            Integer numValueOf = Integer.valueOf(migration.f59055a);
            Object treeMap = linkedHashMap.get(numValueOf);
            if (treeMap == null) {
                treeMap = new TreeMap();
                linkedHashMap.put(numValueOf, treeMap);
            }
            TreeMap treeMap2 = (TreeMap) treeMap;
            int i10 = migration.f59056b;
            if (treeMap2.containsKey(Integer.valueOf(i10))) {
                Objects.toString(treeMap2.get(Integer.valueOf(i10)));
                migration.toString();
            }
            treeMap2.put(Integer.valueOf(i10), migration);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class f extends C5267k implements p308oi.a<Unit> {
        @Override // p308oi.a
        public final Unit invoke() throws Exception {
            ((w) this.receiver).onClosed();
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.room.RoomDatabase$performClear$1", f = "RoomDatabase.android.kt", l = {502}, m = "invokeSuspend")
    public static final class g extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f33830a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f33832c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String[] f33833d;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "androidx.room.RoomDatabase$performClear$1$1", f = "RoomDatabase.android.kt", l = {503, 504, 506, 512, CFTypes.kCFStringEncodingISOLatin1, 514}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f33834a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public /* synthetic */ Object f33835b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ w f33836c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ boolean f33837d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ String[] f33838e;

            /* JADX INFO: renamed from: androidx.room.w$g$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @p150gi.e(c = "androidx.room.RoomDatabase$performClear$1$1$1", f = "RoomDatabase.android.kt", l = {508, 510}, m = "invokeSuspend")
            public static final class C0405a extends p150gi.i implements p308oi.p<F<Unit>, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public String[] f33839a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public int f33840b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public int f33841c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public int f33842d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public /* synthetic */ Object f33843e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ boolean f33844f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ String[] f33845g;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0405a(boolean z10, String[] strArr, Continuation<? super C0405a> continuation) {
                    super(2, continuation);
                    this.f33844f = z10;
                    this.f33845g = strArr;
                }

                @Override // p150gi.a
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C0405a c0405a = new C0405a(this.f33844f, this.f33845g, continuation);
                    c0405a.f33843e = obj;
                    return c0405a;
                }

                @Override // p308oi.p
                public final Object invoke(F<Unit> f10, Continuation<? super Unit> continuation) {
                    return ((C0405a) create(f10, continuation)).invokeSuspend(Unit.f62964a);
                }

                /* JADX WARN: Code duplicated, block: B:17:0x004d  */
                /* JADX WARN: Code duplicated, block: B:21:0x006a  */
                /* JADX WARN: Code restructure failed: missing block: B:13:0x0040, code lost:
                
                    if (androidx.room.H.a(r1, "PRAGMA defer_foreign_keys = TRUE", r9) == r0) goto L19;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:18:0x0065, code lost:
                
                    if (androidx.room.H.a(r6, r10, r9) == r0) goto L19;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:19:0x0067, code lost:
                
                    return r0;
                 */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0065 -> B:20:0x0068). Please report as a decompilation issue!!! */
                @Override // p150gi.a
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                    /*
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
                    */
                    throw new UnsupportedOperationException("Method not decompiled: androidx.room.w.g.a.C0405a.invokeSuspend(java.lang.Object):java.lang.Object");
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(w wVar, boolean z10, String[] strArr, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f33836c = wVar;
                this.f33837d = z10;
                this.f33838e = strArr;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f33836c, this.f33837d, this.f33838e, continuation);
                aVar.f33835b = obj;
                return aVar;
            }

            @Override // p308oi.p
            public final Object invoke(G g10, Continuation<? super Unit> continuation) {
                return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            /* JADX WARN: Code duplicated, block: B:18:0x005f  */
            /* JADX WARN: Code duplicated, block: B:21:0x006f A[PHI: r1
              0x006f: PHI (r1v7 androidx.room.G) = (r1v4 androidx.room.G), (r1v4 androidx.room.G), (r1v9 androidx.room.G) binds: [B:17:0x005d, B:19:0x006c, B:10:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Code duplicated, block: B:24:0x0086 A[PHI: r1
              0x0086: PHI (r1v10 androidx.room.G) = (r1v7 androidx.room.G), (r1v12 androidx.room.G) binds: [B:22:0x0083, B:9:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Code duplicated, block: B:27:0x0092 A[PHI: r1 r9
              0x0092: PHI (r1v13 androidx.room.G) = (r1v10 androidx.room.G), (r1v15 androidx.room.G) binds: [B:25:0x008f, B:8:0x0020] A[DONT_GENERATE, DONT_INLINE]
              0x0092: PHI (r9v13 java.lang.Object) = (r9v12 java.lang.Object), (r9v0 java.lang.Object) binds: [B:25:0x008f, B:8:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Code duplicated, block: B:29:0x009a  */
            /* JADX WARN: Code duplicated, block: B:32:0x00a8 A[PHI: r1
              0x00a8: PHI (r1v16 androidx.room.G) = (r1v13 androidx.room.G), (r1v18 androidx.room.G) binds: [B:30:0x00a5, B:7:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Code restructure failed: missing block: B:33:0x00b3, code lost:
            
                if (androidx.room.H.a(r1, "VACUUM", r8) == r0) goto L34;
             */
            @Override // p150gi.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                /*
                    Method dump skipped, instruction units count: 216
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.room.w.g.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(boolean z10, String[] strArr, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f33832c = z10;
            this.f33833d = strArr;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return w.this.new g(this.f33832c, this.f33833d, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((g) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f33830a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                w wVar = w.this;
                u uVar = wVar.connectionManager;
                if (uVar == null) {
                    kotlin.jvm.internal.l.m("connectionManager");
                    throw null;
                }
                a aVar2 = new a(wVar, this.f33832c, this.f33833d, null);
                this.f33830a = 1;
                if (uVar.f33807f.F0(false, aVar2, this) == aVar) {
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

    private static final Unit beginTransaction$lambda$8(w wVar, p316p5.b it) {
        kotlin.jvm.internal.l.g(it, "it");
        wVar.internalBeginTransaction();
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p316p5.c createConnectionManager$lambda$1(w wVar, C2969c config) {
        kotlin.jvm.internal.l.g(config, "config");
        return wVar.createOpenHelper(config);
    }

    private static final Unit endTransaction$lambda$9(w wVar, p316p5.b it) {
        kotlin.jvm.internal.l.g(it, "it");
        wVar.internalEndTransaction();
        return Unit.f62964a;
    }

    private final void internalBeginTransaction() {
        assertNotMainThread();
        p316p5.b writableDatabase = getOpenHelper().getWritableDatabase();
        if (!writableDatabase.C0()) {
            C2976j invalidationTracker = getInvalidationTracker();
            invalidationTracker.getClass();
            p116f5.o.a(new C2979m(invalidationTracker, null));
        }
        if (writableDatabase.E0()) {
            writableDatabase.M();
        } else {
            writableDatabase.D();
        }
    }

    private final void internalEndTransaction() {
        getOpenHelper().getWritableDatabase().Q();
        if (inTransaction()) {
            return;
        }
        C2976j invalidationTracker = getInvalidationTracker();
        invalidationTracker.f33753c.e(invalidationTracker.f33756f, invalidationTracker.f33757g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onClosed() throws Exception {
        Nj.G g10 = this.coroutineScope;
        if (g10 == null) {
            kotlin.jvm.internal.l.m("coroutineScope");
            throw null;
        }
        Nj.H.d(g10, null);
        C2981o c2981o = getInvalidationTracker().f33759i;
        if (c2981o != null && c2981o.f33779e.compareAndSet(false, true)) {
            c2981o.f33776b.b(c2981o.f33783i);
            try {
                InterfaceC2974h interfaceC2974h = c2981o.f33781g;
                if (interfaceC2974h != null) {
                    interfaceC2974h.H3(c2981o.f33784j, c2981o.f33780f);
                }
            } catch (RemoteException unused) {
            }
            c2981o.f33777c.unbindService(c2981o.f33785k);
        }
        u uVar = this.connectionManager;
        if (uVar != null) {
            uVar.f33807f.close();
        } else {
            kotlin.jvm.internal.l.m("connectionManager");
            throw null;
        }
    }

    public static /* synthetic */ Cursor query$default(w wVar, p316p5.e eVar, CancellationSignal cancellationSignal, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: query");
        }
        if ((i10 & 2) != 0) {
            cancellationSignal = null;
        }
        return wVar.query(eVar, cancellationSignal);
    }

    private final <T extends p316p5.c> T unwrapOpenHelper(p316p5.c openHelper) {
        if (openHelper == null) {
            return null;
        }
        kotlin.jvm.internal.l.l();
        throw null;
    }

    public final void addTypeConverter$room_runtime_release(p445vi.d<?> kclass, Object converter) {
        kotlin.jvm.internal.l.g(kclass, "kclass");
        kotlin.jvm.internal.l.g(converter, "converter");
        this.typeConverters.put(kclass, converter);
    }

    public void assertNotMainThread() {
        if (!this.allowMainThreadQueries && isMainThread$room_runtime_release()) {
            throw new IllegalStateException("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.");
        }
    }

    public void assertNotSuspendingTransaction() {
        if (inCompatibilityMode$room_runtime_release() && !inTransaction() && this.suspendingTransactionId.get() != null) {
            throw new IllegalStateException("Cannot access database on a different coroutine context inherited from a suspending transaction.");
        }
    }

    @InterfaceC2824d
    public void beginTransaction() {
        assertNotMainThread();
        internalBeginTransaction();
    }

    public abstract void clearAllTables();

    public void close() throws Exception {
        p095e5.a aVar = this.closeBarrier;
        synchronized (aVar) {
            if (aVar.f57115c.compareAndSet(false, true)) {
                Unit unit = Unit.f62964a;
                while (aVar.f57114b.get() != 0) {
                }
                aVar.f57113a.invoke();
            }
        }
    }

    public p316p5.f compileStatement(String sql) {
        kotlin.jvm.internal.l.g(sql, "sql");
        assertNotMainThread();
        assertNotSuspendingTransaction();
        return getOpenHelper().getWritableDatabase().g0(sql);
    }

    public List<p157h5.a> createAutoMigrations(Map<p445vi.d<Object>, Object> autoMigrationSpecs) {
        kotlin.jvm.internal.l.g(autoMigrationSpecs, "autoMigrationSpecs");
        LinkedHashMap linkedHashMap = new LinkedHashMap(p042bi.G.n(autoMigrationSpecs.size()));
        Iterator<T> it = autoMigrationSpecs.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(p287ni.a.h((p445vi.d) entry.getKey()), entry.getValue());
        }
        return getAutoMigrations(linkedHashMap);
    }

    public final u createConnectionManager$room_runtime_release(C2969c configuration) {
        x xVar;
        kotlin.jvm.internal.l.g(configuration, "configuration");
        try {
            y yVarCreateOpenDelegate = createOpenDelegate();
            kotlin.jvm.internal.l.e(yVarCreateOpenDelegate, "null cannot be cast to non-null type androidx.room.RoomOpenDelegate");
            xVar = (x) yVarCreateOpenDelegate;
        } catch (p020ai.o unused) {
            xVar = null;
        }
        return xVar == null ? new u(configuration, new Y9.i(this, 1)) : new u(configuration, xVar);
    }

    public abstract C2976j createInvalidationTracker();

    public y createOpenDelegate() {
        throw new p020ai.o();
    }

    @InterfaceC2824d
    public p316p5.c createOpenHelper(C2969c config) {
        kotlin.jvm.internal.l.g(config, "config");
        throw new p020ai.o();
    }

    @InterfaceC2824d
    public void endTransaction() {
        internalEndTransaction();
    }

    @InterfaceC2824d
    public List<p157h5.a> getAutoMigrations(Map<Class<Object>, Object> autoMigrationSpecs) {
        kotlin.jvm.internal.l.g(autoMigrationSpecs, "autoMigrationSpecs");
        return p042bi.x.f36258a;
    }

    /* JADX INFO: renamed from: getCloseBarrier$room_runtime_release, reason: from getter */
    public final p095e5.a getCloseBarrier() {
        return this.closeBarrier;
    }

    public final Nj.G getCoroutineScope() {
        Nj.G g10 = this.coroutineScope;
        if (g10 != null) {
            return g10;
        }
        kotlin.jvm.internal.l.m("coroutineScope");
        throw null;
    }

    public C2976j getInvalidationTracker() {
        C2976j c2976j = this.internalTracker;
        if (c2976j != null) {
            return c2976j;
        }
        kotlin.jvm.internal.l.m("internalTracker");
        throw null;
    }

    public p316p5.c getOpenHelper() {
        u uVar = this.connectionManager;
        if (uVar == null) {
            kotlin.jvm.internal.l.m("connectionManager");
            throw null;
        }
        p316p5.c cVarJ = uVar.j();
        if (cVarJ != null) {
            return cVarJ;
        }
        throw new IllegalStateException("Cannot return a SupportSQLiteOpenHelper since no SupportSQLiteOpenHelper.Factory was configured with Room.");
    }

    public final p108ei.e getQueryContext() {
        Nj.G g10 = this.coroutineScope;
        if (g10 != null) {
            return g10.getCoroutineContext();
        }
        kotlin.jvm.internal.l.m("coroutineScope");
        throw null;
    }

    public Executor getQueryExecutor() {
        Executor executor = this.internalQueryExecutor;
        if (executor != null) {
            return executor;
        }
        kotlin.jvm.internal.l.m("internalQueryExecutor");
        throw null;
    }

    public Set<p445vi.d<Object>> getRequiredAutoMigrationSpecClasses() {
        Set<Class<Object>> requiredAutoMigrationSpecs = getRequiredAutoMigrationSpecs();
        ArrayList arrayList = new ArrayList(p042bi.p.A(requiredAutoMigrationSpecs, 10));
        Iterator<T> it = requiredAutoMigrationSpecs.iterator();
        while (it.hasNext()) {
            arrayList.add(p287ni.a.k((Class) it.next()));
        }
        return p042bi.v.R0(arrayList);
    }

    @InterfaceC2824d
    public Set<Class<Object>> getRequiredAutoMigrationSpecs() {
        return p042bi.z.f36260a;
    }

    public Map<p445vi.d<?>, List<p445vi.d<?>>> getRequiredTypeConverterClasses() {
        Set<Map.Entry<Class<?>, List<Class<?>>>> setEntrySet = getRequiredTypeConverters().entrySet();
        int iN = p042bi.G.n(p042bi.p.A(setEntrySet, 10));
        if (iN < 16) {
            iN = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iN);
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Class cls = (Class) entry.getKey();
            List list = (List) entry.getValue();
            p445vi.d dVarK = p287ni.a.k(cls);
            List list2 = list;
            ArrayList arrayList = new ArrayList(p042bi.p.A(list2, 10));
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList.add(p287ni.a.k((Class) it2.next()));
            }
            Pair pair = new Pair(dVarK, arrayList);
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return linkedHashMap;
    }

    public final Map<p445vi.d<?>, List<p445vi.d<?>>> getRequiredTypeConverterClassesMap$room_runtime_release() {
        return getRequiredTypeConverterClasses();
    }

    public Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        return p042bi.y.f36259a;
    }

    public final ThreadLocal<Integer> getSuspendingTransactionId() {
        return this.suspendingTransactionId;
    }

    public final p108ei.e getTransactionContext$room_runtime_release() {
        p108ei.e eVar = this.transactionContext;
        if (eVar != null) {
            return eVar;
        }
        kotlin.jvm.internal.l.m("transactionContext");
        throw null;
    }

    public Executor getTransactionExecutor() {
        Executor executor = this.internalTransactionExecutor;
        if (executor != null) {
            return executor;
        }
        kotlin.jvm.internal.l.m("internalTransactionExecutor");
        throw null;
    }

    @InterfaceC2824d
    public <T> T getTypeConverter(Class<T> klass) {
        kotlin.jvm.internal.l.g(klass, "klass");
        return (T) this.typeConverters.get(p287ni.a.k(klass));
    }

    /* JADX INFO: renamed from: getUseTempTrackingTable$room_runtime_release, reason: from getter */
    public final boolean getUseTempTrackingTable() {
        return this.useTempTrackingTable;
    }

    public final boolean inCompatibilityMode$room_runtime_release() {
        u uVar = this.connectionManager;
        if (uVar != null) {
            return uVar.j() != null;
        }
        kotlin.jvm.internal.l.m("connectionManager");
        throw null;
    }

    public boolean inTransaction() {
        return isOpenInternal() && getOpenHelper().getWritableDatabase().C0();
    }

    public void init(C2969c configuration) {
        Executor x10;
        p108ei.e coroutineContext;
        boolean zContainsKey;
        kotlin.jvm.internal.l.g(configuration, "configuration");
        this.useTempTrackingTable = configuration.f33745v;
        this.connectionManager = createConnectionManager$room_runtime_release(configuration);
        this.internalTracker = createInvalidationTracker();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Set<p445vi.d<Object>> requiredAutoMigrationSpecClasses = getRequiredAutoMigrationSpecClasses();
        int size = requiredAutoMigrationSpecClasses.size();
        boolean[] zArr = new boolean[size];
        Iterator<p445vi.d<Object>> it = requiredAutoMigrationSpecClasses.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            int i10 = -1;
            List<Object> list = configuration.f33741r;
            if (zHasNext) {
                p445vi.d<Object> next = it.next();
                int size2 = list.size() - 1;
                if (size2 >= 0) {
                    while (true) {
                        int i11 = size2 - 1;
                        if (next.c(list.get(size2))) {
                            zArr[size2] = true;
                            i10 = size2;
                            break;
                        } else if (i11 < 0) {
                            break;
                        } else {
                            size2 = i11;
                        }
                    }
                }
                if (i10 < 0) {
                    throw new IllegalArgumentException(("A required auto migration spec (" + next.h() + ") is missing in the database configuration.").toString());
                }
                linkedHashMap.put(next, list.get(i10));
            } else {
                int size3 = list.size() - 1;
                if (size3 >= 0) {
                    while (true) {
                        int i12 = size3 - 1;
                        if (size3 >= size || !zArr[size3]) {
                            throw new IllegalArgumentException("Unexpected auto migration specs found. Annotate AutoMigrationSpec implementation with @ProvidedAutoMigrationSpec annotation or remove this spec from the builder.");
                        }
                        if (i12 < 0) {
                            break;
                        } else {
                            size3 = i12;
                        }
                    }
                }
                for (p157h5.a aVar : createAutoMigrations(linkedHashMap)) {
                    int i13 = aVar.f59055a;
                    e eVar = configuration.f33728d;
                    LinkedHashMap linkedHashMap2 = eVar.f33829a;
                    if (linkedHashMap2.containsKey(Integer.valueOf(i13))) {
                        Map map = (Map) linkedHashMap2.get(Integer.valueOf(i13));
                        if (map == null) {
                            map = p042bi.y.f36259a;
                        }
                        zContainsKey = map.containsKey(Integer.valueOf(aVar.f59056b));
                    } else {
                        zContainsKey = false;
                    }
                    if (!zContainsKey) {
                        eVar.a(aVar);
                    }
                }
                Map<p445vi.d<?>, List<p445vi.d<?>>> requiredTypeConverterClassesMap$room_runtime_release = getRequiredTypeConverterClassesMap$room_runtime_release();
                boolean[] zArr2 = new boolean[requiredTypeConverterClassesMap$room_runtime_release.size()];
                Iterator<Map.Entry<p445vi.d<?>, List<p445vi.d<?>>>> it2 = requiredTypeConverterClassesMap$room_runtime_release.entrySet().iterator();
                while (true) {
                    boolean zHasNext2 = it2.hasNext();
                    List<Object> list2 = configuration.f33740q;
                    if (!zHasNext2) {
                        int size4 = list2.size() - 1;
                        if (size4 >= 0) {
                            while (true) {
                                int i14 = size4 - 1;
                                if (!zArr2[size4]) {
                                    throw new IllegalArgumentException("Unexpected type converter " + list2.get(size4) + ". Annotate TypeConverter class with @ProvidedTypeConverter annotation or remove this converter from the builder.");
                                }
                                if (i14 < 0) {
                                    break;
                                } else {
                                    size4 = i14;
                                }
                            }
                        }
                        p108ei.e eVar2 = configuration.f33744u;
                        if (eVar2 != null) {
                            ei.e.a aVar2 = eVar2.get(ei.d.a.f57340a);
                            kotlin.jvm.internal.l.e(aVar2, "null cannot be cast to non-null type kotlinx.coroutines.CoroutineDispatcher");
                            Nj.C c10 = (Nj.C) aVar2;
                            AbstractC1704i0 abstractC1704i0 = c10 instanceof AbstractC1704i0 ? (AbstractC1704i0) c10 : null;
                            if (abstractC1704i0 == null || (x10 = abstractC1704i0.z0()) == null) {
                                x10 = new X(c10);
                            }
                            this.internalQueryExecutor = x10;
                            this.internalTransactionExecutor = new E(x10);
                            this.coroutineScope = Nj.H.a(eVar2.plus(new L0((InterfaceC1721r0) eVar2.get(InterfaceC1721r0.a.f13653a))));
                            if (inCompatibilityMode$room_runtime_release()) {
                                Nj.G g10 = this.coroutineScope;
                                if (g10 == null) {
                                    kotlin.jvm.internal.l.m("coroutineScope");
                                    throw null;
                                }
                                coroutineContext = g10.getCoroutineContext().plus(c10.v0(1, null));
                            } else {
                                Nj.G g11 = this.coroutineScope;
                                if (g11 == null) {
                                    kotlin.jvm.internal.l.m("coroutineScope");
                                    throw null;
                                }
                                coroutineContext = g11.getCoroutineContext();
                            }
                            this.transactionContext = coroutineContext;
                        } else {
                            this.internalQueryExecutor = configuration.f33732h;
                            this.internalTransactionExecutor = new E(configuration.f33733i);
                            Executor executor = this.internalQueryExecutor;
                            if (executor == null) {
                                kotlin.jvm.internal.l.m("internalQueryExecutor");
                                throw null;
                            }
                            C2505d c2505dA = Nj.H.a(Ei.N.d(executor).plus(Gj.p.c()));
                            this.coroutineScope = c2505dA;
                            Executor executor2 = this.internalTransactionExecutor;
                            if (executor2 == null) {
                                kotlin.jvm.internal.l.m("internalTransactionExecutor");
                                throw null;
                            }
                            this.transactionContext = c2505dA.f22923a.plus(Ei.N.d(executor2));
                        }
                        this.allowMainThreadQueries = configuration.f33730f;
                        u uVar = this.connectionManager;
                        if (uVar == null) {
                            kotlin.jvm.internal.l.m("connectionManager");
                            throw null;
                        }
                        p316p5.c cVarJ = uVar.j();
                        if (cVarJ == null) {
                            cVarJ = null;
                            break;
                        }
                        while (!(cVarJ instanceof p177i5.c)) {
                            if (!(cVarJ instanceof InterfaceC2970d)) {
                                cVarJ = null;
                                break;
                            }
                            cVarJ = ((InterfaceC2970d) cVarJ).getDelegate();
                        }
                        u uVar2 = this.connectionManager;
                        if (uVar2 == null) {
                            kotlin.jvm.internal.l.m("connectionManager");
                            throw null;
                        }
                        p316p5.c cVarJ2 = uVar2.j();
                        if (cVarJ2 == null) {
                            cVarJ2 = null;
                            break;
                        }
                        while (!(cVarJ2 instanceof p177i5.b)) {
                            if (!(cVarJ2 instanceof InterfaceC2970d)) {
                                cVarJ2 = null;
                                break;
                            }
                            cVarJ2 = ((InterfaceC2970d) cVarJ2).getDelegate();
                        }
                        if (((p177i5.b) cVarJ2) != null) {
                            if (this.coroutineScope != null) {
                                throw null;
                            }
                            kotlin.jvm.internal.l.m("coroutineScope");
                            throw null;
                        }
                        Intent intent = configuration.f33734j;
                        if (intent != null) {
                            String str = configuration.f33726b;
                            if (str == null) {
                                throw new IllegalArgumentException("Required value was null.");
                            }
                            C2976j invalidationTracker = getInvalidationTracker();
                            invalidationTracker.getClass();
                            Context context = configuration.f33725a;
                            kotlin.jvm.internal.l.g(context, "context");
                            invalidationTracker.f33758h = intent;
                            invalidationTracker.f33759i = new C2981o(context, str, invalidationTracker);
                            return;
                        }
                        return;
                    }
                    Map.Entry<p445vi.d<?>, List<p445vi.d<?>>> next2 = it2.next();
                    p445vi.d<?> key = next2.getKey();
                    for (p445vi.d<?> dVar : next2.getValue()) {
                        int size5 = list2.size() - 1;
                        if (size5 < 0) {
                            size5 = -1;
                            break;
                        }
                        while (true) {
                            int i15 = size5 - 1;
                            if (dVar.c(list2.get(size5))) {
                                zArr2[size5] = true;
                                break;
                            } else {
                                if (i15 < 0) {
                                    size5 = -1;
                                    break;
                                }
                                size5 = i15;
                            }
                        }
                        if (size5 < 0) {
                            throw new IllegalArgumentException(("A required type converter (" + dVar.h() + ") for " + key.h() + " is missing in the database configuration.").toString());
                        }
                        addTypeConverter$room_runtime_release(dVar, list2.get(size5));
                    }
                }
            }
        }
    }

    @InterfaceC2824d
    public void internalInitInvalidationTracker(p316p5.b db2) throws Exception {
        kotlin.jvm.internal.l.g(db2, "db");
        internalInitInvalidationTracker(new p137g5.a(db2));
    }

    public final boolean isMainThread$room_runtime_release() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    public boolean isOpen() {
        u uVar = this.connectionManager;
        if (uVar == null) {
            kotlin.jvm.internal.l.m("connectionManager");
            throw null;
        }
        p316p5.b bVar = uVar.f33808g;
        if (bVar != null) {
            return bVar.isOpen();
        }
        return false;
    }

    public final boolean isOpenInternal() {
        u uVar = this.connectionManager;
        if (uVar == null) {
            kotlin.jvm.internal.l.m("connectionManager");
            throw null;
        }
        p316p5.b bVar = uVar.f33808g;
        if (bVar != null) {
            return bVar.isOpen();
        }
        return false;
    }

    public final void performClear(boolean hasForeignKeys, String... tableNames) {
        kotlin.jvm.internal.l.g(tableNames, "tableNames");
        assertNotMainThread();
        assertNotSuspendingTransaction();
        p116f5.o.a(new g(hasForeignKeys, tableNames, null));
    }

    public final Cursor query(p316p5.e query) {
        kotlin.jvm.internal.l.g(query, "query");
        return query$default(this, query, null, 2, null);
    }

    public void runInTransaction(Runnable body) {
        kotlin.jvm.internal.l.g(body, "body");
        beginTransaction();
        try {
            body.run();
            setTransactionSuccessful();
        } finally {
            endTransaction();
        }
    }

    @InterfaceC2824d
    public void setTransactionSuccessful() {
        getOpenHelper().getWritableDatabase().K();
    }

    public final void setUseTempTrackingTable$room_runtime_release(boolean z10) {
        this.useTempTrackingTable = z10;
    }

    public final <R> Object useConnection$room_runtime_release(boolean z10, p308oi.p<? super G, ? super Continuation<? super R>, ? extends Object> pVar, Continuation<? super R> continuation) {
        u uVar = this.connectionManager;
        if (uVar != null) {
            return uVar.f33807f.F0(z10, pVar, continuation);
        }
        kotlin.jvm.internal.l.m("connectionManager");
        throw null;
    }

    public final <T> T getTypeConverter(p445vi.d<T> klass) {
        kotlin.jvm.internal.l.g(klass, "klass");
        T t9 = (T) this.typeConverters.get(klass);
        kotlin.jvm.internal.l.e(t9, "null cannot be cast to non-null type T of androidx.room.RoomDatabase.getTypeConverter");
        return t9;
    }

    public final void internalInitInvalidationTracker(p295o5.a connection) throws Exception {
        kotlin.jvm.internal.l.g(connection, "connection");
        C2976j invalidationTracker = getInvalidationTracker();
        invalidationTracker.getClass();
        I i10 = invalidationTracker.f33753c;
        i10.getClass();
        p295o5.c cVarJ0 = connection.J0("PRAGMA query_only");
        try {
            cVarJ0.H0();
            boolean zP0 = cVarJ0.p0();
            cVarJ0.close();
            if (!zP0) {
                H1.a.j("PRAGMA temp_store = MEMORY", connection);
                H1.a.j("PRAGMA recursive_triggers = 1", connection);
                H1.a.j("DROP TABLE IF EXISTS room_table_modification_log", connection);
                if (i10.f33625d) {
                    H1.a.j("CREATE TEMP TABLE IF NOT EXISTS room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)", connection);
                } else {
                    H1.a.j(Gj.w.B("CREATE TEMP TABLE IF NOT EXISTS room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)", "TEMP", ""), connection);
                }
                C2982p c2982p = i10.f33629h;
                ReentrantLock reentrantLock = c2982p.f33793a;
                reentrantLock.lock();
                try {
                    c2982p.f33796d = true;
                    Unit unit = Unit.f62964a;
                    reentrantLock.unlock();
                } catch (Throwable th2) {
                    reentrantLock.unlock();
                    throw th2;
                }
            }
            synchronized (invalidationTracker.f33760j) {
                try {
                    C2981o c2981o = invalidationTracker.f33759i;
                    if (c2981o != null) {
                        Intent intent = invalidationTracker.f33758h;
                        if (intent == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        if (c2981o.f33779e.compareAndSet(true, false)) {
                            c2981o.f33777c.bindService(intent, c2981o.f33785k, 1);
                            C2976j c2976j = c2981o.f33776b;
                            C2981o.b observer = c2981o.f33783i;
                            kotlin.jvm.internal.l.g(observer, "observer");
                            c2976j.a(observer);
                        }
                        Unit unit2 = Unit.f62964a;
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                b0.b(cVarJ0, th4);
                throw th5;
            }
        }
    }

    public Cursor query(String query, Object[] args) {
        kotlin.jvm.internal.l.g(query, "query");
        assertNotMainThread();
        assertNotSuspendingTransaction();
        return getOpenHelper().getWritableDatabase().B0(new p316p5.a(query, args));
    }

    public Cursor query(p316p5.e query, CancellationSignal signal) {
        kotlin.jvm.internal.l.g(query, "query");
        assertNotMainThread();
        assertNotSuspendingTransaction();
        if (signal != null) {
            return getOpenHelper().getWritableDatabase().O(query, signal);
        }
        return getOpenHelper().getWritableDatabase().B0(query);
    }

    public <V> V runInTransaction(Callable<V> body) {
        kotlin.jvm.internal.l.g(body, "body");
        beginTransaction();
        try {
            V vCall = body.call();
            setTransactionSuccessful();
            return vCall;
        } finally {
            endTransaction();
        }
    }

    @InterfaceC2824d
    public static /* synthetic */ void getMCallbacks$annotations() {
    }

    @InterfaceC2824d
    public static /* synthetic */ void getMDatabase$annotations() {
    }
}
