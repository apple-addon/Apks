package p052C8;

import android.os.SystemClock;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.google.android.exoplayer2.C16311C;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.HashMap;
import kotlin.Unit;
import p679hi.InterfaceC18961a;
import p881t8.C23301b;

/* JADX INFO: renamed from: C8.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C0569d {

    /* JADX INFO: renamed from: a */
    public HashMap<C23301b, b> f1922a;

    /* JADX INFO: renamed from: b */
    public HashMap<C23301b, Long> f1923b;

    /* JADX INFO: renamed from: c */
    public long f1924c;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: C8.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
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
            $ENTRIES = C17167h0.m21477e(aVarArr);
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

    /* JADX INFO: renamed from: C8.d$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public c f1925a;

        /* JADX INFO: renamed from: b */
        public a f1926b;

        /* JADX INFO: renamed from: d */
        public String f1928d;

        /* JADX INFO: renamed from: c */
        public long f1927c = -1;

        /* JADX INFO: renamed from: e */
        public long f1929e = C16311C.TIME_UNSET;

        /* JADX INFO: renamed from: f */
        public long f1930f = C16311C.TIME_UNSET;

        /* JADX INFO: renamed from: g */
        public long f1931g = C16311C.TIME_UNSET;

        /* JADX INFO: renamed from: h */
        public long f1932h = C16311C.TIME_UNSET;

        /* JADX INFO: renamed from: i */
        public long f1933i = C16311C.TIME_UNSET;

        /* JADX INFO: renamed from: j */
        public long f1934j = C16311C.TIME_UNSET;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: C8.d$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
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
            $ENTRIES = C17167h0.m21477e(cVarArr);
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

    /* JADX INFO: renamed from: C8.d$d */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class d {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f1935a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f1936b;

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
            f1935a = iArr;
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
            f1936b = iArr2;
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m1117b(b bVar, HashMap map) {
        a aVar = bVar.f1926b;
        int i10 = aVar == null ? -1 : d.f1936b[aVar.ordinal()];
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

    /* JADX INFO: renamed from: c */
    public static void m1118c(b bVar, HashMap map) {
        c cVar = bVar.f1925a;
        int i10 = cVar == null ? -1 : d.f1935a[cVar.ordinal()];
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

    /* JADX INFO: renamed from: a */
    public final void m1119a(C23301b c23301b) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        synchronized (this) {
            b bVar = this.f1922a.get(c23301b);
            if (bVar != null) {
                bVar.f1933i = jElapsedRealtime;
            }
            Unit unit = Unit.f64582a;
        }
    }
}
