package N8;

import D1.v;
import F.C1093a;
import G4.C1138f;
import Nj.C1699g;
import Nj.H;
import Nj.Y;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.database.sqlite.SQLiteDatabase;
import android.os.Environment;
import android.text.TextUtils;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.figarometrics.events.CarPlaybackEvent;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.mediaapi.models.RadioStation;
import com.apple.android.music.storeapi.model.Bag;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.mediaservices.amsfacade.MetricsClientId;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class j {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static volatile Hd.b f13269h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static j f13270i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static String f13272k;
    public static String l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static String f13273m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static boolean f13274n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static volatile C1093a<String, String> f13276p;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n f13278b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public m f13279c;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final ConcurrentLinkedQueue f13271j = new ConcurrentLinkedQueue();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static boolean f13275o = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ScheduledExecutorService f13277a = Executors.newSingleThreadScheduledExecutor();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f13280d = new e();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f f13281e = new f();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a f13282f = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b f13283g = new b();

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            j.a(j.this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            Hd.b bVar = j.f13269h;
            n nVar = j.this.f13278b;
            nVar.b().size();
            if (nVar.b().size() > 500) {
                SQLiteDatabase writableDatabase = nVar.getWritableDatabase();
                writableDatabase.beginTransaction();
                try {
                    writableDatabase.delete(RadioStation.Relationship.EVENTS, null, null);
                    writableDatabase.setTransactionSuccessful();
                } catch (Exception unused) {
                } finally {
                    writableDatabase.endTransaction();
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c implements Dh.e<Throwable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Event f13286a;

        public c(Event event) {
            this.f13286a = event;
        }

        @Override // Dh.e
        public final void accept(Throwable th2) throws Throwable {
            ConcurrentLinkedQueue concurrentLinkedQueue = j.f13271j;
            concurrentLinkedQueue.add(this.f13286a);
            concurrentLinkedQueue.size();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class d implements Dh.g<Map, Event> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Event f13287a;

        public d(Event event) {
            this.f13287a = event;
        }

        @Override // Dh.g
        /* JADX INFO: renamed from: apply */
        public final Event mo3apply(Map map) throws Throwable {
            Map map2 = map;
            Event event = this.f13287a;
            if (map2 != null) {
                event.getEventData().putAll(map2);
                Object obj = event.getEventData().get(Event.TOPIC);
                j jVar = j.this;
                if (obj == null) {
                    HashMap<String, Object> eventData = event.getEventData();
                    jVar.f13279c.getClass();
                    eventData.put(Event.TOPIC, "xp_its_music_main");
                }
                if (!event.hasBeenDuped()) {
                    Object obj2 = event.getEventData().get(Event.TOPIC);
                    jVar.f13279c.getClass();
                    if (obj2.equals("xp_its_music_main")) {
                        if (!(j.f13276p != null) && event.getEventType() != null) {
                            Event eventDuplicateEvent = Event.duplicateEvent(event);
                            Date date = new Date();
                            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd-MM-yyyy");
                            String str = simpleDateFormat.format(date);
                            Context context = (Context) Oc.c.h().a().f2301a;
                            if (!str.equals(O8.a.a(context))) {
                                SharedPreferences.Editor editorEdit = O8.a.C0148a.a(context).edit();
                                editorEdit.putString("key_private_client_id_timestamp_day", str);
                                editorEdit.apply();
                                O8.a.b(context, 0);
                            }
                            int i10 = O8.a.C0148a.a(context).getInt("key_private_client_id_event_count", 0);
                            UUID uuidRandomUUID = UUID.randomUUID();
                            try {
                                eventDuplicateEvent.getEventData().put(Event.EVENT_TIME, Long.valueOf(simpleDateFormat.parse(O8.a.a(context)).getTime() + ((long) i10)));
                            } catch (ParseException unused) {
                            }
                            eventDuplicateEvent.getEventData().put(CarPlaybackEvent.CLIENT_ID, "");
                            eventDuplicateEvent.getEventData().put("clientEventId", uuidRandomUUID.toString());
                            eventDuplicateEvent.getEventData().put(Event.TOPIC, "xp_amp_music_cs_unidentified");
                            jVar.d(eventDuplicateEvent);
                            O8.a.b(context, i10 + 1);
                        }
                    }
                }
                Object obj3 = event.getEventData().get(Event.TOPIC);
                HashMap map3 = jVar.f13279c.f13300f;
                if (map3 != null && map3.containsKey(obj3) && ((List) jVar.f13279c.f13300f.get(obj3)).size() > 0) {
                    Iterator it = ((List) jVar.f13279c.f13300f.get(obj3)).iterator();
                    while (it.hasNext()) {
                        event.getEventData().remove((String) it.next());
                    }
                }
            }
            if (event.getEventData().containsKey(CarPlaybackEvent.KEY_DSID) && event.getEventData().get(Event.TOPIC).equals("xp_amp_music_cs_unidentified")) {
                event.getEventData().remove(CarPlaybackEvent.KEY_DSID);
            }
            if (!event.getEventData().containsKey(Event.USER_AGENT)) {
                HashMap<String, Object> eventData2 = event.getEventData();
                Oc.c.h();
                eventData2.put(Event.USER_AGENT, p243lb.a.j());
            }
            return event;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class e implements Dh.g<Event, Event> {
        public e() {
        }

        @Override // Dh.g
        /* JADX INFO: renamed from: apply */
        public final Event mo3apply(Event event) throws Throwable {
            Event event2 = event;
            try {
                Hd.b bVar = j.f13269h;
                event2.toString();
                j.this.f13278b.c(event2);
                return event2;
            } catch (IllegalStateException unused) {
                Hd.b bVar2 = j.f13269h;
                return event2;
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (j.f13274n) {
                return;
            }
            j.a(j.this);
        }
    }

    public j() {
        final Context context = (Context) Oc.c.h().a().f2301a;
        try {
            PackageManager packageManager = context.getPackageManager();
            String packageName = context.getPackageName();
            f13272k = packageName;
            PackageInfo packageInfo = packageManager.getPackageInfo(packageName, 0);
            l = packageInfo.versionName;
            f13273m = String.valueOf(packageInfo.getLongVersionCode());
        } catch (PackageManager.NameNotFoundException unused) {
        }
        this.f13278b = new n(context, "events.db", null, 1);
        v.e();
        Pb.a aVarC = p243lb.b.c();
        aVarC.f15360b = new p448w2.a() { // from class: N8.g
            @Override // p448w2.a
            public final void accept(Object obj) {
                Bag bag = (Bag) obj;
                j jVar = this.f13265a;
                Map mapDictionaryValueForKey = bag.dictionaryValueForKey("metrics");
                Map mapDictionaryValueForKey2 = bag.dictionaryValueForKey("musicCommon");
                if (!mapDictionaryValueForKey.isEmpty() && !mapDictionaryValueForKey2.isEmpty()) {
                    m mVar = new m();
                    mVar.f13295a = A.c.d((String) mapDictionaryValueForKey.get("metricsUrl"), "/2/");
                    mVar.f13296b = ((Double) mapDictionaryValueForKey.get("postFrequency")).intValue();
                    mVar.f13297c = (Map) mapDictionaryValueForKey.get("metricsBase");
                    if (mapDictionaryValueForKey.containsKey("disabled")) {
                        m.f13293g = ((Boolean) mapDictionaryValueForKey.get("disabled")).booleanValue();
                    }
                    mVar.f13298d = (Map) mapDictionaryValueForKey.get("performance");
                    mVar.f13300f = new HashMap();
                    if (mapDictionaryValueForKey.containsKey("xp_its_music_main")) {
                        Map map = (Map) mapDictionaryValueForKey.get("xp_its_music_main");
                        if (map.containsKey("blacklistedFields")) {
                            mVar.f13300f.put("xp_its_music_main", (List) map.get("blacklistedFields"));
                        }
                    }
                    if (mapDictionaryValueForKey.containsKey("xp_amp_music_cs_unidentified")) {
                        Map map2 = (Map) mapDictionaryValueForKey.get("xp_amp_music_cs_unidentified");
                        if (map2.containsKey("blacklistedFields")) {
                            mVar.f13300f.put("xp_amp_music_cs_unidentified", (List) map2.get("blacklistedFields"));
                        }
                    }
                    if (mapDictionaryValueForKey.containsKey("xp_amp_music_perf")) {
                        Map map3 = (Map) mapDictionaryValueForKey.get("xp_amp_music_perf");
                        if (map3.containsKey("blacklistedFields")) {
                            mVar.f13300f.put("xp_amp_music_perf", (List) map3.get("blacklistedFields"));
                        }
                    }
                    if (mapDictionaryValueForKey.containsKey("sendDisabled")) {
                        m.f13294h = ((Boolean) mapDictionaryValueForKey.get("sendDisabled")).booleanValue();
                    }
                    if (mapDictionaryValueForKey2.containsKey("car-play-media-event-post-frequency")) {
                        mVar.f13299e = ((Double) mapDictionaryValueForKey2.get("car-play-media-event-post-frequency")).intValue();
                    } else {
                        mVar.f13299e = 36000000;
                    }
                    jVar.f13279c = mVar;
                }
                String frequency = jVar.f13279c.f13299e + "";
                Context context2 = context;
                kotlin.jvm.internal.l.g(context2, "context");
                kotlin.jvm.internal.l.g(frequency, "frequency");
                SharedPreferences.Editor editorEdit = O8.a.C0148a.a(context2).edit();
                editorEdit.putString("key_playsummary_reporting_frequency", frequency);
                editorEdit.apply();
                m mVar2 = jVar.f13279c;
                if (mVar2 == null || m.f13293g || j.f13275o) {
                    Objects.toString(mVar2);
                } else {
                    j.f13275o = true;
                    jVar.toString();
                    long j10 = jVar.f13279c.f13296b;
                    jVar.f13277a.scheduleWithFixedDelay(jVar.f13281e, j10, j10 * 2, TimeUnit.MILLISECONDS);
                }
                ConcurrentLinkedQueue concurrentLinkedQueue = j.f13271j;
                if (concurrentLinkedQueue.isEmpty()) {
                    return;
                }
                concurrentLinkedQueue.size();
                while (true) {
                    Event event = (Event) concurrentLinkedQueue.poll();
                    if (event == null) {
                        return;
                    } else {
                        jVar.d(event);
                    }
                }
            }
        };
        aVarC.f15361c = new h();
        aVarC.b();
    }

    public static void a(j jVar) {
        HashMap map;
        String string;
        if (jVar.f13279c == null || m.f13294h || m.f13293g) {
            return;
        }
        Context context = (Context) Oc.c.h().a().f2301a;
        Objects.toString(context);
        if (((p262mb.b) p262mb.a.f()).g(context)) {
            LinkedHashMap linkedHashMapB = jVar.f13278b.b();
            if (linkedHashMapB.isEmpty()) {
                return;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Integer num : linkedHashMapB.keySet()) {
                Map map2 = (Map) linkedHashMapB.get(num);
                Object obj = map2.get(Event.TOPIC);
                if (!CarPlaybackEvent.TOPIC.equals(obj)) {
                    if (obj == null) {
                        jVar.f13279c.getClass();
                        string = "xp_its_music_main";
                    } else {
                        string = obj.toString();
                    }
                    Objects.toString(obj);
                    if (!linkedHashMap.containsKey(string)) {
                        linkedHashMap.put(string, new LinkedHashMap());
                    }
                    ((Map) linkedHashMap.get(string)).put(num, map2);
                }
            }
            jVar.f13279c.getClass();
            linkedHashMap.isEmpty();
            if (linkedHashMap.isEmpty()) {
                return;
            }
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                String str = (String) entry.getKey();
                Map map3 = (Map) entry.getValue();
                ArrayList arrayList = new ArrayList();
                Iterator it = map3.keySet().iterator();
                while (true) {
                    map = null;
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Integer num2 = (Integer) it.next();
                        if (map == null) {
                            map = new HashMap();
                        }
                        map.put(num2, (Map) map3.get(num2));
                        if (map.size() >= 25) {
                            arrayList.add(map);
                        }
                    }
                }
                if (map != null) {
                    arrayList.add(map);
                }
                map3.size();
                arrayList.size();
                Iterator it2 = arrayList.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        Map map4 = (Map) it2.next();
                        map4.size();
                        if (f13269h != null) {
                            try {
                                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                                String cachedId = MetricsClientId.INSTANCE.getCachedId();
                                if (!TextUtils.isEmpty(cachedId)) {
                                    for (Map map5 : map4.values()) {
                                        if (map5.containsKey(CarPlaybackEvent.CLIENT_ID)) {
                                            map5.put(CarPlaybackEvent.CLIENT_ID, cachedId);
                                        }
                                    }
                                }
                            } catch (Exception unused) {
                            }
                        }
                        HashMap map6 = new HashMap();
                        map6.put("postTime", Long.valueOf(Event.getTimeStamp()));
                        map6.put("deliveryVersion", "1.0");
                        HashMap map7 = new HashMap();
                        map7.putAll(map6);
                        if (!map4.isEmpty()) {
                            map6.put(RadioStation.Relationship.EVENTS, map4.values());
                            if (O8.a.C0148a.a((Context) Oc.c.h().a().f2301a).getBoolean("key_save_page_render_metrics_disk", false)) {
                                HashMap map8 = new HashMap();
                                for (Map map9 : map4.values()) {
                                    Objects.toString(map9.get(Event.EVENT_TYPE));
                                    if (map9.get(Event.EVENT_TYPE).equals(Event.EventType.pageRender.name())) {
                                        map8.putAll(map9);
                                    }
                                }
                                map8.size();
                                if (!map8.isEmpty()) {
                                    map7.put(RadioStation.Relationship.EVENTS, map8);
                                    String strD = O8.b.d(map7);
                                    try {
                                        String absolutePath = Environment.getExternalStorageDirectory().getAbsolutePath();
                                        String str2 = File.separator;
                                        File file = new File(absolutePath + str2 + "Fuse" + str2 + "PerfPageRender");
                                        if (!file.exists()) {
                                            file.mkdirs();
                                        }
                                        int length = file.listFiles() != null ? file.listFiles().length : 0;
                                        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(new File(file.getAbsolutePath() + str2 + "perf_metrics_page_render" + length + ".json")));
                                        bufferedWriter.write(strD);
                                        bufferedWriter.close();
                                    } catch (Exception unused2) {
                                    }
                                }
                            }
                            final String strD2 = O8.b.d(map6);
                            final boolean zEquals = str.equals("xp_amp_music_cs_unidentified");
                            final HashSet hashSet = new HashSet();
                            if (zEquals) {
                                hashSet.add(AppleHeaderName.XDsid);
                                hashSet.add(AppleHeaderName.XToken);
                            }
                            final String url = jVar.f13279c.f13295a + str;
                            kotlin.jvm.internal.l.g(url, "url");
                            new Mh.a(new p522zh.p() { // from class: N8.o
                                @Override // p522zh.p
                                public final void subscribe(p522zh.n nVar) {
                                    Xj.c cVar = Y.f13596a;
                                    C1699g.c(H.a(Xj.b.f26480b), null, null, new p(url, strD2, zEquals, hashSet, (Mh.a.C0120a) nVar, null), 3);
                                }
                            }).h(new Cg.a(2)).j(new k(jVar, str, map4), new l());
                        }
                    }
                }
                f13274n = false;
            }
        }
    }

    public static synchronized j c() {
        try {
            if (f13270i == null) {
                f13270i = new j();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f13270i;
    }

    public p522zh.m<Map<String, Object>> b(Event.EventType eventType) {
        return new Mh.j(new i(this, 0)).l(Wh.a.f25062c);
    }

    public final void d(Event event) {
        Objects.toString(event.getEventType());
        Objects.toString(this.f13279c);
        if (e(event)) {
            Map<? extends String, ? extends Object> map = this.f13279c.f13297c;
            if (map != null) {
                event.getEventData().putAll(map);
            }
            if (f13276p != null) {
                event.getEventData().put("subscriptions", f13276p);
            }
            b(event.getEventType()).h(new d(event)).i(Wh.a.f25062c).l(new Oh.d(this.f13277a)).h(this.f13280d).j(new C1138f(2), new c(event));
        }
    }

    public synchronized boolean e(Event event) {
        if (m.f13293g) {
            return false;
        }
        if (event == null) {
            return false;
        }
        if (this.f13278b == null) {
            return false;
        }
        m mVar = this.f13279c;
        if (mVar != null) {
            return !mVar.f13295a.isEmpty();
        }
        ConcurrentLinkedQueue concurrentLinkedQueue = f13271j;
        concurrentLinkedQueue.add(event);
        concurrentLinkedQueue.size();
        return false;
    }
}
