package bg;

import com.google.crypto.tink.shaded.protobuf.AbstractC17746h;
import p696ig.C19175A;
import p696ig.EnumC19183I;

/* JADX INFO: renamed from: bg.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10026e {

    /* JADX INFO: renamed from: a */
    public final C19175A f36685a;

    /* JADX INFO: renamed from: bg.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f36686a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f36687b;

        static {
            int[] iArr = new int[b.values().length];
            f36687b = iArr;
            try {
                iArr[b.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f36687b[b.LEGACY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f36687b[b.RAW.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f36687b[b.CRUNCHY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[EnumC19183I.values().length];
            f36686a = iArr2;
            try {
                iArr2[EnumC19183I.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f36686a[EnumC19183I.LEGACY.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f36686a[EnumC19183I.RAW.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f36686a[EnumC19183I.CRUNCHY.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: bg.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        private static final /* synthetic */ b[] $VALUES;
        public static final b CRUNCHY;
        public static final b LEGACY;
        public static final b RAW;
        public static final b TINK;

        static {
            b bVar = new b("TINK", 0);
            TINK = bVar;
            b bVar2 = new b("LEGACY", 1);
            LEGACY = bVar2;
            b bVar3 = new b("RAW", 2);
            RAW = bVar3;
            b bVar4 = new b("CRUNCHY", 3);
            CRUNCHY = bVar4;
            $VALUES = new b[]{bVar, bVar2, bVar3, bVar4};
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

    public C10026e(C19175A c19175a) {
        this.f36685a = c19175a;
    }

    /* JADX INFO: renamed from: a */
    public static C10026e m14266a(String str, byte[] bArr, b bVar) {
        EnumC19183I enumC19183I;
        C19175A.b bVarM25400x = C19175A.m25400x();
        bVarM25400x.m23008h();
        C19175A.m25396q((C19175A) bVarM25400x.f57008b, str);
        AbstractC17746h.f fVarM22794f = AbstractC17746h.m22794f(bArr, 0, bArr.length);
        bVarM25400x.m23008h();
        C19175A.m25397r((C19175A) bVarM25400x.f57008b, fVarM22794f);
        int i10 = a.f36687b[bVar.ordinal()];
        if (i10 == 1) {
            enumC19183I = EnumC19183I.TINK;
        } else if (i10 == 2) {
            enumC19183I = EnumC19183I.LEGACY;
        } else if (i10 == 3) {
            enumC19183I = EnumC19183I.RAW;
        } else {
            if (i10 != 4) {
                throw new IllegalArgumentException("Unknown output prefix type");
            }
            enumC19183I = EnumC19183I.CRUNCHY;
        }
        bVarM25400x.m23008h();
        C19175A.m25398s((C19175A) bVarM25400x.f57008b, enumC19183I);
        return new C10026e(bVarM25400x.m23006f());
    }
}
