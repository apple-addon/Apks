package Od;

import C3.InterfaceC0997o;
import R3.C1867q;
import R3.C1869t;
import R3.z;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.RemoteException;
import androidx.car.app.IOnDoneCallback;
import androidx.car.app.utils.RemoteUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class l implements m.a, InterfaceC0997o, RemoteUtils.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f15034a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f15035b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f15036c;

    public /* synthetic */ l(Object obj, Object obj2, Object obj3) {
        this.f15034a = obj;
        this.f15035b = obj2;
        this.f15036c = obj3;
    }

    @Override // C3.InterfaceC0997o
    public void accept(Object obj) {
        z.a aVar = (z.a) this.f15034a;
        ((z) obj).i(aVar.f16842a, aVar.f16843b, (C1867q) this.f15035b, (C1869t) this.f15036c);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002e A[PHI: r5
      0x002e: PHI (r5v12 Kd.c$a) = (r5v5 Kd.c$a), (r5v6 Kd.c$a), (r5v7 Kd.c$a), (r5v8 Kd.c$a), (r5v9 Kd.c$a), (r5v10 Kd.c$a) binds: [B:9:0x002c, B:12:0x0036, B:15:0x003f, B:18:0x0048, B:21:0x0051, B:24:0x005a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // Od.m.a
    public Object apply(Object obj) {
        HashMap map;
        Cursor cursor = (Cursor) obj;
        m mVar = (m) this.f15034a;
        mVar.getClass();
        while (true) {
            boolean zMoveToNext = cursor.moveToNext();
            map = (HashMap) this.f15035b;
            if (!zMoveToNext) {
                break;
            }
            String string = cursor.getString(0);
            int i10 = cursor.getInt(1);
            Kd.c.a aVar = Kd.c.a.REASON_UNKNOWN;
            if (i10 != aVar.getNumber()) {
                Kd.c.a aVar2 = Kd.c.a.MESSAGE_TOO_OLD;
                if (i10 == aVar2.getNumber()) {
                    aVar = aVar2;
                } else {
                    aVar2 = Kd.c.a.CACHE_FULL;
                    if (i10 == aVar2.getNumber()) {
                        aVar = aVar2;
                    } else {
                        aVar2 = Kd.c.a.PAYLOAD_TOO_BIG;
                        if (i10 == aVar2.getNumber()) {
                            aVar = aVar2;
                        } else {
                            aVar2 = Kd.c.a.MAX_RETRIES_REACHED;
                            if (i10 == aVar2.getNumber()) {
                                aVar = aVar2;
                            } else {
                                aVar2 = Kd.c.a.INVALID_PAYLOD;
                                if (i10 == aVar2.getNumber()) {
                                    aVar = aVar2;
                                } else {
                                    aVar2 = Kd.c.a.SERVER_ERROR;
                                    if (i10 == aVar2.getNumber()) {
                                        aVar = aVar2;
                                    } else {
                                        Ld.a.a("SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN", Integer.valueOf(i10));
                                    }
                                }
                            }
                        }
                    }
                }
            }
            long j10 = cursor.getLong(2);
            if (!map.containsKey(string)) {
                map.put(string, new ArrayList());
            }
            ((List) map.get(string)).add(new Kd.c(j10, aVar));
        }
        Iterator it = map.entrySet().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            Kd.a.C0096a c0096a = (Kd.a.C0096a) this.f15036c;
            if (!zHasNext) {
                long jB = mVar.f15039b.b();
                SQLiteDatabase sQLiteDatabaseI = mVar.i();
                sQLiteDatabaseI.beginTransaction();
                try {
                    Cursor cursorRawQuery = sQLiteDatabaseI.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]);
                    try {
                        cursorRawQuery.moveToNext();
                        Kd.f fVar = new Kd.f(cursorRawQuery.getLong(0), jB);
                        cursorRawQuery.close();
                        sQLiteDatabaseI.setTransactionSuccessful();
                        sQLiteDatabaseI.endTransaction();
                        c0096a.f10966a = fVar;
                        c0096a.f10968c = new Kd.b(new Kd.e(mVar.i().compileStatement("PRAGMA page_size").simpleQueryForLong() * mVar.i().compileStatement("PRAGMA page_count").simpleQueryForLong(), e.f15019a.f15011b));
                        c0096a.f10969d = mVar.f15042e.get();
                        return new Kd.a(c0096a.f10966a, Collections.unmodifiableList(c0096a.f10967b), c0096a.f10968c, c0096a.f10969d);
                    } catch (Throwable th2) {
                        cursorRawQuery.close();
                        throw th2;
                    }
                } catch (Throwable th3) {
                    sQLiteDatabaseI.endTransaction();
                    throw th3;
                }
            }
            Map.Entry entry = (Map.Entry) it.next();
            int i11 = Kd.d.f10973c;
            new ArrayList();
            c0096a.f10967b.add(new Kd.d((String) entry.getKey(), Collections.unmodifiableList((List) entry.getValue())));
        }
    }

    @Override // androidx.car.app.utils.RemoteUtils.b
    public Object call() throws RemoteException {
        A.a aVar;
        IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.f15034a;
        Object obj = this.f15035b;
        if (obj == null) {
            aVar = null;
        } else {
            try {
                aVar = new A.a(obj);
            } catch (A.f e10) {
                RemoteUtils.e(iOnDoneCallback, e10, (String) this.f15036c);
                return null;
            }
        }
        iOnDoneCallback.onSuccess(aVar);
        return null;
    }
}
