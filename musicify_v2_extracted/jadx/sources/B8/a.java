package B8;

import com.google.android.gms.internal.measurement.C4609h0;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EnumC0014a f965a;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: B8.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class EnumC0014a {
        private static final /* synthetic */ p169hi.a $ENTRIES;
        private static final /* synthetic */ EnumC0014a[] $VALUES;
        public static final EnumC0014a ERROR_EXPLICIT_ITEM_DETECTED;
        public static final EnumC0014a ERROR_LOW_BANDWIDTH;
        public static final EnumC0014a ERROR_LOW_SPACE;
        public static final EnumC0014a SERVER_CONSTRAINT_ERROR;
        public static final EnumC0014a SERVER_ERROR_ITEMS;
        public static final EnumC0014a SERVER_SLOT_UNAVAILABLE;

        static {
            EnumC0014a enumC0014a = new EnumC0014a("SERVER_ERROR_ITEMS", 0);
            SERVER_ERROR_ITEMS = enumC0014a;
            EnumC0014a enumC0014a2 = new EnumC0014a("SERVER_SLOT_UNAVAILABLE", 1);
            SERVER_SLOT_UNAVAILABLE = enumC0014a2;
            EnumC0014a enumC0014a3 = new EnumC0014a("SERVER_CONSTRAINT_ERROR", 2);
            SERVER_CONSTRAINT_ERROR = enumC0014a3;
            EnumC0014a enumC0014a4 = new EnumC0014a("ERROR_LOW_SPACE", 3);
            ERROR_LOW_SPACE = enumC0014a4;
            EnumC0014a enumC0014a5 = new EnumC0014a("ERROR_LOW_BANDWIDTH", 4);
            ERROR_LOW_BANDWIDTH = enumC0014a5;
            EnumC0014a enumC0014a6 = new EnumC0014a("ERROR_EXPLICIT_ITEM_DETECTED", 5);
            ERROR_EXPLICIT_ITEM_DETECTED = enumC0014a6;
            EnumC0014a[] enumC0014aArr = {enumC0014a, enumC0014a2, enumC0014a3, enumC0014a4, enumC0014a5, enumC0014a6};
            $VALUES = enumC0014aArr;
            $ENTRIES = C4609h0.e(enumC0014aArr);
        }

        public EnumC0014a() {
            throw null;
        }

        public static EnumC0014a valueOf(String str) {
            return (EnumC0014a) Enum.valueOf(EnumC0014a.class, str);
        }

        public static EnumC0014a[] values() {
            return (EnumC0014a[]) $VALUES.clone();
        }
    }

    public a(EnumC0014a type, int i10) {
        l.g(type, "type");
        this.f965a = type;
    }
}
