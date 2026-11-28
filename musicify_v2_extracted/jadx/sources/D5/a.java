package D5;

import android.os.Build;
import java.util.Arrays;
import java.util.HashSet;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class a implements D5.d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final HashSet f2660c = new HashSet();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2662b;

    /* JADX INFO: renamed from: D5.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0027a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final HashSet f2663a = new HashSet(Arrays.asList(D5.h.b.f2669a.a()));
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends a {
        @Override // D5.a
        public final boolean c() {
            return true;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c extends a {
        @Override // D5.a
        public final boolean c() {
            return true;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d extends a {
        @Override // D5.a
        public final boolean c() {
            return false;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class e extends a {
        @Override // D5.a
        public final boolean c() {
            return true;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class f extends a {
        @Override // D5.a
        public final boolean c() {
            return true;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class g extends a {
        @Override // D5.a
        public final boolean c() {
            return true;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class h extends a {
        @Override // D5.a
        public final boolean c() {
            return true;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class i extends a {
        @Override // D5.a
        public final boolean c() {
            return Build.VERSION.SDK_INT >= 33;
        }
    }

    public a(String str, String str2) {
        this.f2661a = str;
        this.f2662b = str2;
        f2660c.add(this);
    }

    @Override // D5.d
    public final boolean a() {
        return c() || d();
    }

    @Override // D5.d
    public final String b() {
        return this.f2661a;
    }

    public abstract boolean c();

    public boolean d() {
        HashSet hashSet = C0027a.f2663a;
        String str = this.f2662b;
        if (hashSet.contains(str)) {
            return true;
        }
        String str2 = Build.TYPE;
        return ("eng".equals(str2) || "userdebug".equals(str2)) && hashSet.contains(str.concat(":dev"));
    }
}
