package p751lf;

import android.os.Build;
import com.apple.android.music.R;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: lf.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20387a {

    /* JADX INFO: renamed from: a */
    public static final int[] f66118a = {R.attr.dynamicColorThemeOverlay};

    /* JADX INFO: renamed from: b */
    public static final Map<String, c> f66119b;

    /* JADX INFO: renamed from: c */
    public static final Map<String, c> f66120c;

    /* JADX INFO: renamed from: lf.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements c {
        @Override // p751lf.C20387a.c
        /* JADX INFO: renamed from: a */
        public final boolean mo26861a() {
            return true;
        }
    }

    /* JADX INFO: renamed from: lf.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements c {

        /* JADX INFO: renamed from: a */
        public Long f66121a;

        @Override // p751lf.C20387a.c
        /* JADX INFO: renamed from: a */
        public final boolean mo26861a() {
            if (this.f66121a == null) {
                try {
                    Method declaredMethod = Build.class.getDeclaredMethod("getLong", String.class);
                    declaredMethod.setAccessible(true);
                    Long l = (Long) declaredMethod.invoke(null, "ro.build.version.oneui");
                    l.longValue();
                    this.f66121a = l;
                } catch (Exception unused) {
                    this.f66121a = -1L;
                }
            }
            return this.f66121a.longValue() >= 40100;
        }
    }

    /* JADX INFO: renamed from: lf.a$c */
    /* JADX INFO: compiled from: MusicApp */
    public interface c {
        /* JADX INFO: renamed from: a */
        boolean mo26861a();
    }

    static {
        a aVar = new a();
        b bVar = new b();
        HashMap map = new HashMap();
        map.put("fcnt", aVar);
        map.put("google", aVar);
        map.put("hmd global", aVar);
        map.put("infinix", aVar);
        map.put("infinix mobility limited", aVar);
        map.put("itel", aVar);
        map.put("kyocera", aVar);
        map.put("lenovo", aVar);
        map.put("lge", aVar);
        map.put("meizu", aVar);
        map.put("motorola", aVar);
        map.put("nothing", aVar);
        map.put("oneplus", aVar);
        map.put("oppo", aVar);
        map.put("realme", aVar);
        map.put("robolectric", aVar);
        map.put("samsung", bVar);
        map.put("sharp", aVar);
        map.put("shift", aVar);
        map.put("sony", aVar);
        map.put("tcl", aVar);
        map.put("tecno", aVar);
        map.put("tecno mobile limited", aVar);
        map.put("vivo", aVar);
        map.put("wingtech", aVar);
        map.put("xiaomi", aVar);
        f66119b = Collections.unmodifiableMap(map);
        HashMap map2 = new HashMap();
        map2.put("asus", aVar);
        map2.put("jio", aVar);
        f66120c = Collections.unmodifiableMap(map2);
    }
}
