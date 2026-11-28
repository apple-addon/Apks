package p179i7;

import android.os.Build;
import android.text.TextUtils;
import android.util.LruCache;
import com.apple.android.music.AppleMusicApplication;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public enum j {
    INSTANCE;

    private static final int MEMORY_CACHE_MAX_ENTRIES = 2000;
    private static final String TAG = j.class.getSimpleName();
    private static final String imageDir = "imageUrlCache";
    private static final String versionDir = "versionCache";
    private p230kh.a lruCache;
    private p230kh.a versionCache;
    private final LruCache<String, String> memoryCache = new LruCache<>(2000);
    private final AtomicLong writeCount = new AtomicLong();

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            j jVar = j.this;
            try {
                jVar.getClass();
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                File file = new File(AppleMusicApplication.a.a().getCacheDir(), j.imageDir);
                int i10 = Build.VERSION.SDK_INT;
                jVar.lruCache = p230kh.a.j(i10, file);
                jVar.versionCache = p230kh.a.j(i10, new File(AppleMusicApplication.a.a().getCacheDir(), j.versionDir));
            } catch (IOException unused) {
                j jVar2 = j.INSTANCE;
            }
        }
    }

    public final void g(String str, String str2) throws IOException {
        p230kh.a aVar = this.lruCache;
        if (aVar == null) {
            return;
        }
        try {
            kh.a.c cVarC = aVar.c(str);
            if (cVarC != null) {
                cVarC.c(str2);
                boolean z10 = cVarC.f62931c;
                p230kh.a aVar2 = p230kh.a.this;
                if (z10) {
                    p230kh.a.a(aVar2, cVarC, false);
                    aVar2.o(cVarC.f62929a.f62934a);
                } else {
                    p230kh.a.a(aVar2, cVarC, true);
                }
            }
        } finally {
            o(str);
        }
    }

    public final void n(String str, String str2) {
        p230kh.a aVar = this.lruCache;
        if (aVar == null) {
            return;
        }
        try {
            aVar.o(str);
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

    public final void o(String str) {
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

    public final String p(long j10) throws Throwable {
        kh.a.e eVarH;
        kh.a.e eVar = null;
        try {
            if (this.lruCache != null) {
                try {
                    String strValueOf = String.valueOf(j10);
                    String str = this.memoryCache.get(strValueOf);
                    if (str != null) {
                        return str;
                    }
                    long j11 = this.writeCount.get();
                    eVarH = this.lruCache.h(strValueOf);
                    if (eVarH != null) {
                        try {
                            String strA = eVarH.a();
                            w(j11, strValueOf, strA);
                            try {
                                eVarH.close();
                            } catch (Exception unused) {
                            }
                            return strA;
                        } catch (IOException unused2) {
                        } catch (Throwable th2) {
                            th = th2;
                            eVar = eVarH;
                            if (eVar != null) {
                                try {
                                    eVar.close();
                                } catch (Exception unused3) {
                                }
                            }
                            throw th;
                        }
                    } else if (eVarH != null) {
                        eVarH.close();
                        return null;
                    }
                } catch (IOException unused4) {
                    eVarH = null;
                } catch (Throwable th3) {
                    th = th3;
                }
                if (eVarH != null) {
                    eVarH.close();
                }
            }
        } catch (Exception unused5) {
        }
        return null;
    }

    public final String q(String str) throws IOException {
        kh.a.e eVarH;
        kh.a.e eVar = null;
        if (!TextUtils.isEmpty(str) && this.lruCache != null) {
            String str2 = this.memoryCache.get(str);
            if (str2 != null) {
                return str2;
            }
            long j10 = this.writeCount.get();
            try {
                try {
                    eVarH = this.lruCache.h(str);
                    if (eVarH != null) {
                        try {
                            String strA = eVarH.a();
                            w(j10, str, strA);
                            try {
                                eVarH.close();
                            } catch (Exception unused) {
                            }
                            return strA;
                        } catch (IOException unused2) {
                            if (eVarH != null) {
                                eVarH.close();
                            }
                            return null;
                        } catch (Throwable th2) {
                            th = th2;
                            eVar = eVarH;
                            if (eVar != null) {
                                try {
                                    eVar.close();
                                } catch (Exception unused3) {
                                }
                            }
                            throw th;
                        }
                    }
                    if (eVarH != null) {
                        eVarH.close();
                        return null;
                    }
                } catch (Exception unused4) {
                }
            } catch (IOException unused5) {
                eVarH = null;
            } catch (Throwable th3) {
                th = th3;
            }
        }
        return null;
    }

    public final String r(long j10) {
        kh.a.e eVarH = null;
        try {
            eVarH = this.versionCache.h(String.valueOf(j10));
            if (eVarH != null) {
                String strA = eVarH.a();
                eVarH.close();
                return strA;
            }
            if (eVarH == null) {
                return "1";
            }
        } catch (IOException unused) {
            if (eVarH == null) {
                return "1";
            }
        } catch (Throwable th2) {
            if (eVarH != null) {
                eVarH.close();
            }
            throw th2;
        }
        eVarH.close();
        return "1";
    }

    public final void s(long j10) {
        try {
            kh.a.c cVarC = this.versionCache.c(String.valueOf(j10));
            if (cVarC != null) {
                String strR = r(j10);
                cVarC.c(String.valueOf((strR != null ? Integer.valueOf(strR).intValue() : 0) + 1));
                boolean z10 = cVarC.f62931c;
                p230kh.a aVar = p230kh.a.this;
                if (!z10) {
                    p230kh.a.a(aVar, cVarC, true);
                } else {
                    p230kh.a.a(aVar, cVarC, false);
                    aVar.o(cVarC.f62929a.f62934a);
                }
            }
        } catch (IOException unused) {
        }
    }

    public final void t() {
        if (this.lruCache == null) {
            new Thread(new a()).start();
        }
    }

    public final void u(long j10) {
        p230kh.a aVar = this.lruCache;
        if (aVar == null) {
            return;
        }
        try {
            aVar.o(String.valueOf(j10));
        } catch (IOException unused) {
        } finally {
            o(String.valueOf(j10));
        }
    }

    public final void v(String str) {
        try {
            this.lruCache.o(str);
        } catch (Exception unused) {
        } finally {
            o(str);
        }
    }

    public final void w(long j10, String str, String str2) {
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
