package androidx.room;

import ai.C8538o;
import ai.C8541r;
import ai.InterfaceC8527d;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.os.CancellationSignal;
import android.os.Looper;
import android.os.RemoteException;
import bi.C10055G;
import bi.C10077p;
import bi.C10083v;
import bi.C10085x;
import bi.C10086y;
import bi.C10087z;
import com.apple.android.mediaservices.javanative.common.CFTypes;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.internal.measurement.C17167h0;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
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
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import ni.C20883a;
import p106Ei.C1118N;
import p118F9.C1357c;
import p149Gj.C1725p;
import p149Gj.C1732w;
import p150H.C1787a;
import p152H1.C1865a;
import p195J3.C2462J;
import p196J4.C2600M0;
import p279N5.C3874b0;
import p292Nj.AbstractC4044C;
import p292Nj.AbstractC4106i0;
import p292Nj.C4054H;
import p292Nj.C4063L0;
import p292Nj.ExecutorC4085X;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p436Uj.C6877d;
import p507Y9.C7958i;
import p615e5.C18238a;
import p625ei.InterfaceC18309d;
import p625ei.InterfaceC18310e;
import p634f5.C18406o;
import p653g5.C18670a;
import p666h5.AbstractC18874a;
import p679hi.InterfaceC18961a;
import p687i5.C19093a;
import p687i5.C19094b;
import p687i5.C19095c;
import p790o5.InterfaceC21050a;
import p790o5.InterfaceC21052c;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p812p5.C21517a;
import p812p5.InterfaceC21518b;
import p812p5.InterfaceC21519c;
import p812p5.InterfaceC21521e;
import p812p5.InterfaceC21522f;
import p826q5.C21853g;
import p840r.C22896c;
import p840r.ExecutorC22895b;
import vi.InterfaceC23815d;

/* JADX INFO: renamed from: androidx.room.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u0084\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u001c\b&\u0018\u0000 \u00ad\u00012\u00020\u0001:\n®\u0001¯\u0001°\u0001±\u0001²\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u0007\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0004*\u00020\u00012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0017¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u0007\u001a\u00028\u0000\"\b\b\u0000\u0010\u0004*\u00020\u00012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\tH\u0007¢\u0006\u0004\b\u0007\u0010\nJ#\u0010\u0010\u001a\u00020\r2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\t2\u0006\u0010\f\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0011H\u0017¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u0011H\u0000¢\u0006\u0004\b\u0016\u0010\u0017J1\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u001a\u0010\u001a\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0005\u0012\u0004\u0012\u00020\u00010\u0019H\u0017¢\u0006\u0004\b\u001d\u0010\u001eJ1\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u001a\u0010\u001a\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\t\u0012\u0004\u0012\u00020\u00010\u0019H\u0017¢\u0006\u0004\b\u001f\u0010\u001eJ\u0017\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u0011H\u0015¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0015¢\u0006\u0004\b%\u0010&J\u000f\u0010(\u001a\u00020'H$¢\u0006\u0004\b(\u0010)J\u000f\u0010+\u001a\u00020*H\u0007¢\u0006\u0004\b+\u0010,J\u000f\u0010.\u001a\u00020-H\u0007¢\u0006\u0004\b.\u0010/J\u000f\u00101\u001a\u00020-H\u0000¢\u0006\u0004\b0\u0010/J)\u00102\u001a\u001c\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u001b0\u0019H\u0015¢\u0006\u0004\b2\u00103J)\u00104\u001a\u001c\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t0\u001b0\u0019H\u0015¢\u0006\u0004\b4\u00103J\u001d\u00106\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u000505H\u0017¢\u0006\u0004\b6\u00107J\u001d\u00108\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\t05H\u0017¢\u0006\u0004\b8\u00107J\u000f\u00109\u001a\u00020\rH'¢\u0006\u0004\b9\u0010\u0003J+\u0010?\u001a\u00020\r2\u0006\u0010;\u001a\u00020:2\u0012\u0010>\u001a\n\u0012\u0006\b\u0001\u0012\u00020=0<\"\u00020=H\u0005¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020\rH\u0016¢\u0006\u0004\bA\u0010\u0003J\u000f\u0010B\u001a\u00020\rH\u0017¢\u0006\u0004\bB\u0010\u0003J\u000f\u0010C\u001a\u00020\rH\u0017¢\u0006\u0004\bC\u0010\u0003JB\u0010L\u001a\u00028\u0000\"\u0004\b\u0000\u0010D2\u0006\u0010E\u001a\u00020:2\"\u0010I\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020G\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000H\u0012\u0006\u0012\u0004\u0018\u00010\u00010FH\u0080@¢\u0006\u0004\bJ\u0010KJ\u000f\u0010O\u001a\u00020:H\u0000¢\u0006\u0004\bM\u0010NJ+\u0010P\u001a\u00020R2\u0006\u0010P\u001a\u00020=2\u0012\u0010Q\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0001\u0018\u00010<H\u0016¢\u0006\u0004\bP\u0010SJ#\u0010P\u001a\u00020R2\u0006\u0010P\u001a\u00020T2\n\b\u0002\u0010V\u001a\u0004\u0018\u00010UH\u0017¢\u0006\u0004\bP\u0010WJ\u0017\u0010Z\u001a\u00020Y2\u0006\u0010X\u001a\u00020=H\u0016¢\u0006\u0004\bZ\u0010[J\u000f\u0010\\\u001a\u00020\rH\u0017¢\u0006\u0004\b\\\u0010\u0003J\u000f\u0010]\u001a\u00020\rH\u0017¢\u0006\u0004\b]\u0010\u0003J\u000f\u0010^\u001a\u00020\rH\u0017¢\u0006\u0004\b^\u0010\u0003J\u0017\u0010a\u001a\u00020\r2\u0006\u0010`\u001a\u00020_H\u0016¢\u0006\u0004\ba\u0010bJ#\u0010a\u001a\u00028\u0000\"\u0004\b\u0000\u0010c2\f\u0010`\u001a\b\u0012\u0004\u0012\u00028\u00000dH\u0016¢\u0006\u0004\ba\u0010eJ\u0017\u0010h\u001a\u00020\r2\u0006\u0010g\u001a\u00020fH\u0015¢\u0006\u0004\bh\u0010iJ\u0017\u0010h\u001a\u00020\r2\u0006\u0010k\u001a\u00020jH\u0005¢\u0006\u0004\bh\u0010lJ\u000f\u0010m\u001a\u00020:H\u0016¢\u0006\u0004\bm\u0010NJ(\u0010o\u001a\u0004\u0018\u00018\u0000\"\n\b\u0000\u0010\u0004\u0018\u0001*\u00020!2\b\u0010n\u001a\u0004\u0018\u00010!H\u0082\b¢\u0006\u0004\bo\u0010pJ\u000f\u0010q\u001a\u00020\rH\u0002¢\u0006\u0004\bq\u0010\u0003J\u000f\u0010r\u001a\u00020\rH\u0002¢\u0006\u0004\br\u0010\u0003J\u000f\u0010s\u001a\u00020\rH\u0002¢\u0006\u0004\bs\u0010\u0003R\u001e\u0010t\u001a\u0004\u0018\u00010f8\u0004@\u0004X\u0085\u000e¢\u0006\f\n\u0004\bt\u0010u\u0012\u0004\bv\u0010\u0003R\u0016\u0010w\u001a\u00020*8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bw\u0010xR\u0016\u0010y\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\by\u0010zR\u0016\u0010|\u001a\u00020{8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b|\u0010}R\u0016\u0010~\u001a\u00020{8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b~\u0010}R\u0017\u0010\u007f\u001a\u00020\u00158\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R\u0019\u0010\u0081\u0001\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R \u0010\u0084\u0001\u001a\u00030\u0083\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u0084\u0001\u0010\u0085\u0001\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001R\u0019\u0010\u0088\u0001\u001a\u00020:8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0089\u0001R)\u0010\u008b\u0001\u001a\u000b\u0012\u0005\u0012\u00030\u008a\u0001\u0018\u00010\u001b8\u0004@\u0004X\u0085\u000e¢\u0006\u000f\n\u0006\b\u008b\u0001\u0010\u008c\u0001\u0012\u0005\b\u008d\u0001\u0010\u0003R\u001c\u0010\u008f\u0001\u001a\u0005\u0018\u00010\u008e\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R$\u0010\u0093\u0001\u001a\n\u0012\u0005\u0012\u00030\u0092\u00010\u0091\u00018G¢\u0006\u0010\n\u0006\b\u0093\u0001\u0010\u0094\u0001\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001R(\u0010\u0098\u0001\u001a\u0013\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t\u0012\u0004\u0012\u00020\u00010\u0097\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0099\u0001R(\u0010\u009a\u0001\u001a\u00020:8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b\u009a\u0001\u0010\u0089\u0001\u001a\u0005\b\u009b\u0001\u0010N\"\u0006\b\u009c\u0001\u0010\u009d\u0001R\u0017\u0010 \u0001\u001a\u00020{8VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001R\u0017\u0010¢\u0001\u001a\u00020{8VX\u0096\u0004¢\u0006\b\u001a\u0006\b¡\u0001\u0010\u009f\u0001R\u0016\u0010n\u001a\u00020!8VX\u0096\u0004¢\u0006\b\u001a\u0006\b£\u0001\u0010¤\u0001R\u0016\u0010¦\u0001\u001a\u00020'8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b¥\u0001\u0010)R0\u0010¨\u0001\u001a\u001c\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t0\u001b0\u00198@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b§\u0001\u00103R\u0016\u0010©\u0001\u001a\u00020:8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b©\u0001\u0010NR\u0013\u0010ª\u0001\u001a\u00020:8G¢\u0006\u0007\u001a\u0005\bª\u0001\u0010NR\u0016\u0010¬\u0001\u001a\u00020:8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b«\u0001\u0010N¨\u0006³\u0001"}, m26487d2 = {"Landroidx/room/w;", "", "<init>", "()V", "T", "Ljava/lang/Class;", "klass", "getTypeConverter", "(Ljava/lang/Class;)Ljava/lang/Object;", "Lvi/d;", "(Lvi/d;)Ljava/lang/Object;", "kclass", "converter", "", "addTypeConverter$room_runtime_release", "(Lvi/d;Ljava/lang/Object;)V", "addTypeConverter", "Landroidx/room/c;", "configuration", "init", "(Landroidx/room/c;)V", "Landroidx/room/u;", "createConnectionManager$room_runtime_release", "(Landroidx/room/c;)Landroidx/room/u;", "createConnectionManager", "", "autoMigrationSpecs", "", "Lh5/a;", "getAutoMigrations", "(Ljava/util/Map;)Ljava/util/List;", "createAutoMigrations", "config", "Lp5/c;", "createOpenHelper", "(Landroidx/room/c;)Lp5/c;", "Landroidx/room/y;", "createOpenDelegate", "()Landroidx/room/y;", "Landroidx/room/j;", "createInvalidationTracker", "()Landroidx/room/j;", "LNj/G;", "getCoroutineScope", "()LNj/G;", "Lei/e;", "getQueryContext", "()Lei/e;", "getTransactionContext$room_runtime_release", "getTransactionContext", "getRequiredTypeConverters", "()Ljava/util/Map;", "getRequiredTypeConverterClasses", "", "getRequiredAutoMigrationSpecs", "()Ljava/util/Set;", "getRequiredAutoMigrationSpecClasses", "clearAllTables", "", "hasForeignKeys", "", "", "tableNames", "performClear", "(Z[Ljava/lang/String;)V", "close", "assertNotMainThread", "assertNotSuspendingTransaction", "R", "isReadOnly", "Lkotlin/Function2;", "Landroidx/room/G;", "Lkotlin/coroutines/Continuation;", "block", "useConnection$room_runtime_release", "(ZLoi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "useConnection", "inCompatibilityMode$room_runtime_release", "()Z", "inCompatibilityMode", "query", "args", "Landroid/database/Cursor;", "(Ljava/lang/String;[Ljava/lang/Object;)Landroid/database/Cursor;", "Lp5/e;", "Landroid/os/CancellationSignal;", "signal", "(Lp5/e;Landroid/os/CancellationSignal;)Landroid/database/Cursor;", "sql", "Lp5/f;", "compileStatement", "(Ljava/lang/String;)Lp5/f;", "beginTransaction", "endTransaction", "setTransactionSuccessful", "Ljava/lang/Runnable;", TtmlNode.TAG_BODY, "runInTransaction", "(Ljava/lang/Runnable;)V", "V", "Ljava/util/concurrent/Callable;", "(Ljava/util/concurrent/Callable;)Ljava/lang/Object;", "Lp5/b;", "db", "internalInitInvalidationTracker", "(Lp5/b;)V", "Lo5/a;", "connection", "(Lo5/a;)V", "inTransaction", "openHelper", "unwrapOpenHelper", "(Lp5/c;)Lp5/c;", "onClosed", "internalBeginTransaction", "internalEndTransaction", "mDatabase", "Lp5/b;", "getMDatabase$annotations", "coroutineScope", "LNj/G;", "transactionContext", "Lei/e;", "Ljava/util/concurrent/Executor;", "internalQueryExecutor", "Ljava/util/concurrent/Executor;", "internalTransactionExecutor", "connectionManager", "Landroidx/room/u;", "internalTracker", "Landroidx/room/j;", "Le5/a;", "closeBarrier", "Le5/a;", "getCloseBarrier$room_runtime_release", "()Le5/a;", "allowMainThreadQueries", "Z", "Landroidx/room/w$b;", "mCallbacks", "Ljava/util/List;", "getMCallbacks$annotations", "Li5/a;", "autoCloser", "Li5/a;", "Ljava/lang/ThreadLocal;", "", "suspendingTransactionId", "Ljava/lang/ThreadLocal;", "getSuspendingTransactionId", "()Ljava/lang/ThreadLocal;", "", "typeConverters", "Ljava/util/Map;", "useTempTrackingTable", "getUseTempTrackingTable$room_runtime_release", "setUseTempTrackingTable$room_runtime_release", "(Z)V", "getQueryExecutor", "()Ljava/util/concurrent/Executor;", "queryExecutor", "getTransactionExecutor", "transactionExecutor", "getOpenHelper", "()Lp5/c;", "getInvalidationTracker", "invalidationTracker", "getRequiredTypeConverterClassesMap$room_runtime_release", "requiredTypeConverterClassesMap", "isOpen", "isOpenInternal", "isMainThread$room_runtime_release", "isMainThread", "Companion", "d", CarrierLinkQueryParameters.ADAM_ID, "e", "b", "c", "room-runtime_release"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
public abstract class AbstractC9504w {
    public static final int MAX_BIND_PARAMETER_CNT = 999;
    private boolean allowMainThreadQueries;
    private C19093a autoCloser;
    private C9502u connectionManager;
    private InterfaceC4052G coroutineScope;
    private Executor internalQueryExecutor;
    private C9491j internalTracker;
    private Executor internalTransactionExecutor;
    protected List<? extends b> mCallbacks;
    protected volatile InterfaceC21518b mDatabase;
    private InterfaceC18310e transactionContext;
    private final C18238a closeBarrier = new C18238a(new f(0, this, AbstractC9504w.class, "onClosed", "onClosed()V", 0));
    private final ThreadLocal<Integer> suspendingTransactionId = new ThreadLocal<>();
    private final Map<InterfaceC23815d<?>, Object> typeConverters = new LinkedHashMap();
    private boolean useTempTrackingTable = true;

    /* JADX INFO: renamed from: androidx.room.w$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a<T extends AbstractC9504w> {

        /* JADX INFO: renamed from: a */
        public final InterfaceC23815d<T> f34326a;

        /* JADX INFO: renamed from: b */
        public final Context f34327b;

        /* JADX INFO: renamed from: c */
        public final String f34328c;

        /* JADX INFO: renamed from: d */
        public final ArrayList f34329d;

        /* JADX INFO: renamed from: e */
        public final ArrayList f34330e;

        /* JADX INFO: renamed from: f */
        public Executor f34331f;

        /* JADX INFO: renamed from: g */
        public Executor f34332g;

        /* JADX INFO: renamed from: h */
        public C2600M0 f34333h;

        /* JADX INFO: renamed from: i */
        public boolean f34334i;

        /* JADX INFO: renamed from: j */
        public final d f34335j;

        /* JADX INFO: renamed from: k */
        public final long f34336k;

        /* JADX INFO: renamed from: l */
        public final e f34337l;

        /* JADX INFO: renamed from: m */
        public final LinkedHashSet f34338m;

        /* JADX INFO: renamed from: n */
        public final LinkedHashSet f34339n;

        /* JADX INFO: renamed from: o */
        public final ArrayList f34340o;

        /* JADX INFO: renamed from: p */
        public boolean f34341p;

        /* JADX INFO: renamed from: q */
        public boolean f34342q;

        /* JADX INFO: renamed from: r */
        public boolean f34343r;

        /* JADX INFO: renamed from: s */
        public final boolean f34344s;

        public a(Context context, Class<T> cls, String str) {
            C19981l.m26525g(context, "context");
            this.f34329d = new ArrayList();
            this.f34330e = new ArrayList();
            this.f34335j = d.AUTOMATIC;
            this.f34336k = -1L;
            this.f34337l = new e();
            this.f34338m = new LinkedHashSet();
            this.f34339n = new LinkedHashSet();
            this.f34340o = new ArrayList();
            this.f34341p = true;
            this.f34344s = true;
            this.f34326a = C20883a.m27454k(cls);
            this.f34327b = context;
            this.f34328c = str;
        }

        /* JADX INFO: renamed from: a */
        public final void m13864a(AbstractC18874a... abstractC18874aArr) {
            for (AbstractC18874a abstractC18874a : abstractC18874aArr) {
                LinkedHashSet linkedHashSet = this.f34339n;
                linkedHashSet.add(Integer.valueOf(abstractC18874a.f60615a));
                linkedHashSet.add(Integer.valueOf(abstractC18874a.f60616b));
            }
            AbstractC18874a[] migrations = (AbstractC18874a[]) Arrays.copyOf(abstractC18874aArr, abstractC18874aArr.length);
            e eVar = this.f34337l;
            eVar.getClass();
            C19981l.m26525g(migrations, "migrations");
            for (AbstractC18874a abstractC18874a2 : migrations) {
                eVar.m13866a(abstractC18874a2);
            }
        }

        /* JADX INFO: renamed from: b */
        public final T m13865b() {
            String name;
            String str;
            Executor executor = this.f34331f;
            if (executor == null && this.f34332g == null) {
                ExecutorC22895b executorC22895b = C22896c.f76369e;
                this.f34332g = executorC22895b;
                this.f34331f = executorC22895b;
            } else if (executor != null && this.f34332g == null) {
                this.f34332g = executor;
            } else if (executor == null) {
                this.f34331f = this.f34332g;
            }
            LinkedHashSet migrationStartAndEndVersions = this.f34339n;
            LinkedHashSet migrationsNotRequiredFrom = this.f34338m;
            C19981l.m26525g(migrationStartAndEndVersions, "migrationStartAndEndVersions");
            C19981l.m26525g(migrationsNotRequiredFrom, "migrationsNotRequiredFrom");
            if (!migrationStartAndEndVersions.isEmpty()) {
                Iterator it = migrationStartAndEndVersions.iterator();
                while (it.hasNext()) {
                    int iIntValue = ((Number) it.next()).intValue();
                    if (migrationsNotRequiredFrom.contains(Integer.valueOf(iIntValue))) {
                        throw new IllegalArgumentException(C1357c.m2282a(iIntValue, "Inconsistency detected. A Migration was supplied to addMigration() that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(). Start version is: ").toString());
                    }
                }
            }
            InterfaceC21519c.c c21853g = this.f34333h;
            if (c21853g == null) {
                c21853g = new C21853g();
            }
            InterfaceC21519c.c cVar = c21853g;
            if (this.f34336k > 0) {
                if (this.f34328c != null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                throw new IllegalArgumentException("Cannot create auto-closing database for an in-memory database.");
            }
            ArrayList arrayList = this.f34329d;
            boolean z10 = this.f34334i;
            d dVar = this.f34335j;
            dVar.getClass();
            Context context = this.f34327b;
            C19981l.m26525g(context, "context");
            if (dVar == d.AUTOMATIC) {
                Object systemService = context.getSystemService("activity");
                ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
                dVar = (activityManager == null || activityManager.isLowRamDevice()) ? d.TRUNCATE : d.WRITE_AHEAD_LOGGING;
            }
            Executor executor2 = this.f34331f;
            if (executor2 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            Executor executor3 = this.f34332g;
            if (executor3 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            C9484c c9484c = new C9484c(context, this.f34328c, cVar, this.f34337l, arrayList, z10, dVar, executor2, executor3, null, this.f34341p, this.f34342q, migrationsNotRequiredFrom, null, null, null, this.f34330e, this.f34340o, this.f34343r, null, null);
            c9484c.f34260v = this.f34344s;
            Class clsM27451h = C20883a.m27451h(this.f34326a);
            Package r10 = clsM27451h.getPackage();
            if (r10 == null || (name = r10.getName()) == null) {
                name = "";
            }
            String canonicalName = clsM27451h.getCanonicalName();
            C19981l.m26522d(canonicalName);
            if (name.length() != 0) {
                canonicalName = canonicalName.substring(name.length() + 1);
                C19981l.m26524f(canonicalName, "substring(...)");
            }
            String strConcat = C1732w.m2971C(canonicalName, '.', '_').concat("_Impl");
            try {
                if (name.length() == 0) {
                    str = strConcat;
                } else {
                    str = name + '.' + strConcat;
                }
                Class<?> cls = Class.forName(str, true, clsM27451h.getClassLoader());
                C19981l.m26523e(cls, "null cannot be cast to non-null type java.lang.Class<T of androidx.room.util.KClassUtil.findAndInstantiateDatabaseImpl>");
                T t9 = (T) cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                t9.init(c9484c);
                return t9;
            } catch (ClassNotFoundException e10) {
                throw new RuntimeException("Cannot find implementation for " + clsM27451h.getCanonicalName() + ". " + strConcat + " does not exist. Is Room annotation processor correctly configured?", e10);
            } catch (IllegalAccessException e11) {
                throw new RuntimeException(C1787a.m3018d(clsM27451h, new StringBuilder("Cannot access the constructor ")), e11);
            } catch (InstantiationException e12) {
                throw new RuntimeException(C1787a.m3018d(clsM27451h, new StringBuilder("Failed to create an instance of ")), e12);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.room.w$b */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b {
        /* JADX INFO: renamed from: a */
        public void mo5955a(InterfaceC21518b db2) {
            C19981l.m26525g(db2, "db");
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: androidx.room.w$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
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
            $ENTRIES = C17167h0.m21477e(dVarArr);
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

    /* JADX INFO: renamed from: androidx.room.w$e */
    /* JADX INFO: compiled from: MusicApp */
    public static class e {

        /* JADX INFO: renamed from: a */
        public final LinkedHashMap f34345a = new LinkedHashMap();

        /* JADX INFO: renamed from: a */
        public final void m13866a(AbstractC18874a migration) {
            C19981l.m26525g(migration, "migration");
            LinkedHashMap linkedHashMap = this.f34345a;
            Integer numValueOf = Integer.valueOf(migration.f60615a);
            Object treeMap = linkedHashMap.get(numValueOf);
            if (treeMap == null) {
                treeMap = new TreeMap();
                linkedHashMap.put(numValueOf, treeMap);
            }
            TreeMap treeMap2 = (TreeMap) treeMap;
            int i10 = migration.f60616b;
            if (treeMap2.containsKey(Integer.valueOf(i10))) {
                Objects.toString(treeMap2.get(Integer.valueOf(i10)));
                migration.toString();
            }
            treeMap2.put(Integer.valueOf(i10), migration);
        }
    }

    /* JADX INFO: renamed from: androidx.room.w$f */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class f extends C19980k implements InterfaceC21222a<Unit> {
        @Override // p803oi.InterfaceC21222a
        public final Unit invoke() throws Exception {
            ((AbstractC9504w) this.receiver).onClosed();
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: androidx.room.w$g */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.room.RoomDatabase$performClear$1", m24904f = "RoomDatabase.android.kt", m24905l = {502}, m24906m = "invokeSuspend")
    public static final class g extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f34346a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ boolean f34348c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String[] f34349d;

        /* JADX INFO: renamed from: androidx.room.w$g$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "androidx.room.RoomDatabase$performClear$1$1", m24904f = "RoomDatabase.android.kt", m24905l = {503, 504, 506, 512, CFTypes.kCFStringEncodingISOLatin1, 514}, m24906m = "invokeSuspend")
        public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC9464G, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a */
            public int f34350a;

            /* JADX INFO: renamed from: b */
            public /* synthetic */ Object f34351b;

            /* JADX INFO: renamed from: c */
            public final /* synthetic */ AbstractC9504w f34352c;

            /* JADX INFO: renamed from: d */
            public final /* synthetic */ boolean f34353d;

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String[] f34354e;

            /* JADX INFO: renamed from: androidx.room.w$g$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @InterfaceC18777e(m24903c = "androidx.room.RoomDatabase$performClear$1$1$1", m24904f = "RoomDatabase.android.kt", m24905l = {508, 510}, m24906m = "invokeSuspend")
            public static final class C26113a extends AbstractC18781i implements InterfaceC21237p<InterfaceC9463F<Unit>, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: a */
                public String[] f34355a;

                /* JADX INFO: renamed from: b */
                public int f34356b;

                /* JADX INFO: renamed from: c */
                public int f34357c;

                /* JADX INFO: renamed from: d */
                public int f34358d;

                /* JADX INFO: renamed from: e */
                public /* synthetic */ Object f34359e;

                /* JADX INFO: renamed from: f */
                public final /* synthetic */ boolean f34360f;

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ String[] f34361g;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C26113a(boolean z10, String[] strArr, Continuation<? super C26113a> continuation) {
                    super(2, continuation);
                    this.f34360f = z10;
                    this.f34361g = strArr;
                }

                @Override // gi.AbstractC18773a
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C26113a c26113a = new C26113a(this.f34360f, this.f34361g, continuation);
                    c26113a.f34359e = obj;
                    return c26113a;
                }

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(InterfaceC9463F<Unit> interfaceC9463F, Continuation<? super Unit> continuation) {
                    return ((C26113a) create(interfaceC9463F, continuation)).invokeSuspend(Unit.f64582a);
                }

                /* JADX WARN: Code duplicated, block: B:17:0x004d  */
                /* JADX WARN: Code duplicated, block: B:21:0x006a  */
                /* JADX WARN: Code restructure failed: missing block: B:13:0x0040, code lost:
                
                    if (androidx.room.C9465H.m13815a(r1, "PRAGMA defer_foreign_keys = TRUE", r9) == r0) goto L19;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:18:0x0065, code lost:
                
                    if (androidx.room.C9465H.m13815a(r6, r10, r9) == r0) goto L19;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:19:0x0067, code lost:
                
                    return r0;
                 */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0065 -> B:20:0x0068). Please report as a decompilation issue!!! */
                @Override // gi.AbstractC18773a
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invokeSuspend(Object obj) {
                    InterfaceC9463F interfaceC9463F;
                    InterfaceC9463F interfaceC9463F2;
                    int length;
                    int i10;
                    String[] strArr;
                    EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                    int i11 = this.f34358d;
                    if (i11 != 0) {
                        if (i11 == 1) {
                            interfaceC9463F = (InterfaceC9463F) this.f34359e;
                            C8541r.m11034b(obj);
                        } else {
                            if (i11 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            length = this.f34357c;
                            i10 = this.f34356b;
                            strArr = this.f34355a;
                            interfaceC9463F2 = (InterfaceC9463F) this.f34359e;
                            C8541r.m11034b(obj);
                        }
                        i10++;
                        if (i10 < length) {
                            return Unit.f64582a;
                        }
                        String strM3878c = C2462J.m3878c('`', "DELETE FROM `", strArr[i10]);
                        this.f34359e = interfaceC9463F2;
                        this.f34355a = strArr;
                        this.f34356b = i10;
                        this.f34357c = length;
                        this.f34358d = 2;
                    } else {
                        C8541r.m11034b(obj);
                        interfaceC9463F = (InterfaceC9463F) this.f34359e;
                        if (this.f34360f) {
                            this.f34359e = interfaceC9463F;
                            this.f34358d = 1;
                        }
                    }
                    String[] strArr2 = this.f34361g;
                    interfaceC9463F2 = interfaceC9463F;
                    length = strArr2.length;
                    i10 = 0;
                    strArr = strArr2;
                    if (i10 < length) {
                        return Unit.f64582a;
                    }
                    String strM3878c2 = C2462J.m3878c('`', "DELETE FROM `", strArr[i10]);
                    this.f34359e = interfaceC9463F2;
                    this.f34355a = strArr;
                    this.f34356b = i10;
                    this.f34357c = length;
                    this.f34358d = 2;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AbstractC9504w abstractC9504w, boolean z10, String[] strArr, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f34352c = abstractC9504w;
                this.f34353d = z10;
                this.f34354e = strArr;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f34352c, this.f34353d, this.f34354e, continuation);
                aVar.f34351b = obj;
                return aVar;
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC9464G interfaceC9464G, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC9464G, continuation)).invokeSuspend(Unit.f64582a);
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
            
                if (androidx.room.C9465H.m13815a(r1, "VACUUM", r8) == r0) goto L34;
             */
            @Override // gi.AbstractC18773a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                InterfaceC9464G interfaceC9464G;
                C9491j invalidationTracker;
                InterfaceC9464G.a aVar;
                C26113a c26113a;
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f34350a;
                AbstractC9504w abstractC9504w = this.f34352c;
                switch (i10) {
                    case 0:
                        C8541r.m11034b(obj);
                        InterfaceC9464G interfaceC9464G2 = (InterfaceC9464G) this.f34351b;
                        this.f34351b = interfaceC9464G2;
                        this.f34350a = 1;
                        Object objMo13814b = interfaceC9464G2.mo13814b(this);
                        if (objMo13814b != enumC18475a) {
                            interfaceC9464G = interfaceC9464G2;
                            obj = objMo13814b;
                            if (((Boolean) obj).booleanValue()) {
                                aVar = InterfaceC9464G.a.IMMEDIATE;
                                c26113a = new C26113a(this.f34353d, this.f34354e, null);
                                this.f34351b = interfaceC9464G;
                                this.f34350a = 3;
                                if (interfaceC9464G.mo13813a(aVar, c26113a, this) != enumC18475a) {
                                    this.f34351b = interfaceC9464G;
                                    this.f34350a = 4;
                                    obj = interfaceC9464G.mo13814b(this);
                                    if (obj != enumC18475a) {
                                        if (!((Boolean) obj).booleanValue()) {
                                            this.f34351b = interfaceC9464G;
                                            this.f34350a = 5;
                                            if (C9465H.m13815a(interfaceC9464G, "PRAGMA wal_checkpoint(FULL)", this) != enumC18475a) {
                                                this.f34351b = null;
                                                this.f34350a = 6;
                                            }
                                            break;
                                        }
                                        return Unit.f64582a;
                                    }
                                }
                            } else {
                                invalidationTracker = abstractC9504w.getInvalidationTracker();
                                this.f34351b = interfaceC9464G;
                                this.f34350a = 2;
                                if (invalidationTracker.m13853c(this) != enumC18475a) {
                                    aVar = InterfaceC9464G.a.IMMEDIATE;
                                    c26113a = new C26113a(this.f34353d, this.f34354e, null);
                                    this.f34351b = interfaceC9464G;
                                    this.f34350a = 3;
                                    if (interfaceC9464G.mo13813a(aVar, c26113a, this) != enumC18475a) {
                                        this.f34351b = interfaceC9464G;
                                        this.f34350a = 4;
                                        obj = interfaceC9464G.mo13814b(this);
                                        if (obj != enumC18475a) {
                                            if (!((Boolean) obj).booleanValue()) {
                                                this.f34351b = interfaceC9464G;
                                                this.f34350a = 5;
                                                if (C9465H.m13815a(interfaceC9464G, "PRAGMA wal_checkpoint(FULL)", this) != enumC18475a) {
                                                    this.f34351b = null;
                                                    this.f34350a = 6;
                                                }
                                                break;
                                            }
                                            return Unit.f64582a;
                                        }
                                    }
                                }
                            }
                        }
                        return enumC18475a;
                    case 1:
                        interfaceC9464G = (InterfaceC9464G) this.f34351b;
                        C8541r.m11034b(obj);
                        if (((Boolean) obj).booleanValue()) {
                            invalidationTracker = abstractC9504w.getInvalidationTracker();
                            this.f34351b = interfaceC9464G;
                            this.f34350a = 2;
                            if (invalidationTracker.m13853c(this) != enumC18475a) {
                                aVar = InterfaceC9464G.a.IMMEDIATE;
                                c26113a = new C26113a(this.f34353d, this.f34354e, null);
                                this.f34351b = interfaceC9464G;
                                this.f34350a = 3;
                                if (interfaceC9464G.mo13813a(aVar, c26113a, this) != enumC18475a) {
                                    this.f34351b = interfaceC9464G;
                                    this.f34350a = 4;
                                    obj = interfaceC9464G.mo13814b(this);
                                    if (obj != enumC18475a) {
                                        if (!((Boolean) obj).booleanValue()) {
                                            this.f34351b = interfaceC9464G;
                                            this.f34350a = 5;
                                            if (C9465H.m13815a(interfaceC9464G, "PRAGMA wal_checkpoint(FULL)", this) != enumC18475a) {
                                                this.f34351b = null;
                                                this.f34350a = 6;
                                            }
                                            break;
                                        }
                                        return Unit.f64582a;
                                    }
                                }
                            }
                        } else {
                            aVar = InterfaceC9464G.a.IMMEDIATE;
                            c26113a = new C26113a(this.f34353d, this.f34354e, null);
                            this.f34351b = interfaceC9464G;
                            this.f34350a = 3;
                            if (interfaceC9464G.mo13813a(aVar, c26113a, this) != enumC18475a) {
                                this.f34351b = interfaceC9464G;
                                this.f34350a = 4;
                                obj = interfaceC9464G.mo13814b(this);
                                if (obj != enumC18475a) {
                                    if (!((Boolean) obj).booleanValue()) {
                                        this.f34351b = interfaceC9464G;
                                        this.f34350a = 5;
                                        if (C9465H.m13815a(interfaceC9464G, "PRAGMA wal_checkpoint(FULL)", this) != enumC18475a) {
                                            this.f34351b = null;
                                            this.f34350a = 6;
                                        }
                                        break;
                                    }
                                    return Unit.f64582a;
                                }
                            }
                        }
                        return enumC18475a;
                    case 2:
                        interfaceC9464G = (InterfaceC9464G) this.f34351b;
                        C8541r.m11034b(obj);
                        aVar = InterfaceC9464G.a.IMMEDIATE;
                        c26113a = new C26113a(this.f34353d, this.f34354e, null);
                        this.f34351b = interfaceC9464G;
                        this.f34350a = 3;
                        if (interfaceC9464G.mo13813a(aVar, c26113a, this) != enumC18475a) {
                            this.f34351b = interfaceC9464G;
                            this.f34350a = 4;
                            obj = interfaceC9464G.mo13814b(this);
                            if (obj != enumC18475a) {
                                if (!((Boolean) obj).booleanValue()) {
                                    this.f34351b = interfaceC9464G;
                                    this.f34350a = 5;
                                    if (C9465H.m13815a(interfaceC9464G, "PRAGMA wal_checkpoint(FULL)", this) != enumC18475a) {
                                        this.f34351b = null;
                                        this.f34350a = 6;
                                    }
                                    break;
                                }
                                return Unit.f64582a;
                            }
                        }
                        return enumC18475a;
                    case 3:
                        interfaceC9464G = (InterfaceC9464G) this.f34351b;
                        C8541r.m11034b(obj);
                        this.f34351b = interfaceC9464G;
                        this.f34350a = 4;
                        obj = interfaceC9464G.mo13814b(this);
                        if (obj != enumC18475a) {
                            if (!((Boolean) obj).booleanValue()) {
                                this.f34351b = interfaceC9464G;
                                this.f34350a = 5;
                                if (C9465H.m13815a(interfaceC9464G, "PRAGMA wal_checkpoint(FULL)", this) != enumC18475a) {
                                    this.f34351b = null;
                                    this.f34350a = 6;
                                }
                                break;
                            }
                            return Unit.f64582a;
                        }
                        return enumC18475a;
                    case 4:
                        interfaceC9464G = (InterfaceC9464G) this.f34351b;
                        C8541r.m11034b(obj);
                        if (!((Boolean) obj).booleanValue()) {
                            this.f34351b = interfaceC9464G;
                            this.f34350a = 5;
                            if (C9465H.m13815a(interfaceC9464G, "PRAGMA wal_checkpoint(FULL)", this) != enumC18475a) {
                                this.f34351b = null;
                                this.f34350a = 6;
                                break;
                            }
                            return enumC18475a;
                        }
                        return Unit.f64582a;
                    case 5:
                        interfaceC9464G = (InterfaceC9464G) this.f34351b;
                        C8541r.m11034b(obj);
                        this.f34351b = null;
                        this.f34350a = 6;
                        break;
                    case 6:
                        C8541r.m11034b(obj);
                        C9491j invalidationTracker2 = abstractC9504w.getInvalidationTracker();
                        invalidationTracker2.f34268c.m13820e(invalidationTracker2.f34271f, invalidationTracker2.f34272g);
                        return Unit.f64582a;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(boolean z10, String[] strArr, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f34348c = z10;
            this.f34349d = strArr;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AbstractC9504w.this.new g(this.f34348c, this.f34349d, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((g) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f34346a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                AbstractC9504w abstractC9504w = AbstractC9504w.this;
                C9502u c9502u = abstractC9504w.connectionManager;
                if (c9502u == null) {
                    C19981l.m26531m("connectionManager");
                    throw null;
                }
                a aVar = new a(abstractC9504w, this.f34348c, this.f34349d, null);
                this.f34346a = 1;
                if (c9502u.f34322f.mo24556F0(false, aVar, this) == enumC18475a) {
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

    private static final Unit beginTransaction$lambda$8(AbstractC9504w abstractC9504w, InterfaceC21518b it) {
        C19981l.m26525g(it, "it");
        abstractC9504w.internalBeginTransaction();
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC21519c createConnectionManager$lambda$1(AbstractC9504w abstractC9504w, C9484c config) {
        C19981l.m26525g(config, "config");
        return abstractC9504w.createOpenHelper(config);
    }

    private static final Unit endTransaction$lambda$9(AbstractC9504w abstractC9504w, InterfaceC21518b it) {
        C19981l.m26525g(it, "it");
        abstractC9504w.internalEndTransaction();
        return Unit.f64582a;
    }

    private final void internalBeginTransaction() {
        assertNotMainThread();
        InterfaceC21518b writableDatabase = getOpenHelper().getWritableDatabase();
        if (!writableDatabase.mo28209C0()) {
            C9491j invalidationTracker = getInvalidationTracker();
            invalidationTracker.getClass();
            C18406o.m24568a(new C9494m(invalidationTracker, null));
        }
        if (writableDatabase.mo28211E0()) {
            writableDatabase.mo28215M();
        } else {
            writableDatabase.mo28210D();
        }
    }

    private final void internalEndTransaction() {
        getOpenHelper().getWritableDatabase().mo28217Q();
        if (inTransaction()) {
            return;
        }
        C9491j invalidationTracker = getInvalidationTracker();
        invalidationTracker.f34268c.m13820e(invalidationTracker.f34271f, invalidationTracker.f34272g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onClosed() throws Exception {
        InterfaceC4052G interfaceC4052G = this.coroutineScope;
        if (interfaceC4052G == null) {
            C19981l.m26531m("coroutineScope");
            throw null;
        }
        C4054H.m6145d(interfaceC4052G, null);
        C9496o c9496o = getInvalidationTracker().f34274i;
        if (c9496o != null && c9496o.f34294e.compareAndSet(false, true)) {
            c9496o.f34291b.m13852b(c9496o.f34298i);
            try {
                InterfaceC9489h interfaceC9489h = c9496o.f34296g;
                if (interfaceC9489h != null) {
                    interfaceC9489h.mo13825H3(c9496o.f34299j, c9496o.f34295f);
                }
            } catch (RemoteException unused) {
            }
            c9496o.f34292c.unbindService(c9496o.f34300k);
        }
        C9502u c9502u = this.connectionManager;
        if (c9502u != null) {
            c9502u.f34322f.close();
        } else {
            C19981l.m26531m("connectionManager");
            throw null;
        }
    }

    public static /* synthetic */ Cursor query$default(AbstractC9504w abstractC9504w, InterfaceC21521e interfaceC21521e, CancellationSignal cancellationSignal, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: query");
        }
        if ((i10 & 2) != 0) {
            cancellationSignal = null;
        }
        return abstractC9504w.query(interfaceC21521e, cancellationSignal);
    }

    private final <T extends InterfaceC21519c> T unwrapOpenHelper(InterfaceC21519c openHelper) {
        if (openHelper == null) {
            return null;
        }
        C19981l.m26530l();
        throw null;
    }

    public final void addTypeConverter$room_runtime_release(InterfaceC23815d<?> kclass, Object converter) {
        C19981l.m26525g(kclass, "kclass");
        C19981l.m26525g(converter, "converter");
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

    @InterfaceC8527d
    public void beginTransaction() {
        assertNotMainThread();
        internalBeginTransaction();
    }

    public abstract void clearAllTables();

    public void close() throws Exception {
        C18238a c18238a = this.closeBarrier;
        synchronized (c18238a) {
            if (c18238a.f58630c.compareAndSet(false, true)) {
                Unit unit = Unit.f64582a;
                while (c18238a.f58629b.get() != 0) {
                }
                c18238a.f58628a.invoke();
            }
        }
    }

    public InterfaceC21522f compileStatement(String sql) {
        C19981l.m26525g(sql, "sql");
        assertNotMainThread();
        assertNotSuspendingTransaction();
        return getOpenHelper().getWritableDatabase().mo28218g0(sql);
    }

    public List<AbstractC18874a> createAutoMigrations(Map<InterfaceC23815d<Object>, Object> autoMigrationSpecs) {
        C19981l.m26525g(autoMigrationSpecs, "autoMigrationSpecs");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C10055G.m14317n(autoMigrationSpecs.size()));
        Iterator<T> it = autoMigrationSpecs.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(C20883a.m27451h((InterfaceC23815d) entry.getKey()), entry.getValue());
        }
        return getAutoMigrations(linkedHashMap);
    }

    public final C9502u createConnectionManager$room_runtime_release(C9484c configuration) {
        AbstractC9505x abstractC9505x;
        C19981l.m26525g(configuration, "configuration");
        try {
            InterfaceC9506y interfaceC9506yCreateOpenDelegate = createOpenDelegate();
            C19981l.m26523e(interfaceC9506yCreateOpenDelegate, "null cannot be cast to non-null type androidx.room.RoomOpenDelegate");
            abstractC9505x = (AbstractC9505x) interfaceC9506yCreateOpenDelegate;
        } catch (C8538o unused) {
            abstractC9505x = null;
        }
        return abstractC9505x == null ? new C9502u(configuration, new C7958i(this, 1)) : new C9502u(configuration, abstractC9505x);
    }

    public abstract C9491j createInvalidationTracker();

    public InterfaceC9506y createOpenDelegate() {
        throw new C8538o();
    }

    @InterfaceC8527d
    public InterfaceC21519c createOpenHelper(C9484c config) {
        C19981l.m26525g(config, "config");
        throw new C8538o();
    }

    @InterfaceC8527d
    public void endTransaction() {
        internalEndTransaction();
    }

    @InterfaceC8527d
    public List<AbstractC18874a> getAutoMigrations(Map<Class<Object>, Object> autoMigrationSpecs) {
        C19981l.m26525g(autoMigrationSpecs, "autoMigrationSpecs");
        return C10085x.f36819a;
    }

    /* JADX INFO: renamed from: getCloseBarrier$room_runtime_release, reason: from getter */
    public final C18238a getCloseBarrier() {
        return this.closeBarrier;
    }

    public final InterfaceC4052G getCoroutineScope() {
        InterfaceC4052G interfaceC4052G = this.coroutineScope;
        if (interfaceC4052G != null) {
            return interfaceC4052G;
        }
        C19981l.m26531m("coroutineScope");
        throw null;
    }

    public C9491j getInvalidationTracker() {
        C9491j c9491j = this.internalTracker;
        if (c9491j != null) {
            return c9491j;
        }
        C19981l.m26531m("internalTracker");
        throw null;
    }

    public InterfaceC21519c getOpenHelper() {
        C9502u c9502u = this.connectionManager;
        if (c9502u == null) {
            C19981l.m26531m("connectionManager");
            throw null;
        }
        InterfaceC21519c interfaceC21519cM13858j = c9502u.m13858j();
        if (interfaceC21519cM13858j != null) {
            return interfaceC21519cM13858j;
        }
        throw new IllegalStateException("Cannot return a SupportSQLiteOpenHelper since no SupportSQLiteOpenHelper.Factory was configured with Room.");
    }

    public final InterfaceC18310e getQueryContext() {
        InterfaceC4052G interfaceC4052G = this.coroutineScope;
        if (interfaceC4052G != null) {
            return interfaceC4052G.getCoroutineContext();
        }
        C19981l.m26531m("coroutineScope");
        throw null;
    }

    public Executor getQueryExecutor() {
        Executor executor = this.internalQueryExecutor;
        if (executor != null) {
            return executor;
        }
        C19981l.m26531m("internalQueryExecutor");
        throw null;
    }

    public Set<InterfaceC23815d<Object>> getRequiredAutoMigrationSpecClasses() {
        Set<Class<Object>> requiredAutoMigrationSpecs = getRequiredAutoMigrationSpecs();
        ArrayList arrayList = new ArrayList(C10077p.m14397A(requiredAutoMigrationSpecs, 10));
        Iterator<T> it = requiredAutoMigrationSpecs.iterator();
        while (it.hasNext()) {
            arrayList.add(C20883a.m27454k((Class) it.next()));
        }
        return C10083v.m14433R0(arrayList);
    }

    @InterfaceC8527d
    public Set<Class<Object>> getRequiredAutoMigrationSpecs() {
        return C10087z.f36821a;
    }

    public Map<InterfaceC23815d<?>, List<InterfaceC23815d<?>>> getRequiredTypeConverterClasses() {
        Set<Map.Entry<Class<?>, List<Class<?>>>> setEntrySet = getRequiredTypeConverters().entrySet();
        int iM14317n = C10055G.m14317n(C10077p.m14397A(setEntrySet, 10));
        if (iM14317n < 16) {
            iM14317n = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iM14317n);
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Class cls = (Class) entry.getKey();
            List list = (List) entry.getValue();
            InterfaceC23815d interfaceC23815dM27454k = C20883a.m27454k(cls);
            List list2 = list;
            ArrayList arrayList = new ArrayList(C10077p.m14397A(list2, 10));
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList.add(C20883a.m27454k((Class) it2.next()));
            }
            Pair pair = new Pair(interfaceC23815dM27454k, arrayList);
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return linkedHashMap;
    }

    public final Map<InterfaceC23815d<?>, List<InterfaceC23815d<?>>> getRequiredTypeConverterClassesMap$room_runtime_release() {
        return getRequiredTypeConverterClasses();
    }

    public Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        return C10086y.f36820a;
    }

    public final ThreadLocal<Integer> getSuspendingTransactionId() {
        return this.suspendingTransactionId;
    }

    public final InterfaceC18310e getTransactionContext$room_runtime_release() {
        InterfaceC18310e interfaceC18310e = this.transactionContext;
        if (interfaceC18310e != null) {
            return interfaceC18310e;
        }
        C19981l.m26531m("transactionContext");
        throw null;
    }

    public Executor getTransactionExecutor() {
        Executor executor = this.internalTransactionExecutor;
        if (executor != null) {
            return executor;
        }
        C19981l.m26531m("internalTransactionExecutor");
        throw null;
    }

    @InterfaceC8527d
    public <T> T getTypeConverter(Class<T> klass) {
        C19981l.m26525g(klass, "klass");
        return (T) this.typeConverters.get(C20883a.m27454k(klass));
    }

    /* JADX INFO: renamed from: getUseTempTrackingTable$room_runtime_release, reason: from getter */
    public final boolean getUseTempTrackingTable() {
        return this.useTempTrackingTable;
    }

    public final boolean inCompatibilityMode$room_runtime_release() {
        C9502u c9502u = this.connectionManager;
        if (c9502u != null) {
            return c9502u.m13858j() != null;
        }
        C19981l.m26531m("connectionManager");
        throw null;
    }

    public boolean inTransaction() {
        return isOpenInternal() && getOpenHelper().getWritableDatabase().mo28209C0();
    }

    public void init(C9484c configuration) {
        Executor executorC4085X;
        InterfaceC18310e coroutineContext;
        boolean zContainsKey;
        C19981l.m26525g(configuration, "configuration");
        this.useTempTrackingTable = configuration.f34260v;
        this.connectionManager = createConnectionManager$room_runtime_release(configuration);
        this.internalTracker = createInvalidationTracker();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Set<InterfaceC23815d<Object>> requiredAutoMigrationSpecClasses = getRequiredAutoMigrationSpecClasses();
        int size = requiredAutoMigrationSpecClasses.size();
        boolean[] zArr = new boolean[size];
        Iterator<InterfaceC23815d<Object>> it = requiredAutoMigrationSpecClasses.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            int i10 = -1;
            List<Object> list = configuration.f34256r;
            if (zHasNext) {
                InterfaceC23815d<Object> next = it.next();
                int size2 = list.size() - 1;
                if (size2 >= 0) {
                    while (true) {
                        int i11 = size2 - 1;
                        if (next.mo26512c(list.get(size2))) {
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
                    throw new IllegalArgumentException(("A required auto migration spec (" + next.mo26514h() + ") is missing in the database configuration.").toString());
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
                for (AbstractC18874a abstractC18874a : createAutoMigrations(linkedHashMap)) {
                    int i13 = abstractC18874a.f60615a;
                    e eVar = configuration.f34242d;
                    LinkedHashMap linkedHashMap2 = eVar.f34345a;
                    if (linkedHashMap2.containsKey(Integer.valueOf(i13))) {
                        Map map = (Map) linkedHashMap2.get(Integer.valueOf(i13));
                        if (map == null) {
                            map = C10086y.f36820a;
                        }
                        zContainsKey = map.containsKey(Integer.valueOf(abstractC18874a.f60616b));
                    } else {
                        zContainsKey = false;
                    }
                    if (!zContainsKey) {
                        eVar.m13866a(abstractC18874a);
                    }
                }
                Map<InterfaceC23815d<?>, List<InterfaceC23815d<?>>> requiredTypeConverterClassesMap$room_runtime_release = getRequiredTypeConverterClassesMap$room_runtime_release();
                boolean[] zArr2 = new boolean[requiredTypeConverterClassesMap$room_runtime_release.size()];
                Iterator<Map.Entry<InterfaceC23815d<?>, List<InterfaceC23815d<?>>>> it2 = requiredTypeConverterClassesMap$room_runtime_release.entrySet().iterator();
                while (true) {
                    boolean zHasNext2 = it2.hasNext();
                    List<Object> list2 = configuration.f34255q;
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
                        InterfaceC18310e interfaceC18310e = configuration.f34259u;
                        if (interfaceC18310e != null) {
                            InterfaceC18310e.a aVar = interfaceC18310e.get(InterfaceC18309d.a.f58861a);
                            C19981l.m26523e(aVar, "null cannot be cast to non-null type kotlinx.coroutines.CoroutineDispatcher");
                            AbstractC4044C abstractC4044C = (AbstractC4044C) aVar;
                            AbstractC4106i0 abstractC4106i0 = abstractC4044C instanceof AbstractC4106i0 ? (AbstractC4106i0) abstractC4044C : null;
                            if (abstractC4106i0 == null || (executorC4085X = abstractC4106i0.mo6225z0()) == null) {
                                executorC4085X = new ExecutorC4085X(abstractC4044C);
                            }
                            this.internalQueryExecutor = executorC4085X;
                            this.internalTransactionExecutor = new ExecutorC9462E(executorC4085X);
                            this.coroutineScope = C4054H.m6142a(interfaceC18310e.plus(new C4063L0((InterfaceC4124r0) interfaceC18310e.get(InterfaceC4124r0.a.f13827a))));
                            if (inCompatibilityMode$room_runtime_release()) {
                                InterfaceC4052G interfaceC4052G = this.coroutineScope;
                                if (interfaceC4052G == null) {
                                    C19981l.m26531m("coroutineScope");
                                    throw null;
                                }
                                coroutineContext = interfaceC4052G.getCoroutineContext().plus(abstractC4044C.mo6127v0(1, null));
                            } else {
                                InterfaceC4052G interfaceC4052G2 = this.coroutineScope;
                                if (interfaceC4052G2 == null) {
                                    C19981l.m26531m("coroutineScope");
                                    throw null;
                                }
                                coroutineContext = interfaceC4052G2.getCoroutineContext();
                            }
                            this.transactionContext = coroutineContext;
                        } else {
                            this.internalQueryExecutor = configuration.f34246h;
                            this.internalTransactionExecutor = new ExecutorC9462E(configuration.f34247i);
                            Executor executor = this.internalQueryExecutor;
                            if (executor == null) {
                                C19981l.m26531m("internalQueryExecutor");
                                throw null;
                            }
                            C6877d c6877dM6142a = C4054H.m6142a(C1118N.m1831d(executor).plus(C1725p.m2943c()));
                            this.coroutineScope = c6877dM6142a;
                            Executor executor2 = this.internalTransactionExecutor;
                            if (executor2 == null) {
                                C19981l.m26531m("internalTransactionExecutor");
                                throw null;
                            }
                            this.transactionContext = c6877dM6142a.f23215a.plus(C1118N.m1831d(executor2));
                        }
                        this.allowMainThreadQueries = configuration.f34244f;
                        C9502u c9502u = this.connectionManager;
                        if (c9502u == null) {
                            C19981l.m26531m("connectionManager");
                            throw null;
                        }
                        InterfaceC21519c interfaceC21519cM13858j = c9502u.m13858j();
                        if (interfaceC21519cM13858j == null) {
                            interfaceC21519cM13858j = null;
                            break;
                        }
                        while (!(interfaceC21519cM13858j instanceof C19095c)) {
                            if (!(interfaceC21519cM13858j instanceof InterfaceC9485d)) {
                                interfaceC21519cM13858j = null;
                                break;
                            }
                            interfaceC21519cM13858j = ((InterfaceC9485d) interfaceC21519cM13858j).getDelegate();
                        }
                        C9502u c9502u2 = this.connectionManager;
                        if (c9502u2 == null) {
                            C19981l.m26531m("connectionManager");
                            throw null;
                        }
                        InterfaceC21519c interfaceC21519cM13858j2 = c9502u2.m13858j();
                        if (interfaceC21519cM13858j2 == null) {
                            interfaceC21519cM13858j2 = null;
                            break;
                        }
                        while (!(interfaceC21519cM13858j2 instanceof C19094b)) {
                            if (!(interfaceC21519cM13858j2 instanceof InterfaceC9485d)) {
                                interfaceC21519cM13858j2 = null;
                                break;
                            }
                            interfaceC21519cM13858j2 = ((InterfaceC9485d) interfaceC21519cM13858j2).getDelegate();
                        }
                        if (((C19094b) interfaceC21519cM13858j2) != null) {
                            if (this.coroutineScope != null) {
                                throw null;
                            }
                            C19981l.m26531m("coroutineScope");
                            throw null;
                        }
                        Intent intent = configuration.f34248j;
                        if (intent != null) {
                            String str = configuration.f34240b;
                            if (str == null) {
                                throw new IllegalArgumentException("Required value was null.");
                            }
                            C9491j invalidationTracker = getInvalidationTracker();
                            invalidationTracker.getClass();
                            Context context = configuration.f34239a;
                            C19981l.m26525g(context, "context");
                            invalidationTracker.f34273h = intent;
                            invalidationTracker.f34274i = new C9496o(context, str, invalidationTracker);
                            return;
                        }
                        return;
                    }
                    Map.Entry<InterfaceC23815d<?>, List<InterfaceC23815d<?>>> next2 = it2.next();
                    InterfaceC23815d<?> key = next2.getKey();
                    for (InterfaceC23815d<?> interfaceC23815d : next2.getValue()) {
                        int size5 = list2.size() - 1;
                        if (size5 < 0) {
                            size5 = -1;
                            break;
                        }
                        while (true) {
                            int i15 = size5 - 1;
                            if (interfaceC23815d.mo26512c(list2.get(size5))) {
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
                            throw new IllegalArgumentException(("A required type converter (" + interfaceC23815d.mo26514h() + ") for " + key.mo26514h() + " is missing in the database configuration.").toString());
                        }
                        addTypeConverter$room_runtime_release(interfaceC23815d, list2.get(size5));
                    }
                }
            }
        }
    }

    @InterfaceC8527d
    public void internalInitInvalidationTracker(InterfaceC21518b db2) throws Exception {
        C19981l.m26525g(db2, "db");
        internalInitInvalidationTracker(new C18670a(db2));
    }

    public final boolean isMainThread$room_runtime_release() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    public boolean isOpen() {
        C9502u c9502u = this.connectionManager;
        if (c9502u == null) {
            C19981l.m26531m("connectionManager");
            throw null;
        }
        InterfaceC21518b interfaceC21518b = c9502u.f34323g;
        if (interfaceC21518b != null) {
            return interfaceC21518b.isOpen();
        }
        return false;
    }

    public final boolean isOpenInternal() {
        C9502u c9502u = this.connectionManager;
        if (c9502u == null) {
            C19981l.m26531m("connectionManager");
            throw null;
        }
        InterfaceC21518b interfaceC21518b = c9502u.f34323g;
        if (interfaceC21518b != null) {
            return interfaceC21518b.isOpen();
        }
        return false;
    }

    public final void performClear(boolean hasForeignKeys, String... tableNames) {
        C19981l.m26525g(tableNames, "tableNames");
        assertNotMainThread();
        assertNotSuspendingTransaction();
        C18406o.m24568a(new g(hasForeignKeys, tableNames, null));
    }

    public final Cursor query(InterfaceC21521e query) {
        C19981l.m26525g(query, "query");
        return query$default(this, query, null, 2, null);
    }

    public void runInTransaction(Runnable body) {
        C19981l.m26525g(body, "body");
        beginTransaction();
        try {
            body.run();
            setTransactionSuccessful();
        } finally {
            endTransaction();
        }
    }

    @InterfaceC8527d
    public void setTransactionSuccessful() {
        getOpenHelper().getWritableDatabase().mo28214K();
    }

    public final void setUseTempTrackingTable$room_runtime_release(boolean z10) {
        this.useTempTrackingTable = z10;
    }

    public final <R> Object useConnection$room_runtime_release(boolean z10, InterfaceC21237p<? super InterfaceC9464G, ? super Continuation<? super R>, ? extends Object> interfaceC21237p, Continuation<? super R> continuation) {
        C9502u c9502u = this.connectionManager;
        if (c9502u != null) {
            return c9502u.f34322f.mo24556F0(z10, interfaceC21237p, continuation);
        }
        C19981l.m26531m("connectionManager");
        throw null;
    }

    public final <T> T getTypeConverter(InterfaceC23815d<T> klass) {
        C19981l.m26525g(klass, "klass");
        T t9 = (T) this.typeConverters.get(klass);
        C19981l.m26523e(t9, "null cannot be cast to non-null type T of androidx.room.RoomDatabase.getTypeConverter");
        return t9;
    }

    public final void internalInitInvalidationTracker(InterfaceC21050a connection) throws Exception {
        C19981l.m26525g(connection, "connection");
        C9491j invalidationTracker = getInvalidationTracker();
        invalidationTracker.getClass();
        C9466I c9466i = invalidationTracker.f34268c;
        c9466i.getClass();
        InterfaceC21052c interfaceC21052cMo24558J0 = connection.mo24558J0("PRAGMA query_only");
        try {
            interfaceC21052cMo24558J0.mo13839H0();
            boolean zMo13846p0 = interfaceC21052cMo24558J0.mo13846p0();
            interfaceC21052cMo24558J0.close();
            if (!zMo13846p0) {
                C1865a.m3094j("PRAGMA temp_store = MEMORY", connection);
                C1865a.m3094j("PRAGMA recursive_triggers = 1", connection);
                C1865a.m3094j("DROP TABLE IF EXISTS room_table_modification_log", connection);
                if (c9466i.f34139d) {
                    C1865a.m3094j("CREATE TEMP TABLE IF NOT EXISTS room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)", connection);
                } else {
                    C1865a.m3094j(C1732w.m2970B("CREATE TEMP TABLE IF NOT EXISTS room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)", "TEMP", ""), connection);
                }
                C9497p c9497p = c9466i.f34143h;
                ReentrantLock reentrantLock = c9497p.f34308a;
                reentrantLock.lock();
                try {
                    c9497p.f34311d = true;
                    Unit unit = Unit.f64582a;
                    reentrantLock.unlock();
                } catch (Throwable th2) {
                    reentrantLock.unlock();
                    throw th2;
                }
            }
            synchronized (invalidationTracker.f34275j) {
                try {
                    C9496o c9496o = invalidationTracker.f34274i;
                    if (c9496o != null) {
                        Intent intent = invalidationTracker.f34273h;
                        if (intent == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        if (c9496o.f34294e.compareAndSet(true, false)) {
                            c9496o.f34292c.bindService(intent, c9496o.f34300k, 1);
                            C9491j c9491j = c9496o.f34291b;
                            C9496o.b observer = c9496o.f34298i;
                            C19981l.m26525g(observer, "observer");
                            c9491j.m13851a(observer);
                        }
                        Unit unit2 = Unit.f64582a;
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                C3874b0.m5957b(interfaceC21052cMo24558J0, th4);
                throw th5;
            }
        }
    }

    public Cursor query(String query, Object[] args) {
        C19981l.m26525g(query, "query");
        assertNotMainThread();
        assertNotSuspendingTransaction();
        return getOpenHelper().getWritableDatabase().mo28208B0(new C21517a(query, args));
    }

    public Cursor query(InterfaceC21521e query, CancellationSignal signal) {
        C19981l.m26525g(query, "query");
        assertNotMainThread();
        assertNotSuspendingTransaction();
        if (signal != null) {
            return getOpenHelper().getWritableDatabase().mo28216O(query, signal);
        }
        return getOpenHelper().getWritableDatabase().mo28208B0(query);
    }

    public <V> V runInTransaction(Callable<V> body) {
        C19981l.m26525g(body, "body");
        beginTransaction();
        try {
            V vCall = body.call();
            setTransactionSuccessful();
            return vCall;
        } finally {
            endTransaction();
        }
    }

    @InterfaceC8527d
    public static /* synthetic */ void getMCallbacks$annotations() {
    }

    @InterfaceC8527d
    public static /* synthetic */ void getMDatabase$annotations() {
    }
}
