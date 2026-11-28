package Aj;

import H.C1151a;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import p426uj.W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class e<K, T> extends AbstractC0943a<K, T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AbstractC0945c<T> f511a;

    public static String e(AbstractC0945c abstractC0945c, int i10, String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Race condition happened, the size of ArrayMap is " + i10 + " but it isn't an `" + str + '`');
        sb2.append('\n');
        StringBuilder sb3 = new StringBuilder("Type: ");
        sb3.append(abstractC0945c.getClass());
        sb2.append(sb3.toString());
        sb2.append('\n');
        StringBuilder sb4 = new StringBuilder();
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) W.f77019b.f499a;
        sb4.append("[\n");
        ArrayList arrayList = new ArrayList(p042bi.p.A(abstractC0945c, 10));
        int i11 = 0;
        for (T t9 : abstractC0945c) {
            int i12 = i11 + 1;
            T t10 = null;
            if (i11 < 0) {
                p042bi.o.z();
                throw null;
            }
            for (T t11 : concurrentHashMap.entrySet()) {
                if (((Number) ((Map.Entry) t11).getValue()).intValue() == i11) {
                    t10 = t11;
                    break;
                }
            }
            sb4.append("  " + ((Map.Entry) t10) + '[' + i11 + "]: " + t9);
            sb4.append('\n');
            arrayList.add(sb4);
            i11 = i12;
        }
        sb2.append("Content: " + C1151a.f(sb4, "]", '\n'));
        sb2.append('\n');
        return sb2.toString();
    }

    @Override // Aj.AbstractC0943a
    public final AbstractC0945c<T> d() {
        return this.f511a;
    }
}
