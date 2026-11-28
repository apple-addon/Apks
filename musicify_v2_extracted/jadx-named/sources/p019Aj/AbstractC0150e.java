package p019Aj;

import bi.C10076o;
import bi.C10077p;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import p150H.C1787a;
import p903uj.C23561W;

/* JADX INFO: renamed from: Aj.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC0150e<K, T> extends AbstractC0146a<K, T> {

    /* JADX INFO: renamed from: a */
    public AbstractC0148c<T> f483a;

    /* JADX INFO: renamed from: e */
    public static String m335e(AbstractC0148c abstractC0148c, int i10, String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Race condition happened, the size of ArrayMap is " + i10 + " but it isn't an `" + str + '`');
        sb2.append('\n');
        StringBuilder sb3 = new StringBuilder("Type: ");
        sb3.append(abstractC0148c.getClass());
        sb2.append(sb3.toString());
        sb2.append('\n');
        StringBuilder sb4 = new StringBuilder();
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) C23561W.f78775b.f471a;
        sb4.append("[\n");
        ArrayList arrayList = new ArrayList(C10077p.m14397A(abstractC0148c, 10));
        int i11 = 0;
        for (T t9 : abstractC0148c) {
            int i12 = i11 + 1;
            T t10 = null;
            if (i11 < 0) {
                C10076o.m14396z();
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
        sb2.append("Content: " + C1787a.m3020f(sb4, "]", '\n'));
        sb2.append('\n');
        return sb2.toString();
    }

    @Override // p019Aj.AbstractC0146a
    /* JADX INFO: renamed from: d */
    public final AbstractC0148c<T> mo331d() {
        return this.f483a;
    }
}
