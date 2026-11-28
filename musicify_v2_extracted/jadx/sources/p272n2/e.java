package p272n2;

import F.C1114w;
import F.b0;
import G4.L;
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
import p253m2.g;
import p253m2.h;
import p392t2.b;
import p392t2.c;
import p392t2.f;
import p392t2.i;
import p392t2.j;
import p392t2.k;
import p392t2.m;
import p392t2.o;
import p392t2.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f65677a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C1114w<String, Typeface> f65678b;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends L {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public g.c f65679a;
    }

    static {
        p415u5.a.b("TypefaceCompat static init");
        f fVar = new f();
        new ConcurrentHashMap();
        f65677a = fVar;
        f65678b = new C1114w<>(16);
        Trace.endSection();
    }

    public static Typeface a(Context context, m[] mVarArr, int i10) {
        p415u5.a.b("TypefaceCompat.createFromFontInfo");
        try {
            f65677a.getClass();
            Typeface typefaceBuild = null;
            try {
                FontFamily fontFamilyC = f.c(mVarArr, context.getContentResolver());
                if (fontFamilyC != null) {
                    typefaceBuild = new Typeface.CustomFallbackBuilder(fontFamilyC).setStyle(f.b(fontFamilyC, i10).getStyle()).build();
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
    public static Typeface b(Context context, m2.e.a aVar, Resources resources, int i10, String str, int i11, int i12, g.c cVar, boolean z10) {
        Typeface typefaceCreate;
        Typeface typefaceC;
        Typeface typefaceBuild = null;
        if (aVar instanceof m2.e.d) {
            m2.e.d dVar = (m2.e.d) aVar;
            String str2 = dVar.f65054e;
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
                    new Handler(Looper.getMainLooper()).post(new h(cVar, typefaceCreate));
                }
                return typefaceCreate;
            }
            Object[] objArr = !z10 ? cVar != null : dVar.f65053d != 0;
            int i13 = z10 ? dVar.f65052c : -1;
            Handler handler = new Handler(Looper.getMainLooper());
            a aVar2 = new a();
            aVar2.f65679a = cVar;
            f fVar = dVar.f65051b;
            List listOf = fVar != null ? List.of(dVar.f65050a, fVar) : List.of(dVar.f65050a);
            o oVar = new o(handler);
            c cVar2 = new c(aVar2, oVar);
            if (objArr != true) {
                String strA = k.a(i12, listOf);
                typefaceC = k.f75850a.c(strA);
                if (typefaceC != null) {
                    oVar.execute(new p392t2.a(aVar2, typefaceC));
                    typefaceBuild = typefaceC;
                } else {
                    p392t2.h hVar = new p392t2.h(cVar2);
                    synchronized (k.f75852c) {
                        try {
                            b0<String, ArrayList<p448w2.a<k.a>>> b0Var = k.f75853d;
                            ArrayList<p448w2.a<k.a>> arrayList = b0Var.get(strA);
                            if (arrayList != null) {
                                arrayList.add(hVar);
                            } else {
                                ArrayList<p448w2.a<k.a>> arrayList2 = new ArrayList<>();
                                arrayList2.add(hVar);
                                b0Var.put(strA, arrayList2);
                                i iVar = new i(i12, context, strA, listOf);
                                ThreadPoolExecutor threadPoolExecutor = k.f75851b;
                                j jVar = new j(strA);
                                Handler handler2 = Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
                                p pVar = new p();
                                pVar.f75865a = iVar;
                                pVar.f75866b = jVar;
                                pVar.f75867c = handler2;
                                threadPoolExecutor.execute(pVar);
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
                f fVar2 = (f) listOf.get(0);
                C1114w<String, Typeface> c1114w = k.f75850a;
                String strA2 = k.a(i12, List.of(fVar2));
                typefaceC = k.f75850a.c(strA2);
                if (typefaceC != null) {
                    oVar.execute(new p392t2.a(aVar2, typefaceC));
                    typefaceBuild = typefaceC;
                } else if (i13 == -1) {
                    k.a aVarB = k.b(i12, context, strA2, List.of(fVar2));
                    cVar2.a(aVarB);
                    typefaceBuild = aVarB.f75854a;
                } else {
                    try {
                        try {
                            try {
                                try {
                                    k.a aVar3 = (k.a) k.f75851b.submit(new p392t2.g(strA2, context, fVar2, i12)).get(i13, TimeUnit.MILLISECONDS);
                                    cVar2.a(aVar3);
                                    typefaceBuild = aVar3.f75854a;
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
                        cVar2.f75829b.execute(new b(cVar2.f75828a, -3));
                    }
                }
            }
        } else {
            m2.e.b bVar = (m2.e.b) aVar;
            f65677a.getClass();
            try {
                FontFamily.Builder builder = null;
                for (m2.e.c cVar3 : bVar.f65044a) {
                    try {
                        Font fontBuild = new Font.Builder(resources, cVar3.f65049e).setWeight(cVar3.f65045a).setSlant(cVar3.f65046b ? 1 : 0).setTtcIndex(cVar3.f65048d).setFontVariationSettings(cVar3.f65047c).build();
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
                    typefaceBuild = new Typeface.CustomFallbackBuilder(fontFamilyBuild).setStyle(f.b(fontFamilyBuild, i12).getStyle()).build();
                }
            } catch (Exception unused4) {
            }
            if (cVar != null) {
                if (typefaceBuild != null) {
                    new Handler(Looper.getMainLooper()).post(new h(cVar, typefaceBuild));
                } else {
                    cVar.a(-3);
                }
            }
        }
        if (typefaceBuild != null) {
            f65678b.d(d(resources, i10, str, i11, i12), typefaceBuild);
        }
        return typefaceBuild;
    }

    public static Typeface c(Resources resources, int i10, String str, int i11, int i12) {
        Typeface typefaceBuild;
        f65677a.getClass();
        try {
            Font fontBuild = new Font.Builder(resources, i10).build();
            typefaceBuild = new Typeface.CustomFallbackBuilder(new FontFamily.Builder(fontBuild).build()).setStyle(fontBuild.getStyle()).build();
        } catch (Exception unused) {
            typefaceBuild = null;
        }
        if (typefaceBuild != null) {
            f65678b.d(d(resources, i10, str, i11, i12), typefaceBuild);
        }
        return typefaceBuild;
    }

    public static String d(Resources resources, int i10, String str, int i11, int i12) {
        return resources.getResourcePackageName(i10) + '-' + str + '-' + i11 + '-' + i10 + '-' + i12;
    }
}
