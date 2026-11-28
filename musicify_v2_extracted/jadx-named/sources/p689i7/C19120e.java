package p689i7;

import ad.C8488h;
import ad.InterfaceC8487g;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import android.view.View;
import android.widget.ImageView;
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.InterfaceC9131C;
import bd.AbstractC9948g;
import bd.InterfaceC9949h;
import bd.InterfaceC9950i;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.apple.android.music.utils.C15557f1;
import com.apple.android.music.utils.C15570k0;
import com.apple.android.music.utils.C15586s0;
import com.apple.android.music.utils.EnumC15503K;
import com.bumptech.glide.C16277k;
import com.bumptech.glide.ComponentCallbacks2C16267c;
import com.bumptech.glide.ComponentCallbacks2C16278l;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p000A.C0002c;
import p108F.AbstractC1207e;
import p108F.C1199a;
import p183Ic.C2362g;
import p183Ic.EnumC2356a;
import p183Ic.EnumC2357b;
import p183Ic.InterfaceC2361f;
import p183Ic.InterfaceC2368m;
import p195J3.C2533x;
import p225Kc.C3276q;
import p315P0.C4569o;
import p369Rc.C5096k;
import p446V8.C7054d;
import p604dd.C18096d;
import p622ed.C18269b;
import p622ed.C18272e;
import p658gc.C18715d;
import p709j7.EnumC19326a;
import p712ja.C19465u0;

/* JADX INFO: renamed from: i7.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19120e {

    /* JADX INFO: renamed from: e */
    public static C8488h f61262e;

    /* JADX INFO: renamed from: g */
    public static int[] f61264g;

    /* JADX INFO: renamed from: h */
    public static final a f61265h;

    /* JADX INFO: renamed from: a */
    public static final AtomicReference<InterfaceC2361f> f61258a = new AtomicReference<>(new C18096d(0));

    /* JADX INFO: renamed from: b */
    public static final Pattern f61259b = Pattern.compile("([0-9]+x[0-9]+)");

    /* JADX INFO: renamed from: c */
    public static final Pattern f61260c = Pattern.compile("([0-9]+x[0-9]+)+[a-z][a-z]");

    /* JADX INFO: renamed from: d */
    public static final Pattern[] f61261d = {Pattern.compile("cover[0-9]+x[0-9]+\\.jpeg"), Pattern.compile("600x600bb-85\\.jpg"), Pattern.compile("600x600sr\\.jpg")};

    /* JADX INFO: renamed from: f */
    public static final int f61263f = 10000;

    /* JADX INFO: renamed from: i7.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements InterfaceC8487g<Bitmap> {
        @Override // ad.InterfaceC8487g
        /* JADX INFO: renamed from: c */
        public final void mo10997c(Object obj, Object obj2, EnumC2356a enumC2356a, boolean z10) {
            AtomicReference<InterfaceC2361f> atomicReference = C19120e.f61258a;
            Objects.toString(obj2);
        }

        @Override // ad.InterfaceC8487g
        /* JADX INFO: renamed from: j */
        public final void mo11002j(C3276q c3276q, Object obj, InterfaceC9950i interfaceC9950i) {
            AtomicReference<InterfaceC2361f> atomicReference = C19120e.f61258a;
            Objects.toString(obj);
        }
    }

    /* JADX INFO: renamed from: i7.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements ViewTreeObserverOnPreDrawListenerC19126k.a {

        /* JADX INFO: renamed from: a */
        public boolean f61266a = true;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC9949h f61267b;

        public b(InterfaceC9949h interfaceC9949h) {
            this.f61267b = interfaceC9949h;
        }
    }

    /* JADX INFO: renamed from: i7.e$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d<R> implements InterfaceC8487g<R> {

        /* JADX INFO: renamed from: a */
        public String f61278a;

        @Override // ad.InterfaceC8487g
        /* JADX INFO: renamed from: c */
        public final void mo10997c(Object obj, Object obj2, EnumC2356a enumC2356a, boolean z10) {
            AtomicReference<InterfaceC2361f> atomicReference = C19120e.f61258a;
            Objects.toString(obj2);
        }

        @Override // ad.InterfaceC8487g
        /* JADX INFO: renamed from: j */
        public final void mo11002j(C3276q c3276q, Object obj, InterfaceC9950i interfaceC9950i) {
            AtomicReference<InterfaceC2361f> atomicReference = C19120e.f61258a;
            Objects.toString(obj);
            if (this.f61278a != null) {
                C18715d c18715dM24829d = C18715d.m24829d();
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
                c18715dM24829d.getClass();
                if (C18715d.m24828c(contextM15193a)) {
                    EnumC19125j.INSTANCE.m25368v(this.f61278a);
                }
            }
        }
    }

    static {
        new Handler();
        f61265h = new a();
    }

    /* JADX INFO: renamed from: a */
    public static String m25340a(String str) {
        return m25341b(str, false).replace("{w}", String.valueOf(EnumC15503K.SMALLEST_WIDTH_TABLET)).replace("{h}", String.valueOf(EnumC15503K.SMALLEST_WIDTH_TABLET));
    }

    /* JADX INFO: renamed from: b */
    public static String m25341b(String str, boolean z10) {
        if (str == null) {
            return null;
        }
        int iLastIndexOf = str.lastIndexOf(47);
        if (iLastIndexOf == -1) {
            return str;
        }
        String strSubstring = str.substring(iLastIndexOf, str.length());
        if (z10) {
            Matcher matcher = f61260c.matcher(strSubstring);
            if (!matcher.find()) {
                return str;
            }
            return str.substring(0, iLastIndexOf) + matcher.replaceFirst("{w}x{h}{c}");
        }
        Matcher matcher2 = f61259b.matcher(strSubstring);
        if (!matcher2.find()) {
            return str;
        }
        return str.substring(0, iLastIndexOf) + matcher2.replaceFirst("{w}x{h}");
    }

    /* JADX INFO: renamed from: c */
    public static ComponentCallbacks2C16278l m25342c(c cVar) {
        View view = cVar.f61274g;
        if (view != null) {
            return ComponentCallbacks2C16267c.m20095e(view);
        }
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
        return ComponentCallbacks2C16267c.m20092b(contextM15193a).m10258c(contextM15193a);
    }

    /* JADX INFO: renamed from: d */
    public static void m25343d(View view, InterfaceC9949h interfaceC9949h) {
        b bVar = new b(interfaceC9949h);
        Object tag = view.getTag(R.id.view_resize_watcher);
        if (tag instanceof ViewTreeObserverOnPreDrawListenerC19126k) {
            ViewTreeObserverOnPreDrawListenerC19126k viewTreeObserverOnPreDrawListenerC19126k = (ViewTreeObserverOnPreDrawListenerC19126k) tag;
            viewTreeObserverOnPreDrawListenerC19126k.f61288b = bVar;
            viewTreeObserverOnPreDrawListenerC19126k.m25371b();
            return;
        }
        ViewTreeObserverOnPreDrawListenerC19126k viewTreeObserverOnPreDrawListenerC19126k2 = new ViewTreeObserverOnPreDrawListenerC19126k();
        viewTreeObserverOnPreDrawListenerC19126k2.f61289c = -1;
        viewTreeObserverOnPreDrawListenerC19126k2.f61290d = -1;
        viewTreeObserverOnPreDrawListenerC19126k2.f61291e = false;
        viewTreeObserverOnPreDrawListenerC19126k2.f61287a = new WeakReference<>(view);
        viewTreeObserverOnPreDrawListenerC19126k2.f61288b = bVar;
        view.addOnAttachStateChangeListener(viewTreeObserverOnPreDrawListenerC19126k2);
        viewTreeObserverOnPreDrawListenerC19126k2.m25371b();
        view.setTag(R.id.view_resize_watcher, viewTreeObserverOnPreDrawListenerC19126k2);
    }

    /* JADX INFO: renamed from: e */
    public static boolean m25344e(String str) {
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
        for (Pattern pattern : f61261d) {
            if (pattern.matcher(strSubstring).find()) {
                return false;
            }
        }
        return strSubstring.contains("{w}x{h}") || C19116a.f61247b.matcher(strSubstring).find();
    }

    /* JADX INFO: renamed from: f */
    public static void m25345f(final c cVar) {
        if (cVar.f61276i) {
            C4569o.m6867h(cVar.f61274g, "View shouldn't be null");
            if (cVar.f61268a != null) {
                m25343d(cVar.f61274g, new InterfaceC9949h() { // from class: i7.d
                    @Override // bd.InterfaceC9949h
                    /* JADX INFO: renamed from: c */
                    public final void mo11004c(int i10, int i11) {
                        C19120e.c cVar2 = cVar;
                        C8488h c8488hMo9559D = cVar2.f61271d;
                        if (c8488hMo9559D != null) {
                            C18269b c18269b = c8488hMo9559D.f29418y;
                            ArrayList arrayList = new ArrayList();
                            Iterator it = ((C1199a.e) c18269b.values()).iterator();
                            while (true) {
                                AbstractC1207e abstractC1207e = (AbstractC1207e) it;
                                if (!abstractC1207e.hasNext()) {
                                    break;
                                }
                                InterfaceC2368m interfaceC2368m = (InterfaceC2368m) abstractC1207e.next();
                                if (interfaceC2368m instanceof C15570k0) {
                                    arrayList.add(new C15570k0(C15557f1.m19402f()));
                                    break;
                                } else if (interfaceC2368m instanceof C15586s0) {
                                    arrayList.add(new C15586s0(C15557f1.m19402f()));
                                    break;
                                } else if (interfaceC2368m instanceof C5096k) {
                                    arrayList.add(new C5096k());
                                }
                            }
                            View view = cVar2.f61274g;
                            int width = view.getWidth();
                            int height = view.getHeight();
                            C19118c c19118c = new C19118c();
                            c19118c.f61256c = height;
                            c19118c.f61255b = width;
                            arrayList.add(c19118c);
                            c8488hMo9559D = cVar2.f61271d.mo9559D(new C2362g(arrayList));
                        }
                        cVar2.f61269b = i10;
                        cVar2.f61270c = i11;
                        cVar2.f61271d = c8488hMo9559D;
                        C19120e.m25347h(cVar2);
                    }
                });
                return;
            } else {
                cVar.f61275h = null;
                m25346g(cVar);
                return;
            }
        }
        C8488h c8488hMo9564c = cVar.f61271d;
        if (c8488hMo9564c == null) {
            c8488hMo9564c = new C8488h().mo9564c();
        }
        cVar.f61271d = c8488hMo9564c.mo9576t(cVar.f61269b, cVar.f61270c);
        if (cVar.f61274g == null) {
            m25347h(cVar);
        } else if (cVar.f61268a != null) {
            m25347h(cVar);
        } else {
            cVar.f61275h = null;
            m25346g(cVar);
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m25346g(c cVar) {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        Object objM15193a = AppleMusicApplication.C10541a.m15193a();
        View view = cVar.f61274g;
        if (view != null) {
            objM15193a = view.getContext();
        }
        if ((objM15193a instanceof InterfaceC9131C) && ((InterfaceC9131C) objM15193a).getLifecycle().mo12770b() == AbstractC9187u.b.DESTROYED) {
            return;
        }
        C8488h c8488h = cVar.f61271d;
        if (c8488h == null) {
            c8488h = f61262e;
        }
        C8488h c8488hMo9558C = c8488h.mo9558C(f61263f);
        Objects.toString(cVar.f61275h);
        InterfaceC9950i interfaceC9950i = cVar.f61273f;
        Objects.toString(interfaceC9950i != null ? interfaceC9950i : cVar.f61274g);
        C16277k c16277kMo9580I = m25342c(cVar).mo9591j().mo9589k(EnumC2357b.PREFER_ARGB_8888).mo9586S(cVar.f61275h).mo9562a(c8488hMo9558C).mo9580I(f61265h);
        d dVar = new d();
        dVar.f61278a = null;
        dVar.f61278a = cVar.f61277j;
        C16277k c16277kMo9580I2 = c16277kMo9580I.mo9580I(dVar);
        if (c16277kMo9580I2 != null) {
            if (interfaceC9950i == null) {
                c16277kMo9580I2.mo9583N(m25348i(cVar)).m20109O((ImageView) cVar.f61274g);
            } else {
                C16277k c16277kMo9583N = c16277kMo9580I2.mo9583N(m25348i(cVar));
                c16277kMo9583N.m20110P(interfaceC9950i, null, c16277kMo9583N, C18272e.f58745a);
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m25347h(c cVar) {
        C4569o.m6865f("Dimensions are not valid.", cVar.f61269b > 0 && cVar.f61270c > 0);
        if (C19116a.m25333k(cVar.f61268a)) {
            cVar.f61275h = C19123h.m25355a(cVar.f61269b, cVar.f61270c, cVar.f61268a);
            m25346g(cVar);
            return;
        }
        if (!m25344e(cVar.f61268a)) {
            cVar.f61275h = cVar.f61268a;
            m25346g(cVar);
            return;
        }
        Uri uri = Uri.parse(cVar.f61268a);
        String scheme = uri.getScheme();
        if (scheme != null && scheme.equals(GetTracksResponseConstants.RESPONSE_KEY_CONTENT)) {
            cVar.f61275h = cVar.f61268a;
            m25346g(cVar);
            return;
        }
        if (scheme != null && scheme.equals("file")) {
            cVar.f61275h = Uri.parse(cVar.f61268a);
            m25346g(cVar);
            return;
        }
        float f10 = cVar.f61270c;
        int i10 = cVar.f61269b;
        float f11 = f10 / i10;
        int i11 = i10 % 50;
        if (i11 != 0) {
            i10 += 50 - i11;
        }
        int i12 = (int) (i10 * f11);
        List<String> pathSegments = uri.getPathSegments();
        if (!pathSegments.isEmpty()) {
            String str = (String) C2533x.m4042b(1, pathSegments);
            if (str.startsWith("0x0")) {
                cVar.f61268a = cVar.f61268a.replace(str, str.replace("0x0", "{w}x{h}"));
            }
        }
        String strM25350k = m25350k(cVar.f61268a, cVar.f61272e, i10, i12);
        cVar.f61269b = i10;
        cVar.f61270c = i12;
        cVar.f61275h = strM25350k;
        m25346g(cVar);
    }

    /* JADX INFO: renamed from: i */
    public static C16277k<Bitmap> m25348i(c cVar) {
        Object obj = cVar.f61275h;
        if (!(obj instanceof C7054d)) {
            return m25342c(cVar).mo9591j().mo9589k(EnumC2357b.PREFER_ARGB_8888).mo9586S(cVar.f61275h);
        }
        ((C7054d) obj).getClass();
        if (C19465u0.m25826h()) {
            throw null;
        }
        return m25342c(cVar).mo9591j().mo9589k(EnumC2357b.PREFER_ARGB_8888).mo9587T(null);
    }

    /* JADX INFO: renamed from: j */
    public static String m25349j(String str, EnumC19326a enumC19326a) {
        if (str == null || enumC19326a == null) {
            return str;
        }
        if (str.contains("{c}")) {
            return str.replace("{c}", enumC19326a.m25649a());
        }
        int iLastIndexOf = str.lastIndexOf(".jpg");
        if (iLastIndexOf == -1 || iLastIndexOf != str.length() - 4) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        String strM10d = C0002c.m10d(enumC19326a.m25649a(), ".jpg");
        sb2.append(str.substring(0, iLastIndexOf - 2));
        sb2.append(strM10d);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: k */
    public static String m25350k(String str, EnumC19326a enumC19326a, int i10, int i11) {
        if (str == null) {
            return str;
        }
        if (enumC19326a == null) {
            enumC19326a = EnumC19326a.SQUARE_CENTER_CROP;
        }
        float f10 = i10;
        return str.replace("{f}", "jpg").replace("{w}", String.valueOf(i10)).replace("{h}", String.valueOf((int) ((i11 / f10) * f10))).replace("{c}", enumC19326a.m25649a());
    }

    /* JADX INFO: renamed from: i7.e$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c {

        /* JADX INFO: renamed from: a */
        public String f61268a;

        /* JADX INFO: renamed from: b */
        public int f61269b;

        /* JADX INFO: renamed from: c */
        public int f61270c;

        /* JADX INFO: renamed from: d */
        public C8488h f61271d;

        /* JADX INFO: renamed from: e */
        public EnumC19326a f61272e;

        /* JADX INFO: renamed from: f */
        public final InterfaceC9950i<Bitmap> f61273f;

        /* JADX INFO: renamed from: g */
        public View f61274g;

        /* JADX INFO: renamed from: h */
        public Object f61275h;

        /* JADX INFO: renamed from: i */
        public final boolean f61276i;

        /* JADX INFO: renamed from: j */
        public String f61277j;

        public c(String str, int i10, int i11, AbstractC9948g abstractC9948g) {
            this.f61268a = str;
            this.f61269b = i10;
            this.f61270c = i11;
            this.f61273f = abstractC9948g;
        }

        public c(String str, View view, InterfaceC9950i<Bitmap> interfaceC9950i) {
            this.f61268a = str;
            this.f61274g = view;
            this.f61276i = true;
            this.f61273f = interfaceC9950i;
        }
    }
}
