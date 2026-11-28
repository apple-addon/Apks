package com.apple.android.music.library3.librarypin;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.net.ConnectivityManager;
import android.os.Build;
import android.os.RemoteException;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.MotionEvent;
import bi.C10083v;
import com.apple.android.music.library3.librarypin.C13017o;
import com.google.android.gms.internal.measurement.C16991I4;
import com.google.android.gms.internal.measurement.C17298z5;
import com.google.android.gms.internal.measurement.InterfaceC16950C5;
import com.google.android.gms.internal.measurement.InterfaceC17012L4;
import java.util.Collection;
import java.util.Comparator;
import java.util.function.DoubleUnaryOperator;
import kotlin.jvm.internal.C19981l;
import p040Bi.AbstractC0422m;
import p067D1.C0767v;
import p106Ei.InterfaceC1132b;
import p152H1.C1878n;
import p196J4.InterfaceC2764q;
import p291Ni.C4021h;
import p295O1.C4292f;
import p371Re.InterfaceC5193Q;
import p438V0.C6992g;
import p438V0.C6994h;
import p458W0.C7370e;
import p458W0.C7380o;
import p458W0.C7381p;
import p608di.C18159a;
import p649g1.C18623c;
import p667h6.C18882h;
import p667h6.InterfaceC18880f;
import p683i1.C19072o;
import p683i1.C19081x;
import p738kj.C19955d;
import p742l2.C20117a;
import p775n6.ComponentCallbacks2C20763l;
import p803oi.InterfaceC21233l;
import p902ui.C23535f;
import si.AbstractC23209c;

/* JADX INFO: renamed from: com.apple.android.music.library3.librarypin.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C13017o implements InterfaceC5193Q {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f45955a;

    public /* synthetic */ C13017o(int i10) {
        this.f45955a = i10;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x012e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x0130  */
    /* JADX WARN: Code duplicated, block: B:65:0x013a  */
    /* JADX WARN: Code duplicated, block: B:67:0x0159  */
    /* JADX WARN: Code duplicated, block: B:68:0x0163  */
    /* JADX WARN: Code duplicated, block: B:69:0x0180  */
    /* JADX INFO: renamed from: b */
    public static C6992g m16727b(int i10, int i11, int i12) {
        ColorSpace colorSpace;
        float[] fArrM9831a;
        C7381p c7381p;
        ColorSpace rgb;
        ColorSpace rgb2;
        C7380o c7380o = C7370e.f24988e;
        C6994h.m9433b(i12);
        int i13 = Build.VERSION.SDK_INT;
        Bitmap.Config configM9433b = C6994h.m9433b(i12);
        if (C19981l.m26521c(c7380o, c7380o)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
        } else if (C19981l.m26521c(c7380o, C7370e.f25000q)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.ACES);
        } else if (C19981l.m26521c(c7380o, C7370e.f25001r)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.ACESCG);
        } else if (C19981l.m26521c(c7380o, C7370e.f24998o)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.ADOBE_RGB);
        } else if (C19981l.m26521c(c7380o, C7370e.f24993j)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.BT2020);
        } else if (C19981l.m26521c(c7380o, C7370e.f24992i)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.BT709);
        } else if (C19981l.m26521c(c7380o, C7370e.f25003t)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.CIE_LAB);
        } else if (C19981l.m26521c(c7380o, C7370e.f25002s)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.CIE_XYZ);
        } else if (C19981l.m26521c(c7380o, C7370e.f24994k)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.DCI_P3);
        } else if (C19981l.m26521c(c7380o, C7370e.f24995l)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.DISPLAY_P3);
        } else if (C19981l.m26521c(c7380o, C7370e.f24990g)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.EXTENDED_SRGB);
        } else if (C19981l.m26521c(c7380o, C7370e.f24991h)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.LINEAR_EXTENDED_SRGB);
        } else if (C19981l.m26521c(c7380o, C7370e.f24989f)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.LINEAR_SRGB);
        } else if (C19981l.m26521c(c7380o, C7370e.f24996m)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.NTSC_1953);
        } else if (C19981l.m26521c(c7380o, C7370e.f24999p)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.PRO_PHOTO_RGB);
        } else {
            if (!C19981l.m26521c(c7380o, C7370e.f24997n)) {
                ColorSpace.Rgb.TransferParameters transferParameters = null;
                if (i13 >= 34) {
                    if (C19981l.m26521c(c7380o, C7370e.f25005v)) {
                        rgb2 = ColorSpace.get(ColorSpace.Named.BT2020_HLG);
                    } else {
                        rgb2 = C19981l.m26521c(c7380o, C7370e.f25006w) ? ColorSpace.get(ColorSpace.Named.BT2020_PQ) : null;
                    }
                    if (rgb2 != null) {
                        rgb = rgb2;
                    } else if (c7380o != null) {
                        fArrM9831a = c7380o.f25029d.m9831a();
                        c7381p = c7380o.f25032g;
                        if (c7381p != null) {
                            transferParameters = new ColorSpace.Rgb.TransferParameters(c7381p.f25046b, c7381p.f25047c, c7381p.f25048d, c7381p.f25049e, c7381p.f25050f, c7381p.f25051g, c7381p.f25045a);
                        }
                        if (transferParameters != null) {
                            rgb2 = new ColorSpace.Rgb(c7380o.f24981a, c7380o.f25033h, fArrM9831a, transferParameters);
                            rgb = rgb2;
                        } else {
                            String str = c7380o.f24981a;
                            final C7380o.c cVar = c7380o.f25037l;
                            DoubleUnaryOperator doubleUnaryOperator = new DoubleUnaryOperator() { // from class: V0.D
                                @Override // java.util.function.DoubleUnaryOperator
                                public final double applyAsDouble(double d10) {
                                    return ((Number) cVar.invoke(Double.valueOf(d10))).doubleValue();
                                }
                            };
                            final C7380o.b bVar = c7380o.f25040o;
                            rgb = new ColorSpace.Rgb(str, c7380o.f25033h, fArrM9831a, doubleUnaryOperator, new DoubleUnaryOperator() { // from class: V0.E
                                @Override // java.util.function.DoubleUnaryOperator
                                public final double applyAsDouble(double d10) {
                                    return ((Number) bVar.invoke(Double.valueOf(d10))).doubleValue();
                                }
                            }, c7380o.f25030e, c7380o.f25031f);
                        }
                    } else {
                        colorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
                    }
                } else if (c7380o != null) {
                    fArrM9831a = c7380o.f25029d.m9831a();
                    c7381p = c7380o.f25032g;
                    if (c7381p != null) {
                        transferParameters = new ColorSpace.Rgb.TransferParameters(c7381p.f25046b, c7381p.f25047c, c7381p.f25048d, c7381p.f25049e, c7381p.f25050f, c7381p.f25051g, c7381p.f25045a);
                    }
                    if (transferParameters != null) {
                        rgb2 = new ColorSpace.Rgb(c7380o.f24981a, c7380o.f25033h, fArrM9831a, transferParameters);
                        rgb = rgb2;
                    } else {
                        String str2 = c7380o.f24981a;
                        final C7380o.c cVar2 = c7380o.f25037l;
                        DoubleUnaryOperator doubleUnaryOperator2 = new DoubleUnaryOperator() { // from class: V0.D
                            @Override // java.util.function.DoubleUnaryOperator
                            public final double applyAsDouble(double d10) {
                                return ((Number) cVar2.invoke(Double.valueOf(d10))).doubleValue();
                            }
                        };
                        final C7380o.b bVar2 = c7380o.f25040o;
                        rgb = new ColorSpace.Rgb(str2, c7380o.f25033h, fArrM9831a, doubleUnaryOperator2, new DoubleUnaryOperator() { // from class: V0.E
                            @Override // java.util.function.DoubleUnaryOperator
                            public final double applyAsDouble(double d10) {
                                return ((Number) bVar2.invoke(Double.valueOf(d10))).doubleValue();
                            }
                        }, c7380o.f25030e, c7380o.f25031f);
                    }
                } else {
                    colorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
                }
                return new C6992g(Bitmap.createBitmap((DisplayMetrics) null, i10, i11, configM9433b, true, rgb));
            }
            colorSpace = ColorSpace.get(ColorSpace.Named.SMPTE_C);
        }
        rgb = colorSpace;
        return new C6992g(Bitmap.createBitmap((DisplayMetrics) null, i10, i11, configM9433b, true, rgb));
    }

    /* JADX INFO: renamed from: c */
    public static final InterfaceC18880f m16728c(Context context, ComponentCallbacks2C20763l componentCallbacks2C20763l, C0767v c0767v) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService(ConnectivityManager.class);
        if (connectivityManager == null || C20117a.m26661a(context, "android.permission.ACCESS_NETWORK_STATE") != 0) {
            if (c0767v != null) {
                c0767v.m1402h("NetworkObserver", 5, "Unable to register network observer.", null);
            }
            return new C1878n(7);
        }
        try {
            return new C18882h(connectivityManager, componentCallbacks2C20763l);
        } catch (Exception e10) {
            if (c0767v != null) {
                c0767v.m1402h("NetworkObserver", 6, null, new RuntimeException("Failed to register network observer.", e10));
            }
            return new C1878n(7);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m16729d(int i10, KeyEvent keyEvent) {
        return ((int) (C18623c.m24754i(keyEvent) >> 32)) == i10;
    }

    /* JADX INFO: renamed from: e */
    public static int m16730e(int i10, Context context, String str) {
        if (str == null) {
            return 1;
        }
        String[] packagesForUid = context.getPackageManager().getPackagesForUid(i10);
        if (packagesForUid == null || packagesForUid.length == 0) {
            return 2;
        }
        for (String str2 : packagesForUid) {
            if (str2.equals(str)) {
                return 0;
            }
        }
        return 1;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [di.a] */
    /* JADX INFO: renamed from: f */
    public static C18159a m16731f(final InterfaceC21233l... interfaceC21233lArr) {
        if (interfaceC21233lArr.length > 0) {
            return new Comparator() { // from class: di.a
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    for (InterfaceC21233l interfaceC21233l : interfaceC21233lArr) {
                        int iM16732g = C13017o.m16732g((Comparable) interfaceC21233l.invoke(obj), (Comparable) interfaceC21233l.invoke(obj2));
                        if (iM16732g != 0) {
                            return iM16732g;
                        }
                    }
                    return 0;
                }
            };
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    /* JADX INFO: renamed from: g */
    public static int m16732g(Comparable comparable, Comparable comparable2) {
        if (comparable == comparable2) {
            return 0;
        }
        if (comparable == null) {
            return -1;
        }
        if (comparable2 == null) {
            return 1;
        }
        return comparable.compareTo(comparable2);
    }

    /* JADX INFO: renamed from: h */
    public static void m16733h(InterfaceC2764q interfaceC2764q) {
        if (interfaceC2764q != null) {
            try {
                interfaceC2764q.mo4568B();
            } catch (RemoteException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public static boolean m16734i(InterfaceC1132b callableMemberDescriptor) {
        C19981l.m26525g(callableMemberDescriptor, "callableMemberDescriptor");
        if (!C4021h.f13691d.contains(callableMemberDescriptor.getName())) {
            return false;
        }
        if (C10083v.m14436T(C4021h.f13690c, C19955d.m26449c(callableMemberDescriptor)) && callableMemberDescriptor.mo1855g().isEmpty()) {
            return true;
        }
        if (!AbstractC0422m.m754A(callableMemberDescriptor)) {
            return false;
        }
        Collection<? extends InterfaceC1132b> collectionMo1857k = callableMemberDescriptor.mo1857k();
        C19981l.m26524f(collectionMo1857k, "getOverriddenDescriptors(...)");
        Collection<? extends InterfaceC1132b> collection = collectionMo1857k;
        if (collection.isEmpty()) {
            return false;
        }
        for (InterfaceC1132b interfaceC1132b : collection) {
            C19981l.m26522d(interfaceC1132b);
            if (m16734i(interfaceC1132b)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    /* JADX INFO: renamed from: j */
    public static final boolean m16735j(C19072o c19072o) {
        MotionEvent motionEventM25294a;
        ?? r10 = c19072o.f61080a;
        int size = ((Collection) r10).size();
        for (int i10 = 0; i10 < size; i10++) {
            if (((C19081x) r10.get(i10)).f61101i != 2) {
                MotionEvent motionEventM25294a2 = c19072o.m25294a();
                if ((motionEventM25294a2 == null || !motionEventM25294a2.isFromSource(8194)) && ((motionEventM25294a = c19072o.m25294a()) == null || !motionEventM25294a.isFromSource(1048584))) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: k */
    public static Comparable m16736k(C4292f c4292f, Comparable comparable) {
        return c4292f.compareTo(comparable) <= 0 ? c4292f : comparable;
    }

    /* JADX INFO: renamed from: l */
    public static final int m16737l(AbstractC23209c.a aVar, C23535f c23535f) {
        C19981l.m26525g(aVar, "<this>");
        if (c23535f.isEmpty()) {
            throw new IllegalArgumentException("Cannot get random in empty range: " + c23535f);
        }
        int i10 = c23535f.f78732a;
        int i11 = c23535f.f78733b;
        if (i11 < Integer.MAX_VALUE) {
            return AbstractC23209c.f77437b.mo29505c(i10, i11 + 1);
        }
        if (i10 <= Integer.MIN_VALUE) {
            return AbstractC23209c.f77437b.mo29502b();
        }
        return AbstractC23209c.f77437b.mo29505c(i10 - 1, i11) + 1;
    }

    /* JADX INFO: renamed from: m */
    public static final int m16738m(int i10) {
        int i11 = 306783378 & i10;
        int i12 = 613566756 & i10;
        return (i10 & (-920350135)) | (i12 >> 1) | i11 | ((i11 << 1) & i12);
    }

    @Override // p371Re.InterfaceC5193Q
    /* JADX INFO: renamed from: a */
    public Object mo500a() {
        switch (this.f45955a) {
            case 3:
                return Boolean.valueOf(((InterfaceC16950C5) C17298z5.f55379b.get()).mo20743a());
            default:
                return ((InterfaceC17012L4) C16991I4.f54898b.get()).mo20897K();
        }
    }
}
