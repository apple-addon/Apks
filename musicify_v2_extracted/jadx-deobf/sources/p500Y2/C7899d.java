package p500Y2;

import bi.C10056H;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Pair;

/* JADX INFO: renamed from: Y2.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7899d {
    /* JADX INFO: renamed from: a */
    public static final C7901f m10368a(AbstractC7898c.b<? extends Object>... bVarArr) {
        ArrayList arrayList = new ArrayList(bVarArr.length);
        for (AbstractC7898c.b<? extends Object> bVar : bVarArr) {
            bVar.getClass();
            arrayList.add(new Pair(null, null));
        }
        Pair[] pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
        return new C7901f(C10056H.m14325t((Pair[]) Arrays.copyOf(pairArr, pairArr.length)));
    }
}
