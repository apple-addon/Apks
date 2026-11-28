package p689i7;

import android.os.Build;
import android.text.TextUtils;
import android.util.LruCache;
import com.apple.android.music.AppleMusicApplication;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicLong;
import kh.C19948a;

/* JADX INFO: renamed from: i7.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC19125j {
    INSTANCE;

    private static final int MEMORY_CACHE_MAX_ENTRIES = 2000;
    private static final String TAG = EnumC19125j.class.getSimpleName();
    private static final String imageDir = "imageUrlCache";
    private static final String versionDir = "versionCache";
    private C19948a lruCache;
    private C19948a versionCache;
    private final LruCache<String, String> memoryCache = new LruCache<>(2000);
    private final AtomicLong writeCount = new AtomicLong();

    /* JADX INFO: renamed from: i7.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            EnumC19125j enumC19125j = EnumC19125j.this;
            try {
                enumC19125j.getClass();
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                File file = new File(AppleMusicApplication.C10541a.m15193a().getCacheDir(), EnumC19125j.imageDir);
                int i10 = Build.VERSION.SDK_INT;
                enumC19125j.lruCache = C19948a.m26425j(i10, file);
                enumC19125j.versionCache = C19948a.m26425j(i10, new File(AppleMusicApplication.C10541a.m15193a().getCacheDir(), EnumC19125j.versionDir));
            } catch (IOException unused) {
                EnumC19125j enumC19125j2 = EnumC19125j.INSTANCE;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m25359g(String str, String str2) throws IOException {
        C19948a c19948a = this.lruCache;
        if (c19948a == null) {
            return;
        }
        try {
            C19948a.c cVarM26428c = c19948a.m26428c(str);
            if (cVarM26428c != null) {
                cVarM26428c.m26439c(str2);
                boolean z10 = cVarM26428c.f64549c;
                C19948a c19948a2 = C19948a.this;
                if (z10) {
                    C19948a.m26423a(c19948a2, cVarM26428c, false);
                    c19948a2.m26435o(cVarM26428c.f64547a.f64552a);
                } else {
                    C19948a.m26423a(c19948a2, cVarM26428c, true);
                }
            }
        } finally {
            m25361o(str);
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m25360n(String str, String str2) {
        C19948a c19948a = this.lruCache;
        if (c19948a == null) {
            return;
        }
        try {
            c19948a.m26435o(str);
            synchronized (this.memoryCache) {
                this.writeCount.incrementAndGet();
                this.memoryCache.put(str, str2);
            }
        } catch (IOException unused) {
            synchronized (this.memoryCache) {
                this.writeCount.incrementAndGet();
                this.memoryCache.put(str, str2);
            }
        } catch (Throwable th2) {
            synchronized (this.memoryCache) {
                this.writeCount.incrementAndGet();
                this.memoryCache.put(str, str2);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m25361o(String str) {
        synchronized (this.memoryCache) {
            try {
                this.writeCount.incrementAndGet();
                if (str != null) {
                    this.memoryCache.remove(str);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public final String m25362p(long j10) throws Throwable {
        C19948a.e eVarM26429h;
        C19948a.e eVar = null;
        try {
            if (this.lruCache != null) {
                try {
                    String strValueOf = String.valueOf(j10);
                    String str = this.memoryCache.get(strValueOf);
                    if (str != null) {
                        return str;
                    }
                    long j11 = this.writeCount.get();
                    eVarM26429h = this.lruCache.m26429h(strValueOf);
                    if (eVarM26429h != null) {
                        try {
                            String strM26443a = eVarM26429h.m26443a();
                            m25369w(j11, strValueOf, strM26443a);
                            try {
                                eVarM26429h.close();
                            } catch (Exception unused) {
                            }
                            return strM26443a;
                        } catch (IOException unused2) {
                        } catch (Throwable th2) {
                            th = th2;
                            eVar = eVarM26429h;
                            if (eVar != null) {
                                try {
                                    eVar.close();
                                } catch (Exception unused3) {
                                }
                            }
                            throw th;
                        }
                    } else if (eVarM26429h != null) {
                        eVarM26429h.close();
                        return null;
                    }
                } catch (IOException unused4) {
                    eVarM26429h = null;
                } catch (Throwable th3) {
                    th = th3;
                }
                if (eVarM26429h != null) {
                    eVarM26429h.close();
                }
            }
        } catch (Exception unused5) {
        }
        return null;
    }

    /* JADX INFO: renamed from: q */
    public final String m25363q(String str) throws IOException {
        C19948a.e eVarM26429h;
        C19948a.e eVar = null;
        if (!TextUtils.isEmpty(str) && this.lruCache != null) {
            String str2 = this.memoryCache.get(str);
            if (str2 != null) {
                return str2;
            }
            long j10 = this.writeCount.get();
            try {
                try {
                    eVarM26429h = this.lruCache.m26429h(str);
                    if (eVarM26429h != null) {
                        try {
                            String strM26443a = eVarM26429h.m26443a();
                            m25369w(j10, str, strM26443a);
                            try {
                                eVarM26429h.close();
                            } catch (Exception unused) {
                            }
                            return strM26443a;
                        } catch (IOException unused2) {
                            if (eVarM26429h != null) {
                                eVarM26429h.close();
                            }
                            return null;
                        } catch (Throwable th2) {
                            th = th2;
                            eVar = eVarM26429h;
                            if (eVar != null) {
                                try {
                                    eVar.close();
                                } catch (Exception unused3) {
                                }
                            }
                            throw th;
                        }
                    }
                    if (eVarM26429h != null) {
                        eVarM26429h.close();
                        return null;
                    }
                } catch (Exception unused4) {
                }
            } catch (IOException unused5) {
                eVarM26429h = null;
            } catch (Throwable th3) {
                th = th3;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: r */
    public final String m25364r(long j10) {
        C19948a.e eVarM26429h = null;
        try {
            eVarM26429h = this.versionCache.m26429h(String.valueOf(j10));
            if (eVarM26429h != null) {
                String strM26443a = eVarM26429h.m26443a();
                eVarM26429h.close();
                return strM26443a;
            }
            if (eVarM26429h == null) {
                return "1";
            }
        } catch (IOException unused) {
            if (eVarM26429h == null) {
                return "1";
            }
        } catch (Throwable th2) {
            if (eVarM26429h != null) {
                eVarM26429h.close();
            }
            throw th2;
        }
        eVarM26429h.close();
        return "1";
    }

    /* JADX INFO: renamed from: s */
    public final void m25365s(long j10) {
        try {
            C19948a.c cVarM26428c = this.versionCache.m26428c(String.valueOf(j10));
            if (cVarM26428c != null) {
                String strM25364r = m25364r(j10);
                cVarM26428c.m26439c(String.valueOf((strM25364r != null ? Integer.valueOf(strM25364r).intValue() : 0) + 1));
                boolean z10 = cVarM26428c.f64549c;
                C19948a c19948a = C19948a.this;
                if (!z10) {
                    C19948a.m26423a(c19948a, cVarM26428c, true);
                } else {
                    C19948a.m26423a(c19948a, cVarM26428c, false);
                    c19948a.m26435o(cVarM26428c.f64547a.f64552a);
                }
            }
        } catch (IOException unused) {
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m25366t() {
        if (this.lruCache == null) {
            new Thread(new a()).start();
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m25367u(long j10) {
        C19948a c19948a = this.lruCache;
        if (c19948a == null) {
            return;
        }
        try {
            c19948a.m26435o(String.valueOf(j10));
        } catch (IOException unused) {
        } finally {
            m25361o(String.valueOf(j10));
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m25368v(String str) {
        try {
            this.lruCache.m26435o(str);
        } catch (Exception unused) {
        } finally {
            m25361o(str);
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m25369w(long j10, String str, String str2) {
        if (str2 == null) {
            return;
        }
        synchronized (this.memoryCache) {
            try {
                if (this.writeCount.get() == j10) {
                    this.memoryCache.put(str, str2);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
