package p179i7;

import Dh.e;
import android.os.Build;
import com.apple.android.music.AppleMusicApplication;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import p522zh.i;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class f {
    private static final /* synthetic */ f[] $VALUES;
    public static final String DISK_LRU_CACHE_SCHEME = "disk_lru_cache:";
    public static final f INSTANCE;
    private static String TAG;
    private static final Map<String, ReentrantLock> locks;
    private boolean isInitializing;
    private p230kh.a lruCache;

    /* JADX INFO: Fake field, exist only in values array */
    f EF0;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements e<Integer> {
        public a() {
        }

        @Override // Dh.e
        public final void accept(Integer num) throws Throwable {
            f fVar = f.this;
            try {
                fVar.getClass();
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                fVar.lruCache = p230kh.a.j(Build.VERSION.SDK_INT, new File(AppleMusicApplication.a.a().getCacheDir(), "diskLruCache"));
                fVar.isInitializing = false;
            } catch (IOException unused) {
                f fVar2 = f.INSTANCE;
            }
        }
    }

    static {
        f fVar = new f("INSTANCE", 0);
        fVar.isInitializing = false;
        INSTANCE = fVar;
        $VALUES = new f[]{fVar};
        TAG = f.class.getSimpleName();
        locks = new HashMap();
    }

    public f() {
        throw null;
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) $VALUES.clone();
    }

    public final InputStream g(long j10) {
        try {
            kh.a.e eVarH = this.lruCache.h(String.valueOf(j10));
            if (eVarH != null) {
                return eVarH.f62939a[0];
            }
            return null;
        } catch (IOException unused) {
            return null;
        }
    }

    public final synchronized void n() {
        if (this.lruCache == null && !this.isInitializing) {
            this.isInitializing = true;
            i.h(1).i(Wh.a.f25062c).j(new a(), Fh.a.f4432e);
        }
    }
}
