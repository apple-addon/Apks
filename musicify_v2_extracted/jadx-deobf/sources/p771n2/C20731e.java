package p771n2;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p108F.C1202b0;
import p108F.C1228w;
import p134G4.C1516L;
import p758m2.C20563e;
import p758m2.C20565g;
import p758m2.RunnableC20566h;
import p875t2.C23250c;
import p875t2.C23253f;
import p875t2.C23255h;
import p875t2.C23257j;
import p875t2.C23258k;
import p875t2.C23260m;
import p875t2.CallableC23254g;
import p875t2.CallableC23256i;
import p875t2.ExecutorC23262o;
import p875t2.RunnableC23248a;
import p875t2.RunnableC23249b;
import p875t2.RunnableC23263p;
import p892u5.C23421a;
import p922w2.InterfaceC24286a;

/* JADX INFO: renamed from: n2.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20731e {

    /* JADX INFO: renamed from: a */
    public static final C20732f f67333a;

    /* JADX INFO: renamed from: b */
    public static final C1228w<String, Typeface> f67334b;

    /* JADX INFO: renamed from: n2.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends C1516L {

        /* JADX INFO: renamed from: a */
        public C20565g.c f67335a;
    }

    static {
        C23421a.m29714b("TypefaceCompat static init");
        C20732f c20732f = new C20732f();
        new ConcurrentHashMap();
        f67333a = c20732f;
        f67334b = new C1228w<>(16);
        Trace.endSection();
    }

    /* JADX INFO: renamed from: a */
    public static Typeface m27302a(Context context, C23260m[] c23260mArr, int i10) {
        C23421a.m29714b("TypefaceCompat.createFromFontInfo");
        try {
            f67333a.getClass();
            Typeface typefaceBuild = null;
            try {
                FontFamily fontFamilyM27307c = C20732f.m27307c(c23260mArr, context.getContentResolver());
                if (fontFamilyM27307c != null) {
                    typefaceBuild = new Typeface.CustomFallbackBuilder(fontFamilyM27307c).setStyle(C20732f.m27306b(fontFamilyM27307c, i10).getStyle()).build();
                }
            } catch (Exception unused) {
            }
            return typefaceBuild;
        } finally {
            Trace.endSection();
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public static Typeface m27303b(Context context, C20563e.a aVar, Resources resources, int i10, String str, int i11, int i12, C20565g.c cVar, boolean z10) {
        Typeface typefaceCreate;
        Typeface typefaceM2135c;
        Typeface typefaceBuild = null;
        if (aVar instanceof C20563e.d) {
            C20563e.d dVar = (C20563e.d) aVar;
            String str2 = dVar.f66705e;
            if (str2 == null || str2.isEmpty()) {
                typefaceCreate = null;
            } else {
                typefaceCreate = Typeface.create(str2, 0);
                Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
                if (typefaceCreate == null || typefaceCreate.equals(typefaceCreate2)) {
                    typefaceCreate = null;
                }
            }
            if (typefaceCreate != null) {
                if (cVar != null) {
                    new Handler(Looper.getMainLooper()).post(new RunnableC20566h(cVar, typefaceCreate));
                }
                return typefaceCreate;
            }
            Object[] objArr = !z10 ? cVar != null : dVar.f66704d != 0;
            int i13 = z10 ? dVar.f66703c : -1;
            Handler handler = new Handler(Looper.getMainLooper());
            a aVar2 = new a();
            aVar2.f67335a = cVar;
            C23253f c23253f = dVar.f66702b;
            List listOf = c23253f != null ? List.of(dVar.f66701a, c23253f) : List.of(dVar.f66701a);
            ExecutorC23262o executorC23262o = new ExecutorC23262o(handler);
            C23250c c23250c = new C23250c(aVar2, executorC23262o);
            if (objArr != true) {
                String strM29553a = C23258k.m29553a(i12, listOf);
                typefaceM2135c = C23258k.f77587a.m2135c(strM29553a);
                if (typefaceM2135c != null) {
                    executorC23262o.execute(new RunnableC23248a(aVar2, typefaceM2135c));
                    typefaceBuild = typefaceM2135c;
                } else {
                    C23255h c23255h = new C23255h(c23250c);
                    synchronized (C23258k.f77589c) {
                        try {
                            C1202b0<String, ArrayList<InterfaceC24286a<C23258k.a>>> c1202b0 = C23258k.f77590d;
                            ArrayList<InterfaceC24286a<C23258k.a>> arrayList = c1202b0.get(strM29553a);
                            if (arrayList != null) {
                                arrayList.add(c23255h);
                            } else {
                                ArrayList<InterfaceC24286a<C23258k.a>> arrayList2 = new ArrayList<>();
                                arrayList2.add(c23255h);
                                c1202b0.put(strM29553a, arrayList2);
                                CallableC23256i callableC23256i = new CallableC23256i(i12, context, strM29553a, listOf);
                                ThreadPoolExecutor threadPoolExecutor = C23258k.f77588b;
                                C23257j c23257j = new C23257j(strM29553a);
                                Handler handler2 = Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
                                RunnableC23263p runnableC23263p = new RunnableC23263p();
                                runnableC23263p.f77602a = callableC23256i;
                                runnableC23263p.f77603b = c23257j;
                                runnableC23263p.f77604c = handler2;
                                threadPoolExecutor.execute(runnableC23263p);
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
            } else {
                if (listOf.size() > 1) {
                    throw new IllegalArgumentException("Fallbacks with blocking fetches are not supported for performance reasons");
                }
                C23253f c23253f2 = (C23253f) listOf.get(0);
                C1228w<String, Typeface> c1228w = C23258k.f77587a;
                String strM29553a2 = C23258k.m29553a(i12, List.of(c23253f2));
                typefaceM2135c = C23258k.f77587a.m2135c(strM29553a2);
                if (typefaceM2135c != null) {
                    executorC23262o.execute(new RunnableC23248a(aVar2, typefaceM2135c));
                    typefaceBuild = typefaceM2135c;
                } else if (i13 == -1) {
                    C23258k.a aVarM29554b = C23258k.m29554b(i12, context, strM29553a2, List.of(c23253f2));
                    c23250c.m29549a(aVarM29554b);
                    typefaceBuild = aVarM29554b.f77591a;
                } else {
                    try {
                        try {
                            try {
                                try {
                                    C23258k.a aVar3 = (C23258k.a) C23258k.f77588b.submit(new CallableC23254g(strM29553a2, context, c23253f2, i12)).get(i13, TimeUnit.MILLISECONDS);
                                    c23250c.m29549a(aVar3);
                                    typefaceBuild = aVar3.f77591a;
                                } catch (TimeoutException unused) {
                                    throw new InterruptedException("timeout");
                                }
                            } catch (ExecutionException e10) {
                                throw new RuntimeException(e10);
                            }
                        } catch (InterruptedException e11) {
                            throw e11;
                        }
                    } catch (InterruptedException unused2) {
                        c23250c.f77566b.execute(new RunnableC23249b(c23250c.f77565a, -3));
                    }
                }
            }
        } else {
            C20563e.b bVar = (C20563e.b) aVar;
            f67333a.getClass();
            try {
                FontFamily.Builder builder = null;
                for (C20563e.c cVar2 : bVar.f66695a) {
                    try {
                        Font fontBuild = new Font.Builder(resources, cVar2.f66700e).setWeight(cVar2.f66696a).setSlant(cVar2.f66697b ? 1 : 0).setTtcIndex(cVar2.f66699d).setFontVariationSettings(cVar2.f66698c).build();
                        if (builder == null) {
                            builder = new FontFamily.Builder(fontBuild);
                        } else {
                            builder.addFont(fontBuild);
                        }
                    } catch (IOException unused3) {
                    }
                }
                if (builder != null) {
                    FontFamily fontFamilyBuild = builder.build();
                    typefaceBuild = new Typeface.CustomFallbackBuilder(fontFamilyBuild).setStyle(C20732f.m27306b(fontFamilyBuild, i12).getStyle()).build();
                }
            } catch (Exception unused4) {
            }
            if (cVar != null) {
                if (typefaceBuild != null) {
                    new Handler(Looper.getMainLooper()).post(new RunnableC20566h(cVar, typefaceBuild));
                } else {
                    cVar.m27114a(-3);
                }
            }
        }
        if (typefaceBuild != null) {
            f67334b.m2136d(m27305d(resources, i10, str, i11, i12), typefaceBuild);
        }
        return typefaceBuild;
    }

    /* JADX INFO: renamed from: c */
    public static Typeface m27304c(Resources resources, int i10, String str, int i11, int i12) {
        Typeface typefaceBuild;
        f67333a.getClass();
        try {
            Font fontBuild = new Font.Builder(resources, i10).build();
            typefaceBuild = new Typeface.CustomFallbackBuilder(new FontFamily.Builder(fontBuild).build()).setStyle(fontBuild.getStyle()).build();
        } catch (Exception unused) {
            typefaceBuild = null;
        }
        if (typefaceBuild != null) {
            f67334b.m2136d(m27305d(resources, i10, str, i11, i12), typefaceBuild);
        }
        return typefaceBuild;
    }

    /* JADX INFO: renamed from: d */
    public static String m27305d(Resources resources, int i10, String str, int i11, int i12) {
        return resources.getResourcePackageName(i10) + '-' + str + '-' + i11 + '-' + i10 + '-' + i12;
    }
}
