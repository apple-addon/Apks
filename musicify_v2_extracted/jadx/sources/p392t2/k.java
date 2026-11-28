package p392t2;

import F.C1114w;
import F.b0;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.os.Trace;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p272n2.e;
import p272n2.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1114w<String, Typeface> f75850a = new C1114w<>(16);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ThreadPoolExecutor f75851b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f75852c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b0<String, ArrayList<p448w2.a<a>>> f75853d;

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 10000, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new n());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        f75851b = threadPoolExecutor;
        f75852c = new Object();
        f75853d = new b0<>();
    }

    public static String a(int i10, List list) {
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < list.size(); i11++) {
            sb2.append(((f) list.get(i11)).f75839e);
            sb2.append("-");
            sb2.append(i10);
            if (i11 < list.size() - 1) {
                sb2.append(";");
            }
        }
        return sb2.toString();
    }

    public static a b(int i10, Context context, String str, List list) {
        int i11;
        Typeface typefaceA;
        p415u5.a.b("getFontSync");
        C1114w<String, Typeface> c1114w = f75850a;
        try {
            Typeface typefaceC = c1114w.c(str);
            if (typefaceC != null) {
                a aVar = new a(typefaceC);
                Trace.endSection();
                return aVar;
            }
            try {
                l lVarA = e.a(context, list);
                int i12 = lVarA.f75856a;
                List<m[]> list2 = lVarA.f75857b;
                if (i12 == 0) {
                    m[] mVarArr = list2.get(0);
                    if (mVarArr == null || mVarArr.length == 0) {
                        i11 = 1;
                    } else {
                        int length = mVarArr.length;
                        int i13 = 0;
                        while (true) {
                            if (i13 >= length) {
                                i11 = 0;
                                break;
                            }
                            int i14 = mVarArr[i13].f75862e;
                            if (i14 != 0) {
                                if (i14 >= 0) {
                                    i11 = i14;
                                    break;
                                }
                                i11 = -3;
                                break;
                            }
                            i13++;
                        }
                    }
                } else {
                    if (i12 != 1) {
                        i11 = -3;
                        break;
                    }
                    i11 = -2;
                }
                if (i11 != 0) {
                    a aVar2 = new a(i11);
                    Trace.endSection();
                    return aVar2;
                }
                if (list2.size() > 1) {
                    f fVar = e.f65677a;
                    p415u5.a.b("TypefaceCompat.createFromFontInfoWithFallback");
                    try {
                        typefaceA = e.f65677a.a(context, list2, i10);
                        Trace.endSection();
                    } catch (Throwable th2) {
                        Trace.endSection();
                        throw th2;
                    }
                } else {
                    typefaceA = e.a(context, list2.get(0), i10);
                }
                if (typefaceA == null) {
                    a aVar3 = new a(-3);
                    Trace.endSection();
                    return aVar3;
                }
                c1114w.d(str, typefaceA);
                a aVar4 = new a(typefaceA);
                Trace.endSection();
                return aVar4;
            } catch (PackageManager.NameNotFoundException unused) {
                a aVar5 = new a(-1);
                Trace.endSection();
                return aVar5;
            }
        } catch (Throwable th3) {
            Trace.endSection();
            throw th3;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Typeface f75854a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f75855b;

        public a(int i10) {
            this.f75854a = null;
            this.f75855b = i10;
        }

        @SuppressLint({"WrongConstant"})
        public a(Typeface typeface) {
            this.f75854a = typeface;
            this.f75855b = 0;
        }
    }
}
