package G1;

import H1.n;
import O.A0;
import android.os.LocaleList;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4532a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f4533b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f4534c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f4535d;

    public a(String str) {
        this.f4532a = 1;
        A0 a10 = new A0();
        this.f4534c = a10;
        this.f4535d = a10;
        this.f4533b = str;
    }

    public c a() {
        LocaleList localeList = LocaleList.getDefault();
        synchronized (((n) this.f4535d)) {
            try {
                c cVar = (c) this.f4534c;
                if (cVar != null && localeList == ((LocaleList) this.f4533b)) {
                    return cVar;
                }
                int size = localeList.size();
                ArrayList arrayList = new ArrayList(size);
                for (int i10 = 0; i10 < size; i10++) {
                    arrayList.add(new b(localeList.get(i10)));
                }
                c cVar2 = new c(arrayList);
                this.f4533b = localeList;
                this.f4534c = cVar2;
                return cVar2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public String toString() {
        switch (this.f4532a) {
            case 1:
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append((String) this.f4533b);
                sb2.append('{');
                A0 a10 = (A0) ((A0) this.f4534c).f13693b;
                String str = "";
                while (a10 != null) {
                    Object obj = a10.f13692a;
                    sb2.append(str);
                    if (obj == null || !obj.getClass().isArray()) {
                        sb2.append(obj);
                    } else {
                        String strDeepToString = Arrays.deepToString(new Object[]{obj});
                        sb2.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
                    }
                    a10 = (A0) a10.f13693b;
                    str = ", ";
                }
                sb2.append('}');
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public a() {
        this.f4532a = 0;
        this.f4535d = new n(0);
    }
}
