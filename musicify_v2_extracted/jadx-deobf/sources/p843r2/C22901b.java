package p843r2;

import android.os.Build;
import android.os.Bundle;
import java.util.ArrayList;

/* JADX INFO: renamed from: r2.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C22901b {

    /* JADX INFO: renamed from: r2.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static <T> T m29228a(Bundle bundle, String str, Class<T> cls) {
            return (T) bundle.getParcelable(str, cls);
        }

        /* JADX INFO: renamed from: b */
        public static <T> ArrayList<T> m29229b(Bundle bundle, String str, Class<? extends T> cls) {
            return bundle.getParcelableArrayList(str, cls);
        }
    }

    /* JADX INFO: renamed from: a */
    public static <T> T m29227a(Bundle bundle, String str, Class<T> cls) {
        if (Build.VERSION.SDK_INT >= 34) {
            return (T) a.m29228a(bundle, str, cls);
        }
        T t9 = (T) bundle.getParcelable(str);
        if (cls.isInstance(t9)) {
            return t9;
        }
        return null;
    }
}
