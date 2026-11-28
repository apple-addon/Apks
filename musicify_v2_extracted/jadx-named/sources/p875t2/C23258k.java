package p875t2;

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
import p108F.C1202b0;
import p108F.C1228w;
import p771n2.C20731e;
import p771n2.C20732f;
import p892u5.C23421a;
import p922w2.InterfaceC24286a;

/* JADX INFO: renamed from: t2.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23258k {

    /* JADX INFO: renamed from: a */
    public static final C1228w<String, Typeface> f77587a = new C1228w<>(16);

    /* JADX INFO: renamed from: b */
    public static final ThreadPoolExecutor f77588b;

    /* JADX INFO: renamed from: c */
    public static final Object f77589c;

    /* JADX INFO: renamed from: d */
    public static final C1202b0<String, ArrayList<InterfaceC24286a<a>>> f77590d;

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 10000, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new ThreadFactoryC23261n());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        f77588b = threadPoolExecutor;
        f77589c = new Object();
        f77590d = new C1202b0<>();
    }

    /* JADX INFO: renamed from: a */
    public static String m29553a(int i10, List list) {
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < list.size(); i11++) {
            sb2.append(((C23253f) list.get(i11)).f77576e);
            sb2.append("-");
            sb2.append(i10);
            if (i11 < list.size() - 1) {
                sb2.append(";");
            }
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: b */
    public static a m29554b(int i10, Context context, String str, List list) {
        int i11;
        Typeface typefaceM27302a;
        C23421a.m29714b("getFontSync");
        C1228w<String, Typeface> c1228w = f77587a;
        try {
            Typeface typefaceM2135c = c1228w.m2135c(str);
            if (typefaceM2135c != null) {
                a aVar = new a(typefaceM2135c);
                Trace.endSection();
                return aVar;
            }
            try {
                C23259l c23259lM29550a = C23252e.m29550a(context, list);
                int i12 = c23259lM29550a.f77593a;
                List<C23260m[]> list2 = c23259lM29550a.f77594b;
                if (i12 == 0) {
                    C23260m[] c23260mArr = list2.get(0);
                    if (c23260mArr == null || c23260mArr.length == 0) {
                        i11 = 1;
                    } else {
                        int length = c23260mArr.length;
                        int i13 = 0;
                        while (true) {
                            if (i13 >= length) {
                                i11 = 0;
                                break;
                            }
                            int i14 = c23260mArr[i13].f77599e;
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
                    C20732f c20732f = C20731e.f67333a;
                    C23421a.m29714b("TypefaceCompat.createFromFontInfoWithFallback");
                    try {
                        typefaceM27302a = C20731e.f67333a.m27309a(context, list2, i10);
                        Trace.endSection();
                    } catch (Throwable th2) {
                        Trace.endSection();
                        throw th2;
                    }
                } else {
                    typefaceM27302a = C20731e.m27302a(context, list2.get(0), i10);
                }
                if (typefaceM27302a == null) {
                    a aVar3 = new a(-3);
                    Trace.endSection();
                    return aVar3;
                }
                c1228w.m2136d(str, typefaceM27302a);
                a aVar4 = new a(typefaceM27302a);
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

    /* JADX INFO: renamed from: t2.k$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final Typeface f77591a;

        /* JADX INFO: renamed from: b */
        public final int f77592b;

        public a(int i10) {
            this.f77591a = null;
            this.f77592b = i10;
        }

        @SuppressLint({"WrongConstant"})
        public a(Typeface typeface) {
            this.f77591a = typeface;
            this.f77592b = 0;
        }
    }
}
