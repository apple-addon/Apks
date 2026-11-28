package p833qe;

import android.util.Log;
import java.util.Locale;

/* JADX INFO: renamed from: qe.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C22804a {

    /* JADX INFO: renamed from: a */
    public final String f76005a;

    /* JADX INFO: renamed from: b */
    public final String f76006b;

    /* JADX INFO: renamed from: c */
    public final int f76007c;

    public C22804a(String str, String... strArr) {
        String string;
        if (strArr.length == 0) {
            string = "";
        } else {
            StringBuilder sb2 = new StringBuilder();
            sb2.append('[');
            for (String str2 : strArr) {
                if (sb2.length() > 1) {
                    sb2.append(",");
                }
                sb2.append(str2);
            }
            sb2.append("] ");
            string = sb2.toString();
        }
        this.f76006b = string;
        this.f76005a = str;
        int length = str.length();
        Object[] objArr = {str, 23};
        if (length > 23) {
            throw new IllegalArgumentException(String.format("tag \"%s\" is longer than the %d character maximum", objArr));
        }
        int i10 = 2;
        while (i10 <= 7 && !Log.isLoggable(this.f76005a, i10)) {
            i10++;
        }
        this.f76007c = i10;
    }

    /* JADX INFO: renamed from: a */
    public final void m29127a(String str, Object... objArr) {
        if (objArr.length > 0) {
            str = String.format(Locale.US, str, objArr);
        }
        this.f76006b.concat(str);
    }
}
