package Rh;

import Dh.i;
import java.util.ArrayList;
import java.util.List;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements i<List<Object>>, Dh.g<Object, List<Object>> {
    private static final /* synthetic */ b[] $VALUES;
    public static final b INSTANCE;

    static {
        b bVar = new b("INSTANCE", 0);
        INSTANCE = bVar;
        $VALUES = new b[]{bVar};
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

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public final List<Object> mo3apply(Object obj) throws Throwable {
        return new ArrayList();
    }

    @Override // Dh.i
    public final List<Object> get() throws Throwable {
        return new ArrayList();
    }
}
