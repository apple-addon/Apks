package p654g6;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import bi.C10056H;
import bi.C10086y;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import p067D1.C0767v;
import p118F9.C1357c;
import p483X5.C7675n;
import p483X5.InterfaceC7664c;
import p523Z5.C8221h;
import p523Z5.EnumC8219f;
import p597d6.C18062k;
import p616e6.InterfaceC18243b;
import p688i6.C19102g;
import p688i6.C19106k;
import p688i6.C19107l;
import p688i6.C19109n;
import p688i6.C19110o;
import p708j6.AbstractC19315a;
import p708j6.C19321g;
import p708j6.EnumC19320f;
import p746l6.InterfaceC20130c;
import p775n6.C20757f;
import p775n6.C20758g;

/* JADX INFO: renamed from: g6.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18677c {

    /* JADX INFO: renamed from: a */
    public final C7675n f60190a;

    /* JADX INFO: renamed from: b */
    public final C0767v f60191b;

    public C18677c(C7675n c7675n, C19109n c19109n, C0767v c0767v) {
        this.f60190a = c7675n;
        this.f60191b = c0767v;
    }

    /* JADX INFO: renamed from: c */
    public static C19110o m24806c(C18062k c18062k, C19102g c19102g, InterfaceC18676b.a aVar, InterfaceC18676b.b bVar) {
        BitmapDrawable bitmapDrawable = new BitmapDrawable(c19102g.f61153a.getResources(), bVar.f60188a);
        EnumC8219f enumC8219f = EnumC8219f.MEMORY_CACHE;
        Map<String, Object> map = bVar.f60189b;
        Object obj = map.get("coil#disk_cache_key");
        String str = obj instanceof String ? (String) obj : null;
        Object obj2 = map.get("coil#is_sampled");
        Boolean bool = obj2 instanceof Boolean ? (Boolean) obj2 : null;
        boolean z10 = false;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        Bitmap.Config[] configArr = C20758g.f67397a;
        if (c18062k != null && c18062k.f58166g) {
            z10 = true;
        }
        return new C19110o(bitmapDrawable, c19102g, enumC8219f, aVar, str, zBooleanValue, z10);
    }

    /* JADX WARN: Code duplicated, block: B:80:0x01af A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:81:0x01b0 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX INFO: renamed from: a */
    public final InterfaceC18676b.b m24807a(C19102g c19102g, InterfaceC18676b.a aVar, C19321g c19321g, EnumC19320f enumC19320f) {
        String str;
        int i10;
        ?? Equals;
        if (c19102g.f61167o.m25305a()) {
            InterfaceC18676b interfaceC18676bM10209d = this.f60190a.m10209d();
            InterfaceC18676b.b bVarMo24804b = interfaceC18676bM10209d != null ? interfaceC18676bM10209d.mo24804b(aVar) : null;
            if (bVarMo24804b != null) {
                Bitmap bitmap = bVarMo24804b.f60188a;
                Bitmap.Config config = bitmap.getConfig();
                if (config == null) {
                    config = Bitmap.Config.ARGB_8888;
                }
                boolean zM25317b = C19109n.m25317b(c19102g, config);
                Object obj = c19102g.f61154b;
                C0767v c0767v = this.f60191b;
                if (zM25317b) {
                    Object obj2 = bVarMo24804b.f60189b.get("coil#is_sampled");
                    Boolean bool = obj2 instanceof Boolean ? (Boolean) obj2 : null;
                    boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
                    if (c19321g.equals(C19321g.f61795c)) {
                        if (zBooleanValue) {
                            if (c0767v != null) {
                                c0767v.m1402h("MemoryCacheService", 3, obj + ": Requested original size, but cached image is sampled.", null);
                            }
                        }
                        i10 = 1;
                        Equals = i10;
                    } else {
                        String str2 = aVar.f60187b.get("coil#transformation_size");
                        if (str2 != null) {
                            Equals = str2.equals(c19321g.toString());
                        } else {
                            int width = bitmap.getWidth();
                            int height = bitmap.getHeight();
                            AbstractC19315a abstractC19315a = c19321g.f61796a;
                            int i11 = abstractC19315a instanceof AbstractC19315a.a ? ((AbstractC19315a.a) abstractC19315a).f61790a : Integer.MAX_VALUE;
                            AbstractC19315a abstractC19315a2 = c19321g.f61797b;
                            int i12 = abstractC19315a2 instanceof AbstractC19315a.a ? ((AbstractC19315a.a) abstractC19315a2).f61790a : Integer.MAX_VALUE;
                            double dM10761a = C8221h.m10761a(width, height, i11, i12, enumC19320f);
                            boolean zM27347a = C20757f.m27347a(c19102g);
                            if (zM27347a) {
                                double d10 = dM10761a > 1.0d ? 1.0d : dM10761a;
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
                            if (dM10761a == 1.0d || zM27347a) {
                                String str3 = str;
                                if (dM10761a <= 1.0d || !zBooleanValue) {
                                    Equals = i10;
                                } else if (c0767v != null) {
                                    c0767v.m1402h(str3, 3, obj + ": Cached image's request size (" + width + ", " + height + ") is smaller than the requested size (" + abstractC19315a + ", " + abstractC19315a2 + ", " + enumC19320f + ").", null);
                                }
                            } else if (c0767v != null) {
                                c0767v.m1402h(str, 3, obj + ": Cached image's request size (" + width + ", " + height + ") does not exactly match the requested size (" + abstractC19315a + ", " + abstractC19315a2 + ", " + enumC19320f + ").", null);
                            }
                        }
                    }
                    if (Equals != 0) {
                        return bVarMo24804b;
                    }
                    return null;
                }
                if (c0767v != null) {
                    c0767v.m1402h("MemoryCacheService", 3, obj + ": Cached bitmap is hardware-backed, which is incompatible with the request.", null);
                }
                Equals = 0;
                if (Equals != 0) {
                    return bVarMo24804b;
                }
                return null;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC18676b.a m24808b(C19102g c19102g, Object obj, C19106k c19106k, InterfaceC7664c interfaceC7664c) {
        String strMo24255a;
        Map linkedHashMap;
        List<Pair<InterfaceC18243b<? extends Object>, Class<? extends Object>>> list = this.f60190a.f26190h.f26140c;
        int size = list.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                strMo24255a = null;
                break;
            }
            Pair<InterfaceC18243b<? extends Object>, Class<? extends Object>> pair = list.get(i10);
            InterfaceC18243b<? extends Object> interfaceC18243bComponent1 = pair.component1();
            if (pair.component2().isAssignableFrom(obj.getClass())) {
                C19981l.m26523e(interfaceC18243bComponent1, "null cannot be cast to non-null type coil.key.Keyer<kotlin.Any>");
                strMo24255a = interfaceC18243bComponent1.mo24255a(obj, c19106k);
                if (strMo24255a != null) {
                    break;
                }
            }
            i10++;
        }
        if (strMo24255a == null) {
            return null;
        }
        Map<String, C19107l.b> map = c19102g.f61177y.f61219a;
        boolean zIsEmpty = map.isEmpty();
        C10086y c10086y = C10086y.f36820a;
        if (zIsEmpty) {
            linkedHashMap = c10086y;
        } else {
            linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, C19107l.b> entry : map.entrySet()) {
                String str = entry.getValue().f61222b;
                if (str != null) {
                    linkedHashMap.put(entry.getKey(), str);
                }
            }
        }
        List<InterfaceC20130c> list2 = c19102g.f61159g;
        if (list2.isEmpty() && linkedHashMap.isEmpty()) {
            return new InterfaceC18676b.a(strMo24255a, c10086y);
        }
        LinkedHashMap linkedHashMapM14321B = C10056H.m14321B(linkedHashMap);
        if (!list2.isEmpty()) {
            int size2 = list2.size();
            for (int i11 = 0; i11 < size2; i11++) {
                linkedHashMapM14321B.put(C1357c.m2282a(i11, "coil#transformation_"), list2.get(i11).mo8649a());
            }
            linkedHashMapM14321B.put("coil#transformation_size", c19106k.f61206d.toString());
        }
        return new InterfaceC18676b.a(strMo24255a, linkedHashMapM14321B);
    }
}
