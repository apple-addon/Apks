package p457wb;

import com.google.android.gms.internal.measurement.C4609h0;
import p169hi.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class f {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ f[] $VALUES;

    /* JADX INFO: renamed from: V1, reason: collision with root package name */
    public static final f f82253V1;
    public static final f V1_5_Allways;
    public static final f V1_5_Automatic;

    /* JADX INFO: renamed from: V3, reason: collision with root package name */
    public static final f f82254V3;

    static {
        f fVar = new f("V1", 0);
        f82253V1 = fVar;
        f fVar2 = new f("V1_5_Allways", 1);
        V1_5_Allways = fVar2;
        f fVar3 = new f("V1_5_Automatic", 2);
        V1_5_Automatic = fVar3;
        f fVar4 = new f("V3", 3);
        f82254V3 = fVar4;
        f[] fVarArr = {fVar, fVar2, fVar3, fVar4};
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
