package p843r2;

import android.os.LocaleList;
import java.util.Locale;

/* JADX INFO: renamed from: r2.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C22905f {

    /* JADX INFO: renamed from: b */
    public static final C22905f f76386b = new C22905f(new C22907h(new LocaleList(new Locale[0])));

    /* JADX INFO: renamed from: a */
    public final C22907h f76387a;

    /* JADX INFO: renamed from: r2.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int f76388a = 0;

        static {
            new Locale("en", "XA");
            new Locale("ar", "XB");
        }
    }

    public C22905f(C22907h c22907h) {
        this.f76387a = c22907h;
    }

    /* JADX INFO: renamed from: a */
    public static C22905f m29232a(String str) {
        if (str == null || str.isEmpty()) {
            return f76386b;
        }
        String[] strArrSplit = str.split(",", -1);
        int length = strArrSplit.length;
        Locale[] localeArr = new Locale[length];
        for (int i10 = 0; i10 < length; i10++) {
            String str2 = strArrSplit[i10];
            int i11 = a.f76388a;
            localeArr[i10] = Locale.forLanguageTag(str2);
        }
        return new C22905f(new C22907h(new LocaleList(localeArr)));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C22905f) {
            return this.f76387a.equals(((C22905f) obj).f76387a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f76387a.f76389a.hashCode();
    }

    public final String toString() {
        return this.f76387a.f76389a.toString();
    }
}
