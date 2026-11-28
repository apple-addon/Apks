package p458wc;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public interface b {

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        void a();

        void b(EnumC0873b enumC0873b, EnumC0873b enumC0873b2);

        void c(byte[] bArr);

        void d(p458wc.a[] aVarArr);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: wc.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class EnumC0873b {
        private static final /* synthetic */ p169hi.a $ENTRIES;
        private static final /* synthetic */ EnumC0873b[] $VALUES;
        public static final EnumC0873b CONNECTED;
        public static final EnumC0873b CONNECTING;
        public static final EnumC0873b ERROR;
        public static final EnumC0873b IDLE;
        public static final EnumC0873b INITIALIZED;
        public static final EnumC0873b INITIALIZING;

        static {
            EnumC0873b enumC0873b = new EnumC0873b("IDLE", 0);
            IDLE = enumC0873b;
            EnumC0873b enumC0873b2 = new EnumC0873b("INITIALIZING", 1);
            INITIALIZING = enumC0873b2;
            EnumC0873b enumC0873b3 = new EnumC0873b("INITIALIZED", 2);
            INITIALIZED = enumC0873b3;
            EnumC0873b enumC0873b4 = new EnumC0873b("CONNECTING", 3);
            CONNECTING = enumC0873b4;
            EnumC0873b enumC0873b5 = new EnumC0873b("CONNECTED", 4);
            CONNECTED = enumC0873b5;
            EnumC0873b enumC0873b6 = new EnumC0873b("ERROR", 5);
            ERROR = enumC0873b6;
            EnumC0873b[] enumC0873bArr = {enumC0873b, enumC0873b2, enumC0873b3, enumC0873b4, enumC0873b5, enumC0873b6};
            $VALUES = enumC0873bArr;
            $ENTRIES = C4609h0.e(enumC0873bArr);
        }

        public EnumC0873b() {
            throw null;
        }

        public static EnumC0873b valueOf(String str) {
            return (EnumC0873b) Enum.valueOf(EnumC0873b.class, str);
        }

        public static EnumC0873b[] values() {
            return (EnumC0873b[]) $VALUES.clone();
        }
    }

    void a(byte[] bArr);

    void b(String str, String str2, String str3, String str4);

    void c();

    void d(a aVar);

    EnumC0873b state();
}
