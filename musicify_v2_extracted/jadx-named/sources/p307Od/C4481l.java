package p307Od;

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
import p000A.C0000a;
import p000A.C0005f;
import p047C3.InterfaceC0540o;
import p226Kd.C3286a;
import p226Kd.C3287b;
import p226Kd.C3288c;
import p226Kd.C3289d;
import p226Kd.C3290e;
import p226Kd.C3291f;
import p246Ld.C3502a;
import p360R3.C4994q;
import p360R3.C4997t;
import p360R3.InterfaceC5003z;

/* JADX INFO: renamed from: Od.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C4481l implements C4482m.a, InterfaceC0540o, RemoteUtils.InterfaceC8798b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f15223a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f15224b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f15225c;

    public /* synthetic */ C4481l(Object obj, Object obj2, Object obj3) {
        this.f15223a = obj;
        this.f15224b = obj2;
        this.f15225c = obj3;
    }

    @Override // p047C3.InterfaceC0540o
    public void accept(Object obj) {
        InterfaceC5003z.a aVar = (InterfaceC5003z.a) this.f15223a;
        ((InterfaceC5003z) obj).mo3899i(aVar.f17055a, aVar.f17056b, (C4994q) this.f15224b, (C4997t) this.f15225c);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002e A[PHI: r5
      0x002e: PHI (r5v12 Kd.c$a) = (r5v5 Kd.c$a), (r5v6 Kd.c$a), (r5v7 Kd.c$a), (r5v8 Kd.c$a), (r5v9 Kd.c$a), (r5v10 Kd.c$a) binds: [B:9:0x002c, B:12:0x0036, B:15:0x003f, B:18:0x0048, B:21:0x0051, B:24:0x005a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p307Od.C4482m.a
    public Object apply(Object obj) {
        HashMap map;
        Cursor cursor = (Cursor) obj;
        C4482m c4482m = (C4482m) this.f15223a;
        c4482m.getClass();
        while (true) {
            boolean zMoveToNext = cursor.moveToNext();
            map = (HashMap) this.f15224b;
            if (!zMoveToNext) {
                break;
            }
            String string = cursor.getString(0);
            int i10 = cursor.getInt(1);
            C3288c.a aVar = C3288c.a.REASON_UNKNOWN;
            if (i10 != aVar.getNumber()) {
                C3288c.a aVar2 = C3288c.a.MESSAGE_TOO_OLD;
                if (i10 == aVar2.getNumber()) {
                    aVar = aVar2;
                } else {
                    aVar2 = C3288c.a.CACHE_FULL;
                    if (i10 == aVar2.getNumber()) {
                        aVar = aVar2;
                    } else {
                        aVar2 = C3288c.a.PAYLOAD_TOO_BIG;
                        if (i10 == aVar2.getNumber()) {
                            aVar = aVar2;
                        } else {
                            aVar2 = C3288c.a.MAX_RETRIES_REACHED;
                            if (i10 == aVar2.getNumber()) {
                                aVar = aVar2;
                            } else {
                                aVar2 = C3288c.a.INVALID_PAYLOD;
                                if (i10 == aVar2.getNumber()) {
                                    aVar = aVar2;
                                } else {
                                    aVar2 = C3288c.a.SERVER_ERROR;
                                    if (i10 == aVar2.getNumber()) {
                                        aVar = aVar2;
                                    } else {
                                        C3502a.m5440a("SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN", Integer.valueOf(i10));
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
            ((List) map.get(string)).add(new C3288c(j10, aVar));
        }
        Iterator it = map.entrySet().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            C3286a.a aVar3 = (C3286a.a) this.f15225c;
            if (!zHasNext) {
                long jMo501b = c4482m.f15228b.mo501b();
                SQLiteDatabase sQLiteDatabaseM6820i = c4482m.m6820i();
                sQLiteDatabaseM6820i.beginTransaction();
                try {
                    Cursor cursorRawQuery = sQLiteDatabaseM6820i.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]);
                    try {
                        cursorRawQuery.moveToNext();
                        C3291f c3291f = new C3291f(cursorRawQuery.getLong(0), jMo501b);
                        cursorRawQuery.close();
                        sQLiteDatabaseM6820i.setTransactionSuccessful();
                        sQLiteDatabaseM6820i.endTransaction();
                        aVar3.f11091a = c3291f;
                        aVar3.f11093c = new C3287b(new C3290e(c4482m.m6820i().compileStatement("PRAGMA page_size").simpleQueryForLong() * c4482m.m6820i().compileStatement("PRAGMA page_count").simpleQueryForLong(), AbstractC4474e.f15208a.f15200b));
                        aVar3.f11094d = c4482m.f15231e.get();
                        return new C3286a(aVar3.f11091a, Collections.unmodifiableList(aVar3.f11092b), aVar3.f11093c, aVar3.f11094d);
                    } catch (Throwable th2) {
                        cursorRawQuery.close();
                        throw th2;
                    }
                } catch (Throwable th3) {
                    sQLiteDatabaseM6820i.endTransaction();
                    throw th3;
                }
            }
            Map.Entry entry = (Map.Entry) it.next();
            int i11 = C3289d.f11098c;
            new ArrayList();
            aVar3.f11092b.add(new C3289d((String) entry.getKey(), Collections.unmodifiableList((List) entry.getValue())));
        }
    }

    @Override // androidx.car.app.utils.RemoteUtils.InterfaceC8798b
    public Object call() throws RemoteException {
        C0000a c0000a;
        IOnDoneCallback iOnDoneCallback = (IOnDoneCallback) this.f15223a;
        Object obj = this.f15224b;
        if (obj == null) {
            c0000a = null;
        } else {
            try {
                c0000a = new C0000a(obj);
            } catch (C0005f e10) {
                RemoteUtils.m11430e(iOnDoneCallback, e10, (String) this.f15225c);
                return null;
            }
        }
        iOnDoneCallback.onSuccess(c0000a);
        return null;
    }
}
