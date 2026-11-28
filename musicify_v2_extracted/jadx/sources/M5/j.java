package M5;

import com.google.android.gms.internal.measurement.C4609h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j {
    private static final /* synthetic */ p169hi.a $ENTRIES;
    private static final /* synthetic */ j[] $VALUES;
    public static final j APPEND;
    public static final j APPEND_OR_REPLACE;
    public static final j KEEP;
    public static final j REPLACE;

    static {
        j jVar = new j("REPLACE", 0);
        REPLACE = jVar;
        j jVar2 = new j("KEEP", 1);
        KEEP = jVar2;
        j jVar3 = new j("APPEND", 2);
        APPEND = jVar3;
        j jVar4 = new j("APPEND_OR_REPLACE", 3);
        APPEND_OR_REPLACE = jVar4;
        j[] jVarArr = {jVar, jVar2, jVar3, jVar4};
        $VALUES = jVarArr;
        $ENTRIES = C4609h0.e(jVarArr);
    }

    public j() {
        throw null;
    }

    public static j valueOf(String str) {
        return (j) Enum.valueOf(j.class, str);
    }

    public static j[] values() {
        return (j[]) $VALUES.clone();
    }
}
