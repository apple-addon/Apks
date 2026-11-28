package androidx.room;

import N5.b0;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Pair;
import kotlin.Unit;

/* JADX INFO: renamed from: androidx.room.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2967a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f33719a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f33720b;

    /* JADX INFO: renamed from: androidx.room.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public final class C0400a implements p295o5.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p295o5.b f33721a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ u f33722b;

        public C0400a(u uVar, p295o5.b actual) {
            kotlin.jvm.internal.l.g(actual, "actual");
            this.f33722b = uVar;
            this.f33721a = actual;
        }

        /* JADX WARN: Code duplicated, block: B:60:0x00b4 A[Catch: all -> 0x00b5, TRY_ENTER, TryCatch #2 {all -> 0x00b5, blocks: (B:60:0x00b4, B:63:0x00b7, B:64:0x00cf), top: B:70:0x00b2 }] */
        /* JADX WARN: Code duplicated, block: B:63:0x00b7 A[Catch: all -> 0x00b5, TryCatch #2 {all -> 0x00b5, blocks: (B:60:0x00b4, B:63:0x00b7, B:64:0x00cf), top: B:70:0x00b2 }] */
        /* JADX WARN: Instruction removed from duplicated block: B:63:0x00b7, please report this as an issue */
        @Override // p295o5.b
        public final p295o5.a a(String fileName) {
            FileChannel fileChannel;
            FileChannel fileChannel2;
            kotlin.jvm.internal.l.g(fileName, "fileName");
            u uVar = this.f33722b;
            if (!fileName.equals(":memory:")) {
                fileName = uVar.f33804c.f33725a.getDatabasePath(fileName).getAbsolutePath();
                kotlin.jvm.internal.l.d(fileName);
            }
            boolean z10 = true;
            p095e5.b bVar = new p095e5.b(fileName, (uVar.f33719a || uVar.f33720b || fileName.equals(":memory:")) ? false : true);
            ReentrantLock reentrantLock = bVar.f57118a;
            reentrantLock.lock();
            p095e5.c cVar = bVar.f57119b;
            if (cVar != null) {
                try {
                    cVar.a();
                } catch (Throwable th2) {
                    th = th2;
                    z10 = false;
                    try {
                        if (z10) {
                            throw th;
                        }
                        throw new IllegalStateException("Unable to open database '" + fileName + "'. Was a proper path / name used in Room's database builder?", th);
                    } catch (Throwable th3) {
                        reentrantLock.unlock();
                        throw th3;
                    }
                }
            }
            try {
                try {
                    if (uVar.f33720b) {
                        throw new IllegalStateException("Recursive database initialization detected. Did you try to use the database instance during initialization? Maybe in one of the callbacks?");
                    }
                    p295o5.a aVarA = this.f33721a.a(fileName);
                    if (uVar.f33719a) {
                        if (uVar.d().f33731g == w.d.WRITE_AHEAD_LOGGING) {
                            H1.a.j("PRAGMA synchronous = NORMAL", aVarA);
                        } else {
                            H1.a.j("PRAGMA synchronous = FULL", aVarA);
                        }
                        AbstractC2967a.b(aVarA);
                        uVar.e().onOpen(aVarA);
                    } else {
                        try {
                            uVar.f33720b = true;
                            AbstractC2967a.a(uVar, aVarA);
                            uVar.f33720b = false;
                        } catch (Throwable th4) {
                            uVar.f33720b = false;
                            throw th4;
                        }
                    }
                    if (cVar != null && (fileChannel2 = cVar.f57121b) != null) {
                        try {
                            fileChannel2.close();
                            cVar.f57121b = null;
                        } catch (Throwable th5) {
                            cVar.f57121b = null;
                            throw th5;
                        }
                    }
                    reentrantLock.unlock();
                    return aVarA;
                } catch (Throwable th6) {
                    th = th6;
                    if (z10) {
                        throw th;
                    }
                    throw new IllegalStateException("Unable to open database '" + fileName + "'. Was a proper path / name used in Room's database builder?", th);
                }
            } catch (Throwable th7) {
                if (cVar != null && (fileChannel = cVar.f57121b) != null) {
                    try {
                        fileChannel.close();
                    } finally {
                        cVar.f57121b = null;
                    }
                }
                throw th7;
            }
        }
    }

    /* JADX INFO: renamed from: androidx.room.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f33723a;

        static {
            int[] iArr = new int[w.d.values().length];
            try {
                iArr[w.d.TRUNCATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[w.d.WRITE_AHEAD_LOGGING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f33723a = iArr;
        }
    }

    public static final void a(u uVar, p295o5.a aVar) throws Exception {
        Object objA;
        w.d dVar = uVar.f33804c.f33731g;
        w.d dVar2 = w.d.WRITE_AHEAD_LOGGING;
        if (dVar == dVar2) {
            H1.a.j("PRAGMA journal_mode = WAL", aVar);
        } else {
            H1.a.j("PRAGMA journal_mode = TRUNCATE", aVar);
        }
        if (uVar.d().f33731g == dVar2) {
            H1.a.j("PRAGMA synchronous = NORMAL", aVar);
        } else {
            H1.a.j("PRAGMA synchronous = FULL", aVar);
        }
        b(aVar);
        p295o5.c cVarJ0 = aVar.J0("PRAGMA user_version");
        try {
            cVarJ0.H0();
            int iN0 = (int) cVarJ0.n0(0);
            cVarJ0.close();
            x xVar = uVar.f33805d;
            if (iN0 != xVar.getVersion()) {
                H1.a.j("BEGIN EXCLUSIVE TRANSACTION", aVar);
                try {
                    if (iN0 == 0) {
                        uVar.f(aVar);
                    } else {
                        uVar.g(aVar, iN0, xVar.getVersion());
                    }
                    H1.a.j("PRAGMA user_version = " + xVar.getVersion(), aVar);
                    objA = Unit.f62964a;
                } catch (Throwable th2) {
                    objA = p020ai.r.a(th2);
                }
                if (!(objA instanceof ai.q.a)) {
                    H1.a.j("END TRANSACTION", aVar);
                }
                Throwable thA = p020ai.q.a(objA);
                if (thA != null) {
                    H1.a.j("ROLLBACK TRANSACTION", aVar);
                    throw thA;
                }
            }
            uVar.h(aVar);
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                b0.b(cVarJ0, th3);
                throw th4;
            }
        }
    }

    public static void b(p295o5.a aVar) throws Exception {
        p295o5.c cVarJ0 = aVar.J0("PRAGMA busy_timeout");
        try {
            cVarJ0.H0();
            long jN0 = cVarJ0.n0(0);
            cVarJ0.close();
            if (jN0 < 3000) {
                H1.a.j("PRAGMA busy_timeout = 3000", aVar);
            }
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                b0.b(cVarJ0, th2);
                throw th3;
            }
        }
    }

    public abstract List<w.b> c();

    public abstract C2969c d();

    public abstract x e();

    public final void f(p295o5.a connection) {
        kotlin.jvm.internal.l.g(connection, "connection");
        p295o5.c cVarJ0 = connection.J0("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
        try {
            boolean z10 = false;
            if (cVarJ0.H0() && cVarJ0.n0(0) == 0) {
                z10 = true;
            }
            cVarJ0.close();
            e().createAllTables(connection);
            if (!z10) {
                x.a aVarOnValidateSchema = e().onValidateSchema(connection);
                if (!aVarOnValidateSchema.f33846a) {
                    throw new IllegalStateException(("Pre-packaged database has an invalid schema: " + aVarOnValidateSchema.f33847b).toString());
                }
            }
            i(connection);
            e().onCreate(connection);
            Iterator<T> it = c().iterator();
            while (it.hasNext()) {
                ((w.b) it.next()).getClass();
                if (connection instanceof p137g5.a) {
                    p316p5.b db2 = ((p137g5.a) connection).f58609a;
                    kotlin.jvm.internal.l.g(db2, "db");
                }
            }
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                b0.b(cVarJ0, th2);
                throw th3;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:128:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:129:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:? A[LOOP:4: B:9:0x0023->B:132:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:133:0x009e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:134:0x0089 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:138:0x0082 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:13:0x002a  */
    /* JADX WARN: Code duplicated, block: B:15:0x002f  */
    /* JADX WARN: Code duplicated, block: B:17:0x003b  */
    /* JADX WARN: Code duplicated, block: B:18:0x003d  */
    /* JADX WARN: Code duplicated, block: B:19:0x0047  */
    /* JADX WARN: Code duplicated, block: B:22:0x0054  */
    /* JADX WARN: Code duplicated, block: B:25:0x0060  */
    /* JADX WARN: Code duplicated, block: B:28:0x0076  */
    public final void g(p295o5.a connection, int i10, int i11) {
        Iterable iterable;
        LinkedHashMap linkedHashMap;
        TreeMap treeMap;
        Pair pair;
        Iterator it;
        boolean z10;
        int iIntValue;
        TreeMap treeMap2;
        Set<Integer> set;
        kotlin.jvm.internal.l.g(connection, "connection");
        w.e eVar = d().f33728d;
        kotlin.jvm.internal.l.g(eVar, "<this>");
        if (i10 == i11) {
            iterable = p042bi.x.f36258a;
        } else {
            boolean z11 = i11 > i10;
            ArrayList arrayList = new ArrayList();
            int i12 = i10;
            while (true) {
                if (z11) {
                    if (i12 < i11) {
                        linkedHashMap = eVar.f33829a;
                        if (z11) {
                            treeMap2 = (TreeMap) linkedHashMap.get(Integer.valueOf(i12));
                            if (treeMap2 == null) {
                                pair = null;
                            } else {
                                pair = new Pair(treeMap2, treeMap2.descendingKeySet());
                            }
                        } else {
                            treeMap = (TreeMap) linkedHashMap.get(Integer.valueOf(i12));
                            if (treeMap == null) {
                                pair = null;
                            } else {
                                pair = new Pair(treeMap, treeMap.keySet());
                            }
                        }
                        if (pair == null) {
                            Map map = (Map) pair.component1();
                            it = ((Iterable) pair.component2()).iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    z10 = false;
                                    break;
                                }
                                iIntValue = ((Number) it.next()).intValue();
                                if (!z11) {
                                    if (i11 <= iIntValue && iIntValue < i12) {
                                        Object obj = map.get(Integer.valueOf(iIntValue));
                                        kotlin.jvm.internal.l.d(obj);
                                        arrayList.add(obj);
                                        z10 = true;
                                        i12 = iIntValue;
                                        break;
                                        break;
                                    }
                                } else if (i12 + 1 <= iIntValue && iIntValue <= i11) {
                                    Object obj2 = map.get(Integer.valueOf(iIntValue));
                                    kotlin.jvm.internal.l.d(obj2);
                                    arrayList.add(obj2);
                                    z10 = true;
                                    i12 = iIntValue;
                                    break;
                                }
                            }
                            if (!z10) {
                            }
                        }
                        iterable = null;
                    } else {
                        iterable = arrayList;
                    }
                } else if (i12 > i11) {
                    linkedHashMap = eVar.f33829a;
                    if (z11) {
                        treeMap2 = (TreeMap) linkedHashMap.get(Integer.valueOf(i12));
                        if (treeMap2 == null) {
                            pair = null;
                        } else {
                            pair = new Pair(treeMap2, treeMap2.descendingKeySet());
                        }
                    } else {
                        treeMap = (TreeMap) linkedHashMap.get(Integer.valueOf(i12));
                        if (treeMap == null) {
                            pair = null;
                        } else {
                            pair = new Pair(treeMap, treeMap.keySet());
                        }
                    }
                    if (pair == null) {
                        Map map2 = (Map) pair.component1();
                        it = ((Iterable) pair.component2()).iterator();
                        while (true) {
                            if (it.hasNext()) {
                                z10 = false;
                                break;
                                break;
                            }
                            iIntValue = ((Number) it.next()).intValue();
                            if (!z11) {
                                if (i12 + 1 <= iIntValue) {
                                    continue;
                                }
                            } else if (i11 <= iIntValue) {
                                continue;
                            }
                        }
                        if (!z10) {
                        }
                    }
                    iterable = null;
                } else {
                    iterable = arrayList;
                }
            }
        }
        if (iterable != null) {
            e().onPreMigrate(connection);
            Iterator it2 = iterable.iterator();
            while (it2.hasNext()) {
                ((p157h5.a) it2.next()).a(connection);
            }
            x.a aVarOnValidateSchema = e().onValidateSchema(connection);
            if (aVarOnValidateSchema.f33846a) {
                e().onPostMigrate(connection);
                i(connection);
                return;
            } else {
                throw new IllegalStateException(("Migration didn't properly handle: " + aVarOnValidateSchema.f33847b).toString());
            }
        }
        C2969c c2969cD = d();
        kotlin.jvm.internal.l.g(c2969cD, "<this>");
        boolean z12 = false;
        if ((i10 <= i11 || !c2969cD.l) && c2969cD.f33735k && ((set = c2969cD.f33736m) == null || !set.contains(Integer.valueOf(i10)))) {
            z12 = true;
        }
        if (z12) {
            throw new IllegalStateException(("A migration from " + i10 + " to " + i11 + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* functions.").toString());
        }
        if (d().f33742s) {
            p295o5.c cVarJ0 = connection.J0("SELECT name, type FROM sqlite_master WHERE type = 'table' OR type = 'view'");
            try {
                p064ci.b bVarI = Bd.c.i();
                while (cVarJ0.H0()) {
                    String strY0 = cVarJ0.y0(0);
                    if (!Gj.w.E(strY0, "sqlite_", false) && !strY0.equals("android_metadata")) {
                        bVarI.add(new Pair(strY0, Boolean.valueOf(kotlin.jvm.internal.l.c(cVarJ0.y0(1), "view"))));
                    }
                }
                p064ci.b bVarD = Bd.c.d(bVarI);
                cVarJ0.close();
                ListIterator listIterator = bVarD.listIterator(0);
                while (true) {
                    p064ci.b.C0454b c0454b = (p064ci.b.C0454b) listIterator;
                    if (!c0454b.hasNext()) {
                        break;
                    }
                    Pair pair2 = (Pair) c0454b.next();
                    String str = (String) pair2.component1();
                    if (((Boolean) pair2.component2()).booleanValue()) {
                        H1.a.j("DROP VIEW IF EXISTS " + str, connection);
                    } else {
                        H1.a.j("DROP TABLE IF EXISTS " + str, connection);
                    }
                }
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    b0.b(cVarJ0, th2);
                    throw th3;
                }
            }
        } else {
            e().dropAllTables(connection);
        }
        Iterator<T> it3 = c().iterator();
        while (it3.hasNext()) {
            ((w.b) it3.next()).getClass();
            if (connection instanceof p137g5.a) {
                p316p5.b db2 = ((p137g5.a) connection).f58609a;
                kotlin.jvm.internal.l.g(db2, "db");
            }
        }
        e().createAllTables(connection);
    }

    public final void h(p295o5.a connection) {
        Object objA;
        kotlin.jvm.internal.l.g(connection, "connection");
        p295o5.c cVarJ0 = connection.J0("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name = 'room_master_table'");
        try {
            boolean z10 = cVarJ0.H0() && cVarJ0.n0(0) != 0;
            cVarJ0.close();
            if (z10) {
                p295o5.c cVarJ1 = connection.J0("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1");
                try {
                    String strY0 = cVarJ1.H0() ? cVarJ1.y0(0) : null;
                    cVarJ1.close();
                    if (!kotlin.jvm.internal.l.c(e().getIdentityHash(), strY0) && !kotlin.jvm.internal.l.c(e().getLegacyIdentityHash(), strY0)) {
                        throw new IllegalStateException(("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: " + e().getIdentityHash() + ", found: " + strY0).toString());
                    }
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        b0.b(cVarJ1, th2);
                        throw th3;
                    }
                }
            } else {
                H1.a.j("BEGIN EXCLUSIVE TRANSACTION", connection);
                try {
                    x.a aVarOnValidateSchema = e().onValidateSchema(connection);
                    if (!aVarOnValidateSchema.f33846a) {
                        throw new IllegalStateException(("Pre-packaged database has an invalid schema: " + aVarOnValidateSchema.f33847b).toString());
                    }
                    e().onPostMigrate(connection);
                    i(connection);
                    objA = Unit.f62964a;
                    if (!(objA instanceof ai.q.a)) {
                        H1.a.j("END TRANSACTION", connection);
                    }
                    Throwable thA = p020ai.q.a(objA);
                    if (thA != null) {
                        H1.a.j("ROLLBACK TRANSACTION", connection);
                        throw thA;
                    }
                } catch (Throwable th4) {
                    objA = p020ai.r.a(th4);
                }
            }
            e().onOpen(connection);
            for (w.b bVar : c()) {
                bVar.getClass();
                if (connection instanceof p137g5.a) {
                    bVar.a(((p137g5.a) connection).f58609a);
                }
            }
            this.f33719a = true;
        } catch (Throwable th5) {
            try {
                throw th5;
            } catch (Throwable th6) {
                b0.b(cVarJ0, th5);
                throw th6;
            }
        }
    }

    public final void i(p295o5.a aVar) {
        H1.a.j("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)", aVar);
        String hash = e().getIdentityHash();
        kotlin.jvm.internal.l.g(hash, "hash");
        H1.a.j("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '" + hash + "')", aVar);
    }
}
