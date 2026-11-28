package Y2;

import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Pair;
import p042bi.H;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {
    public static final f a(c.b<? extends Object>... bVarArr) {
        ArrayList arrayList = new ArrayList(bVarArr.length);
        for (c.b<? extends Object> bVar : bVarArr) {
            bVar.getClass();
            arrayList.add(new Pair(null, null));
        }
        Pair[] pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
        return new f(H.t((Pair[]) Arrays.copyOf(pairArr, pairArr.length)));
    }
}
