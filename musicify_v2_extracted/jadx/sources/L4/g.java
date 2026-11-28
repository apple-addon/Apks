package L4;

import C3.C1005x;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g {
    public static List<B3.a> a(List<B3.a> list) {
        List<B3.a> list2 = (List) ((Map) list.stream().distinct().collect(Collectors.groupingBy(new d()))).values().stream().map(new e()).collect(Collectors.toList());
        if (list.size() != list2.size()) {
            C1005x.b("Combined " + list.size() + " cues into " + list2.size());
        }
        return list2;
    }
}
