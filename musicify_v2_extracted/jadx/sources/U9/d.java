package U9;

import D1.v;
import F.C1093a;
import H1.n;
import M5.B;
import M5.C1645e;
import M5.EnumC1649i;
import M5.j;
import M5.s;
import M5.u;
import N5.C;
import N5.Z;
import Nj.Y;
import Pb.e;
import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import android.util.Base64;
import androidx.work.impl.utils.h;
import com.apple.android.music.data.emoji.db.entities.EmojiClass;
import com.apple.android.music.player.bookkeeper.BookKeeperSyncWorker;
import com.apple.android.music.storeapi.modelprivate.Request;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import kotlin.jvm.internal.l;
import p242la.C5335f0;
import p400tb.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f22232d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f22233a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ExecutorService f22234b = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public U9.a f22235c;

    /* JADX INFO: compiled from: MusicApp */
    public enum a {
        SYNC_DELAY_PUSH_UNSCHEDULED_CHANGES(1800),
        SYNC_DELAY_PUSH_LOCAL_CHANGE_SOON(20),
        SYNC_DELAY_PUSH_LOCAL_CHANGE_NOW(1);

        private final int delay;

        a(int i10) {
            this.delay = i10;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final U9.a f22236a;

        public b(U9.a aVar, c cVar) {
            this.f22236a = aVar;
        }

        /* JADX WARN: Code duplicated, block: B:129:0x027d A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:55:0x0213 A[Catch: IOException -> 0x0220, TryCatch #5 {IOException -> 0x0220, blocks: (B:48:0x01fc, B:50:0x0204, B:53:0x020d, B:55:0x0213, B:58:0x0222, B:60:0x0228, B:61:0x0234, B:63:0x023a, B:64:0x0246, B:66:0x024c), top: B:116:0x01fc }] */
        /* JADX WARN: Code duplicated, block: B:60:0x0228 A[Catch: IOException -> 0x0220, TryCatch #5 {IOException -> 0x0220, blocks: (B:48:0x01fc, B:50:0x0204, B:53:0x020d, B:55:0x0213, B:58:0x0222, B:60:0x0228, B:61:0x0234, B:63:0x023a, B:64:0x0246, B:66:0x024c), top: B:116:0x01fc }] */
        /* JADX WARN: Code duplicated, block: B:63:0x023a A[Catch: IOException -> 0x0220, TryCatch #5 {IOException -> 0x0220, blocks: (B:48:0x01fc, B:50:0x0204, B:53:0x020d, B:55:0x0213, B:58:0x0222, B:60:0x0228, B:61:0x0234, B:63:0x023a, B:64:0x0246, B:66:0x024c), top: B:116:0x01fc }] */
        /* JADX WARN: Code duplicated, block: B:66:0x024c A[Catch: IOException -> 0x0220, TRY_LEAVE, TryCatch #5 {IOException -> 0x0220, blocks: (B:48:0x01fc, B:50:0x0204, B:53:0x020d, B:55:0x0213, B:58:0x0222, B:60:0x0228, B:61:0x0234, B:63:0x023a, B:64:0x0246, B:66:0x024c), top: B:116:0x01fc }] */
        /* JADX WARN: Code duplicated, block: B:80:0x026d  */
        /* JADX WARN: Code duplicated, block: B:84:0x0278  */
        @Override // java.lang.Runnable
        public final void run() throws Throwable {
            List<Map> list;
            long j10;
            U9.b bVar;
            Map map;
            String strA = C5335f0.z().a().a();
            U9.a aVar = this.f22236a;
            SQLiteDatabase readableDatabase = aVar.getReadableDatabase();
            String str = aVar.f22225b;
            C1093a c1093aA = U9.a.a(readableDatabase.rawQuery(str, null));
            d dVar = d.this;
            long jB = dVar.f22235c.b();
            C1093a.e eVar = (C1093a.e) c1093aA.values();
            ArrayList arrayList = new ArrayList(C1093a.this.f3590c);
            Iterator it = eVar.iterator();
            while (true) {
                it = it;
                c1093aA = c1093aA;
                if (!it.hasNext()) {
                    break;
                }
                U9.b bVar2 = (U9.b) it.next();
                String str2 = bVar2.f22227a;
                if (TextUtils.isEmpty(str2)) {
                    Charset charset = StandardCharsets.UTF_8;
                    p080dc.c.b("BookKeeper reporting found a payload with adamId null or empty the guid is ".concat(new String(Base64.encode(strA.getBytes(charset), 0), charset)));
                } else {
                    long j11 = jB;
                    long j12 = bVar2.f22231e;
                    String str3 = strA;
                    HashMap map2 = new HashMap(4);
                    map2.put("bktm", Long.valueOf(bVar2.f22228b));
                    map2.put("hbpl", String.valueOf(bVar2.f22229c));
                    map2.put("plct", String.valueOf(bVar2.f22230d));
                    map2.put("tstm", String.valueOf(j12));
                    LinkedHashMap linkedHashMap = new LinkedHashMap(4);
                    linkedHashMap.put("key", str2);
                    linkedHashMap.put("op", "put");
                    linkedHashMap.put("ordinal", String.valueOf(j12));
                    Logger logger = com.apple.android.music.storeapi.bplist.c.f50563a;
                    com.apple.android.music.storeapi.bplist.a aVar2 = new com.apple.android.music.storeapi.bplist.a(0);
                    aVar2.a(map2);
                    linkedHashMap.put("value", com.apple.android.music.storeapi.bplist.c.h(aVar2));
                    arrayList.add(linkedHashMap);
                    jB = j11;
                    strA = str3;
                }
            }
            long j13 = jB;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(4);
            if (!arrayList.isEmpty()) {
                linkedHashMap2.put("ops", arrayList);
            }
            linkedHashMap2.put("version", String.valueOf(j13));
            linkedHashMap2.put("domain", "com.apple.upp");
            linkedHashMap2.put("conflict-detection", "ordinal");
            v.e();
            Logger logger2 = com.apple.android.music.storeapi.bplist.c.f50563a;
            com.apple.android.music.storeapi.bplist.a aVar3 = new com.apple.android.music.storeapi.bplist.a(0);
            aVar3.a(linkedHashMap2);
            byte[] bArrH = com.apple.android.music.storeapi.bplist.c.h(aVar3);
            tb.c.a aVar4 = new tb.c.a();
            aVar4.e(Request.Method.POST);
            aVar4.f76189a = "kvs-sync.com.apple.upp";
            aVar4.c("Content-Type", "application/x-plist");
            aVar4.g("guid", C5335f0.z().a().a());
            l.d(bArrH);
            aVar4.b(bArrH);
            aVar4.f76198j.streamMode();
            f fVarB = aVar4.a().b(Y.f13597b);
            n.i(fVarB);
            Map<String, Object> mapC = e.c(fVarB.f76211b.bodyAsInputStream());
            long jLongValue = -1;
            if (mapC.containsKey("version")) {
                Object obj = mapC.get("version");
                if (obj instanceof Long) {
                    jLongValue = ((Long) obj).longValue();
                }
            }
            if (mapC.containsKey(EmojiClass.COLUMN_EMOJI_STATUS)) {
                Object obj2 = mapC.get(EmojiClass.COLUMN_EMOJI_STATUS);
                if (obj2 instanceof Long) {
                    ((Long) obj2).getClass();
                }
            }
            Map map3 = (Map) mapC.get("peer-ops");
            long j14 = jLongValue;
            long j15 = 0;
            if (map3 != null && map3.containsKey("puts") && (list = (List) map3.get("puts")) != null) {
                for (Map map4 : list) {
                    if (map4 != null) {
                        try {
                            if (map4.containsKey("value") && map4.containsKey("key")) {
                                String str4 = (String) map4.get("key");
                                try {
                                    bVar = new U9.b();
                                    bVar.f22227a = str4;
                                    bVar.f22228b = j15;
                                    try {
                                        bVar.f22229c = false;
                                        bVar.f22230d = j15;
                                        j10 = j15;
                                        try {
                                            bVar.f22231e = bVar.a();
                                            try {
                                                ArrayList arrayList2 = com.apple.android.music.storeapi.bplist.b.b((byte[]) map4.get("value")).f50556a;
                                                if (arrayList2.size() > 0) {
                                                    try {
                                                        map = arrayList2.get(0) instanceof Map ? (Map) arrayList2.get(0) : null;
                                                        if (map.containsKey("bktm")) {
                                                            bVar.f22228b = ((Double) map.get("bktm")).longValue();
                                                        }
                                                        if (map.containsKey("hbpl")) {
                                                            bVar.f22229c = ((Boolean) map.get("hbpl")).booleanValue();
                                                        }
                                                        if (map.containsKey("plct")) {
                                                            bVar.f22230d = ((Long) map.get("plct")).longValue();
                                                        }
                                                        if (map.containsKey("tstm")) {
                                                            bVar.f22231e = ((Double) map.get("tstm")).longValue();
                                                        }
                                                    } catch (IOException e10) {
                                                        e = e10;
                                                        p080dc.c.c(e);
                                                    }
                                                }
                                                if (map.containsKey("bktm")) {
                                                    bVar.f22228b = ((Double) map.get("bktm")).longValue();
                                                }
                                                if (map.containsKey("hbpl")) {
                                                    bVar.f22229c = ((Boolean) map.get("hbpl")).booleanValue();
                                                }
                                                if (map.containsKey("plct")) {
                                                    bVar.f22230d = ((Long) map.get("plct")).longValue();
                                                }
                                                if (map.containsKey("tstm")) {
                                                    bVar.f22231e = ((Double) map.get("tstm")).longValue();
                                                }
                                            } catch (IOException e11) {
                                                e = e11;
                                            }
                                        } catch (IOException e12) {
                                            e = e12;
                                            bVar = null;
                                            p080dc.c.c(e);
                                            if (bVar != null) {
                                                dVar.f22235c.c(bVar);
                                            }
                                            j15 = j10;
                                        }
                                    } catch (IOException e13) {
                                        e = e13;
                                        j10 = j15;
                                        bVar = null;
                                        p080dc.c.c(e);
                                        if (bVar != null) {
                                            dVar.f22235c.c(bVar);
                                        }
                                        j15 = j10;
                                    }
                                } catch (IOException e14) {
                                    e = e14;
                                    j10 = j15;
                                }
                            } else {
                                j10 = j15;
                                bVar = null;
                            }
                        } catch (IOException e15) {
                            e = e15;
                            j10 = j15;
                        }
                    } else {
                        j10 = j15;
                        bVar = null;
                    }
                    if (bVar != null) {
                        dVar.f22235c.c(bVar);
                    }
                    j15 = j10;
                }
            }
            long j16 = j15;
            U9.a aVar5 = dVar.f22235c;
            if (j14 <= j16) {
                aVar5.getClass();
            } else if (j14 > aVar5.b()) {
                String strValueOf = String.valueOf(j14);
                SQLiteDatabase writableDatabase = aVar5.getWritableDatabase();
                writableDatabase.beginTransaction();
                try {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("key", "version");
                    contentValues.put("value", strValueOf);
                    writableDatabase.replace("bookkeeperskeyvalue", null, contentValues);
                    writableDatabase.setTransactionSuccessful();
                } catch (Exception unused) {
                } finally {
                    writableDatabase.endTransaction();
                }
            }
            if (c1093aA.isEmpty() || j14 > j13) {
                for (Map.Entry entry : (C1093a.C0045a) c1093aA.entrySet()) {
                    if (U9.a.a(aVar.getReadableDatabase().rawQuery(str, null)).get(entry.getKey()) != 0) {
                        aVar.c((U9.b) entry.getValue());
                    }
                }
            }
        }
    }

    public d(Context context) {
        this.f22233a = context;
        this.f22235c = new U9.a(context);
    }

    public static void b() {
        try {
            Qb.a.f15781a.getClass();
            if (Qb.a.h()) {
                Z zE = Z.e();
                if (zE == null) {
                    throw new IllegalStateException("WorkManager is not initialized properly.  The most likely cause is that you disabled WorkManagerInitializer in your manifest but forgot to call WorkManager#initialize in your Application#onCreate or a ContentProvider.");
                }
                s sVar = s.NOT_REQUIRED;
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                s networkType = s.CONNECTED;
                l.g(networkType, "networkType");
                C1645e c1645e = new C1645e(new h(null), networkType, false, false, false, false, -1L, -1L, p042bi.v.R0(linkedHashSet));
                a aVar = a.SYNC_DELAY_PUSH_LOCAL_CHANGE_NOW;
                if (aVar == a.SYNC_DELAY_PUSH_UNSCHEDULED_CHANGES) {
                    zE.d("BOOKKEEPER_SYNC_PERIODIC_WORK_NAME", EnumC1649i.REPLACE, new B.a(BookKeeperSyncWorker.class, aVar.delay, TimeUnit.SECONDS).a());
                    return;
                }
                u.a aVar2 = new u.a(BookKeeperSyncWorker.class);
                aVar2.f12244b.f22178j = c1645e;
                u.a aVarD = aVar2.d(aVar.delay, TimeUnit.SECONDS);
                aVarD.f12245c.add("OUTPUT");
                j existingWorkPolicy = j.REPLACE;
                u uVarA = aVarD.a();
                l.g(existingWorkPolicy, "existingWorkPolicy");
                List listL = Bd.c.l(uVarA);
                if (listL.isEmpty()) {
                    throw new IllegalArgumentException("beginUniqueWork needs at least one OneTimeWorkRequest.");
                }
                new C(zE, "BOOKKEEPER_SYNC_UNIQUE_WORK_NAME", existingWorkPolicy, listL).h1();
            }
        } catch (Exception e10) {
            p080dc.c.c(e10);
        }
    }

    public final C1093a a(ArrayList arrayList) {
        U9.a aVar = this.f22235c;
        return U9.a.a(aVar.getReadableDatabase().rawQuery(aVar.f22226c + " (" + TextUtils.join(",", arrayList) + ")", null));
    }
}
