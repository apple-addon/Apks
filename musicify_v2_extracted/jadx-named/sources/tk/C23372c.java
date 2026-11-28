package tk;

import bi.C10056H;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.logging.Logger;
import mk.C20711d;
import p721jk.C19604y;
import p839qk.C22875e;

/* JADX INFO: renamed from: tk.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23372c {

    /* JADX INFO: renamed from: a */
    public static final CopyOnWriteArraySet<Logger> f78064a = new CopyOnWriteArraySet<>();

    /* JADX INFO: renamed from: b */
    public static final Map<String, String> f78065b;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Package r10 = C19604y.class.getPackage();
        String name = r10 != null ? r10.getName() : null;
        if (name != null) {
            linkedHashMap.put(name, "OkHttp");
        }
        linkedHashMap.put(C19604y.class.getName(), "okhttp.OkHttpClient");
        linkedHashMap.put(C22875e.class.getName(), "okhttp.Http2");
        linkedHashMap.put(C20711d.class.getName(), "okhttp.TaskRunner");
        linkedHashMap.put("okhttp3.mockwebserver.MockWebServer", "okhttp.MockWebServer");
        f78065b = C10056H.m14331z(linkedHashMap);
    }
}
