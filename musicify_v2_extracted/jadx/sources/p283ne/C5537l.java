package p283ne;

import F9.k;
import java.util.ArrayList;

/* JADX INFO: renamed from: ne.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5537l {

    /* JADX INFO: renamed from: ne.l$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList f66032a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Object f66033b;

        public /* synthetic */ a(Object obj) {
            this.f66033b = obj;
        }

        public final void a(Object obj, String str) {
            int length = str.length();
            String strValueOf = String.valueOf(obj);
            this.f66032a.add(k.c(new StringBuilder(length + 1 + strValueOf.length()), str, "=", strValueOf));
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder(100);
            sb2.append(this.f66033b.getClass().getSimpleName());
            sb2.append('{');
            ArrayList arrayList = this.f66032a;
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

    public static boolean a(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }
}
