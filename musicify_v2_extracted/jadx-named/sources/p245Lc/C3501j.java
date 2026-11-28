package p245Lc;

import android.graphics.Bitmap;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;
import p133G3.C1491f;
import p170I.AbstractC2074Q0;
import p622ed.C18279l;

/* JADX INFO: renamed from: Lc.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3501j {

    /* JADX INFO: renamed from: d */
    public static final Bitmap.Config[] f11816d;

    /* JADX INFO: renamed from: e */
    public static final Bitmap.Config[] f11817e;

    /* JADX INFO: renamed from: f */
    public static final Bitmap.Config[] f11818f;

    /* JADX INFO: renamed from: g */
    public static final Bitmap.Config[] f11819g;

    /* JADX INFO: renamed from: h */
    public static final Bitmap.Config[] f11820h;

    /* JADX INFO: renamed from: a */
    public final c f11821a = new c(1);

    /* JADX INFO: renamed from: b */
    public final C3496e<b, Bitmap> f11822b = new C3496e<>();

    /* JADX INFO: renamed from: c */
    public final HashMap f11823c = new HashMap();

    /* JADX INFO: renamed from: Lc.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f11824a;

        static {
            int[] iArr = new int[Bitmap.Config.values().length];
            f11824a = iArr;
            try {
                iArr[Bitmap.Config.ARGB_8888.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11824a[Bitmap.Config.RGB_565.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11824a[Bitmap.Config.ARGB_4444.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f11824a[Bitmap.Config.ALPHA_8.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: Lc.j$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC3500i {

        /* JADX INFO: renamed from: a */
        public final c f11825a;

        /* JADX INFO: renamed from: b */
        public int f11826b;

        /* JADX INFO: renamed from: c */
        public Bitmap.Config f11827c;

        public b(c cVar) {
            this.f11825a = cVar;
        }

        @Override // p245Lc.InterfaceC3500i
        /* JADX INFO: renamed from: a */
        public final void mo5430a() {
            this.f11825a.m3423A(this);
        }

        public final boolean equals(Object obj) {
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (this.f11826b == bVar.f11826b && C18279l.m24289b(this.f11827c, bVar.f11827c)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            int i10 = this.f11826b * 31;
            Bitmap.Config config = this.f11827c;
            return i10 + (config != null ? config.hashCode() : 0);
        }

        public final String toString() {
            return C3501j.m5434c(this.f11826b, this.f11827c);
        }
    }

    /* JADX INFO: renamed from: Lc.j$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c extends AbstractC2074Q0 {
        /* JADX INFO: renamed from: C */
        public final InterfaceC3500i m5439C() {
            return new b(this);
        }
    }

    static {
        Bitmap.Config[] configArr = (Bitmap.Config[]) Arrays.copyOf(new Bitmap.Config[]{Bitmap.Config.ARGB_8888, null}, 3);
        configArr[configArr.length - 1] = Bitmap.Config.RGBA_F16;
        f11816d = configArr;
        f11817e = configArr;
        f11818f = new Bitmap.Config[]{Bitmap.Config.RGB_565};
        f11819g = new Bitmap.Config[]{Bitmap.Config.ARGB_4444};
        f11820h = new Bitmap.Config[]{Bitmap.Config.ALPHA_8};
    }

    /* JADX INFO: renamed from: c */
    public static String m5434c(int i10, Bitmap.Config config) {
        return "[" + i10 + "](" + config + ")";
    }

    /* JADX INFO: renamed from: a */
    public final void m5435a(Integer num, Bitmap bitmap) {
        NavigableMap<Integer, Integer> navigableMapM5437d = m5437d(bitmap.getConfig());
        Integer num2 = navigableMapM5437d.get(num);
        if (num2 != null) {
            if (num2.intValue() == 1) {
                navigableMapM5437d.remove(num);
                return;
            } else {
                navigableMapM5437d.put(num, Integer.valueOf(num2.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + num + ", removed: " + m5434c(C18279l.m24290c(bitmap), bitmap.getConfig()) + ", this: " + this);
    }

    /* JADX INFO: renamed from: b */
    public final Bitmap m5436b(int i10, int i11, Bitmap.Config config) {
        Bitmap.Config[] configArr;
        int iM24291d = C18279l.m24291d(config) * i10 * i11;
        c cVar = this.f11821a;
        InterfaceC3500i interfaceC3500iM5439C = (InterfaceC3500i) ((ArrayDeque) cVar.f6733a).poll();
        if (interfaceC3500iM5439C == null) {
            interfaceC3500iM5439C = cVar.m5439C();
        }
        b bVar = (b) interfaceC3500iM5439C;
        bVar.f11826b = iM24291d;
        bVar.f11827c = config;
        if (Bitmap.Config.RGBA_F16.equals(config)) {
            configArr = f11817e;
        } else {
            int i12 = a.f11824a[config.ordinal()];
            if (i12 == 1) {
                configArr = f11816d;
            } else if (i12 == 2) {
                configArr = f11818f;
            } else if (i12 != 3) {
                configArr = i12 != 4 ? new Bitmap.Config[]{config} : f11820h;
            } else {
                configArr = f11819g;
            }
        }
        for (Bitmap.Config config2 : configArr) {
            Integer numCeilingKey = m5437d(config2).ceilingKey(Integer.valueOf(iM24291d));
            if (numCeilingKey != null && numCeilingKey.intValue() <= iM24291d * 8) {
                if (numCeilingKey.intValue() == iM24291d && (config2 != null ? config2.equals(config) : config == null)) {
                    break;
                    break;
                }
                cVar.m3423A(bVar);
                int iIntValue = numCeilingKey.intValue();
                InterfaceC3500i interfaceC3500iM5439C2 = (InterfaceC3500i) ((ArrayDeque) cVar.f6733a).poll();
                if (interfaceC3500iM5439C2 == null) {
                    interfaceC3500iM5439C2 = cVar.m5439C();
                }
                bVar = (b) interfaceC3500iM5439C2;
                bVar.f11826b = iIntValue;
                bVar.f11827c = config2;
                break;
            }
        }
        Bitmap bitmapM5419a = this.f11822b.m5419a(bVar);
        if (bitmapM5419a != null) {
            m5435a(Integer.valueOf(bVar.f11826b), bitmapM5419a);
            bitmapM5419a.reconfigure(i10, i11, config);
        }
        return bitmapM5419a;
    }

    /* JADX INFO: renamed from: d */
    public final NavigableMap<Integer, Integer> m5437d(Bitmap.Config config) {
        HashMap map = this.f11823c;
        NavigableMap<Integer, Integer> navigableMap = (NavigableMap) map.get(config);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        map.put(config, treeMap);
        return treeMap;
    }

    /* JADX INFO: renamed from: e */
    public final void m5438e(Bitmap bitmap) {
        int iM24290c = C18279l.m24290c(bitmap);
        Bitmap.Config config = bitmap.getConfig();
        c cVar = this.f11821a;
        InterfaceC3500i interfaceC3500iM5439C = (InterfaceC3500i) ((ArrayDeque) cVar.f6733a).poll();
        if (interfaceC3500iM5439C == null) {
            interfaceC3500iM5439C = cVar.m5439C();
        }
        b bVar = (b) interfaceC3500iM5439C;
        bVar.f11826b = iM24290c;
        bVar.f11827c = config;
        this.f11822b.m5420b(bVar, bitmap);
        NavigableMap<Integer, Integer> navigableMapM5437d = m5437d(bitmap.getConfig());
        Integer num = navigableMapM5437d.get(Integer.valueOf(bVar.f11826b));
        navigableMapM5437d.put(Integer.valueOf(bVar.f11826b), Integer.valueOf(num != null ? 1 + num.intValue() : 1));
    }

    public final String toString() {
        StringBuilder sbM2562c = C1491f.m2562c("SizeConfigStrategy{groupedMap=");
        sbM2562c.append(this.f11822b);
        sbM2562c.append(", sortedSizes=(");
        HashMap map = this.f11823c;
        for (Map.Entry entry : map.entrySet()) {
            sbM2562c.append(entry.getKey());
            sbM2562c.append('[');
            sbM2562c.append(entry.getValue());
            sbM2562c.append("], ");
        }
        if (!map.isEmpty()) {
            sbM2562c.replace(sbM2562c.length() - 2, sbM2562c.length(), "");
        }
        sbM2562c.append(")}");
        return sbM2562c.toString();
    }
}
