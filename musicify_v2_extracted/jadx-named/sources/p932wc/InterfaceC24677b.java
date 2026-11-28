package p932wc;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX INFO: renamed from: wc.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC24677b {

    /* JADX INFO: renamed from: wc.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo29464a();

        /* JADX INFO: renamed from: b */
        void mo29465b(b bVar, b bVar2);

        /* JADX INFO: renamed from: c */
        void mo29466c(byte[] bArr);

        /* JADX INFO: renamed from: d */
        void mo29467d(C24676a[] c24676aArr);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: wc.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;
        public static final b CONNECTED;
        public static final b CONNECTING;
        public static final b ERROR;
        public static final b IDLE;
        public static final b INITIALIZED;
        public static final b INITIALIZING;

        static {
            b bVar = new b("IDLE", 0);
            IDLE = bVar;
            b bVar2 = new b("INITIALIZING", 1);
            INITIALIZING = bVar2;
            b bVar3 = new b("INITIALIZED", 2);
            INITIALIZED = bVar3;
            b bVar4 = new b("CONNECTING", 3);
            CONNECTING = bVar4;
            b bVar5 = new b("CONNECTED", 4);
            CONNECTED = bVar5;
            b bVar6 = new b("ERROR", 5);
            ERROR = bVar6;
            b[] bVarArr = {bVar, bVar2, bVar3, bVar4, bVar5, bVar6};
            $VALUES = bVarArr;
            $ENTRIES = C17167h0.m21477e(bVarArr);
        }

        public b() {
            throw null;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }
    }

    /* JADX INFO: renamed from: a */
    void mo30685a(byte[] bArr);

    /* JADX INFO: renamed from: b */
    void mo30686b(String str, String str2, String str3, String str4);

    /* JADX INFO: renamed from: c */
    void mo30687c();

    /* JADX INFO: renamed from: d */
    void mo30688d(a aVar);

    b state();
}
