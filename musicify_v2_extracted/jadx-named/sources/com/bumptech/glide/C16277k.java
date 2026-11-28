package com.bumptech.glide;

import ad.AbstractC8481a;
import ad.C8482b;
import ad.C8488h;
import ad.C8489i;
import ad.C8490j;
import ad.FutureC8486f;
import ad.InterfaceC8484d;
import ad.InterfaceC8485e;
import ad.InterfaceC8487g;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.widget.ImageView;
import bd.C9943b;
import bd.C9946e;
import bd.InterfaceC9950i;
import com.apple.android.music.player.fragment.C13676I0;
import com.google.android.exoplayer2.C16311C;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import p108F.C1199a;
import p183Ic.InterfaceC2361f;
import p225Kc.AbstractC3271l;
import p225Kc.C3272m;
import p315P0.C4569o;
import p489Xc.C7804k;
import p604dd.C18093a;
import p604dd.C18094b;
import p604dd.C18096d;
import p622ed.C18272e;
import p622ed.C18279l;

/* JADX INFO: renamed from: com.bumptech.glide.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C16277k<TranscodeType> extends AbstractC8481a<C16277k<TranscodeType>> {

    /* JADX INFO: renamed from: W */
    public final Context f53811W;

    /* JADX INFO: renamed from: X */
    public final ComponentCallbacks2C16278l f53812X;

    /* JADX INFO: renamed from: Y */
    public final Class<TranscodeType> f53813Y;

    /* JADX INFO: renamed from: Z */
    public final C16269e f53814Z;

    /* JADX INFO: renamed from: a0 */
    public AbstractC16296m<?, ? super TranscodeType> f53815a0;

    /* JADX INFO: renamed from: b0 */
    public Object f53816b0;

    /* JADX INFO: renamed from: c0 */
    public ArrayList f53817c0;

    /* JADX INFO: renamed from: d0 */
    public C16277k<TranscodeType> f53818d0;

    /* JADX INFO: renamed from: e0 */
    public C16277k<TranscodeType> f53819e0;

    /* JADX INFO: renamed from: f0 */
    public final boolean f53820f0 = true;

    /* JADX INFO: renamed from: g0 */
    public boolean f53821g0;

    /* JADX INFO: renamed from: h0 */
    public boolean f53822h0;

    /* JADX INFO: renamed from: com.bumptech.glide.k$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f53823a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f53824b;

        static {
            int[] iArr = new int[EnumC16271g.values().length];
            f53824b = iArr;
            try {
                iArr[EnumC16271g.LOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f53824b[EnumC16271g.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f53824b[EnumC16271g.HIGH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f53824b[EnumC16271g.IMMEDIATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[ImageView.ScaleType.values().length];
            f53823a = iArr2;
            try {
                iArr2[ImageView.ScaleType.CENTER_CROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f53823a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f53823a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f53823a[ImageView.ScaleType.FIT_START.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f53823a[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f53823a[ImageView.ScaleType.FIT_XY.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f53823a[ImageView.ScaleType.CENTER.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f53823a[ImageView.ScaleType.MATRIX.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    static {
        new C8488h().mo9567g(AbstractC3271l.f10971b).mo9577v(EnumC16271g.LOW).mo9556A(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"CheckResult"})
    public C16277k(ComponentCallbacks2C16267c componentCallbacks2C16267c, ComponentCallbacks2C16278l componentCallbacks2C16278l, Class<TranscodeType> cls, Context context) {
        C8488h c8488h;
        this.f53812X = componentCallbacks2C16278l;
        this.f53813Y = cls;
        this.f53811W = context;
        C1199a c1199a = componentCallbacks2C16278l.f53827a.f53760c.f53787f;
        AbstractC16296m<?, ? super TranscodeType> abstractC16296m = (AbstractC16296m) c1199a.get(cls);
        if (abstractC16296m == null) {
            for (Map.Entry entry : (C1199a.a) c1199a.entrySet()) {
                if (((Class) entry.getKey()).isAssignableFrom(cls)) {
                    abstractC16296m = (AbstractC16296m) entry.getValue();
                }
            }
        }
        this.f53815a0 = abstractC16296m == null ? C16269e.f53781k : abstractC16296m;
        this.f53814Z = componentCallbacks2C16267c.f53760c;
        Iterator<InterfaceC8487g<Object>> it = componentCallbacks2C16278l.f53835j.iterator();
        while (it.hasNext()) {
            mo9580I((InterfaceC8487g) it.next());
        }
        synchronized (componentCallbacks2C16278l) {
            c8488h = componentCallbacks2C16278l.f53836k;
        }
        mo9562a(c8488h);
    }

    /* JADX INFO: renamed from: I */
    public C16277k<TranscodeType> mo9580I(InterfaceC8487g<TranscodeType> interfaceC8487g) {
        if (this.f29402Q) {
            return clone().mo9580I(interfaceC8487g);
        }
        if (interfaceC8487g != null) {
            if (this.f53817c0 == null) {
                this.f53817c0 = new ArrayList();
            }
            this.f53817c0.add(interfaceC8487g);
        }
        m10983x();
        return this;
    }

    @Override // ad.AbstractC8481a
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public C16277k<TranscodeType> mo9562a(AbstractC8481a<?> abstractC8481a) {
        C4569o.m6866g(abstractC8481a);
        return (C16277k) super.mo9562a(abstractC8481a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: K */
    public final InterfaceC8484d m20108K(Object obj, InterfaceC9950i interfaceC9950i, FutureC8486f futureC8486f, InterfaceC8485e interfaceC8485e, AbstractC16296m abstractC16296m, EnumC16271g enumC16271g, int i10, int i11, AbstractC8481a abstractC8481a, Executor executor) {
        InterfaceC8485e interfaceC8485e2;
        InterfaceC8485e c8482b;
        AbstractC8481a abstractC8481a2;
        InterfaceC8484d c8489i;
        EnumC16271g enumC16271g2;
        if (this.f53819e0 != null) {
            c8482b = new C8482b(obj, interfaceC8485e);
            interfaceC8485e2 = c8482b;
        } else {
            interfaceC8485e2 = null;
            c8482b = interfaceC8485e;
        }
        C16277k<TranscodeType> c16277k = this.f53818d0;
        if (c16277k == null) {
            Object obj2 = this.f53816b0;
            ArrayList arrayList = this.f53817c0;
            C16269e c16269e = this.f53814Z;
            C3272m c3272m = c16269e.f53788g;
            abstractC16296m.getClass();
            abstractC8481a2 = abstractC8481a;
            c8489i = new C8489i(this.f53811W, c16269e, obj, obj2, this.f53813Y, abstractC8481a2, i10, i11, enumC16271g, interfaceC9950i, futureC8486f, arrayList, c8482b, c3272m, executor);
        } else {
            if (this.f53822h0) {
                throw new IllegalStateException("You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()");
            }
            AbstractC16296m abstractC16296m2 = c16277k.f53820f0 ? abstractC16296m : c16277k.f53815a0;
            if (AbstractC8481a.m10976m(c16277k.f29406a, 8)) {
                enumC16271g2 = this.f53818d0.f29408c;
            } else {
                int i12 = a.f53824b[enumC16271g.ordinal()];
                if (i12 == 1) {
                    enumC16271g2 = EnumC16271g.NORMAL;
                } else if (i12 == 2) {
                    enumC16271g2 = EnumC16271g.HIGH;
                } else {
                    if (i12 != 3 && i12 != 4) {
                        throw new IllegalArgumentException("unknown priority: " + this.f29408c);
                    }
                    enumC16271g2 = EnumC16271g.IMMEDIATE;
                }
            }
            EnumC16271g enumC16271g3 = enumC16271g2;
            C16277k<TranscodeType> c16277k2 = this.f53818d0;
            int i13 = c16277k2.f29413h;
            int i14 = c16277k2.f29412g;
            if (C18279l.m24296i(i10, i11)) {
                C16277k<TranscodeType> c16277k3 = this.f53818d0;
                if (!C18279l.m24296i(c16277k3.f29413h, c16277k3.f29412g)) {
                    i13 = abstractC8481a.f29413h;
                    i14 = abstractC8481a.f29412g;
                }
            }
            int i15 = i14;
            int i16 = i13;
            C8490j c8490j = new C8490j(obj, c8482b);
            Object obj3 = this.f53816b0;
            ArrayList arrayList2 = this.f53817c0;
            C16269e c16269e2 = this.f53814Z;
            C3272m c3272m2 = c16269e2.f53788g;
            abstractC16296m.getClass();
            C8489i c8489i2 = new C8489i(this.f53811W, c16269e2, obj, obj3, this.f53813Y, abstractC8481a, i10, i11, enumC16271g, interfaceC9950i, futureC8486f, arrayList2, c8490j, c3272m2, executor);
            this.f53822h0 = true;
            C16277k<TranscodeType> c16277k4 = this.f53818d0;
            InterfaceC8484d interfaceC8484dM20108K = c16277k4.m20108K(obj, interfaceC9950i, futureC8486f, c8490j, abstractC16296m2, enumC16271g3, i16, i15, c16277k4, executor);
            this.f53822h0 = false;
            c8490j.f29462c = c8489i2;
            c8490j.f29463d = interfaceC8484dM20108K;
            abstractC8481a2 = abstractC8481a;
            c8489i = c8490j;
        }
        if (interfaceC8485e2 == null) {
            return c8489i;
        }
        C16277k<TranscodeType> c16277k5 = this.f53819e0;
        int i17 = c16277k5.f29413h;
        int i18 = c16277k5.f29412g;
        if (C18279l.m24296i(i10, i11)) {
            C16277k<TranscodeType> c16277k6 = this.f53819e0;
            if (!C18279l.m24296i(c16277k6.f29413h, c16277k6.f29412g)) {
                i17 = abstractC8481a2.f29413h;
                i18 = abstractC8481a2.f29412g;
            }
        }
        C16277k<TranscodeType> c16277k7 = this.f53819e0;
        C8482b c8482b2 = interfaceC8485e2;
        InterfaceC8484d interfaceC8484dM20108K2 = c16277k7.m20108K(obj, interfaceC9950i, futureC8486f, c8482b2, c16277k7.f53815a0, c16277k7.f29408c, i17, i18, c16277k7, executor);
        c8482b2.f29421c = c8489i;
        c8482b2.f29422d = interfaceC8484dM20108K2;
        return c8482b2;
    }

    @Override // ad.AbstractC8481a
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public C16277k<TranscodeType> clone() {
        C16277k<TranscodeType> c16277k = (C16277k) super.clone();
        c16277k.f53815a0 = c16277k.f53815a0.clone();
        if (c16277k.f53817c0 != null) {
            c16277k.f53817c0 = new ArrayList(c16277k.f53817c0);
        }
        C16277k<TranscodeType> c16277k2 = c16277k.f53818d0;
        if (c16277k2 != null) {
            c16277k.f53818d0 = c16277k2.clone();
        }
        C16277k<TranscodeType> c16277k3 = c16277k.f53819e0;
        if (c16277k3 != null) {
            c16277k.f53819e0 = c16277k3.clone();
        }
        return c16277k;
    }

    /* JADX INFO: renamed from: N */
    public C16277k<TranscodeType> mo9583N(C16277k<TranscodeType> c16277k) {
        if (this.f29402Q) {
            return clone().mo9583N(c16277k);
        }
        this.f53819e0 = c16277k;
        m10983x();
        return this;
    }

    /* JADX INFO: renamed from: O */
    public final void m20109O(ImageView imageView) {
        AbstractC8481a abstractC8481aMo9573p;
        InterfaceC9950i c9946e;
        C18279l.m24288a();
        C4569o.m6866g(imageView);
        if (!AbstractC8481a.m10976m(this.f29406a, C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) && this.f29416l && imageView.getScaleType() != null) {
            switch (a.f53823a[imageView.getScaleType().ordinal()]) {
                case 1:
                    abstractC8481aMo9573p = clone().mo9573p();
                    break;
                case 2:
                    abstractC8481aMo9573p = clone().mo9574q();
                    break;
                case 3:
                case 4:
                case 5:
                    abstractC8481aMo9573p = clone().mo9575r();
                    break;
                case 6:
                    abstractC8481aMo9573p = clone().mo9574q();
                    break;
                default:
                    abstractC8481aMo9573p = this;
                    break;
            }
        } else {
            abstractC8481aMo9573p = this;
        }
        this.f53814Z.f53784c.getClass();
        Class<TranscodeType> cls = this.f53813Y;
        if (Bitmap.class.equals(cls)) {
            c9946e = new C9943b(imageView);
        } else {
            if (!Drawable.class.isAssignableFrom(cls)) {
                throw new IllegalArgumentException("Unhandled class: " + cls + ", try .as*(Class).transcode(ResourceTranscoder)");
            }
            c9946e = new C9946e(imageView);
        }
        m20110P(c9946e, null, abstractC8481aMo9573p, C18272e.f58745a);
    }

    /* JADX INFO: renamed from: P */
    public final void m20110P(InterfaceC9950i interfaceC9950i, FutureC8486f futureC8486f, AbstractC8481a abstractC8481a, Executor executor) {
        C4569o.m6866g(interfaceC9950i);
        if (!this.f53821g0) {
            throw new IllegalArgumentException("You must call #load() before calling #into()");
        }
        InterfaceC8484d interfaceC8484dM20108K = m20108K(new Object(), interfaceC9950i, futureC8486f, null, this.f53815a0, abstractC8481a.f29408c, abstractC8481a.f29413h, abstractC8481a.f29412g, abstractC8481a, executor);
        InterfaceC8484d request = interfaceC9950i.getRequest();
        if (interfaceC8484dM20108K.mo10990g(request) && (abstractC8481a.f29411f || !request.mo10984a())) {
            C4569o.m6867h(request, "Argument must not be null");
            if (request.isRunning()) {
                return;
            }
            request.mo10993j();
            return;
        }
        this.f53812X.m20112n(interfaceC9950i);
        interfaceC9950i.mo10996b(interfaceC8484dM20108K);
        ComponentCallbacks2C16278l componentCallbacks2C16278l = this.f53812X;
        synchronized (componentCallbacks2C16278l) {
            componentCallbacks2C16278l.f53832f.f26672a.add(interfaceC9950i);
            C7804k c7804k = componentCallbacks2C16278l.f53830d;
            c7804k.f26656a.add(interfaceC8484dM20108K);
            if (c7804k.f26658c) {
                interfaceC8484dM20108K.clear();
                Log.isLoggable("RequestTracker", 2);
                c7804k.f26657b.add(interfaceC8484dM20108K);
            } else {
                interfaceC8484dM20108K.mo10993j();
            }
        }
    }

    /* JADX INFO: renamed from: Q */
    public C16277k mo9584Q(C13676I0 c13676i0) {
        if (this.f29402Q) {
            return clone().mo9584Q(c13676i0);
        }
        this.f53817c0 = null;
        return mo9580I(c13676i0);
    }

    /* JADX INFO: renamed from: R */
    public C16277k<TranscodeType> mo9585R(Integer num) {
        PackageInfo packageInfo;
        C16277k<TranscodeType> c16277kM20111U = m20111U(num);
        Context context = this.f53811W;
        C16277k<TranscodeType> c16277kMo9557B = c16277kM20111U.mo9557B(context.getTheme());
        ConcurrentHashMap concurrentHashMap = C18094b.f58248a;
        String packageName = context.getPackageName();
        ConcurrentHashMap concurrentHashMap2 = C18094b.f58248a;
        InterfaceC2361f interfaceC2361f = (InterfaceC2361f) concurrentHashMap2.get(packageName);
        if (interfaceC2361f == null) {
            try {
                packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            } catch (PackageManager.NameNotFoundException unused) {
                context.getPackageName();
                packageInfo = null;
            }
            C18096d c18096d = new C18096d(packageInfo != null ? String.valueOf(packageInfo.versionCode) : UUID.randomUUID().toString());
            InterfaceC2361f interfaceC2361f2 = (InterfaceC2361f) concurrentHashMap2.putIfAbsent(packageName, c18096d);
            interfaceC2361f = interfaceC2361f2 == null ? c18096d : interfaceC2361f2;
        }
        return c16277kMo9557B.mo9579z(new C18093a(context.getResources().getConfiguration().uiMode & 48, interfaceC2361f));
    }

    /* JADX INFO: renamed from: S */
    public C16277k<TranscodeType> mo9586S(Object obj) {
        return m20111U(obj);
    }

    /* JADX INFO: renamed from: T */
    public C16277k<TranscodeType> mo9587T(String str) {
        return m20111U(str);
    }

    /* JADX INFO: renamed from: U */
    public final C16277k<TranscodeType> m20111U(Object obj) {
        if (this.f29402Q) {
            return clone().m20111U(obj);
        }
        this.f53816b0 = obj;
        this.f53821g0 = true;
        m10983x();
        return this;
    }

    /* JADX INFO: renamed from: V */
    public C16277k<TranscodeType> mo9588V(C16277k<TranscodeType> c16277k) {
        if (this.f29402Q) {
            return clone().mo9588V(c16277k);
        }
        this.f53818d0 = c16277k;
        m10983x();
        return this;
    }

    @Override // ad.AbstractC8481a
    public final boolean equals(Object obj) {
        if (!(obj instanceof C16277k)) {
            return false;
        }
        C16277k c16277k = (C16277k) obj;
        if (super.equals(c16277k)) {
            return Objects.equals(this.f53813Y, c16277k.f53813Y) && this.f53815a0.equals(c16277k.f53815a0) && Objects.equals(this.f53816b0, c16277k.f53816b0) && Objects.equals(this.f53817c0, c16277k.f53817c0) && Objects.equals(this.f53818d0, c16277k.f53818d0) && Objects.equals(this.f53819e0, c16277k.f53819e0) && this.f53820f0 == c16277k.f53820f0 && this.f53821g0 == c16277k.f53821g0;
        }
        return false;
    }

    @Override // ad.AbstractC8481a
    public final int hashCode() {
        return C18279l.m24294g(this.f53821g0 ? 1 : 0, C18279l.m24294g(this.f53820f0 ? 1 : 0, C18279l.m24295h(C18279l.m24295h(C18279l.m24295h(C18279l.m24295h(C18279l.m24295h(C18279l.m24295h(C18279l.m24295h(super.hashCode(), this.f53813Y), this.f53815a0), this.f53816b0), this.f53817c0), this.f53818d0), this.f53819e0), null)));
    }
}
