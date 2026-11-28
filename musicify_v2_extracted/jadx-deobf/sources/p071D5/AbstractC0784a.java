package p071D5;

import android.os.Build;
import java.util.Arrays;
import java.util.HashSet;

/* JADX INFO: renamed from: D5.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0784a implements InterfaceC0787d {

    /* JADX INFO: renamed from: c */
    public static final HashSet f2662c = new HashSet();

    /* JADX INFO: renamed from: a */
    public final String f2663a;

    /* JADX INFO: renamed from: b */
    public final String f2664b;

    /* JADX INFO: renamed from: D5.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static final HashSet f2665a = new HashSet(Arrays.asList(C0791h.b.f2671a.mo1450a()));
    }

    /* JADX INFO: renamed from: D5.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b extends AbstractC0784a {
        @Override // p071D5.AbstractC0784a
        /* JADX INFO: renamed from: c */
        public final boolean mo1441c() {
            return true;
        }
    }

    /* JADX INFO: renamed from: D5.a$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c extends AbstractC0784a {
        @Override // p071D5.AbstractC0784a
        /* JADX INFO: renamed from: c */
        public final boolean mo1441c() {
            return true;
        }
    }

    /* JADX INFO: renamed from: D5.a$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d extends AbstractC0784a {
        @Override // p071D5.AbstractC0784a
        /* JADX INFO: renamed from: c */
        public final boolean mo1441c() {
            return false;
        }
    }

    /* JADX INFO: renamed from: D5.a$e */
    /* JADX INFO: compiled from: MusicApp */
    public static class e extends AbstractC0784a {
        @Override // p071D5.AbstractC0784a
        /* JADX INFO: renamed from: c */
        public final boolean mo1441c() {
            return true;
        }
    }

    /* JADX INFO: renamed from: D5.a$f */
    /* JADX INFO: compiled from: MusicApp */
    public static class f extends AbstractC0784a {
        @Override // p071D5.AbstractC0784a
        /* JADX INFO: renamed from: c */
        public final boolean mo1441c() {
            return true;
        }
    }

    /* JADX INFO: renamed from: D5.a$g */
    /* JADX INFO: compiled from: MusicApp */
    public static class g extends AbstractC0784a {
        @Override // p071D5.AbstractC0784a
        /* JADX INFO: renamed from: c */
        public final boolean mo1441c() {
            return true;
        }
    }

    /* JADX INFO: renamed from: D5.a$h */
    /* JADX INFO: compiled from: MusicApp */
    public static class h extends AbstractC0784a {
        @Override // p071D5.AbstractC0784a
        /* JADX INFO: renamed from: c */
        public final boolean mo1441c() {
            return true;
        }
    }

    /* JADX INFO: renamed from: D5.a$i */
    /* JADX INFO: compiled from: MusicApp */
    public static class i extends AbstractC0784a {
        @Override // p071D5.AbstractC0784a
        /* JADX INFO: renamed from: c */
        public final boolean mo1441c() {
            return Build.VERSION.SDK_INT >= 33;
        }
    }

    public AbstractC0784a(String str, String str2) {
        this.f2663a = str;
        this.f2664b = str2;
        f2662c.add(this);
    }

    @Override // p071D5.InterfaceC0787d
    /* JADX INFO: renamed from: a */
    public final boolean mo1439a() {
        return mo1441c() || m1442d();
    }

    @Override // p071D5.InterfaceC0787d
    /* JADX INFO: renamed from: b */
    public final String mo1440b() {
        return this.f2663a;
    }

    /* JADX INFO: renamed from: c */
    public abstract boolean mo1441c();

    /* JADX INFO: renamed from: d */
    public boolean m1442d() {
        HashSet hashSet = a.f2665a;
        String str = this.f2664b;
        if (hashSet.contains(str)) {
            return true;
        }
        String str2 = Build.TYPE;
        return ("eng".equals(str2) || "userdebug".equals(str2)) && hashSet.contains(str.concat(":dev"));
    }
}
