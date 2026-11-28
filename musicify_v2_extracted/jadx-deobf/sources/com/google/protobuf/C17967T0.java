package com.google.protobuf;

import java.io.IOException;
import java.io.Serializable;

/* JADX INFO: renamed from: com.google.protobuf.T0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17967T0 {

    /* JADX INFO: renamed from: com.google.protobuf.T0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f57300a;

        static {
            int[] iArr = new int[b.values().length];
            f57300a = iArr;
            try {
                iArr[b.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f57300a[b.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f57300a[b.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f57300a[b.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f57300a[b.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f57300a[b.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f57300a[b.FIXED32.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f57300a[b.BOOL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f57300a[b.BYTES.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f57300a[b.UINT32.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f57300a[b.SFIXED32.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f57300a[b.SFIXED64.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f57300a[b.SINT32.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f57300a[b.SINT64.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f57300a[b.STRING.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f57300a[b.GROUP.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f57300a[b.MESSAGE.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f57300a[b.ENUM.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'INT64' uses external variables
    	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: renamed from: com.google.protobuf.T0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b {
        private static final /* synthetic */ b[] $VALUES;
        public static final b BOOL;
        public static final b BYTES;
        public static final b DOUBLE;
        public static final b ENUM;
        public static final b FIXED32;
        public static final b FIXED64;
        public static final b FLOAT;
        public static final b GROUP;
        public static final b INT32;
        public static final b INT64;
        public static final b MESSAGE;
        public static final b SFIXED32;
        public static final b SFIXED64;
        public static final b SINT32;
        public static final b SINT64;
        public static final b STRING;
        public static final b UINT32;
        public static final b UINT64;
        private final c javaType;
        private final int wireType;

        /* JADX INFO: renamed from: com.google.protobuf.T0$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public final enum a extends b {
        }

        /* JADX INFO: renamed from: com.google.protobuf.T0$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public final enum C26201b extends b {
            @Override // com.google.protobuf.C17967T0.b
            /* JADX INFO: renamed from: g */
            public final boolean mo23405g() {
                return false;
            }
        }

        /* JADX INFO: renamed from: com.google.protobuf.T0$b$c */
        /* JADX INFO: compiled from: MusicApp */
        public final enum c extends b {
            @Override // com.google.protobuf.C17967T0.b
            /* JADX INFO: renamed from: g */
            public final boolean mo23405g() {
                return false;
            }
        }

        /* JADX INFO: renamed from: com.google.protobuf.T0$b$d */
        /* JADX INFO: compiled from: MusicApp */
        public final enum d extends b {
            @Override // com.google.protobuf.C17967T0.b
            /* JADX INFO: renamed from: g */
            public final boolean mo23405g() {
                return false;
            }
        }

        static {
            b bVar = new b("DOUBLE", 0, c.DOUBLE, 1);
            DOUBLE = bVar;
            b bVar2 = new b("FLOAT", 1, c.FLOAT, 5);
            FLOAT = bVar2;
            c cVar = c.LONG;
            b bVar3 = new b("INT64", 2, cVar, 0);
            INT64 = bVar3;
            b bVar4 = new b("UINT64", 3, cVar, 0);
            UINT64 = bVar4;
            c cVar2 = c.INT;
            b bVar5 = new b("INT32", 4, cVar2, 0);
            INT32 = bVar5;
            b bVar6 = new b("FIXED64", 5, cVar, 1);
            FIXED64 = bVar6;
            b bVar7 = new b("FIXED32", 6, cVar2, 5);
            FIXED32 = bVar7;
            b bVar8 = new b("BOOL", 7, c.BOOLEAN, 0);
            BOOL = bVar8;
            a aVar = new a("STRING", 8, c.STRING, 2);
            STRING = aVar;
            c cVar3 = c.MESSAGE;
            C26201b c26201b = new C26201b("GROUP", 9, cVar3, 3);
            GROUP = c26201b;
            c cVar4 = new c("MESSAGE", 10, cVar3, 2);
            MESSAGE = cVar4;
            d dVar = new d("BYTES", 11, c.BYTE_STRING, 2);
            BYTES = dVar;
            b bVar9 = new b("UINT32", 12, cVar2, 0);
            UINT32 = bVar9;
            b bVar10 = new b("ENUM", 13, c.ENUM, 0);
            ENUM = bVar10;
            b bVar11 = new b("SFIXED32", 14, cVar2, 5);
            SFIXED32 = bVar11;
            b bVar12 = new b("SFIXED64", 15, cVar, 1);
            SFIXED64 = bVar12;
            b bVar13 = new b("SINT32", 16, cVar2, 0);
            SINT32 = bVar13;
            b bVar14 = new b("SINT64", 17, cVar, 0);
            SINT64 = bVar14;
            $VALUES = new b[]{bVar, bVar2, bVar3, bVar4, bVar5, bVar6, bVar7, bVar8, aVar, c26201b, cVar4, dVar, bVar9, bVar10, bVar11, bVar12, bVar13, bVar14};
        }

        public b(String str, int i10, c cVar, int i11) {
            super(str, i10);
            this.javaType = cVar;
            this.wireType = i11;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }

        /* JADX INFO: renamed from: a */
        public final c m23403a() {
            return this.javaType;
        }

        /* JADX INFO: renamed from: e */
        public final int m23404e() {
            return this.wireType;
        }

        /* JADX INFO: renamed from: g */
        public boolean mo23405g() {
            return !(this instanceof a);
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.T0$c */
    /* JADX INFO: compiled from: MusicApp */
    public enum c {
        INT(0),
        LONG(0L),
        FLOAT(Float.valueOf(0.0f)),
        DOUBLE(Double.valueOf(0.0d)),
        BOOLEAN(Boolean.FALSE),
        STRING(""),
        BYTE_STRING(AbstractC17989h.f57332b),
        ENUM(null),
        MESSAGE(null);

        private final Object defaultDefault;

        c(Serializable serializable) {
            this.defaultDefault = serializable;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: com.google.protobuf.T0$d */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class d {
        private static final /* synthetic */ d[] $VALUES;
        public static final d LAZY;
        public static final d LOOSE;
        public static final d STRICT;

        /* JADX INFO: renamed from: com.google.protobuf.T0$d$a */
        /* JADX INFO: compiled from: MusicApp */
        public final enum a extends d {
            public a() {
                super("LOOSE", 0);
            }

            @Override // com.google.protobuf.C17967T0.d
            /* JADX INFO: renamed from: a */
            public final Object mo23406a(AbstractC17991i abstractC17991i) throws IOException {
                return abstractC17991i.mo23459D();
            }
        }

        /* JADX INFO: renamed from: com.google.protobuf.T0$d$b */
        /* JADX INFO: compiled from: MusicApp */
        public final enum b extends d {
            public b() {
                super("STRICT", 1);
            }

            @Override // com.google.protobuf.C17967T0.d
            /* JADX INFO: renamed from: a */
            public final Object mo23406a(AbstractC17991i abstractC17991i) throws IOException {
                return abstractC17991i.mo23460E();
            }
        }

        /* JADX INFO: renamed from: com.google.protobuf.T0$d$c */
        /* JADX INFO: compiled from: MusicApp */
        public final enum c extends d {
            public c() {
                super("LAZY", 2);
            }

            @Override // com.google.protobuf.C17967T0.d
            /* JADX INFO: renamed from: a */
            public final Object mo23406a(AbstractC17991i abstractC17991i) throws IOException {
                return abstractC17991i.mo23473m();
            }
        }

        static {
            a aVar = new a();
            LOOSE = aVar;
            b bVar = new b();
            STRICT = bVar;
            c cVar = new c();
            LAZY = cVar;
            $VALUES = new d[]{aVar, bVar, cVar};
        }

        public d() {
            throw null;
        }

        public static d valueOf(String str) {
            return (d) Enum.valueOf(d.class, str);
        }

        public static d[] values() {
            return (d[]) $VALUES.clone();
        }

        /* JADX INFO: renamed from: a */
        public abstract Object mo23406a(AbstractC17991i abstractC17991i) throws IOException;
    }

    /* JADX INFO: renamed from: a */
    public static Object m23402a(AbstractC17991i abstractC17991i, b bVar, d dVar) throws IOException {
        switch (a.f57300a[bVar.ordinal()]) {
            case 1:
                return Double.valueOf(abstractC17991i.mo23474n());
            case 2:
                return Float.valueOf(abstractC17991i.mo23478r());
            case 3:
                return Long.valueOf(abstractC17991i.mo23481u());
            case 4:
                return Long.valueOf(abstractC17991i.mo23463H());
            case 5:
                return Integer.valueOf(abstractC17991i.mo23480t());
            case 6:
                return Long.valueOf(abstractC17991i.mo23477q());
            case 7:
                return Integer.valueOf(abstractC17991i.mo23476p());
            case 8:
                return Boolean.valueOf(abstractC17991i.mo23472l());
            case 9:
                return abstractC17991i.mo23473m();
            case 10:
                return Integer.valueOf(abstractC17991i.mo23462G());
            case 11:
                return Integer.valueOf(abstractC17991i.mo23485z());
            case 12:
                return Long.valueOf(abstractC17991i.mo23456A());
            case 13:
                return Integer.valueOf(abstractC17991i.mo23457B());
            case 14:
                return Long.valueOf(abstractC17991i.mo23458C());
            case 15:
                return dVar.mo23406a(abstractC17991i);
            case 16:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle nested groups.");
            case 17:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle embedded messages.");
            case 18:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle enums.");
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }
}
