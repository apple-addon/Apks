package C8;

import android.os.SystemClock;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.google.android.exoplayer2.C;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.HashMap;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HashMap<p398t8.b, b> f1926a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public HashMap<p398t8.b, Long> f1927b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f1928c;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ p169hi.a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a CATALOG;
        public static final a PURCHASED;
        public static final a UPLOADED;

        static {
            a aVar = new a("PURCHASED", 0);
            PURCHASED = aVar;
            a aVar2 = new a("UPLOADED", 1);
            UPLOADED = aVar2;
            a aVar3 = new a("CATALOG", 2);
            CATALOG = aVar3;
            a[] aVarArr = {aVar, aVar2, aVar3};
            $VALUES = aVarArr;
            $ENTRIES = C4609h0.e(aVarArr);
        }

        public a() {
            throw null;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public c f1929a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public a f1930b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f1932d;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f1931c = -1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f1933e = C.TIME_UNSET;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f1934f = C.TIME_UNSET;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public long f1935g = C.TIME_UNSET;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public long f1936h = C.TIME_UNSET;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public long f1937i = C.TIME_UNSET;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public long f1938j = C.TIME_UNSET;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {
        private static final /* synthetic */ p169hi.a $ENTRIES;
        private static final /* synthetic */ c[] $VALUES;
        public static final c AUTOMATIC;
        public static final c SMART;
        public static final c USER_INITIATED;

        static {
            c cVar = new c("USER_INITIATED", 0);
            USER_INITIATED = cVar;
            c cVar2 = new c("AUTOMATIC", 1);
            AUTOMATIC = cVar2;
            c cVar3 = new c("SMART", 2);
            SMART = cVar3;
            c[] cVarArr = {cVar, cVar2, cVar3};
            $VALUES = cVarArr;
            $ENTRIES = C4609h0.e(cVarArr);
        }

        public c() {
            throw null;
        }

        public static c valueOf(String str) {
            return (c) Enum.valueOf(c.class, str);
        }

        public static c[] values() {
            return (c[]) $VALUES.clone();
        }
    }

    /* JADX INFO: renamed from: C8.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C0019d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f1939a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f1940b;

        static {
            int[] iArr = new int[c.values().length];
            try {
                iArr[c.USER_INITIATED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[c.AUTOMATIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[c.SMART.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f1939a = iArr;
            int[] iArr2 = new int[a.values().length];
            try {
                iArr2[a.PURCHASED.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[a.UPLOADED.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[a.CATALOG.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            f1940b = iArr2;
        }
    }

    public static void b(b bVar, HashMap map) {
        a aVar = bVar.f1930b;
        int i10 = aVar == null ? -1 : C0019d.f1940b[aVar.ordinal()];
        if (i10 == 1) {
            map.put("asset-type", "purchased");
        } else if (i10 == 2) {
            map.put("asset-type", "uploaded");
        } else {
            if (i10 != 3) {
                return;
            }
            map.put("asset-type", Relationship.CATALOG_RELATIONSHIP_KEY);
        }
    }

    public static void c(b bVar, HashMap map) {
        c cVar = bVar.f1929a;
        int i10 = cVar == null ? -1 : C0019d.f1939a[cVar.ordinal()];
        if (i10 == 1) {
            map.put("download-trigger", "user-initiated");
            return;
        }
        if (i10 == 2) {
            map.put("download-trigger", "automatic");
        } else if (i10 != 3) {
            map.put("download-trigger", "user-initiated");
        } else {
            map.put("download-trigger", "smart");
        }
    }

    public final void a(p398t8.b bVar) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        synchronized (this) {
            b bVar2 = this.f1926a.get(bVar);
            if (bVar2 != null) {
                bVar2.f1937i = jElapsedRealtime;
            }
            Unit unit = Unit.f62964a;
        }
    }
}
