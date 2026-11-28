package ne;

import java.util.ArrayList;
import p118F9.C1365k;

/* JADX INFO: renamed from: ne.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20854l {

    /* JADX INFO: renamed from: ne.l$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final ArrayList f67690a = new ArrayList();

        /* JADX INFO: renamed from: b */
        public final Object f67691b;

        public /* synthetic */ a(Object obj) {
            this.f67691b = obj;
        }

        /* JADX INFO: renamed from: a */
        public final void m27419a(Object obj, String str) {
            int length = str.length();
            String strValueOf = String.valueOf(obj);
            this.f67690a.add(C1365k.m2299c(new StringBuilder(length + 1 + strValueOf.length()), str, "=", strValueOf));
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder(100);
            sb2.append(this.f67691b.getClass().getSimpleName());
            sb2.append('{');
            ArrayList arrayList = this.f67690a;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                sb2.append((String) arrayList.get(i10));
                if (i10 < size - 1) {
                    sb2.append(", ");
                }
            }
            sb2.append('}');
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m27418a(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }
}
