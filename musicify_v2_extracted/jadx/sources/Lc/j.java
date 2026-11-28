package Lc;

import I.Q0;
import android.graphics.Bitmap;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;
import p103ed.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Bitmap.Config[] f11681d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Bitmap.Config[] f11682e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Bitmap.Config[] f11683f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Bitmap.Config[] f11684g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Bitmap.Config[] f11685h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f11686a = new c(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e<b, Bitmap> f11687b = new e<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f11688c = new HashMap();

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f11689a;

        static {
            int[] iArr = new int[Bitmap.Config.values().length];
            f11689a = iArr;
            try {
                iArr[Bitmap.Config.ARGB_8888.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11689a[Bitmap.Config.RGB_565.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11689a[Bitmap.Config.ARGB_4444.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f11689a[Bitmap.Config.ALPHA_8.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c f11690a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f11691b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Bitmap.Config f11692c;

        public b(c cVar) {
            this.f11690a = cVar;
        }

        @Override // Lc.i
        public final void a() {
            this.f11690a.A(this);
        }

        public final boolean equals(Object obj) {
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (this.f11691b == bVar.f11691b && l.b(this.f11692c, bVar.f11692c)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            int i10 = this.f11691b * 31;
            Bitmap.Config config = this.f11692c;
            return i10 + (config != null ? config.hashCode() : 0);
        }

        public final String toString() {
            return j.c(this.f11691b, this.f11692c);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c extends Q0 {
        public final i C() {
            return new b(this);
        }
    }

    static {
        Bitmap.Config[] configArr = (Bitmap.Config[]) Arrays.copyOf(new Bitmap.Config[]{Bitmap.Config.ARGB_8888, null}, 3);
        configArr[configArr.length - 1] = Bitmap.Config.RGBA_F16;
        f11681d = configArr;
        f11682e = configArr;
        f11683f = new Bitmap.Config[]{Bitmap.Config.RGB_565};
        f11684g = new Bitmap.Config[]{Bitmap.Config.ARGB_4444};
        f11685h = new Bitmap.Config[]{Bitmap.Config.ALPHA_8};
    }

    public static String c(int i10, Bitmap.Config config) {
        return "[" + i10 + "](" + config + ")";
    }

    public final void a(Integer num, Bitmap bitmap) {
        NavigableMap<Integer, Integer> navigableMapD = d(bitmap.getConfig());
        Integer num2 = navigableMapD.get(num);
        if (num2 != null) {
            if (num2.intValue() == 1) {
                navigableMapD.remove(num);
                return;
            } else {
                navigableMapD.put(num, Integer.valueOf(num2.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + num + ", removed: " + c(l.c(bitmap), bitmap.getConfig()) + ", this: " + this);
    }

    public final Bitmap b(int i10, int i11, Bitmap.Config config) {
        Bitmap.Config[] configArr;
        int iD = l.d(config) * i10 * i11;
        c cVar = this.f11686a;
        i iVarC = (i) ((ArrayDeque) cVar.f6668a).poll();
        if (iVarC == null) {
            iVarC = cVar.C();
        }
        b bVar = (b) iVarC;
        bVar.f11691b = iD;
        bVar.f11692c = config;
        if (Bitmap.Config.RGBA_F16.equals(config)) {
            configArr = f11682e;
        } else {
            int i12 = a.f11689a[config.ordinal()];
            if (i12 == 1) {
                configArr = f11681d;
            } else if (i12 == 2) {
                configArr = f11683f;
            } else if (i12 != 3) {
                configArr = i12 != 4 ? new Bitmap.Config[]{config} : f11685h;
            } else {
                configArr = f11684g;
            }
        }
        for (Bitmap.Config config2 : configArr) {
            Integer numCeilingKey = d(config2).ceilingKey(Integer.valueOf(iD));
            if (numCeilingKey != null && numCeilingKey.intValue() <= iD * 8) {
                if (numCeilingKey.intValue() == iD && (config2 != null ? config2.equals(config) : config == null)) {
                    break;
                    break;
                }
                cVar.A(bVar);
                int iIntValue = numCeilingKey.intValue();
                i iVarC2 = (i) ((ArrayDeque) cVar.f6668a).poll();
                if (iVarC2 == null) {
                    iVarC2 = cVar.C();
                }
                bVar = (b) iVarC2;
                bVar.f11691b = iIntValue;
                bVar.f11692c = config2;
                break;
            }
        }
        Bitmap bitmapA = this.f11687b.a(bVar);
        if (bitmapA != null) {
            a(Integer.valueOf(bVar.f11691b), bitmapA);
            bitmapA.reconfigure(i10, i11, config);
        }
        return bitmapA;
    }

    public final NavigableMap<Integer, Integer> d(Bitmap.Config config) {
        HashMap map = this.f11688c;
        NavigableMap<Integer, Integer> navigableMap = (NavigableMap) map.get(config);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        map.put(config, treeMap);
        return treeMap;
    }

    public final void e(Bitmap bitmap) {
        int iC = l.c(bitmap);
        Bitmap.Config config = bitmap.getConfig();
        c cVar = this.f11686a;
        i iVarC = (i) ((ArrayDeque) cVar.f6668a).poll();
        if (iVarC == null) {
            iVarC = cVar.C();
        }
        b bVar = (b) iVarC;
        bVar.f11691b = iC;
        bVar.f11692c = config;
        this.f11687b.b(bVar, bitmap);
        NavigableMap<Integer, Integer> navigableMapD = d(bitmap.getConfig());
        Integer num = navigableMapD.get(Integer.valueOf(bVar.f11691b));
        navigableMapD.put(Integer.valueOf(bVar.f11691b), Integer.valueOf(num != null ? 1 + num.intValue() : 1));
    }

    public final String toString() {
        StringBuilder sbC = G3.f.c("SizeConfigStrategy{groupedMap=");
        sbC.append(this.f11687b);
        sbC.append(", sortedSizes=(");
        HashMap map = this.f11688c;
        for (Map.Entry entry : map.entrySet()) {
            sbC.append(entry.getKey());
            sbC.append('[');
            sbC.append(entry.getValue());
            sbC.append("], ");
        }
        if (!map.isEmpty()) {
            sbC.replace(sbC.length() - 2, sbC.length(), "");
        }
        sbC.append(")}");
        return sbC.toString();
    }
}
