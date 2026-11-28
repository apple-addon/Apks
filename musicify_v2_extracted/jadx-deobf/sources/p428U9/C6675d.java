package p428U9;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import android.util.Base64;
import androidx.work.impl.utils.C9564h;
import bi.C10083v;
import com.apple.android.music.data.emoji.p584db.entities.EmojiClass;
import com.apple.android.music.player.bookkeeper.BookKeeperSyncWorker;
import com.apple.android.music.storeapi.bplist.C15325a;
import com.apple.android.music.storeapi.bplist.C15326b;
import com.apple.android.music.storeapi.bplist.C15327c;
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
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p035Bd.C0354c;
import p067D1.C0767v;
import p108F.C1199a;
import p152H1.C1878n;
import p258M5.C3614B;
import p258M5.C3626e;
import p258M5.C3642u;
import p258M5.EnumC3630i;
import p258M5.EnumC3631j;
import p258M5.EnumC3640s;
import p279N5.C3848C;
import p279N5.C3870Z;
import p292Nj.C4087Y;
import p326Pb.C4603e;
import p347Qb.C4777a;
import p603dc.C18088c;
import p883tb.AbstractC23310c;
import p883tb.C23313f;

/* JADX INFO: renamed from: U9.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6675d {

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ int f22518d = 0;

    /* JADX INFO: renamed from: a */
    public final Context f22519a;

    /* JADX INFO: renamed from: b */
    public final ExecutorService f22520b = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: c */
    public C6672a f22521c;

    /* JADX INFO: renamed from: U9.d$a */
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

    /* JADX INFO: renamed from: U9.d$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements Runnable {

        /* JADX INFO: renamed from: a */
        public final C6672a f22522a;

        public b(C6672a c6672a, C6674c c6674c) {
            this.f22522a = c6672a;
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
            C6673b c6673b;
            Map map;
            String strM16345a = C20236f0.m26744z().m6894a().m16345a();
            C6672a c6672a = this.f22522a;
            SQLiteDatabase readableDatabase = c6672a.getReadableDatabase();
            String str = c6672a.f22511b;
            C1199a c1199aM9033a = C6672a.m9033a(readableDatabase.rawQuery(str, null));
            C6675d c6675d = C6675d.this;
            long jM9034b = c6675d.f22521c.m9034b();
            C1199a.e eVar = (C1199a.e) c1199aM9033a.values();
            ArrayList arrayList = new ArrayList(C1199a.this.f3600c);
            Iterator it = eVar.iterator();
            while (true) {
                it = it;
                c1199aM9033a = c1199aM9033a;
                if (!it.hasNext()) {
                    break;
                }
                C6673b c6673b2 = (C6673b) it.next();
                String str2 = c6673b2.f22513a;
                if (TextUtils.isEmpty(str2)) {
                    Charset charset = StandardCharsets.UTF_8;
                    C18088c.m24075b("BookKeeper reporting found a payload with adamId null or empty the guid is ".concat(new String(Base64.encode(strM16345a.getBytes(charset), 0), charset)));
                } else {
                    long j11 = jM9034b;
                    long j12 = c6673b2.f22517e;
                    String str3 = strM16345a;
                    HashMap map2 = new HashMap(4);
                    map2.put("bktm", Long.valueOf(c6673b2.f22514b));
                    map2.put("hbpl", String.valueOf(c6673b2.f22515c));
                    map2.put("plct", String.valueOf(c6673b2.f22516d));
                    map2.put("tstm", String.valueOf(j12));
                    LinkedHashMap linkedHashMap = new LinkedHashMap(4);
                    linkedHashMap.put("key", str2);
                    linkedHashMap.put("op", "put");
                    linkedHashMap.put("ordinal", String.valueOf(j12));
                    Logger logger = C15327c.f51934a;
                    C15325a c15325a = new C15325a(0);
                    c15325a.m19187a(map2);
                    linkedHashMap.put("value", C15327c.m19202h(c15325a));
                    arrayList.add(linkedHashMap);
                    jM9034b = j11;
                    strM16345a = str3;
                }
            }
            long j13 = jM9034b;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(4);
            if (!arrayList.isEmpty()) {
                linkedHashMap2.put("ops", arrayList);
            }
            linkedHashMap2.put("version", String.valueOf(j13));
            linkedHashMap2.put("domain", "com.apple.upp");
            linkedHashMap2.put("conflict-detection", "ordinal");
            C0767v.m1394e();
            Logger logger2 = C15327c.f51934a;
            C15325a c15325a2 = new C15325a(0);
            c15325a2.m19187a(linkedHashMap2);
            byte[] bArrM19202h = C15327c.m19202h(c15325a2);
            AbstractC23310c.a aVar = new AbstractC23310c.a();
            aVar.m29622e(Request.Method.POST);
            aVar.f77934a = "kvs-sync.com.apple.upp";
            aVar.m29620c("Content-Type", "application/x-plist");
            aVar.m29624g("guid", C20236f0.m26744z().m6894a().m16345a());
            C19981l.m26522d(bArrM19202h);
            aVar.m29619b(bArrM19202h);
            aVar.f77943j.streamMode();
            C23313f c23313fM29617b = aVar.m29618a().m29617b(C4087Y.f13771b);
            C1878n.m3126i(c23313fM29617b);
            Map<String, Object> mapM6902c = C4603e.m6902c(c23313fM29617b.f77956b.bodyAsInputStream());
            long jLongValue = -1;
            if (mapM6902c.containsKey("version")) {
                Object obj = mapM6902c.get("version");
                if (obj instanceof Long) {
                    jLongValue = ((Long) obj).longValue();
                }
            }
            if (mapM6902c.containsKey(EmojiClass.COLUMN_EMOJI_STATUS)) {
                Object obj2 = mapM6902c.get(EmojiClass.COLUMN_EMOJI_STATUS);
                if (obj2 instanceof Long) {
                    ((Long) obj2).getClass();
                }
            }
            Map map3 = (Map) mapM6902c.get("peer-ops");
            long j14 = jLongValue;
            long j15 = 0;
            if (map3 != null && map3.containsKey("puts") && (list = (List) map3.get("puts")) != null) {
                for (Map map4 : list) {
                    if (map4 != null) {
                        try {
                            if (map4.containsKey("value") && map4.containsKey("key")) {
                                String str4 = (String) map4.get("key");
                                try {
                                    c6673b = new C6673b();
                                    c6673b.f22513a = str4;
                                    c6673b.f22514b = j15;
                                    try {
                                        c6673b.f22515c = false;
                                        c6673b.f22516d = j15;
                                        j10 = j15;
                                        try {
                                            c6673b.f22517e = c6673b.m9036a();
                                            try {
                                                ArrayList arrayList2 = C15326b.m19189b((byte[]) map4.get("value")).f51927a;
                                                if (arrayList2.size() > 0) {
                                                    try {
                                                        map = arrayList2.get(0) instanceof Map ? (Map) arrayList2.get(0) : null;
                                                        if (map.containsKey("bktm")) {
                                                            c6673b.f22514b = ((Double) map.get("bktm")).longValue();
                                                        }
                                                        if (map.containsKey("hbpl")) {
                                                            c6673b.f22515c = ((Boolean) map.get("hbpl")).booleanValue();
                                                        }
                                                        if (map.containsKey("plct")) {
                                                            c6673b.f22516d = ((Long) map.get("plct")).longValue();
                                                        }
                                                        if (map.containsKey("tstm")) {
                                                            c6673b.f22517e = ((Double) map.get("tstm")).longValue();
                                                        }
                                                    } catch (IOException e10) {
                                                        e = e10;
                                                        C18088c.m24076c(e);
                                                    }
                                                }
                                                if (map.containsKey("bktm")) {
                                                    c6673b.f22514b = ((Double) map.get("bktm")).longValue();
                                                }
                                                if (map.containsKey("hbpl")) {
                                                    c6673b.f22515c = ((Boolean) map.get("hbpl")).booleanValue();
                                                }
                                                if (map.containsKey("plct")) {
                                                    c6673b.f22516d = ((Long) map.get("plct")).longValue();
                                                }
                                                if (map.containsKey("tstm")) {
                                                    c6673b.f22517e = ((Double) map.get("tstm")).longValue();
                                                }
                                            } catch (IOException e11) {
                                                e = e11;
                                            }
                                        } catch (IOException e12) {
                                            e = e12;
                                            c6673b = null;
                                            C18088c.m24076c(e);
                                            if (c6673b != null) {
                                                c6675d.f22521c.m9035c(c6673b);
                                            }
                                            j15 = j10;
                                        }
                                    } catch (IOException e13) {
                                        e = e13;
                                        j10 = j15;
                                        c6673b = null;
                                        C18088c.m24076c(e);
                                        if (c6673b != null) {
                                            c6675d.f22521c.m9035c(c6673b);
                                        }
                                        j15 = j10;
                                    }
                                } catch (IOException e14) {
                                    e = e14;
                                    j10 = j15;
                                }
                            } else {
                                j10 = j15;
                                c6673b = null;
                            }
                        } catch (IOException e15) {
                            e = e15;
                            j10 = j15;
                        }
                    } else {
                        j10 = j15;
                        c6673b = null;
                    }
                    if (c6673b != null) {
                        c6675d.f22521c.m9035c(c6673b);
                    }
                    j15 = j10;
                }
            }
            long j16 = j15;
            C6672a c6672a2 = c6675d.f22521c;
            if (j14 <= j16) {
                c6672a2.getClass();
            } else if (j14 > c6672a2.m9034b()) {
                String strValueOf = String.valueOf(j14);
                SQLiteDatabase writableDatabase = c6672a2.getWritableDatabase();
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
            if (c1199aM9033a.isEmpty() || j14 > j13) {
                for (Map.Entry entry : (C1199a.a) c1199aM9033a.entrySet()) {
                    if (C6672a.m9033a(c6672a.getReadableDatabase().rawQuery(str, null)).get(entry.getKey()) != 0) {
                        c6672a.m9035c((C6673b) entry.getValue());
                    }
                }
            }
        }
    }

    public C6675d(Context context) {
        this.f22519a = context;
        this.f22521c = new C6672a(context);
    }

    /* JADX INFO: renamed from: b */
    public static void m9037b() {
        try {
            C4777a.f15977a.getClass();
            if (C4777a.m7054h()) {
                C3870Z c3870zM5948e = C3870Z.m5948e();
                if (c3870zM5948e == null) {
                    throw new IllegalStateException("WorkManager is not initialized properly.  The most likely cause is that you disabled WorkManagerInitializer in your manifest but forgot to call WorkManager#initialize in your Application#onCreate or a ContentProvider.");
                }
                EnumC3640s enumC3640s = EnumC3640s.NOT_REQUIRED;
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                EnumC3640s networkType = EnumC3640s.CONNECTED;
                C19981l.m26525g(networkType, "networkType");
                C3626e c3626e = new C3626e(new C9564h(null), networkType, false, false, false, false, -1L, -1L, C10083v.m14433R0(linkedHashSet));
                a aVar = a.SYNC_DELAY_PUSH_LOCAL_CHANGE_NOW;
                if (aVar == a.SYNC_DELAY_PUSH_UNSCHEDULED_CHANGES) {
                    c3870zM5948e.m5952d("BOOKKEEPER_SYNC_PERIODIC_WORK_NAME", EnumC3630i.REPLACE, new C3614B.a(BookKeeperSyncWorker.class, aVar.delay, TimeUnit.SECONDS).m5630a());
                    return;
                }
                C3642u.a aVar2 = new C3642u.a(BookKeeperSyncWorker.class);
                aVar2.f12396b.f22461j = c3626e;
                C3642u.a aVarM5631d = aVar2.m5631d(aVar.delay, TimeUnit.SECONDS);
                aVarM5631d.f12397c.add("OUTPUT");
                EnumC3631j existingWorkPolicy = EnumC3631j.REPLACE;
                C3642u c3642uM5630a = aVarM5631d.m5630a();
                C19981l.m26525g(existingWorkPolicy, "existingWorkPolicy");
                List listM568l = C0354c.m568l(c3642uM5630a);
                if (listM568l.isEmpty()) {
                    throw new IllegalArgumentException("beginUniqueWork needs at least one OneTimeWorkRequest.");
                }
                new C3848C(c3870zM5948e, "BOOKKEEPER_SYNC_UNIQUE_WORK_NAME", existingWorkPolicy, listM568l).m5943h1();
            }
        } catch (Exception e10) {
            C18088c.m24076c(e10);
        }
    }

    /* JADX INFO: renamed from: a */
    public final C1199a m9038a(ArrayList arrayList) {
        C6672a c6672a = this.f22521c;
        return C6672a.m9033a(c6672a.getReadableDatabase().rawQuery(c6672a.f22512c + " (" + TextUtils.join(",", arrayList) + ")", null));
    }
}
