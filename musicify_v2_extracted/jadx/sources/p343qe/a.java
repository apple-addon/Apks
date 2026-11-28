package p343qe;

import android.util.Log;
import java.util.Locale;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f74292a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f74293b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f74294c;

    public a(String str, String... strArr) {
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
        this.f74293b = string;
        this.f74292a = str;
        int length = str.length();
        Object[] objArr = {str, 23};
        if (length > 23) {
            throw new IllegalArgumentException(String.format("tag \"%s\" is longer than the %d character maximum", objArr));
        }
        int i10 = 2;
        while (i10 <= 7 && !Log.isLoggable(this.f74292a, i10)) {
            i10++;
        }
        this.f74294c = i10;
    }

    public final void a(String str, Object... objArr) {
        if (objArr.length > 0) {
            str = String.format(Locale.US, str, objArr);
        }
        this.f74293b.concat(str);
    }
}
