package p119f8;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class f implements g {
    private static final /* synthetic */ f[] $VALUES;
    public static final f DUMMY;

    static {
        f fVar = new f("DUMMY", 0);
        DUMMY = fVar;
        $VALUES = new f[]{fVar};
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

    @Override // p119f8.g
    public final void g(Z6.f fVar, boolean z10) {
    }
}
