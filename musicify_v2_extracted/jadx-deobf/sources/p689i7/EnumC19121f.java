package p689i7;

import android.os.Build;
import com.apple.android.music.AppleMusicApplication;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import kh.C19948a;
import p083Dh.InterfaceC0873e;
import p1000zh.AbstractC25923i;
import p126Fh.C1434a;
import p475Wh.C7482a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: i7.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class EnumC19121f {
    private static final /* synthetic */ EnumC19121f[] $VALUES;
    public static final String DISK_LRU_CACHE_SCHEME = "disk_lru_cache:";
    public static final EnumC19121f INSTANCE;
    private static String TAG;
    private static final Map<String, ReentrantLock> locks;
    private boolean isInitializing;
    private C19948a lruCache;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC19121f EF0;

    /* JADX INFO: renamed from: i7.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements InterfaceC0873e<Integer> {
        public a() {
        }

        @Override // p083Dh.InterfaceC0873e
        public final void accept(Integer num) throws Throwable {
            EnumC19121f enumC19121f = EnumC19121f.this;
            try {
                enumC19121f.getClass();
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                enumC19121f.lruCache = C19948a.m26425j(Build.VERSION.SDK_INT, new File(AppleMusicApplication.C10541a.m15193a().getCacheDir(), "diskLruCache"));
                enumC19121f.isInitializing = false;
            } catch (IOException unused) {
                EnumC19121f enumC19121f2 = EnumC19121f.INSTANCE;
            }
        }
    }

    static {
        EnumC19121f enumC19121f = new EnumC19121f("INSTANCE", 0);
        enumC19121f.isInitializing = false;
        INSTANCE = enumC19121f;
        $VALUES = new EnumC19121f[]{enumC19121f};
        TAG = EnumC19121f.class.getSimpleName();
        locks = new HashMap();
    }

    public EnumC19121f() {
        throw null;
    }

    public static EnumC19121f valueOf(String str) {
        return (EnumC19121f) Enum.valueOf(EnumC19121f.class, str);
    }

    public static EnumC19121f[] values() {
        return (EnumC19121f[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: g */
    public final InputStream m25353g(long j10) {
        try {
            C19948a.e eVarM26429h = this.lruCache.m26429h(String.valueOf(j10));
            if (eVarM26429h != null) {
                return eVarM26429h.f64557a[0];
            }
            return null;
        } catch (IOException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: n */
    public final synchronized void m25354n() {
        if (this.lruCache == null && !this.isInitializing) {
            this.isInitializing = true;
            AbstractC25923i.m32273h(1).m32278i(C7482a.f25399c).m32279j(new a(), C1434a.f4452e);
        }
    }
}
