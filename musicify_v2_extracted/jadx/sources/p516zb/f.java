package p516zb;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class f {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ f[] $VALUES;
    public static final f Begin;
    public static final f Download;
    public static final f Renew;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f87322a;

        static {
            int[] iArr = new int[f.values().length];
            try {
                iArr[f.Begin.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[f.Download.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[f.Renew.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f87322a = iArr;
        }
    }

    static {
        f fVar = new f("Begin", 0);
        Begin = fVar;
        f fVar2 = new f("Download", 1);
        Download = fVar2;
        f fVar3 = new f("Renew", 2);
        Renew = fVar3;
        f[] fVarArr = {fVar, fVar2, fVar3};
        $VALUES = fVarArr;
        $ENTRIES = C4609h0.e(fVarArr);
    }

    public f() {
        throw null;
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) $VALUES.clone();
    }
}
