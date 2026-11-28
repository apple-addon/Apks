package p282N8;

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
import kotlin.jvm.internal.C19981l;
import lb.C20306a;
import lb.C20307b;
import p000A.C0002c;
import p060Cg.C0638a;
import p067D1.C0767v;
import p083Dh.InterfaceC0873e;
import p083Dh.InterfaceC0875g;
import p1000zh.AbstractC25927m;
import p1000zh.InterfaceC25928n;
import p1000zh.InterfaceC25930p;
import p108F.C1199a;
import p134G4.C1524f;
import p163Hd.C1939b;
import p270Mh.C3747a;
import p270Mh.C3756j;
import p292Nj.C4054H;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p302O8.C4407a;
import p302O8.C4408b;
import p306Oc.C4446c;
import p311Oh.C4507d;
import p326Pb.C4599a;
import p475Wh.C7482a;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p766mb.C20602b;
import p766mb.InterfaceC20601a;
import p922w2.InterfaceC24286a;

/* JADX INFO: renamed from: N8.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C3938j {

    /* JADX INFO: renamed from: h */
    public static volatile C1939b f13438h;

    /* JADX INFO: renamed from: i */
    public static C3938j f13439i;

    /* JADX INFO: renamed from: k */
    public static String f13441k;

    /* JADX INFO: renamed from: l */
    public static String f13442l;

    /* JADX INFO: renamed from: m */
    public static String f13443m;

    /* JADX INFO: renamed from: n */
    public static boolean f13444n;

    /* JADX INFO: renamed from: p */
    public static volatile C1199a<String, String> f13446p;

    /* JADX INFO: renamed from: b */
    public final C3942n f13448b;

    /* JADX INFO: renamed from: c */
    public C3941m f13449c;

    /* JADX INFO: renamed from: j */
    public static final ConcurrentLinkedQueue f13440j = new ConcurrentLinkedQueue();

    /* JADX INFO: renamed from: o */
    public static boolean f13445o = false;

    /* JADX INFO: renamed from: a */
    public final ScheduledExecutorService f13447a = Executors.newSingleThreadScheduledExecutor();

    /* JADX INFO: renamed from: d */
    public final e f13450d = new e();

    /* JADX INFO: renamed from: e */
    public final f f13451e = new f();

    /* JADX INFO: renamed from: f */
    public final a f13452f = new a();

    /* JADX INFO: renamed from: g */
    public final b f13453g = new b();

    /* JADX INFO: renamed from: N8.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            C3938j.m6043a(C3938j.this);
        }
    }

    /* JADX INFO: renamed from: N8.j$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            C1939b c1939b = C3938j.f13438h;
            C3942n c3942n = C3938j.this.f13448b;
            c3942n.m6049b().size();
            if (c3942n.m6049b().size() > 500) {
                SQLiteDatabase writableDatabase = c3942n.getWritableDatabase();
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

    /* JADX INFO: renamed from: N8.j$c */
    /* JADX INFO: compiled from: MusicApp */
    public class c implements InterfaceC0873e<Throwable> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Event f13456a;

        public c(Event event) {
            this.f13456a = event;
        }

        @Override // p083Dh.InterfaceC0873e
        public final void accept(Throwable th2) throws Throwable {
            ConcurrentLinkedQueue concurrentLinkedQueue = C3938j.f13440j;
            concurrentLinkedQueue.add(this.f13456a);
            concurrentLinkedQueue.size();
        }
    }

    /* JADX INFO: renamed from: N8.j$d */
    /* JADX INFO: compiled from: MusicApp */
    public class d implements InterfaceC0875g<Map, Event> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Event f13457a;

        public d(Event event) {
            this.f13457a = event;
        }

        @Override // p083Dh.InterfaceC0875g
        /* JADX INFO: renamed from: apply */
        public final Event mo32311apply(Map map) throws Throwable {
            Map map2 = map;
            Event event = this.f13457a;
            if (map2 != null) {
                event.getEventData().putAll(map2);
                Object obj = event.getEventData().get(Event.TOPIC);
                C3938j c3938j = C3938j.this;
                if (obj == null) {
                    HashMap<String, Object> eventData = event.getEventData();
                    c3938j.f13449c.getClass();
                    eventData.put(Event.TOPIC, "xp_its_music_main");
                }
                if (!event.hasBeenDuped()) {
                    Object obj2 = event.getEventData().get(Event.TOPIC);
                    c3938j.f13449c.getClass();
                    if (obj2.equals("xp_its_music_main")) {
                        if (!(C3938j.f13446p != null) && event.getEventType() != null) {
                            Event eventDuplicateEvent = Event.duplicateEvent(event);
                            Date date = new Date();
                            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd-MM-yyyy");
                            String str = simpleDateFormat.format(date);
                            Context context = (Context) C4446c.m6770h().m26776a().f2300a;
                            if (!str.equals(C4407a.m6738a(context))) {
                                SharedPreferences.Editor editorEdit = C4407a.a.m6741a(context).edit();
                                editorEdit.putString("key_private_client_id_timestamp_day", str);
                                editorEdit.apply();
                                C4407a.m6739b(context, 0);
                            }
                            int i10 = C4407a.a.m6741a(context).getInt("key_private_client_id_event_count", 0);
                            UUID uuidRandomUUID = UUID.randomUUID();
                            try {
                                eventDuplicateEvent.getEventData().put(Event.EVENT_TIME, Long.valueOf(simpleDateFormat.parse(C4407a.m6738a(context)).getTime() + ((long) i10)));
                            } catch (ParseException unused) {
                            }
                            eventDuplicateEvent.getEventData().put(CarPlaybackEvent.CLIENT_ID, "");
                            eventDuplicateEvent.getEventData().put("clientEventId", uuidRandomUUID.toString());
                            eventDuplicateEvent.getEventData().put(Event.TOPIC, "xp_amp_music_cs_unidentified");
                            c3938j.m6046d(eventDuplicateEvent);
                            C4407a.m6739b(context, i10 + 1);
                        }
                    }
                }
                Object obj3 = event.getEventData().get(Event.TOPIC);
                HashMap map3 = c3938j.f13449c.f13470f;
                if (map3 != null && map3.containsKey(obj3) && ((List) c3938j.f13449c.f13470f.get(obj3)).size() > 0) {
                    Iterator it = ((List) c3938j.f13449c.f13470f.get(obj3)).iterator();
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
                C4446c.m6770h();
                eventData2.put(Event.USER_AGENT, C20306a.m26775j());
            }
            return event;
        }
    }

    /* JADX INFO: renamed from: N8.j$e */
    /* JADX INFO: compiled from: MusicApp */
    public class e implements InterfaceC0875g<Event, Event> {
        public e() {
        }

        @Override // p083Dh.InterfaceC0875g
        /* JADX INFO: renamed from: apply */
        public final Event mo32311apply(Event event) throws Throwable {
            Event event2 = event;
            try {
                C1939b c1939b = C3938j.f13438h;
                event2.toString();
                C3938j.this.f13448b.m6050c(event2);
                return event2;
            } catch (IllegalStateException unused) {
                C1939b c1939b2 = C3938j.f13438h;
                return event2;
            }
        }
    }

    /* JADX INFO: renamed from: N8.j$f */
    /* JADX INFO: compiled from: MusicApp */
    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (C3938j.f13444n) {
                return;
            }
            C3938j.m6043a(C3938j.this);
        }
    }

    public C3938j() {
        final Context context = (Context) C4446c.m6770h().m26776a().f2300a;
        try {
            PackageManager packageManager = context.getPackageManager();
            String packageName = context.getPackageName();
            f13441k = packageName;
            PackageInfo packageInfo = packageManager.getPackageInfo(packageName, 0);
            f13442l = packageInfo.versionName;
            f13443m = String.valueOf(packageInfo.getLongVersionCode());
        } catch (PackageManager.NameNotFoundException unused) {
        }
        this.f13448b = new C3942n(context, "events.db", null, 1);
        C0767v.m1394e();
        C4599a c4599aM26790c = C20307b.m26790c();
        c4599aM26790c.f15550b = new InterfaceC24286a() { // from class: N8.g
            @Override // p922w2.InterfaceC24286a
            public final void accept(Object obj) {
                Bag bag = (Bag) obj;
                C3938j c3938j = this.f13434a;
                Map mapDictionaryValueForKey = bag.dictionaryValueForKey("metrics");
                Map mapDictionaryValueForKey2 = bag.dictionaryValueForKey("musicCommon");
                if (!mapDictionaryValueForKey.isEmpty() && !mapDictionaryValueForKey2.isEmpty()) {
                    C3941m c3941m = new C3941m();
                    c3941m.f13465a = C0002c.m10d((String) mapDictionaryValueForKey.get("metricsUrl"), "/2/");
                    c3941m.f13466b = ((Double) mapDictionaryValueForKey.get("postFrequency")).intValue();
                    c3941m.f13467c = (Map) mapDictionaryValueForKey.get("metricsBase");
                    if (mapDictionaryValueForKey.containsKey("disabled")) {
                        C3941m.f13463g = ((Boolean) mapDictionaryValueForKey.get("disabled")).booleanValue();
                    }
                    c3941m.f13468d = (Map) mapDictionaryValueForKey.get("performance");
                    c3941m.f13470f = new HashMap();
                    if (mapDictionaryValueForKey.containsKey("xp_its_music_main")) {
                        Map map = (Map) mapDictionaryValueForKey.get("xp_its_music_main");
                        if (map.containsKey("blacklistedFields")) {
                            c3941m.f13470f.put("xp_its_music_main", (List) map.get("blacklistedFields"));
                        }
                    }
                    if (mapDictionaryValueForKey.containsKey("xp_amp_music_cs_unidentified")) {
                        Map map2 = (Map) mapDictionaryValueForKey.get("xp_amp_music_cs_unidentified");
                        if (map2.containsKey("blacklistedFields")) {
                            c3941m.f13470f.put("xp_amp_music_cs_unidentified", (List) map2.get("blacklistedFields"));
                        }
                    }
                    if (mapDictionaryValueForKey.containsKey("xp_amp_music_perf")) {
                        Map map3 = (Map) mapDictionaryValueForKey.get("xp_amp_music_perf");
                        if (map3.containsKey("blacklistedFields")) {
                            c3941m.f13470f.put("xp_amp_music_perf", (List) map3.get("blacklistedFields"));
                        }
                    }
                    if (mapDictionaryValueForKey.containsKey("sendDisabled")) {
                        C3941m.f13464h = ((Boolean) mapDictionaryValueForKey.get("sendDisabled")).booleanValue();
                    }
                    if (mapDictionaryValueForKey2.containsKey("car-play-media-event-post-frequency")) {
                        c3941m.f13469e = ((Double) mapDictionaryValueForKey2.get("car-play-media-event-post-frequency")).intValue();
                    } else {
                        c3941m.f13469e = 36000000;
                    }
                    c3938j.f13449c = c3941m;
                }
                String frequency = c3938j.f13449c.f13469e + "";
                Context context2 = context;
                C19981l.m26525g(context2, "context");
                C19981l.m26525g(frequency, "frequency");
                SharedPreferences.Editor editorEdit = C4407a.a.m6741a(context2).edit();
                editorEdit.putString("key_playsummary_reporting_frequency", frequency);
                editorEdit.apply();
                C3941m c3941m2 = c3938j.f13449c;
                if (c3941m2 == null || C3941m.f13463g || C3938j.f13445o) {
                    Objects.toString(c3941m2);
                } else {
                    C3938j.f13445o = true;
                    c3938j.toString();
                    long j10 = c3938j.f13449c.f13466b;
                    c3938j.f13447a.scheduleWithFixedDelay(c3938j.f13451e, j10, j10 * 2, TimeUnit.MILLISECONDS);
                }
                ConcurrentLinkedQueue concurrentLinkedQueue = C3938j.f13440j;
                if (concurrentLinkedQueue.isEmpty()) {
                    return;
                }
                concurrentLinkedQueue.size();
                while (true) {
                    Event event = (Event) concurrentLinkedQueue.poll();
                    if (event == null) {
                        return;
                    } else {
                        c3938j.m6046d(event);
                    }
                }
            }
        };
        c4599aM26790c.f15551c = new C3936h();
        c4599aM26790c.m6899b();
    }

    /* JADX INFO: renamed from: a */
    public static void m6043a(C3938j c3938j) {
        HashMap map;
        String string;
        if (c3938j.f13449c == null || C3941m.f13464h || C3941m.f13463g) {
            return;
        }
        Context context = (Context) C4446c.m6770h().m26776a().f2300a;
        Objects.toString(context);
        if (((C20602b) InterfaceC20601a.m27159f()).mo27164g(context)) {
            LinkedHashMap linkedHashMapM6049b = c3938j.f13448b.m6049b();
            if (linkedHashMapM6049b.isEmpty()) {
                return;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Integer num : linkedHashMapM6049b.keySet()) {
                Map map2 = (Map) linkedHashMapM6049b.get(num);
                Object obj = map2.get(Event.TOPIC);
                if (!CarPlaybackEvent.TOPIC.equals(obj)) {
                    if (obj == null) {
                        c3938j.f13449c.getClass();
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
            c3938j.f13449c.getClass();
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
                        if (f13438h != null) {
                            try {
                                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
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
                            if (C4407a.a.m6741a((Context) C4446c.m6770h().m26776a().f2300a).getBoolean("key_save_page_render_metrics_disk", false)) {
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
                                    String strM6745d = C4408b.m6745d(map7);
                                    try {
                                        String absolutePath = Environment.getExternalStorageDirectory().getAbsolutePath();
                                        String str2 = File.separator;
                                        File file = new File(absolutePath + str2 + "Fuse" + str2 + "PerfPageRender");
                                        if (!file.exists()) {
                                            file.mkdirs();
                                        }
                                        int length = file.listFiles() != null ? file.listFiles().length : 0;
                                        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(new File(file.getAbsolutePath() + str2 + "perf_metrics_page_render" + length + ".json")));
                                        bufferedWriter.write(strM6745d);
                                        bufferedWriter.close();
                                    } catch (Exception unused2) {
                                    }
                                }
                            }
                            final String strM6745d2 = C4408b.m6745d(map6);
                            final boolean zEquals = str.equals("xp_amp_music_cs_unidentified");
                            final HashSet hashSet = new HashSet();
                            if (zEquals) {
                                hashSet.add(AppleHeaderName.XDsid);
                                hashSet.add(AppleHeaderName.XToken);
                            }
                            final String url = c3938j.f13449c.f13465a + str;
                            C19981l.m26525g(url, "url");
                            new C3747a(new InterfaceC25930p() { // from class: N8.o
                                @Override // p1000zh.InterfaceC25930p
                                public final void subscribe(InterfaceC25928n interfaceC25928n) {
                                    C7858c c7858c = C4087Y.f13770a;
                                    C4101g.m6221c(C4054H.m6142a(ExecutorC7857b.f26834b), null, null, new C3944p(url, strM6745d2, zEquals, hashSet, (C3747a.a) interfaceC25928n, null), 3);
                                }
                            }).m32293h(new C0638a(2)).m32295j(new C3939k(c3938j, str, map4), new C3940l());
                        }
                    }
                }
                f13444n = false;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static synchronized C3938j m6044c() {
        try {
            if (f13439i == null) {
                f13439i = new C3938j();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f13439i;
    }

    /* JADX INFO: renamed from: b */
    public AbstractC25927m<Map<String, Object>> mo6045b(Event.EventType eventType) {
        return new C3756j(new CallableC3937i(this, 0)).m32296l(C7482a.f25399c);
    }

    /* JADX INFO: renamed from: d */
    public final void m6046d(Event event) {
        Objects.toString(event.getEventType());
        Objects.toString(this.f13449c);
        if (mo6047e(event)) {
            Map<? extends String, ? extends Object> map = this.f13449c.f13467c;
            if (map != null) {
                event.getEventData().putAll(map);
            }
            if (f13446p != null) {
                event.getEventData().put("subscriptions", f13446p);
            }
            mo6045b(event.getEventType()).m32293h(new d(event)).m32294i(C7482a.f25399c).m32296l(new C4507d(this.f13447a)).m32293h(this.f13450d).m32295j(new C1524f(2), new c(event));
        }
    }

    /* JADX INFO: renamed from: e */
    public synchronized boolean mo6047e(Event event) {
        if (C3941m.f13463g) {
            return false;
        }
        if (event == null) {
            return false;
        }
        if (this.f13448b == null) {
            return false;
        }
        C3941m c3941m = this.f13449c;
        if (c3941m != null) {
            return !c3941m.f13465a.isEmpty();
        }
        ConcurrentLinkedQueue concurrentLinkedQueue = f13440j;
        concurrentLinkedQueue.add(event);
        concurrentLinkedQueue.size();
        return false;
    }
}
