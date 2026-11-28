package p418u8;

import com.google.android.gms.internal.measurement.C4609h0;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EnumC0835a f76500a;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: u8.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class EnumC0835a {
        private static final /* synthetic */ p169hi.a $ENTRIES;
        private static final /* synthetic */ EnumC0835a[] $VALUES;
        public static final EnumC0835a FREE_STORAGE;
        public static final EnumC0835a NETWORK;

        static {
            EnumC0835a enumC0835a = new EnumC0835a("NETWORK", 0);
            NETWORK = enumC0835a;
            EnumC0835a enumC0835a2 = new EnumC0835a("FREE_STORAGE", 1);
            FREE_STORAGE = enumC0835a2;
            EnumC0835a[] enumC0835aArr = {enumC0835a, enumC0835a2};
            $VALUES = enumC0835aArr;
            $ENTRIES = C4609h0.e(enumC0835aArr);
        }

        public EnumC0835a() {
            throw null;
        }

        public static EnumC0835a valueOf(String str) {
            return (EnumC0835a) Enum.valueOf(EnumC0835a.class, str);
        }

        public static EnumC0835a[] values() {
            return (EnumC0835a[]) $VALUES.clone();
        }
    }

    public a(EnumC0835a type) {
        l.g(type, "type");
        this.f76500a = type;
    }
}
