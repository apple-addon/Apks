package p179i7;

import F.AbstractC1097e;
import F.C1093a;
import Ic.f;
import Ic.m;
import J3.C1366x;
import Kc.q;
import P0.o;
import Rc.k;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import android.view.View;
import android.widget.ImageView;
import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.C;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.apple.android.music.utils.C4158k0;
import com.apple.android.music.utils.C4173s0;
import com.apple.android.music.utils.K;
import com.apple.android.music.utils.f1;
import com.bumptech.glide.l;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p015ad.g;
import p015ad.h;
import p037bd.i;
import p103ed.b;
import p202ja.C5143u0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static h f59694e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static int[] f59696g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f59697h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicReference<f> f59690a = new AtomicReference<>(new p081dd.d(0));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Pattern f59691b = Pattern.compile("([0-9]+x[0-9]+)");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Pattern f59692c = Pattern.compile("([0-9]+x[0-9]+)+[a-z][a-z]");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Pattern[] f59693d = {Pattern.compile("cover[0-9]+x[0-9]+\\.jpeg"), Pattern.compile("600x600bb-85\\.jpg"), Pattern.compile("600x600sr\\.jpg")};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f59695f = 10000;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements g<Bitmap> {
        @Override // p015ad.g
        public final void c(Object obj, Object obj2, Ic.a aVar, boolean z10) {
            AtomicReference<f> atomicReference = e.f59690a;
            Objects.toString(obj2);
        }

        @Override // p015ad.g
        public final void j(q qVar, Object obj, i iVar) {
            AtomicReference<f> atomicReference = e.f59690a;
            Objects.toString(obj);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements k.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f59698a = true;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p037bd.h f59699b;

        public b(p037bd.h hVar) {
            this.f59699b = hVar;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d<R> implements g<R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f59710a;

        @Override // p015ad.g
        public final void c(Object obj, Object obj2, Ic.a aVar, boolean z10) {
            AtomicReference<f> atomicReference = e.f59690a;
            Objects.toString(obj2);
        }

        @Override // p015ad.g
        public final void j(q qVar, Object obj, i iVar) {
            AtomicReference<f> atomicReference = e.f59690a;
            Objects.toString(obj);
            if (this.f59710a != null) {
                p144gc.d dVarD = p144gc.d.d();
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                Context contextA = AppleMusicApplication.a.a();
                dVarD.getClass();
                if (p144gc.d.c(contextA)) {
                    j.INSTANCE.v(this.f59710a);
                }
            }
        }
    }

    static {
        new Handler();
        f59697h = new a();
    }

    public static String a(String str) {
        return b(str, false).replace("{w}", String.valueOf(K.SMALLEST_WIDTH_TABLET)).replace("{h}", String.valueOf(K.SMALLEST_WIDTH_TABLET));
    }

    public static String b(String str, boolean z10) {
        if (str == null) {
            return null;
        }
        int iLastIndexOf = str.lastIndexOf(47);
        if (iLastIndexOf == -1) {
            return str;
        }
        String strSubstring = str.substring(iLastIndexOf, str.length());
        if (z10) {
            Matcher matcher = f59692c.matcher(strSubstring);
            if (!matcher.find()) {
                return str;
            }
            return str.substring(0, iLastIndexOf) + matcher.replaceFirst("{w}x{h}{c}");
        }
        Matcher matcher2 = f59691b.matcher(strSubstring);
        if (!matcher2.find()) {
            return str;
        }
        return str.substring(0, iLastIndexOf) + matcher2.replaceFirst("{w}x{h}");
    }

    public static l c(c cVar) {
        View view = cVar.f59706g;
        if (view != null) {
            return com.bumptech.glide.c.e(view);
        }
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        Context contextA = AppleMusicApplication.a.a();
        return com.bumptech.glide.c.b(contextA).c(contextA);
    }

    public static void d(View view, p037bd.h hVar) {
        b bVar = new b(hVar);
        Object tag = view.getTag(R.id.view_resize_watcher);
        if (tag instanceof k) {
            k kVar = (k) tag;
            kVar.f59720b = bVar;
            kVar.b();
            return;
        }
        k kVar2 = new k();
        kVar2.f59721c = -1;
        kVar2.f59722d = -1;
        kVar2.f59723e = false;
        kVar2.f59719a = new WeakReference<>(view);
        kVar2.f59720b = bVar;
        view.addOnAttachStateChangeListener(kVar2);
        kVar2.b();
        view.setTag(R.id.view_resize_watcher, kVar2);
    }

    public static boolean e(String str) {
        if (str == null) {
            return false;
        }
        int iIndexOf = str.indexOf(63);
        if (iIndexOf >= 0) {
            str = str.substring(0, iIndexOf);
        }
        int iLastIndexOf = str.lastIndexOf(47);
        if (iLastIndexOf == -1) {
            return false;
        }
        String strSubstring = str.substring(iLastIndexOf);
        for (Pattern pattern : f59693d) {
            if (pattern.matcher(strSubstring).find()) {
                return false;
            }
        }
        return strSubstring.contains("{w}x{h}") || p179i7.a.f59679b.matcher(strSubstring).find();
    }

    public static void f(final c cVar) {
        if (cVar.f59708i) {
            o.h(cVar.f59706g, "View shouldn't be null");
            if (cVar.f59700a != null) {
                d(cVar.f59706g, new p037bd.h() { // from class: i7.d
                    @Override // p037bd.h
                    public final void c(int i10, int i11) {
                        e.c cVar2 = cVar;
                        h hVarD = cVar2.f59703d;
                        if (hVarD != null) {
                            b bVar = hVarD.f29006y;
                            ArrayList arrayList = new ArrayList();
                            Iterator it = ((C1093a.e) bVar.values()).iterator();
                            while (true) {
                                AbstractC1097e abstractC1097e = (AbstractC1097e) it;
                                if (!abstractC1097e.hasNext()) {
                                    break;
                                }
                                m mVar = (m) abstractC1097e.next();
                                if (mVar instanceof C4158k0) {
                                    arrayList.add(new C4158k0(f1.f()));
                                    break;
                                } else if (mVar instanceof C4173s0) {
                                    arrayList.add(new C4173s0(f1.f()));
                                    break;
                                } else if (mVar instanceof k) {
                                    arrayList.add(new k());
                                }
                            }
                            View view = cVar2.f59706g;
                            int width = view.getWidth();
                            int height = view.getHeight();
                            c cVar3 = new c();
                            cVar3.f59688c = height;
                            cVar3.f59687b = width;
                            arrayList.add(cVar3);
                            hVarD = cVar2.f59703d.D(new Ic.g(arrayList));
                        }
                        cVar2.f59701b = i10;
                        cVar2.f59702c = i11;
                        cVar2.f59703d = hVarD;
                        e.h(cVar2);
                    }
                });
                return;
            } else {
                cVar.f59707h = null;
                g(cVar);
                return;
            }
        }
        h hVarC = cVar.f59703d;
        if (hVarC == null) {
            hVarC = new h().c();
        }
        cVar.f59703d = hVarC.t(cVar.f59701b, cVar.f59702c);
        if (cVar.f59706g == null) {
            h(cVar);
        } else if (cVar.f59700a != null) {
            h(cVar);
        } else {
            cVar.f59707h = null;
            g(cVar);
        }
    }

    public static void g(c cVar) {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        Object objA = AppleMusicApplication.a.a();
        View view = cVar.f59706g;
        if (view != null) {
            objA = view.getContext();
        }
        if ((objA instanceof C) && ((C) objA).getLifecycle().b() == AbstractC2922u.b.DESTROYED) {
            return;
        }
        h hVar = cVar.f59703d;
        if (hVar == null) {
            hVar = f59694e;
        }
        h hVarC = hVar.C(f59695f);
        Objects.toString(cVar.f59707h);
        i iVar = cVar.f59705f;
        Objects.toString(iVar != null ? iVar : cVar.f59706g);
        com.bumptech.glide.k kVarI = c(cVar).j().k(Ic.b.PREFER_ARGB_8888).S(cVar.f59707h).a(hVarC).I(f59697h);
        d dVar = new d();
        dVar.f59710a = null;
        dVar.f59710a = cVar.f59709j;
        com.bumptech.glide.k kVarI2 = kVarI.I(dVar);
        if (kVarI2 != null) {
            if (iVar == null) {
                kVarI2.N(i(cVar)).O((ImageView) cVar.f59706g);
            } else {
                com.bumptech.glide.k kVarN = kVarI2.N(i(cVar));
                kVarN.P(iVar, null, kVarN, p103ed.e.f57228a);
            }
        }
    }

    public static void h(c cVar) {
        o.f("Dimensions are not valid.", cVar.f59701b > 0 && cVar.f59702c > 0);
        if (p179i7.a.k(cVar.f59700a)) {
            cVar.f59707h = h.a(cVar.f59701b, cVar.f59702c, cVar.f59700a);
            g(cVar);
            return;
        }
        if (!e(cVar.f59700a)) {
            cVar.f59707h = cVar.f59700a;
            g(cVar);
            return;
        }
        Uri uri = Uri.parse(cVar.f59700a);
        String scheme = uri.getScheme();
        if (scheme != null && scheme.equals(GetTracksResponseConstants.RESPONSE_KEY_CONTENT)) {
            cVar.f59707h = cVar.f59700a;
            g(cVar);
            return;
        }
        if (scheme != null && scheme.equals("file")) {
            cVar.f59707h = Uri.parse(cVar.f59700a);
            g(cVar);
            return;
        }
        float f10 = cVar.f59702c;
        int i10 = cVar.f59701b;
        float f11 = f10 / i10;
        int i11 = i10 % 50;
        if (i11 != 0) {
            i10 += 50 - i11;
        }
        int i12 = (int) (i10 * f11);
        List<String> pathSegments = uri.getPathSegments();
        if (!pathSegments.isEmpty()) {
            String str = (String) C1366x.b(1, pathSegments);
            if (str.startsWith("0x0")) {
                cVar.f59700a = cVar.f59700a.replace(str, str.replace("0x0", "{w}x{h}"));
            }
        }
        String strK = k(cVar.f59700a, cVar.f59704e, i10, i12);
        cVar.f59701b = i10;
        cVar.f59702c = i12;
        cVar.f59707h = strK;
        g(cVar);
    }

    public static com.bumptech.glide.k<Bitmap> i(c cVar) {
        Object obj = cVar.f59707h;
        if (!(obj instanceof V8.d)) {
            return c(cVar).j().k(Ic.b.PREFER_ARGB_8888).S(cVar.f59707h);
        }
        ((V8.d) obj).getClass();
        if (C5143u0.h()) {
            throw null;
        }
        return c(cVar).j().k(Ic.b.PREFER_ARGB_8888).T(null);
    }

    public static String j(String str, p199j7.a aVar) {
        if (str == null || aVar == null) {
            return str;
        }
        if (str.contains("{c}")) {
            return str.replace("{c}", aVar.a());
        }
        int iLastIndexOf = str.lastIndexOf(".jpg");
        if (iLastIndexOf == -1 || iLastIndexOf != str.length() - 4) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        String strD = A.c.d(aVar.a(), ".jpg");
        sb2.append(str.substring(0, iLastIndexOf - 2));
        sb2.append(strD);
        return sb2.toString();
    }

    public static String k(String str, p199j7.a aVar, int i10, int i11) {
        if (str == null) {
            return str;
        }
        if (aVar == null) {
            aVar = p199j7.a.SQUARE_CENTER_CROP;
        }
        float f10 = i10;
        return str.replace("{f}", "jpg").replace("{w}", String.valueOf(i10)).replace("{h}", String.valueOf((int) ((i11 / f10) * f10))).replace("{c}", aVar.a());
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f59700a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f59701b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f59702c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public h f59703d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public p199j7.a f59704e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final i<Bitmap> f59705f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public View f59706g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public Object f59707h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final boolean f59708i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public String f59709j;

        public c(String str, int i10, int i11, p037bd.g gVar) {
            this.f59700a = str;
            this.f59701b = i10;
            this.f59702c = i11;
            this.f59705f = gVar;
        }

        public c(String str, View view, i<Bitmap> iVar) {
            this.f59700a = str;
            this.f59706g = view;
            this.f59708i = true;
            this.f59705f = iVar;
        }
    }
}
