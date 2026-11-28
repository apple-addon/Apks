package C8;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f1924a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final H8.b f1925b;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ p169hi.a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a DOWNLOADING_STARTED;
        public static final a DOWNLOADS_CANCELED;
        public static final a DOWNLOADS_RESTARTED;
        public static final a DOWNLOADS_STOPPED;
        public static final a DOWNLOAD_CANCELED;
        public static final a DOWNLOAD_COMPLETE;
        public static final a DOWNLOAD_PAUSED;
        public static final a DOWNLOAD_PREPARED;
        public static final a DOWNLOAD_PROGRESS;
        public static final a DOWNLOAD_RESUMED;
        public static final a ERROR;
        public static final a NONE;

        static {
            a aVar = new a("NONE", 0);
            NONE = aVar;
            a aVar2 = new a("DOWNLOAD_PREPARED", 1);
            DOWNLOAD_PREPARED = aVar2;
            a aVar3 = new a("DOWNLOADING_STARTED", 2);
            DOWNLOADING_STARTED = aVar3;
            a aVar4 = new a("DOWNLOAD_PROGRESS", 3);
            DOWNLOAD_PROGRESS = aVar4;
            a aVar5 = new a("DOWNLOAD_COMPLETE", 4);
            DOWNLOAD_COMPLETE = aVar5;
            a aVar6 = new a("DOWNLOAD_CANCELED", 5);
            DOWNLOAD_CANCELED = aVar6;
            a aVar7 = new a("DOWNLOADS_CANCELED", 6);
            DOWNLOADS_CANCELED = aVar7;
            a aVar8 = new a("DOWNLOAD_PAUSED", 7);
            DOWNLOAD_PAUSED = aVar8;
            a aVar9 = new a("DOWNLOAD_RESUMED", 8);
            DOWNLOAD_RESUMED = aVar9;
            a aVar10 = new a("DOWNLOADS_RESTARTED", 9);
            DOWNLOADS_RESTARTED = aVar10;
            a aVar11 = new a("DOWNLOADS_STOPPED", 10);
            DOWNLOADS_STOPPED = aVar11;
            a aVar12 = new a("ERROR", 11);
            ERROR = aVar12;
            a[] aVarArr = {aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8, aVar9, aVar10, aVar11, aVar12};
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

    public c(a type, H8.b bVar) {
        kotlin.jvm.internal.l.g(type, "type");
        this.f1924a = type;
        this.f1925b = bVar;
    }
}
