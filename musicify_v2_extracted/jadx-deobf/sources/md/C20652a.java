package md;

import com.fasterxml.jackson.core.EnumC16307k;

/* JADX INFO: renamed from: md.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20652a {

    /* JADX INFO: renamed from: a */
    public Object f67115a;

    /* JADX INFO: renamed from: b */
    public Class<?> f67116b;

    /* JADX INFO: renamed from: c */
    public Object f67117c = null;

    /* JADX INFO: renamed from: d */
    public String f67118d;

    /* JADX INFO: renamed from: e */
    public a f67119e;

    /* JADX INFO: renamed from: f */
    public final EnumC16307k f67120f;

    /* JADX INFO: renamed from: g */
    public boolean f67121g;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: md.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ a[] $VALUES;
        public static final a METADATA_PROPERTY;
        public static final a PARENT_PROPERTY;
        public static final a PAYLOAD_PROPERTY;
        public static final a WRAPPER_ARRAY;
        public static final a WRAPPER_OBJECT;

        static {
            a aVar = new a("WRAPPER_ARRAY", 0);
            WRAPPER_ARRAY = aVar;
            a aVar2 = new a("WRAPPER_OBJECT", 1);
            WRAPPER_OBJECT = aVar2;
            a aVar3 = new a("METADATA_PROPERTY", 2);
            METADATA_PROPERTY = aVar3;
            a aVar4 = new a("PAYLOAD_PROPERTY", 3);
            PAYLOAD_PROPERTY = aVar4;
            a aVar5 = new a("PARENT_PROPERTY", 4);
            PARENT_PROPERTY = aVar5;
            $VALUES = new a[]{aVar, aVar2, aVar3, aVar4, aVar5};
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

    public C20652a(Object obj, EnumC16307k enumC16307k) {
        this.f67115a = obj;
        this.f67120f = enumC16307k;
    }
}
