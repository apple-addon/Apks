package p138g6;

import D1.v;
import X5.n;
import Z5.f;
import Z5.h;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.l;
import p042bi.H;
import p042bi.y;
import p074d6.k;
import p096e6.b;
import p178i6.g;
import p178i6.o;
import p198j6.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f58635a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v f58636b;

    public c(n nVar, p178i6.n nVar2, v vVar) {
        this.f58635a = nVar;
        this.f58636b = vVar;
    }

    public static o c(k kVar, g gVar, b.a aVar, b.C0694b c0694b) {
        BitmapDrawable bitmapDrawable = new BitmapDrawable(gVar.f59590a.getResources(), c0694b.f58633a);
        f fVar = f.MEMORY_CACHE;
        Map<String, Object> map = c0694b.f58634b;
        Object obj = map.get("coil#disk_cache_key");
        String str = obj instanceof String ? (String) obj : null;
        Object obj2 = map.get("coil#is_sampled");
        Boolean bool = obj2 instanceof Boolean ? (Boolean) obj2 : null;
        boolean z10 = false;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        Bitmap.Config[] configArr = p276n6.g.f65741a;
        if (kVar != null && kVar.f56662g) {
            z10 = true;
        }
        return new o(bitmapDrawable, gVar, fVar, aVar, str, zBooleanValue, z10);
    }

    /* JADX WARN: Code duplicated, block: B:80:0x01af A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:81:0x01b0 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    public final b.C0694b a(g gVar, b.a aVar, p198j6.g gVar2, p198j6.f fVar) {
        String str;
        int i10;
        ?? Equals;
        if (gVar.f59603o.a()) {
            b bVarD = this.f58635a.d();
            b.C0694b c0694bB = bVarD != null ? bVarD.b(aVar) : null;
            if (c0694bB != null) {
                Bitmap bitmap = c0694bB.f58633a;
                Bitmap.Config config = bitmap.getConfig();
                if (config == null) {
                    config = Bitmap.Config.ARGB_8888;
                }
                boolean zB = p178i6.n.b(gVar, config);
                Object obj = gVar.f59591b;
                v vVar = this.f58636b;
                if (zB) {
                    Object obj2 = c0694bB.f58634b.get("coil#is_sampled");
                    Boolean bool = obj2 instanceof Boolean ? (Boolean) obj2 : null;
                    boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
                    if (gVar2.equals(p198j6.g.f60224c)) {
                        if (zBooleanValue) {
                            if (vVar != null) {
                                vVar.h("MemoryCacheService", 3, obj + ": Requested original size, but cached image is sampled.", null);
                            }
                        }
                        i10 = 1;
                        Equals = i10;
                    } else {
                        String str2 = aVar.f58632b.get("coil#transformation_size");
                        if (str2 != null) {
                            Equals = str2.equals(gVar2.toString());
                        } else {
                            int width = bitmap.getWidth();
                            int height = bitmap.getHeight();
                            a aVar2 = gVar2.f60225a;
                            int i11 = aVar2 instanceof a.C0719a ? ((a.C0719a) aVar2).f60219a : Integer.MAX_VALUE;
                            a aVar3 = gVar2.f60226b;
                            int i12 = aVar3 instanceof a.C0719a ? ((a.C0719a) aVar3).f60219a : Integer.MAX_VALUE;
                            double dA = h.a(width, height, i11, i12, fVar);
                            boolean zA = p276n6.f.a(gVar);
                            if (zA) {
                                double d10 = dA > 1.0d ? 1.0d : dA;
                                str = "MemoryCacheService";
                                if (Math.abs(((double) i11) - (((double) width) * d10)) <= 1.0d || Math.abs(((double) i12) - (d10 * ((double) height))) <= 1.0d) {
                                    i10 = 1;
                                } else {
                                    i10 = 1;
                                }
                                Equals = i10;
                            } else {
                                str = "MemoryCacheService";
                                if (i11 == Integer.MIN_VALUE || i11 == Integer.MAX_VALUE) {
                                    i10 = 1;
                                } else {
                                    i10 = 1;
                                    if (Math.abs(i11 - width) <= 1) {
                                    }
                                }
                                if (i12 != Integer.MIN_VALUE && i12 != Integer.MAX_VALUE && Math.abs(i12 - height) > i10) {
                                }
                                Equals = i10;
                            }
                            if (dA == 1.0d || zA) {
                                String str3 = str;
                                if (dA <= 1.0d || !zBooleanValue) {
                                    Equals = i10;
                                } else if (vVar != null) {
                                    vVar.h(str3, 3, obj + ": Cached image's request size (" + width + ", " + height + ") is smaller than the requested size (" + aVar2 + ", " + aVar3 + ", " + fVar + ").", null);
                                }
                            } else if (vVar != null) {
                                vVar.h(str, 3, obj + ": Cached image's request size (" + width + ", " + height + ") does not exactly match the requested size (" + aVar2 + ", " + aVar3 + ", " + fVar + ").", null);
                            }
                        }
                    }
                    if (Equals != 0) {
                        return c0694bB;
                    }
                    return null;
                }
                if (vVar != null) {
                    vVar.h("MemoryCacheService", 3, obj + ": Cached bitmap is hardware-backed, which is incompatible with the request.", null);
                }
                Equals = 0;
                if (Equals != 0) {
                    return c0694bB;
                }
                return null;
            }
        }
        return null;
    }

    public final b.a b(g gVar, Object obj, p178i6.k kVar, X5.c cVar) {
        String strA;
        Map linkedHashMap;
        List<Pair<b<? extends Object>, Class<? extends Object>>> list = this.f58635a.f25841h.f25791c;
        int size = list.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                strA = null;
                break;
            }
            Pair<b<? extends Object>, Class<? extends Object>> pair = list.get(i10);
            b<? extends Object> bVarComponent1 = pair.component1();
            if (pair.component2().isAssignableFrom(obj.getClass())) {
                l.e(bVarComponent1, "null cannot be cast to non-null type coil.key.Keyer<kotlin.Any>");
                strA = bVarComponent1.a(obj, kVar);
                if (strA != null) {
                    break;
                }
            }
            i10++;
        }
        if (strA == null) {
            return null;
        }
        Map<String, i6.l.b> map = gVar.f59612y.f59651a;
        boolean zIsEmpty = map.isEmpty();
        y yVar = y.f36259a;
        if (zIsEmpty) {
            linkedHashMap = yVar;
        } else {
            linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, i6.l.b> entry : map.entrySet()) {
                String str = entry.getValue().f59654b;
                if (str != null) {
                    linkedHashMap.put(entry.getKey(), str);
                }
            }
        }
        List<p238l6.c> list2 = gVar.f59596g;
        if (list2.isEmpty() && linkedHashMap.isEmpty()) {
            return new b.a(strA, yVar);
        }
        LinkedHashMap linkedHashMapB = H.B(linkedHashMap);
        if (!list2.isEmpty()) {
            int size2 = list2.size();
            for (int i11 = 0; i11 < size2; i11++) {
                linkedHashMapB.put(F9.c.a(i11, "coil#transformation_"), list2.get(i11).a());
            }
            linkedHashMapB.put("coil#transformation_size", kVar.f59639d.toString());
        }
        return new b.a(strA, linkedHashMapB);
    }
}
