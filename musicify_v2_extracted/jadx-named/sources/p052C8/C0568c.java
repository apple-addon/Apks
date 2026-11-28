package p052C8;

import com.google.android.gms.internal.measurement.C17167h0;
import kotlin.jvm.internal.C19981l;
import p159H8.C1909b;
import p679hi.InterfaceC18961a;

/* JADX INFO: renamed from: C8.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C0568c {

    /* JADX INFO: renamed from: a */
    public final a f1920a;

    /* JADX INFO: renamed from: b */
    public final C1909b f1921b;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: C8.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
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

    public C0568c(a type, C1909b c1909b) {
        C19981l.m26525g(type, "type");
        this.f1920a = type;
        this.f1921b = c1909b;
    }
}
