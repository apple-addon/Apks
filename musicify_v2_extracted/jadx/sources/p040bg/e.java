package p040bg;

import com.google.crypto.tink.shaded.protobuf.AbstractC4857h;
import p187ig.A;
import p187ig.I;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final A f36124a;

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f36125a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f36126b;

        static {
            int[] iArr = new int[b.values().length];
            f36126b = iArr;
            try {
                iArr[b.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f36126b[b.LEGACY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f36126b[b.RAW.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f36126b[b.CRUNCHY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[I.values().length];
            f36125a = iArr2;
            try {
                iArr2[I.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f36125a[I.LEGACY.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f36125a[I.RAW.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f36125a[I.CRUNCHY.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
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

    public e(A a10) {
        this.f36124a = a10;
    }

    public static e a(String str, byte[] bArr, b bVar) {
        I i10;
        A.b bVarX = A.x();
        bVarX.h();
        A.q((A) bVarX.f55534b, str);
        AbstractC4857h.f fVarF = AbstractC4857h.f(bArr, 0, bArr.length);
        bVarX.h();
        A.r((A) bVarX.f55534b, fVarF);
        int i11 = a.f36126b[bVar.ordinal()];
        if (i11 == 1) {
            i10 = I.TINK;
        } else if (i11 == 2) {
            i10 = I.LEGACY;
        } else if (i11 == 3) {
            i10 = I.RAW;
        } else {
            if (i11 != 4) {
                throw new IllegalArgumentException("Unknown output prefix type");
            }
            i10 = I.CRUNCHY;
        }
        bVarX.h();
        A.s((A) bVarX.f55534b, i10);
        return new e(bVarX.f());
    }
}
