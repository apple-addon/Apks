package p352r2;

import android.os.LocaleList;
import java.util.Locale;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f74668b = new f(new h(new LocaleList(new Locale[0])));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f74669a;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int f74670a = 0;

        static {
            new Locale("en", "XA");
            new Locale("ar", "XB");
        }
    }

    public f(h hVar) {
        this.f74669a = hVar;
    }

    public static f a(String str) {
        if (str == null || str.isEmpty()) {
            return f74668b;
        }
        String[] strArrSplit = str.split(",", -1);
        int length = strArrSplit.length;
        Locale[] localeArr = new Locale[length];
        for (int i10 = 0; i10 < length; i10++) {
            String str2 = strArrSplit[i10];
            int i11 = a.f74670a;
            localeArr[i10] = Locale.forLanguageTag(str2);
        }
        return new f(new h(new LocaleList(localeArr)));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f) {
            return this.f74669a.equals(((f) obj).f74669a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f74669a.f74671a.hashCode();
    }

    public final String toString() {
        return this.f74669a.f74671a.toString();
    }
}
