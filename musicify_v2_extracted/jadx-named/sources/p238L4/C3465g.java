package p238L4;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import p025B3.C0229a;
import p047C3.C0550x;

/* JADX INFO: renamed from: L4.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3465g {
    /* JADX INFO: renamed from: a */
    public static List<C0229a> m5390a(List<C0229a> list) {
        List<C0229a> list2 = (List) ((Map) list.stream().distinct().collect(Collectors.groupingBy(new C3462d()))).values().stream().map(new C3463e()).collect(Collectors.toList());
        if (list.size() != list2.size()) {
            C0550x.m1057b("Combined " + list.size() + " cues into " + list2.size());
        }
        return list2;
    }
}
