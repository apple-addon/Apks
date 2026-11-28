package androidx.room;

import ai.C8540q;
import ai.C8541r;
import bi.C10085x;
import ci.C10359b;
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
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p149Gj.C1732w;
import p152H1.C1865a;
import p279N5.C3874b0;
import p615e5.C18239b;
import p615e5.C18240c;
import p653g5.C18670a;
import p666h5.AbstractC18874a;
import p790o5.InterfaceC21050a;
import p790o5.InterfaceC21051b;
import p790o5.InterfaceC21052c;
import p812p5.InterfaceC21518b;

/* JADX INFO: renamed from: androidx.room.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9482a {

    /* JADX INFO: renamed from: a */
    public boolean f34233a;

    /* JADX INFO: renamed from: b */
    public boolean f34234b;

    /* JADX INFO: renamed from: androidx.room.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a implements InterfaceC21051b {

        /* JADX INFO: renamed from: a */
        public final InterfaceC21051b f34235a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C9502u f34236b;

        public a(C9502u c9502u, InterfaceC21051b actual) {
            C19981l.m26525g(actual, "actual");
            this.f34236b = c9502u;
            this.f34235a = actual;
        }

        /* JADX WARN: Code duplicated, block: B:60:0x00b4 A[Catch: all -> 0x00b5, TRY_ENTER, TryCatch #2 {all -> 0x00b5, blocks: (B:60:0x00b4, B:63:0x00b7, B:64:0x00cf), top: B:70:0x00b2 }] */
        /* JADX WARN: Code duplicated, block: B:63:0x00b7 A[Catch: all -> 0x00b5, TryCatch #2 {all -> 0x00b5, blocks: (B:60:0x00b4, B:63:0x00b7, B:64:0x00cf), top: B:70:0x00b2 }] */
        /* JADX WARN: Instruction removed from duplicated block: B:63:0x00b7, please report this as an issue */
        @Override // p790o5.InterfaceC21051b
        /* JADX INFO: renamed from: a */
        public final InterfaceC21050a mo1515a(String fileName) {
            FileChannel fileChannel;
            FileChannel fileChannel2;
            C19981l.m26525g(fileName, "fileName");
            C9502u c9502u = this.f34236b;
            if (!fileName.equals(":memory:")) {
                fileName = c9502u.f34319c.f34239a.getDatabasePath(fileName).getAbsolutePath();
                C19981l.m26522d(fileName);
            }
            boolean z10 = true;
            C18239b c18239b = new C18239b(fileName, (c9502u.f34233a || c9502u.f34234b || fileName.equals(":memory:")) ? false : true);
            ReentrantLock reentrantLock = c18239b.f58633a;
            reentrantLock.lock();
            C18240c c18240c = c18239b.f58634b;
            if (c18240c != null) {
                try {
                    c18240c.m24253a();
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
                    if (c9502u.f34234b) {
                        throw new IllegalStateException("Recursive database initialization detected. Did you try to use the database instance during initialization? Maybe in one of the callbacks?");
                    }
                    InterfaceC21050a interfaceC21050aMo1515a = this.f34235a.mo1515a(fileName);
                    if (c9502u.f34233a) {
                        if (c9502u.mo13831d().f34245g == AbstractC9504w.d.WRITE_AHEAD_LOGGING) {
                            C1865a.m3094j("PRAGMA synchronous = NORMAL", interfaceC21050aMo1515a);
                        } else {
                            C1865a.m3094j("PRAGMA synchronous = FULL", interfaceC21050aMo1515a);
                        }
                        AbstractC9482a.m13829b(interfaceC21050aMo1515a);
                        c9502u.mo13832e().onOpen(interfaceC21050aMo1515a);
                    } else {
                        try {
                            c9502u.f34234b = true;
                            AbstractC9482a.m13828a(c9502u, interfaceC21050aMo1515a);
                            c9502u.f34234b = false;
                        } catch (Throwable th4) {
                            c9502u.f34234b = false;
                            throw th4;
                        }
                    }
                    if (c18240c != null && (fileChannel2 = c18240c.f58636b) != null) {
                        try {
                            fileChannel2.close();
                            c18240c.f58636b = null;
                        } catch (Throwable th5) {
                            c18240c.f58636b = null;
                            throw th5;
                        }
                    }
                    reentrantLock.unlock();
                    return interfaceC21050aMo1515a;
                } catch (Throwable th6) {
                    th = th6;
                    if (z10) {
                        throw th;
                    }
                    throw new IllegalStateException("Unable to open database '" + fileName + "'. Was a proper path / name used in Room's database builder?", th);
                }
            } catch (Throwable th7) {
                if (c18240c != null && (fileChannel = c18240c.f58636b) != null) {
                    try {
                        fileChannel.close();
                    } finally {
                        c18240c.f58636b = null;
                    }
                }
                throw th7;
            }
        }
    }

    /* JADX INFO: renamed from: androidx.room.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f34237a;

        static {
            int[] iArr = new int[AbstractC9504w.d.values().length];
            try {
                iArr[AbstractC9504w.d.TRUNCATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AbstractC9504w.d.WRITE_AHEAD_LOGGING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f34237a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m13828a(C9502u c9502u, InterfaceC21050a interfaceC21050a) throws Exception {
        Object objM11033a;
        AbstractC9504w.d dVar = c9502u.f34319c.f34245g;
        AbstractC9504w.d dVar2 = AbstractC9504w.d.WRITE_AHEAD_LOGGING;
        if (dVar == dVar2) {
            C1865a.m3094j("PRAGMA journal_mode = WAL", interfaceC21050a);
        } else {
            C1865a.m3094j("PRAGMA journal_mode = TRUNCATE", interfaceC21050a);
        }
        if (c9502u.mo13831d().f34245g == dVar2) {
            C1865a.m3094j("PRAGMA synchronous = NORMAL", interfaceC21050a);
        } else {
            C1865a.m3094j("PRAGMA synchronous = FULL", interfaceC21050a);
        }
        m13829b(interfaceC21050a);
        InterfaceC21052c interfaceC21052cMo24558J0 = interfaceC21050a.mo24558J0("PRAGMA user_version");
        try {
            interfaceC21052cMo24558J0.mo13839H0();
            int iMo13845n0 = (int) interfaceC21052cMo24558J0.mo13845n0(0);
            interfaceC21052cMo24558J0.close();
            AbstractC9505x abstractC9505x = c9502u.f34320d;
            if (iMo13845n0 != abstractC9505x.getVersion()) {
                C1865a.m3094j("BEGIN EXCLUSIVE TRANSACTION", interfaceC21050a);
                try {
                    if (iMo13845n0 == 0) {
                        c9502u.m13833f(interfaceC21050a);
                    } else {
                        c9502u.m13834g(interfaceC21050a, iMo13845n0, abstractC9505x.getVersion());
                    }
                    C1865a.m3094j("PRAGMA user_version = " + abstractC9505x.getVersion(), interfaceC21050a);
                    objM11033a = Unit.f64582a;
                } catch (Throwable th2) {
                    objM11033a = C8541r.m11033a(th2);
                }
                if (!(objM11033a instanceof C8540q.a)) {
                    C1865a.m3094j("END TRANSACTION", interfaceC21050a);
                }
                Throwable thM11032a = C8540q.m11032a(objM11033a);
                if (thM11032a != null) {
                    C1865a.m3094j("ROLLBACK TRANSACTION", interfaceC21050a);
                    throw thM11032a;
                }
            }
            c9502u.m13835h(interfaceC21050a);
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                C3874b0.m5957b(interfaceC21052cMo24558J0, th3);
                throw th4;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m13829b(InterfaceC21050a interfaceC21050a) throws Exception {
        InterfaceC21052c interfaceC21052cMo24558J0 = interfaceC21050a.mo24558J0("PRAGMA busy_timeout");
        try {
            interfaceC21052cMo24558J0.mo13839H0();
            long jMo13845n0 = interfaceC21052cMo24558J0.mo13845n0(0);
            interfaceC21052cMo24558J0.close();
            if (jMo13845n0 < 3000) {
                C1865a.m3094j("PRAGMA busy_timeout = 3000", interfaceC21050a);
            }
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C3874b0.m5957b(interfaceC21052cMo24558J0, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public abstract List<AbstractC9504w.b> mo13830c();

    /* JADX INFO: renamed from: d */
    public abstract C9484c mo13831d();

    /* JADX INFO: renamed from: e */
    public abstract AbstractC9505x mo13832e();

    /* JADX INFO: renamed from: f */
    public final void m13833f(InterfaceC21050a connection) {
        C19981l.m26525g(connection, "connection");
        InterfaceC21052c interfaceC21052cMo24558J0 = connection.mo24558J0("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
        try {
            boolean z10 = false;
            if (interfaceC21052cMo24558J0.mo13839H0() && interfaceC21052cMo24558J0.mo13845n0(0) == 0) {
                z10 = true;
            }
            interfaceC21052cMo24558J0.close();
            mo13832e().createAllTables(connection);
            if (!z10) {
                AbstractC9505x.a aVarOnValidateSchema = mo13832e().onValidateSchema(connection);
                if (!aVarOnValidateSchema.f34362a) {
                    throw new IllegalStateException(("Pre-packaged database has an invalid schema: " + aVarOnValidateSchema.f34363b).toString());
                }
            }
            m13836i(connection);
            mo13832e().onCreate(connection);
            Iterator<T> it = mo13830c().iterator();
            while (it.hasNext()) {
                ((AbstractC9504w.b) it.next()).getClass();
                if (connection instanceof C18670a) {
                    InterfaceC21518b db2 = ((C18670a) connection).f60164a;
                    C19981l.m26525g(db2, "db");
                }
            }
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C3874b0.m5957b(interfaceC21052cMo24558J0, th2);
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
    /* JADX INFO: renamed from: g */
    public final void m13834g(InterfaceC21050a connection, int i10, int i11) {
        Iterable iterable;
        LinkedHashMap linkedHashMap;
        TreeMap treeMap;
        Pair pair;
        Iterator it;
        boolean z10;
        int iIntValue;
        TreeMap treeMap2;
        Set<Integer> set;
        C19981l.m26525g(connection, "connection");
        AbstractC9504w.e eVar = mo13831d().f34242d;
        C19981l.m26525g(eVar, "<this>");
        if (i10 == i11) {
            iterable = C10085x.f36819a;
        } else {
            boolean z11 = i11 > i10;
            ArrayList arrayList = new ArrayList();
            int i12 = i10;
            while (true) {
                if (z11) {
                    if (i12 < i11) {
                        linkedHashMap = eVar.f34345a;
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
                                        C19981l.m26522d(obj);
                                        arrayList.add(obj);
                                        z10 = true;
                                        i12 = iIntValue;
                                        break;
                                        break;
                                    }
                                } else if (i12 + 1 <= iIntValue && iIntValue <= i11) {
                                    Object obj2 = map.get(Integer.valueOf(iIntValue));
                                    C19981l.m26522d(obj2);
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
                    linkedHashMap = eVar.f34345a;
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
            mo13832e().onPreMigrate(connection);
            Iterator it2 = iterable.iterator();
            while (it2.hasNext()) {
                ((AbstractC18874a) it2.next()).mo5945a(connection);
            }
            AbstractC9505x.a aVarOnValidateSchema = mo13832e().onValidateSchema(connection);
            if (aVarOnValidateSchema.f34362a) {
                mo13832e().onPostMigrate(connection);
                m13836i(connection);
                return;
            } else {
                throw new IllegalStateException(("Migration didn't properly handle: " + aVarOnValidateSchema.f34363b).toString());
            }
        }
        C9484c c9484cMo13831d = mo13831d();
        C19981l.m26525g(c9484cMo13831d, "<this>");
        boolean z12 = false;
        if ((i10 <= i11 || !c9484cMo13831d.f34250l) && c9484cMo13831d.f34249k && ((set = c9484cMo13831d.f34251m) == null || !set.contains(Integer.valueOf(i10)))) {
            z12 = true;
        }
        if (z12) {
            throw new IllegalStateException(("A migration from " + i10 + " to " + i11 + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* functions.").toString());
        }
        if (mo13831d().f34257s) {
            InterfaceC21052c interfaceC21052cMo24558J0 = connection.mo24558J0("SELECT name, type FROM sqlite_master WHERE type = 'table' OR type = 'view'");
            try {
                C10359b c10359bM565i = C0354c.m565i();
                while (interfaceC21052cMo24558J0.mo13839H0()) {
                    String strMo13849y0 = interfaceC21052cMo24558J0.mo13849y0(0);
                    if (!C1732w.m2973E(strMo13849y0, "sqlite_", false) && !strMo13849y0.equals("android_metadata")) {
                        c10359bM565i.add(new Pair(strMo13849y0, Boolean.valueOf(C19981l.m26521c(interfaceC21052cMo24558J0.mo13849y0(1), "view"))));
                    }
                }
                C10359b c10359bM560d = C0354c.m560d(c10359bM565i);
                interfaceC21052cMo24558J0.close();
                ListIterator listIterator = c10359bM560d.listIterator(0);
                while (true) {
                    C10359b.b bVar = (C10359b.b) listIterator;
                    if (!bVar.hasNext()) {
                        break;
                    }
                    Pair pair2 = (Pair) bVar.next();
                    String str = (String) pair2.component1();
                    if (((Boolean) pair2.component2()).booleanValue()) {
                        C1865a.m3094j("DROP VIEW IF EXISTS " + str, connection);
                    } else {
                        C1865a.m3094j("DROP TABLE IF EXISTS " + str, connection);
                    }
                }
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C3874b0.m5957b(interfaceC21052cMo24558J0, th2);
                    throw th3;
                }
            }
        } else {
            mo13832e().dropAllTables(connection);
        }
        Iterator<T> it3 = mo13830c().iterator();
        while (it3.hasNext()) {
            ((AbstractC9504w.b) it3.next()).getClass();
            if (connection instanceof C18670a) {
                InterfaceC21518b db2 = ((C18670a) connection).f60164a;
                C19981l.m26525g(db2, "db");
            }
        }
        mo13832e().createAllTables(connection);
    }

    /* JADX INFO: renamed from: h */
    public final void m13835h(InterfaceC21050a connection) {
        Object objM11033a;
        C19981l.m26525g(connection, "connection");
        InterfaceC21052c interfaceC21052cMo24558J0 = connection.mo24558J0("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name = 'room_master_table'");
        try {
            boolean z10 = interfaceC21052cMo24558J0.mo13839H0() && interfaceC21052cMo24558J0.mo13845n0(0) != 0;
            interfaceC21052cMo24558J0.close();
            if (z10) {
                InterfaceC21052c interfaceC21052cMo24558J1 = connection.mo24558J0("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1");
                try {
                    String strMo13849y0 = interfaceC21052cMo24558J1.mo13839H0() ? interfaceC21052cMo24558J1.mo13849y0(0) : null;
                    interfaceC21052cMo24558J1.close();
                    if (!C19981l.m26521c(mo13832e().getIdentityHash(), strMo13849y0) && !C19981l.m26521c(mo13832e().getLegacyIdentityHash(), strMo13849y0)) {
                        throw new IllegalStateException(("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: " + mo13832e().getIdentityHash() + ", found: " + strMo13849y0).toString());
                    }
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        C3874b0.m5957b(interfaceC21052cMo24558J1, th2);
                        throw th3;
                    }
                }
            } else {
                C1865a.m3094j("BEGIN EXCLUSIVE TRANSACTION", connection);
                try {
                    AbstractC9505x.a aVarOnValidateSchema = mo13832e().onValidateSchema(connection);
                    if (!aVarOnValidateSchema.f34362a) {
                        throw new IllegalStateException(("Pre-packaged database has an invalid schema: " + aVarOnValidateSchema.f34363b).toString());
                    }
                    mo13832e().onPostMigrate(connection);
                    m13836i(connection);
                    objM11033a = Unit.f64582a;
                    if (!(objM11033a instanceof C8540q.a)) {
                        C1865a.m3094j("END TRANSACTION", connection);
                    }
                    Throwable thM11032a = C8540q.m11032a(objM11033a);
                    if (thM11032a != null) {
                        C1865a.m3094j("ROLLBACK TRANSACTION", connection);
                        throw thM11032a;
                    }
                } catch (Throwable th4) {
                    objM11033a = C8541r.m11033a(th4);
                }
            }
            mo13832e().onOpen(connection);
            for (AbstractC9504w.b bVar : mo13830c()) {
                bVar.getClass();
                if (connection instanceof C18670a) {
                    bVar.mo5955a(((C18670a) connection).f60164a);
                }
            }
            this.f34233a = true;
        } catch (Throwable th5) {
            try {
                throw th5;
            } catch (Throwable th6) {
                C3874b0.m5957b(interfaceC21052cMo24558J0, th5);
                throw th6;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m13836i(InterfaceC21050a interfaceC21050a) {
        C1865a.m3094j("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)", interfaceC21050a);
        String hash = mo13832e().getIdentityHash();
        C19981l.m26525g(hash, "hash");
        C1865a.m3094j("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '" + hash + "')", interfaceC21050a);
    }
}
