package J5;

import F5.h;
import F5.i;
import G5.n;
import android.annotation.SuppressLint;
import android.graphics.Rect;
import androidx.window.sidecar.SidecarDeviceState;
import androidx.window.sidecar.SidecarDisplayFeature;
import androidx.window.sidecar.SidecarWindowLayoutInfo;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p042bi.x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f9158b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f9159a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        @SuppressLint({"BanUncheckedReflection"})
        public static int a(SidecarDeviceState sidecarDeviceState) {
            l.g(sidecarDeviceState, "sidecarDeviceState");
            try {
                return sidecarDeviceState.posture;
            } catch (NoSuchFieldError unused) {
                try {
                    Object objInvoke = SidecarDeviceState.class.getMethod("getPosture", new Class[0]).invoke(sidecarDeviceState, new Object[0]);
                    l.e(objInvoke, "null cannot be cast to non-null type kotlin.Int");
                    return ((Integer) objInvoke).intValue();
                } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused2) {
                    return 0;
                }
            }
        }

        public static int b(SidecarDeviceState sidecarDeviceState) {
            l.g(sidecarDeviceState, "sidecarDeviceState");
            int iA = a(sidecarDeviceState);
            if (iA < 0 || iA > 4) {
                return 0;
            }
            return iA;
        }

        @SuppressLint({"BanUncheckedReflection"})
        public static List c(SidecarWindowLayoutInfo info) {
            x xVar = x.f36258a;
            l.g(info, "info");
            try {
                try {
                    List list = info.displayFeatures;
                    return list == null ? xVar : list;
                } catch (NoSuchFieldError unused) {
                    Object objInvoke = SidecarWindowLayoutInfo.class.getMethod("getDisplayFeatures", new Class[0]).invoke(info, new Object[0]);
                    l.e(objInvoke, "null cannot be cast to non-null type kotlin.collections.List<androidx.window.sidecar.SidecarDisplayFeature>");
                    return (List) objInvoke;
                }
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused2) {
            }
        }

        @SuppressLint({"BanUncheckedReflection"})
        public static void d(SidecarDeviceState sidecarDeviceState, int i10) {
            try {
                try {
                    sidecarDeviceState.posture = i10;
                } catch (NoSuchFieldError unused) {
                    SidecarDeviceState.class.getMethod("setPosture", Integer.TYPE).invoke(sidecarDeviceState, Integer.valueOf(i10));
                }
            } catch (IllegalAccessException unused2) {
                Unit unit = Unit.f62964a;
            } catch (NoSuchMethodException unused3) {
                Unit unit2 = Unit.f62964a;
            } catch (InvocationTargetException unused4) {
                Unit unit3 = Unit.f62964a;
            }
        }
    }

    public e(int i10) {
        i verificationMode = i.QUIET;
        l.g(verificationMode, "verificationMode");
        this.f9159a = verificationMode;
    }

    public static boolean a(SidecarDisplayFeature sidecarDisplayFeature, SidecarDisplayFeature sidecarDisplayFeature2) {
        if (l.c(sidecarDisplayFeature, sidecarDisplayFeature2)) {
            return true;
        }
        if (sidecarDisplayFeature == null || sidecarDisplayFeature2 == null || sidecarDisplayFeature.getType() != sidecarDisplayFeature2.getType()) {
            return false;
        }
        return l.c(sidecarDisplayFeature.getRect(), sidecarDisplayFeature2.getRect());
    }

    public static boolean b(List list, List list2) {
        if (list == list2) {
            return true;
        }
        if (list.size() == list2.size()) {
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (a((SidecarDisplayFeature) list.get(i10), (SidecarDisplayFeature) list2.get(i10))) {
                }
            }
            return true;
        }
        return false;
    }

    public static final boolean e(SidecarDisplayFeature require) {
        l.g(require, "$this$require");
        return require.getType() == 1 || require.getType() == 2;
    }

    public static final boolean f(SidecarDisplayFeature require) {
        l.g(require, "$this$require");
        return (require.getRect().width() == 0 && require.getRect().height() == 0) ? false : true;
    }

    public static final boolean g(SidecarDisplayFeature require) {
        l.g(require, "$this$require");
        return require.getType() != 1 || require.getRect().width() == 0 || require.getRect().height() == 0;
    }

    public static final boolean h(SidecarDisplayFeature require) {
        l.g(require, "$this$require");
        return require.getRect().left == 0 || require.getRect().top == 0;
    }

    public final n c(SidecarWindowLayoutInfo sidecarWindowLayoutInfo, SidecarDeviceState sidecarDeviceState) {
        if (sidecarWindowLayoutInfo == null) {
            return new n(x.f36258a);
        }
        SidecarDeviceState sidecarDeviceState2 = new SidecarDeviceState();
        a.d(sidecarDeviceState2, a.b(sidecarDeviceState));
        return new n(d(a.c(sidecarWindowLayoutInfo), sidecarDeviceState2));
    }

    public final ArrayList d(List list, SidecarDeviceState sidecarDeviceState) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            G5.c cVarI = i((SidecarDisplayFeature) it.next(), sidecarDeviceState);
            if (cVarI != null) {
                arrayList.add(cVarI);
            }
        }
        return arrayList;
    }

    public final G5.c i(SidecarDisplayFeature feature, SidecarDeviceState sidecarDeviceState) {
        G5.c.a aVar;
        G5.b.C0055b c0055b;
        l.g(feature, "feature");
        F5.a aVar2 = F5.a.f3876a;
        i verificationMode = this.f9159a;
        l.g(verificationMode, "verificationMode");
        SidecarDisplayFeature sidecarDisplayFeature = (SidecarDisplayFeature) new h(feature, verificationMode, aVar2).b1("Type must be either TYPE_FOLD or TYPE_HINGE", new J5.a()).b1("Feature bounds must not be 0", new b()).b1("TYPE_FOLD must have 0 area", new c()).b1("Feature be pinned to either left or top", new d()).F0();
        if (sidecarDisplayFeature == null) {
            return null;
        }
        int type = sidecarDisplayFeature.getType();
        if (type == 1) {
            aVar = G5.c.a.f5026b;
        } else {
            if (type != 2) {
                return null;
            }
            aVar = G5.c.a.f5027c;
        }
        int iB = a.b(sidecarDeviceState);
        if (iB == 0 || iB == 1) {
            return null;
        }
        if (iB != 2) {
            c0055b = G5.b.C0055b.f5020b;
            if (iB != 3 && iB == 4) {
                return null;
            }
        } else {
            c0055b = G5.b.C0055b.f5021c;
        }
        Rect rect = feature.getRect();
        l.f(rect, "getRect(...)");
        return new G5.c(new F5.b(rect), aVar, c0055b);
    }
}
