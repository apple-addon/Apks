package com.apple.android.music.library3.librarypin;

import D1.v;
import Ei.InterfaceC1069b;
import J4.InterfaceC1449q;
import Ni.C1682h;
import Re.Q;
import V0.C2541g;
import V0.C2542h;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.net.ConnectivityManager;
import android.os.Build;
import android.os.RemoteException;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.apple.android.music.library3.librarypin.o;
import com.google.android.gms.internal.measurement.C4739z5;
import com.google.android.gms.internal.measurement.C5;
import com.google.android.gms.internal.measurement.I4;
import com.google.android.gms.internal.measurement.L4;
import java.util.Collection;
import java.util.Comparator;
import java.util.function.DoubleUnaryOperator;
import p173i1.C5058o;
import p173i1.x;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class o implements Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44724a;

    public /* synthetic */ o(int i10) {
        this.f44724a = i10;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x012e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x0130  */
    /* JADX WARN: Code duplicated, block: B:65:0x013a  */
    /* JADX WARN: Code duplicated, block: B:67:0x0159  */
    /* JADX WARN: Code duplicated, block: B:68:0x0163  */
    /* JADX WARN: Code duplicated, block: B:69:0x0180  */
    public static C2541g b(int i10, int i11, int i12) {
        ColorSpace colorSpace;
        float[] fArrA;
        W0.p pVar;
        ColorSpace rgb;
        ColorSpace rgb2;
        W0.o oVar = W0.e.f24666e;
        C2542h.b(i12);
        int i13 = Build.VERSION.SDK_INT;
        Bitmap.Config configB = C2542h.b(i12);
        if (kotlin.jvm.internal.l.c(oVar, oVar)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
        } else if (kotlin.jvm.internal.l.c(oVar, W0.e.f24677q)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.ACES);
        } else if (kotlin.jvm.internal.l.c(oVar, W0.e.f24678r)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.ACESCG);
        } else if (kotlin.jvm.internal.l.c(oVar, W0.e.f24675o)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.ADOBE_RGB);
        } else if (kotlin.jvm.internal.l.c(oVar, W0.e.f24671j)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.BT2020);
        } else if (kotlin.jvm.internal.l.c(oVar, W0.e.f24670i)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.BT709);
        } else if (kotlin.jvm.internal.l.c(oVar, W0.e.f24680t)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.CIE_LAB);
        } else if (kotlin.jvm.internal.l.c(oVar, W0.e.f24679s)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.CIE_XYZ);
        } else if (kotlin.jvm.internal.l.c(oVar, W0.e.f24672k)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.DCI_P3);
        } else if (kotlin.jvm.internal.l.c(oVar, W0.e.l)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.DISPLAY_P3);
        } else if (kotlin.jvm.internal.l.c(oVar, W0.e.f24668g)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.EXTENDED_SRGB);
        } else if (kotlin.jvm.internal.l.c(oVar, W0.e.f24669h)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.LINEAR_EXTENDED_SRGB);
        } else if (kotlin.jvm.internal.l.c(oVar, W0.e.f24667f)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.LINEAR_SRGB);
        } else if (kotlin.jvm.internal.l.c(oVar, W0.e.f24673m)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.NTSC_1953);
        } else if (kotlin.jvm.internal.l.c(oVar, W0.e.f24676p)) {
            colorSpace = ColorSpace.get(ColorSpace.Named.PRO_PHOTO_RGB);
        } else {
            if (!kotlin.jvm.internal.l.c(oVar, W0.e.f24674n)) {
                ColorSpace.Rgb.TransferParameters transferParameters = null;
                if (i13 >= 34) {
                    if (kotlin.jvm.internal.l.c(oVar, W0.e.f24682v)) {
                        rgb2 = ColorSpace.get(ColorSpace.Named.BT2020_HLG);
                    } else {
                        rgb2 = kotlin.jvm.internal.l.c(oVar, W0.e.w) ? ColorSpace.get(ColorSpace.Named.BT2020_PQ) : null;
                    }
                    if (rgb2 != null) {
                        rgb = rgb2;
                    } else if (oVar != null) {
                        fArrA = oVar.f24705d.a();
                        pVar = oVar.f24708g;
                        if (pVar != null) {
                            transferParameters = new ColorSpace.Rgb.TransferParameters(pVar.f24721b, pVar.f24722c, pVar.f24723d, pVar.f24724e, pVar.f24725f, pVar.f24726g, pVar.f24720a);
                        }
                        if (transferParameters != null) {
                            rgb2 = new ColorSpace.Rgb(oVar.f24659a, oVar.f24709h, fArrA, transferParameters);
                            rgb = rgb2;
                        } else {
                            String str = oVar.f24659a;
                            final W0.o.c cVar = oVar.l;
                            DoubleUnaryOperator doubleUnaryOperator = new DoubleUnaryOperator() { // from class: V0.D
                                @Override // java.util.function.DoubleUnaryOperator
                                public final double applyAsDouble(double d10) {
                                    return ((Number) cVar.invoke(Double.valueOf(d10))).doubleValue();
                                }
                            };
                            final W0.o.b bVar = oVar.f24715o;
                            rgb = new ColorSpace.Rgb(str, oVar.f24709h, fArrA, doubleUnaryOperator, new DoubleUnaryOperator() { // from class: V0.E
                                @Override // java.util.function.DoubleUnaryOperator
                                public final double applyAsDouble(double d10) {
                                    return ((Number) bVar.invoke(Double.valueOf(d10))).doubleValue();
                                }
                            }, oVar.f24706e, oVar.f24707f);
                        }
                    } else {
                        colorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
                    }
                } else if (oVar != null) {
                    fArrA = oVar.f24705d.a();
                    pVar = oVar.f24708g;
                    if (pVar != null) {
                        transferParameters = new ColorSpace.Rgb.TransferParameters(pVar.f24721b, pVar.f24722c, pVar.f24723d, pVar.f24724e, pVar.f24725f, pVar.f24726g, pVar.f24720a);
                    }
                    if (transferParameters != null) {
                        rgb2 = new ColorSpace.Rgb(oVar.f24659a, oVar.f24709h, fArrA, transferParameters);
                        rgb = rgb2;
                    } else {
                        String str2 = oVar.f24659a;
                        final W0.o.c cVar2 = oVar.l;
                        DoubleUnaryOperator doubleUnaryOperator2 = new DoubleUnaryOperator() { // from class: V0.D
                            @Override // java.util.function.DoubleUnaryOperator
                            public final double applyAsDouble(double d10) {
                                return ((Number) cVar2.invoke(Double.valueOf(d10))).doubleValue();
                            }
                        };
                        final W0.o.b bVar2 = oVar.f24715o;
                        rgb = new ColorSpace.Rgb(str2, oVar.f24709h, fArrA, doubleUnaryOperator2, new DoubleUnaryOperator() { // from class: V0.E
                            @Override // java.util.function.DoubleUnaryOperator
                            public final double applyAsDouble(double d10) {
                                return ((Number) bVar2.invoke(Double.valueOf(d10))).doubleValue();
                            }
                        }, oVar.f24706e, oVar.f24707f);
                    }
                } else {
                    colorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
                }
                return new C2541g(Bitmap.createBitmap((DisplayMetrics) null, i10, i11, configB, true, rgb));
            }
            colorSpace = ColorSpace.get(ColorSpace.Named.SMPTE_C);
        }
        rgb = colorSpace;
        return new C2541g(Bitmap.createBitmap((DisplayMetrics) null, i10, i11, configB, true, rgb));
    }

    public static final p158h6.f c(Context context, p276n6.l lVar, v vVar) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService(ConnectivityManager.class);
        if (connectivityManager == null || p235l2.a.a(context, "android.permission.ACCESS_NETWORK_STATE") != 0) {
            if (vVar != null) {
                vVar.h("NetworkObserver", 5, "Unable to register network observer.", null);
            }
            return new H1.n(7);
        }
        try {
            return new p158h6.h(connectivityManager, lVar);
        } catch (Exception e10) {
            if (vVar != null) {
                vVar.h("NetworkObserver", 6, null, new RuntimeException("Failed to register network observer.", e10));
            }
            return new H1.n(7);
        }
    }

    public static final boolean d(int i10, KeyEvent keyEvent) {
        return ((int) (p133g1.c.i(keyEvent) >> 32)) == i10;
    }

    public static int e(int i10, Context context, String str) {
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
    public static p086di.a f(final p308oi.l... lVarArr) {
        if (lVarArr.length > 0) {
            return new Comparator() { // from class: di.a
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    for (l lVar : lVarArr) {
                        int iG = o.g((Comparable) lVar.invoke(obj), (Comparable) lVar.invoke(obj2));
                        if (iG != 0) {
                            return iG;
                        }
                    }
                    return 0;
                }
            };
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    public static int g(Comparable comparable, Comparable comparable2) {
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

    public static void h(InterfaceC1449q interfaceC1449q) {
        if (interfaceC1449q != null) {
            try {
                interfaceC1449q.B();
            } catch (RemoteException unused) {
            }
        }
    }

    public static boolean i(InterfaceC1069b callableMemberDescriptor) {
        kotlin.jvm.internal.l.g(callableMemberDescriptor, "callableMemberDescriptor");
        if (!C1682h.f13517d.contains(callableMemberDescriptor.getName())) {
            return false;
        }
        if (p042bi.v.T(C1682h.f13516c, p232kj.d.c(callableMemberDescriptor)) && callableMemberDescriptor.g().isEmpty()) {
            return true;
        }
        if (!Bi.m.A(callableMemberDescriptor)) {
            return false;
        }
        Collection<? extends InterfaceC1069b> collectionK = callableMemberDescriptor.k();
        kotlin.jvm.internal.l.f(collectionK, "getOverriddenDescriptors(...)");
        Collection<? extends InterfaceC1069b> collection = collectionK;
        if (collection.isEmpty()) {
            return false;
        }
        for (InterfaceC1069b interfaceC1069b : collection) {
            kotlin.jvm.internal.l.d(interfaceC1069b);
            if (i(interfaceC1069b)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    public static final boolean j(C5058o c5058o) {
        MotionEvent motionEventA;
        ?? r10 = c5058o.f59518a;
        int size = ((Collection) r10).size();
        for (int i10 = 0; i10 < size; i10++) {
            if (((x) r10.get(i10)).f59539i != 2) {
                MotionEvent motionEventA2 = c5058o.a();
                if ((motionEventA2 == null || !motionEventA2.isFromSource(8194)) && ((motionEventA = c5058o.a()) == null || !motionEventA.isFromSource(1048584))) {
                    return false;
                }
            }
        }
        return true;
    }

    public static Comparable k(O1.f fVar, Comparable comparable) {
        return fVar.compareTo(comparable) <= 0 ? fVar : comparable;
    }

    public static final int l(si.c.a aVar, p425ui.f fVar) {
        kotlin.jvm.internal.l.g(aVar, "<this>");
        if (fVar.isEmpty()) {
            throw new IllegalArgumentException("Cannot get random in empty range: " + fVar);
        }
        int i10 = fVar.f76976a;
        int i11 = fVar.f76977b;
        if (i11 < Integer.MAX_VALUE) {
            return p387si.c.f75703b.c(i10, i11 + 1);
        }
        if (i10 <= Integer.MIN_VALUE) {
            return p387si.c.f75703b.b();
        }
        return p387si.c.f75703b.c(i10 - 1, i11) + 1;
    }

    public static final int m(int i10) {
        int i11 = 306783378 & i10;
        int i12 = 613566756 & i10;
        return (i10 & (-920350135)) | (i12 >> 1) | i11 | ((i11 << 1) & i12);
    }

    @Override // Re.Q
    public Object a() {
        switch (this.f44724a) {
            case 3:
                return Boolean.valueOf(((C5) C4739z5.f53934b.get()).a());
            default:
                return ((L4) I4.f53457b.get()).K();
        }
    }
}
