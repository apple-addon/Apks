package p398t8;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e implements c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f76164b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static e f76165c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap<String, d> f76166a = new HashMap<>();

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public final synchronized e a() {
            e eVar;
            try {
                if (e.f76165c == null) {
                    e.f76165c = new e();
                }
                eVar = e.f76165c;
                l.d(eVar);
            } catch (Throwable th2) {
                throw th2;
            }
            return eVar;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f76167a;

        static {
            int[] iArr = new int[d.values().length];
            try {
                iArr[d.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[d.COMPLETE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[d.IDLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[d.REQUEST_RECEIVED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[d.CANCEL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[d.ERROR.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f76167a = iArr;
        }
    }

    public static final synchronized e a() {
        return f76164b.a();
    }

    public final boolean b(String id2) {
        l.g(id2, "id");
        d dVar = this.f76166a.get(id2);
        return dVar != null && dVar == d.IDLE;
    }

    public final boolean c(String id2) {
        l.g(id2, "id");
        d dVar = this.f76166a.get(id2);
        return dVar != null && dVar == d.COMPLETE;
    }

    public final void d(String id2) {
        l.g(id2, "id");
        HashMap<String, d> map = this.f76166a;
        if (map.get(id2) == d.COMPLETE) {
            map.remove(id2);
        }
    }

    public final void e() {
        HashMap<String, d> map = this.f76166a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, d> entry : map.entrySet()) {
            if (entry.getValue() == d.IDLE) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        map.keySet().removeAll(linkedHashMap.keySet());
    }

    @Override // p398t8.c
    public final String getIdForDownloadProgress() {
        return null;
    }

    @Override // p398t8.c
    public final void onDownloadStateChanged(p398t8.b bVar, d newState) {
        l.g(newState, "newState");
        d dVar = d.SERVICE_CANCEL_ALL;
        HashMap<String, d> map = this.f76166a;
        if (newState != dVar && newState != d.SERVICE_COMPLETE_ALL && newState != d.SERVICE_OUT_OF_STORAGE) {
            if (bVar != null) {
                bVar.getId();
                newState.toString();
                switch (b.f76167a[newState.ordinal()]) {
                    case 1:
                        map.remove(bVar.getId());
                        break;
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        map.put(bVar.getId(), newState);
                        break;
                }
                return;
            }
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, d> entry : map.entrySet()) {
            if (entry.getValue() == d.REQUEST_RECEIVED || entry.getValue() == d.IDLE || entry.getValue() == d.START) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        linkedHashMap.size();
        map.keySet().removeAll(linkedHashMap.keySet());
    }

    @Override // p398t8.c
    public final boolean shouldReceiveDownloadProgress() {
        return false;
    }

    @Override // p398t8.c
    public final void onDownloadProgressChanged(float f10) {
    }
}
