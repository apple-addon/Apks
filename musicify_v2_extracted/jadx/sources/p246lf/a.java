package p246lf;

import android.os.Build;
import com.apple.android.music.R;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f64473a = {R.attr.dynamicColorThemeOverlay};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Map<String, c> f64474b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Map<String, c> f64475c;

    /* JADX INFO: renamed from: lf.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class C0760a implements c {
        @Override // lf.a.c
        public final boolean a() {
            return true;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Long f64476a;

        @Override // lf.a.c
        public final boolean a() {
            if (this.f64476a == null) {
                try {
                    Method declaredMethod = Build.class.getDeclaredMethod("getLong", String.class);
                    declaredMethod.setAccessible(true);
                    Long l = (Long) declaredMethod.invoke(null, "ro.build.version.oneui");
                    l.longValue();
                    this.f64476a = l;
                } catch (Exception unused) {
                    this.f64476a = -1L;
                }
            }
            return this.f64476a.longValue() >= 40100;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface c {
        boolean a();
    }

    static {
        C0760a c0760a = new C0760a();
        b bVar = new b();
        HashMap map = new HashMap();
        map.put("fcnt", c0760a);
        map.put("google", c0760a);
        map.put("hmd global", c0760a);
        map.put("infinix", c0760a);
        map.put("infinix mobility limited", c0760a);
        map.put("itel", c0760a);
        map.put("kyocera", c0760a);
        map.put("lenovo", c0760a);
        map.put("lge", c0760a);
        map.put("meizu", c0760a);
        map.put("motorola", c0760a);
        map.put("nothing", c0760a);
        map.put("oneplus", c0760a);
        map.put("oppo", c0760a);
        map.put("realme", c0760a);
        map.put("robolectric", c0760a);
        map.put("samsung", bVar);
        map.put("sharp", c0760a);
        map.put("shift", c0760a);
        map.put("sony", c0760a);
        map.put("tcl", c0760a);
        map.put("tecno", c0760a);
        map.put("tecno mobile limited", c0760a);
        map.put("vivo", c0760a);
        map.put("wingtech", c0760a);
        map.put("xiaomi", c0760a);
        f64474b = Collections.unmodifiableMap(map);
        HashMap map2 = new HashMap();
        map2.put("asus", c0760a);
        map2.put("jio", c0760a);
        f64475c = Collections.unmodifiableMap(map2);
    }
}
