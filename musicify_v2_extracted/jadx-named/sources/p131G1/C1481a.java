package p131G1;

import android.os.LocaleList;
import java.util.ArrayList;
import java.util.Arrays;
import p152H1.C1878n;
import p293O.C4142A0;

/* JADX INFO: renamed from: G1.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1481a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4552a;

    /* JADX INFO: renamed from: b */
    public Object f4553b;

    /* JADX INFO: renamed from: c */
    public Object f4554c;

    /* JADX INFO: renamed from: d */
    public Object f4555d;

    public C1481a(String str) {
        this.f4552a = 1;
        C4142A0 c4142a0 = new C4142A0();
        this.f4554c = c4142a0;
        this.f4555d = c4142a0;
        this.f4553b = str;
    }

    /* JADX INFO: renamed from: a */
    public C1483c m2543a() {
        LocaleList localeList = LocaleList.getDefault();
        synchronized (((C1878n) this.f4555d)) {
            try {
                C1483c c1483c = (C1483c) this.f4554c;
                if (c1483c != null && localeList == ((LocaleList) this.f4553b)) {
                    return c1483c;
                }
                int size = localeList.size();
                ArrayList arrayList = new ArrayList(size);
                for (int i10 = 0; i10 < size; i10++) {
                    arrayList.add(new C1482b(localeList.get(i10)));
                }
                C1483c c1483c2 = new C1483c(arrayList);
                this.f4553b = localeList;
                this.f4554c = c1483c2;
                return c1483c2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public String toString() {
        switch (this.f4552a) {
            case 1:
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append((String) this.f4553b);
                sb2.append('{');
                C4142A0 c4142a0 = (C4142A0) ((C4142A0) this.f4554c).f13867b;
                String str = "";
                while (c4142a0 != null) {
                    Object obj = c4142a0.f13866a;
                    sb2.append(str);
                    if (obj == null || !obj.getClass().isArray()) {
                        sb2.append(obj);
                    } else {
                        String strDeepToString = Arrays.deepToString(new Object[]{obj});
                        sb2.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
                    }
                    c4142a0 = (C4142A0) c4142a0.f13867b;
                    str = ", ";
                }
                sb2.append('}');
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public C1481a() {
        this.f4552a = 0;
        this.f4555d = new C1878n(0);
    }
}
