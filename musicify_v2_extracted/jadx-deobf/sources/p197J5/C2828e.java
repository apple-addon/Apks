package p197J5;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import androidx.window.sidecar.SidecarDeviceState;
import androidx.window.sidecar.SidecarDisplayFeature;
import androidx.window.sidecar.SidecarWindowLayoutInfo;
import bi.C10085x;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p114F5.C1279a;
import p114F5.C1280b;
import p114F5.C1286h;
import p114F5.EnumC1287i;
import p135G5.C1547c;
import p135G5.C1558n;
import p135G5.InterfaceC1546b;

/* JADX INFO: renamed from: J5.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2828e {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f9269b = 0;

    /* JADX INFO: renamed from: a */
    public final EnumC1287i f9270a;

    /* JADX INFO: renamed from: J5.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        @SuppressLint({"BanUncheckedReflection"})
        /* JADX INFO: renamed from: a */
        public static int m4679a(SidecarDeviceState sidecarDeviceState) {
            C19981l.m26525g(sidecarDeviceState, "sidecarDeviceState");
            try {
                return sidecarDeviceState.posture;
            } catch (NoSuchFieldError unused) {
                try {
                    Object objInvoke = SidecarDeviceState.class.getMethod("getPosture", new Class[0]).invoke(sidecarDeviceState, new Object[0]);
                    C19981l.m26523e(objInvoke, "null cannot be cast to non-null type kotlin.Int");
                    return ((Integer) objInvoke).intValue();
                } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused2) {
                    return 0;
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public static int m4680b(SidecarDeviceState sidecarDeviceState) {
            C19981l.m26525g(sidecarDeviceState, "sidecarDeviceState");
            int iM4679a = m4679a(sidecarDeviceState);
            if (iM4679a < 0 || iM4679a > 4) {
                return 0;
            }
            return iM4679a;
        }

        @SuppressLint({"BanUncheckedReflection"})
        /* JADX INFO: renamed from: c */
        public static List m4681c(SidecarWindowLayoutInfo info) {
            C10085x c10085x = C10085x.f36819a;
            C19981l.m26525g(info, "info");
            try {
                try {
                    List list = info.displayFeatures;
                    return list == null ? c10085x : list;
                } catch (NoSuchFieldError unused) {
                    Object objInvoke = SidecarWindowLayoutInfo.class.getMethod("getDisplayFeatures", new Class[0]).invoke(info, new Object[0]);
                    C19981l.m26523e(objInvoke, "null cannot be cast to non-null type kotlin.collections.List<androidx.window.sidecar.SidecarDisplayFeature>");
                    return (List) objInvoke;
                }
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused2) {
            }
        }

        @SuppressLint({"BanUncheckedReflection"})
        /* JADX INFO: renamed from: d */
        public static void m4682d(SidecarDeviceState sidecarDeviceState, int i10) {
            try {
                try {
                    sidecarDeviceState.posture = i10;
                } catch (NoSuchFieldError unused) {
                    SidecarDeviceState.class.getMethod("setPosture", Integer.TYPE).invoke(sidecarDeviceState, Integer.valueOf(i10));
                }
            } catch (IllegalAccessException unused2) {
                Unit unit = Unit.f64582a;
            } catch (NoSuchMethodException unused3) {
                Unit unit2 = Unit.f64582a;
            } catch (InvocationTargetException unused4) {
                Unit unit3 = Unit.f64582a;
            }
        }
    }

    public C2828e(int i10) {
        EnumC1287i verificationMode = EnumC1287i.QUIET;
        C19981l.m26525g(verificationMode, "verificationMode");
        this.f9270a = verificationMode;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m4670a(SidecarDisplayFeature sidecarDisplayFeature, SidecarDisplayFeature sidecarDisplayFeature2) {
        if (C19981l.m26521c(sidecarDisplayFeature, sidecarDisplayFeature2)) {
            return true;
        }
        if (sidecarDisplayFeature == null || sidecarDisplayFeature2 == null || sidecarDisplayFeature.getType() != sidecarDisplayFeature2.getType()) {
            return false;
        }
        return C19981l.m26521c(sidecarDisplayFeature.getRect(), sidecarDisplayFeature2.getRect());
    }

    /* JADX INFO: renamed from: b */
    public static boolean m4671b(List list, List list2) {
        if (list == list2) {
            return true;
        }
        if (list.size() == list2.size()) {
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (m4670a((SidecarDisplayFeature) list.get(i10), (SidecarDisplayFeature) list2.get(i10))) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m4672e(SidecarDisplayFeature require) {
        C19981l.m26525g(require, "$this$require");
        return require.getType() == 1 || require.getType() == 2;
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m4673f(SidecarDisplayFeature require) {
        C19981l.m26525g(require, "$this$require");
        return (require.getRect().width() == 0 && require.getRect().height() == 0) ? false : true;
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m4674g(SidecarDisplayFeature require) {
        C19981l.m26525g(require, "$this$require");
        return require.getType() != 1 || require.getRect().width() == 0 || require.getRect().height() == 0;
    }

    /* JADX INFO: renamed from: h */
    public static final boolean m4675h(SidecarDisplayFeature require) {
        C19981l.m26525g(require, "$this$require");
        return require.getRect().left == 0 || require.getRect().top == 0;
    }

    /* JADX INFO: renamed from: c */
    public final C1558n m4676c(SidecarWindowLayoutInfo sidecarWindowLayoutInfo, SidecarDeviceState sidecarDeviceState) {
        if (sidecarWindowLayoutInfo == null) {
            return new C1558n(C10085x.f36819a);
        }
        SidecarDeviceState sidecarDeviceState2 = new SidecarDeviceState();
        a.m4682d(sidecarDeviceState2, a.m4680b(sidecarDeviceState));
        return new C1558n(m4677d(a.m4681c(sidecarWindowLayoutInfo), sidecarDeviceState2));
    }

    /* JADX INFO: renamed from: d */
    public final ArrayList m4677d(List list, SidecarDeviceState sidecarDeviceState) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C1547c c1547cM4678i = m4678i((SidecarDisplayFeature) it.next(), sidecarDeviceState);
            if (c1547cM4678i != null) {
                arrayList.add(c1547cM4678i);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: i */
    public final C1547c m4678i(SidecarDisplayFeature feature, SidecarDeviceState sidecarDeviceState) {
        C1547c.a aVar;
        InterfaceC1546b.b bVar;
        C19981l.m26525g(feature, "feature");
        C1279a c1279a = C1279a.f3889a;
        EnumC1287i verificationMode = this.f9270a;
        C19981l.m26525g(verificationMode, "verificationMode");
        SidecarDisplayFeature sidecarDisplayFeature = (SidecarDisplayFeature) new C1286h(feature, verificationMode, c1279a).mo2245b1("Type must be either TYPE_FOLD or TYPE_HINGE", new C2824a()).mo2245b1("Feature bounds must not be 0", new C2825b()).mo2245b1("TYPE_FOLD must have 0 area", new C2826c()).mo2245b1("Feature be pinned to either left or top", new C2827d()).mo2244F0();
        if (sidecarDisplayFeature == null) {
            return null;
        }
        int type = sidecarDisplayFeature.getType();
        if (type == 1) {
            aVar = C1547c.a.f5064b;
        } else {
            if (type != 2) {
                return null;
            }
            aVar = C1547c.a.f5065c;
        }
        int iM4680b = a.m4680b(sidecarDeviceState);
        if (iM4680b == 0 || iM4680b == 1) {
            return null;
        }
        if (iM4680b != 2) {
            bVar = InterfaceC1546b.b.f5058b;
            if (iM4680b != 3 && iM4680b == 4) {
                return null;
            }
        } else {
            bVar = InterfaceC1546b.b.f5059c;
        }
        Rect rect = feature.getRect();
        C19981l.m26524f(rect, "getRect(...)");
        return new C1547c(new C1280b(rect), aVar, bVar);
    }
}
