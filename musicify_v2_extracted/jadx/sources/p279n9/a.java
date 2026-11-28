package p279n9;

import com.google.android.gms.internal.measurement.C4609h0;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: n9.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class EnumC0777a {
        private static final /* synthetic */ p169hi.a $ENTRIES;
        private static final /* synthetic */ EnumC0777a[] $VALUES;
        public static final EnumC0777a COMPLETE;
        public static final EnumC0777a ERROR;

        static {
            EnumC0777a enumC0777a = new EnumC0777a("COMPLETE", 0);
            COMPLETE = enumC0777a;
            EnumC0777a enumC0777a2 = new EnumC0777a("ERROR", 1);
            ERROR = enumC0777a2;
            EnumC0777a[] enumC0777aArr = {enumC0777a, enumC0777a2};
            $VALUES = enumC0777aArr;
            $ENTRIES = C4609h0.e(enumC0777aArr);
        }

        public EnumC0777a() {
            throw null;
        }

        public static EnumC0777a valueOf(String str) {
            return (EnumC0777a) Enum.valueOf(EnumC0777a.class, str);
        }

        public static EnumC0777a[] values() {
            return (EnumC0777a[]) $VALUES.clone();
        }
    }

    public a(EnumC0777a eventType) {
        l.g(eventType, "eventType");
    }
}
