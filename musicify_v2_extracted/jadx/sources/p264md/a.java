package p264md;

import com.fasterxml.jackson.core.k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f65459a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Class<?> f65460b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f65461c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f65462d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public EnumC0774a f65463e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final k f65464f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f65465g;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: md.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class EnumC0774a {
        private static final /* synthetic */ EnumC0774a[] $VALUES;
        public static final EnumC0774a METADATA_PROPERTY;
        public static final EnumC0774a PARENT_PROPERTY;
        public static final EnumC0774a PAYLOAD_PROPERTY;
        public static final EnumC0774a WRAPPER_ARRAY;
        public static final EnumC0774a WRAPPER_OBJECT;

        static {
            EnumC0774a enumC0774a = new EnumC0774a("WRAPPER_ARRAY", 0);
            WRAPPER_ARRAY = enumC0774a;
            EnumC0774a enumC0774a2 = new EnumC0774a("WRAPPER_OBJECT", 1);
            WRAPPER_OBJECT = enumC0774a2;
            EnumC0774a enumC0774a3 = new EnumC0774a("METADATA_PROPERTY", 2);
            METADATA_PROPERTY = enumC0774a3;
            EnumC0774a enumC0774a4 = new EnumC0774a("PAYLOAD_PROPERTY", 3);
            PAYLOAD_PROPERTY = enumC0774a4;
            EnumC0774a enumC0774a5 = new EnumC0774a("PARENT_PROPERTY", 4);
            PARENT_PROPERTY = enumC0774a5;
            $VALUES = new EnumC0774a[]{enumC0774a, enumC0774a2, enumC0774a3, enumC0774a4, enumC0774a5};
        }

        public EnumC0774a() {
            throw null;
        }

        public static EnumC0774a valueOf(String str) {
            return (EnumC0774a) Enum.valueOf(EnumC0774a.class, str);
        }

        public static EnumC0774a[] values() {
            return (EnumC0774a[]) $VALUES.clone();
        }
    }

    public a(Object obj, k kVar) {
        this.f65459a = obj;
        this.f65464f = kVar;
    }
}
