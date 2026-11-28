package p370Rd;

import android.util.SparseArray;
import java.util.HashMap;
import p101Ed.EnumC1063e;
import p118F9.C1357c;

/* JADX INFO: renamed from: Rd.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5112a {

    /* JADX INFO: renamed from: a */
    public static final SparseArray<EnumC1063e> f17388a = new SparseArray<>();

    /* JADX INFO: renamed from: b */
    public static final HashMap<EnumC1063e, Integer> f17389b;

    static {
        HashMap<EnumC1063e, Integer> map = new HashMap<>();
        f17389b = map;
        map.put(EnumC1063e.DEFAULT, 0);
        map.put(EnumC1063e.VERY_LOW, 1);
        map.put(EnumC1063e.HIGHEST, 2);
        for (EnumC1063e enumC1063e : map.keySet()) {
            f17388a.append(f17389b.get(enumC1063e).intValue(), enumC1063e);
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m7408a(EnumC1063e enumC1063e) {
        Integer num = f17389b.get(enumC1063e);
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalStateException("PriorityMapping is missing known Priority value " + enumC1063e);
    }

    /* JADX INFO: renamed from: b */
    public static EnumC1063e m7409b(int i10) {
        EnumC1063e enumC1063e = f17388a.get(i10);
        if (enumC1063e != null) {
            return enumC1063e;
        }
        throw new IllegalArgumentException(C1357c.m2282a(i10, "Unknown Priority for value "));
    }
}
