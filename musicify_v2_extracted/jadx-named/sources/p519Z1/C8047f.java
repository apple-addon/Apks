package p519Z1;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import p138G8.C1592m;
import p174I3.C2202W;
import p541a2.C8378a;
import p541a2.C8379b;
import p541a2.C8380c;
import p541a2.C8383f;
import p541a2.C8384g;
import p541a2.C8385h;
import p541a2.C8386i;
import p541a2.C8387j;
import p573c2.C10111e;

/* JADX INFO: renamed from: Z1.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C8047f {

    /* JADX INFO: renamed from: a */
    public C2202W f27986a;

    /* JADX INFO: renamed from: b */
    public boolean f27987b = true;

    /* JADX INFO: renamed from: c */
    public final HashMap<Object, InterfaceC8046e> f27988c;

    /* JADX INFO: renamed from: d */
    public final HashMap<Object, C8045d> f27989d;

    /* JADX INFO: renamed from: e */
    public final HashMap<String, ArrayList<String>> f27990e;

    /* JADX INFO: renamed from: f */
    public final C8042a f27991f;

    /* JADX INFO: renamed from: g */
    public int f27992g;

    /* JADX INFO: renamed from: h */
    public final ArrayList<Object> f27993h;

    /* JADX INFO: renamed from: i */
    public final ArrayList<C10111e> f27994i;

    /* JADX INFO: renamed from: j */
    public boolean f27995j;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: Z1.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ a[] $VALUES;
        public static final a PACKED;
        public static final a SPREAD;
        public static final a SPREAD_INSIDE;
        public static Map<String, a> chainMap;
        public static Map<String, Integer> valueMap;

        static {
            a aVar = new a("SPREAD", 0);
            SPREAD = aVar;
            a aVar2 = new a("SPREAD_INSIDE", 1);
            SPREAD_INSIDE = aVar2;
            a aVar3 = new a("PACKED", 2);
            PACKED = aVar3;
            $VALUES = new a[]{aVar, aVar2, aVar3};
            chainMap = new HashMap();
            valueMap = new HashMap();
            chainMap.put("packed", aVar3);
            chainMap.put("spread_inside", aVar2);
            chainMap.put("spread", aVar);
            valueMap.put("packed", 2);
            valueMap.put("spread_inside", 1);
            valueMap.put("spread", 0);
        }

        public a() {
            throw null;
        }

        /* JADX INFO: renamed from: a */
        public static int m10599a(String str) {
            if (valueMap.containsKey(str)) {
                return valueMap.get(str).intValue();
            }
            return -1;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: Z1.f$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        private static final /* synthetic */ b[] $VALUES;
        public static final b BASELINE_TO_BASELINE;
        public static final b BASELINE_TO_BOTTOM;
        public static final b BASELINE_TO_TOP;
        public static final b BOTTOM_TO_BASELINE;
        public static final b BOTTOM_TO_BOTTOM;
        public static final b BOTTOM_TO_TOP;
        public static final b CENTER_HORIZONTALLY;
        public static final b CENTER_VERTICALLY;
        public static final b CIRCULAR_CONSTRAINT;
        public static final b END_TO_END;
        public static final b END_TO_START;
        public static final b LEFT_TO_LEFT;
        public static final b LEFT_TO_RIGHT;
        public static final b RIGHT_TO_LEFT;
        public static final b RIGHT_TO_RIGHT;
        public static final b START_TO_END;
        public static final b START_TO_START;
        public static final b TOP_TO_BASELINE;
        public static final b TOP_TO_BOTTOM;
        public static final b TOP_TO_TOP;

        static {
            b bVar = new b("LEFT_TO_LEFT", 0);
            LEFT_TO_LEFT = bVar;
            b bVar2 = new b("LEFT_TO_RIGHT", 1);
            LEFT_TO_RIGHT = bVar2;
            b bVar3 = new b("RIGHT_TO_LEFT", 2);
            RIGHT_TO_LEFT = bVar3;
            b bVar4 = new b("RIGHT_TO_RIGHT", 3);
            RIGHT_TO_RIGHT = bVar4;
            b bVar5 = new b("START_TO_START", 4);
            START_TO_START = bVar5;
            b bVar6 = new b("START_TO_END", 5);
            START_TO_END = bVar6;
            b bVar7 = new b("END_TO_START", 6);
            END_TO_START = bVar7;
            b bVar8 = new b("END_TO_END", 7);
            END_TO_END = bVar8;
            b bVar9 = new b("TOP_TO_TOP", 8);
            TOP_TO_TOP = bVar9;
            b bVar10 = new b("TOP_TO_BOTTOM", 9);
            TOP_TO_BOTTOM = bVar10;
            b bVar11 = new b("TOP_TO_BASELINE", 10);
            TOP_TO_BASELINE = bVar11;
            b bVar12 = new b("BOTTOM_TO_TOP", 11);
            BOTTOM_TO_TOP = bVar12;
            b bVar13 = new b("BOTTOM_TO_BOTTOM", 12);
            BOTTOM_TO_BOTTOM = bVar13;
            b bVar14 = new b("BOTTOM_TO_BASELINE", 13);
            BOTTOM_TO_BASELINE = bVar14;
            b bVar15 = new b("BASELINE_TO_BASELINE", 14);
            BASELINE_TO_BASELINE = bVar15;
            b bVar16 = new b("BASELINE_TO_TOP", 15);
            BASELINE_TO_TOP = bVar16;
            b bVar17 = new b("BASELINE_TO_BOTTOM", 16);
            BASELINE_TO_BOTTOM = bVar17;
            b bVar18 = new b("CENTER_HORIZONTALLY", 17);
            CENTER_HORIZONTALLY = bVar18;
            b bVar19 = new b("CENTER_VERTICALLY", 18);
            CENTER_VERTICALLY = bVar19;
            b bVar20 = new b("CIRCULAR_CONSTRAINT", 19);
            CIRCULAR_CONSTRAINT = bVar20;
            $VALUES = new b[]{bVar, bVar2, bVar3, bVar4, bVar5, bVar6, bVar7, bVar8, bVar9, bVar10, bVar11, bVar12, bVar13, bVar14, bVar15, bVar16, bVar17, bVar18, bVar19, bVar20};
        }

        public b() {
            throw null;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: Z1.f$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {
        private static final /* synthetic */ c[] $VALUES;
        public static final c BOTTOM;
        public static final c END;
        public static final c LEFT;
        public static final c RIGHT;
        public static final c START;
        public static final c TOP;

        static {
            c cVar = new c("LEFT", 0);
            LEFT = cVar;
            c cVar2 = new c("RIGHT", 1);
            RIGHT = cVar2;
            c cVar3 = new c("START", 2);
            START = cVar3;
            c cVar4 = new c("END", 3);
            END = cVar4;
            c cVar5 = new c("TOP", 4);
            TOP = cVar5;
            c cVar6 = new c("BOTTOM", 5);
            BOTTOM = cVar6;
            $VALUES = new c[]{cVar, cVar2, cVar3, cVar4, cVar5, cVar6};
        }

        public c() {
            throw null;
        }

        public static c valueOf(String str) {
            return (c) Enum.valueOf(c.class, str);
        }

        public static c[] values() {
            return (c[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: Z1.f$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d {
        private static final /* synthetic */ d[] $VALUES;
        public static final d ALIGN_HORIZONTALLY;
        public static final d ALIGN_VERTICALLY;
        public static final d BARRIER;
        public static final d COLUMN;
        public static final d FLOW;
        public static final d GRID;
        public static final d HORIZONTAL_CHAIN;
        public static final d HORIZONTAL_FLOW;
        public static final d LAYER;
        public static final d ROW;
        public static final d VERTICAL_CHAIN;
        public static final d VERTICAL_FLOW;

        static {
            d dVar = new d("HORIZONTAL_CHAIN", 0);
            HORIZONTAL_CHAIN = dVar;
            d dVar2 = new d("VERTICAL_CHAIN", 1);
            VERTICAL_CHAIN = dVar2;
            d dVar3 = new d("ALIGN_HORIZONTALLY", 2);
            ALIGN_HORIZONTALLY = dVar3;
            d dVar4 = new d("ALIGN_VERTICALLY", 3);
            ALIGN_VERTICALLY = dVar4;
            d dVar5 = new d("BARRIER", 4);
            BARRIER = dVar5;
            d dVar6 = new d("LAYER", 5);
            LAYER = dVar6;
            d dVar7 = new d("HORIZONTAL_FLOW", 6);
            HORIZONTAL_FLOW = dVar7;
            d dVar8 = new d("VERTICAL_FLOW", 7);
            VERTICAL_FLOW = dVar8;
            d dVar9 = new d("GRID", 8);
            GRID = dVar9;
            d dVar10 = new d("ROW", 9);
            ROW = dVar10;
            d dVar11 = new d("COLUMN", 10);
            COLUMN = dVar11;
            d dVar12 = new d("FLOW", 11);
            FLOW = dVar12;
            $VALUES = new d[]{dVar, dVar2, dVar3, dVar4, dVar5, dVar6, dVar7, dVar8, dVar9, dVar10, dVar11, dVar12};
        }

        public d() {
            throw null;
        }

        public static d valueOf(String str) {
            return (d) Enum.valueOf(d.class, str);
        }

        public static d[] values() {
            return (d[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: Z1.f$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e {
        private static final /* synthetic */ e[] $VALUES;
        public static final e ALIGNED;
        public static final e CHAIN;
        public static final e NONE;
        public static Map<String, Integer> valueMap;
        public static Map<String, e> wrapMap;

        static {
            e eVar = new e("NONE", 0);
            NONE = eVar;
            e eVar2 = new e("CHAIN", 1);
            CHAIN = eVar2;
            e eVar3 = new e("ALIGNED", 2);
            ALIGNED = eVar3;
            $VALUES = new e[]{eVar, eVar2, eVar3};
            wrapMap = new HashMap();
            valueMap = new HashMap();
            wrapMap.put("none", eVar);
            wrapMap.put("chain", eVar2);
            wrapMap.put("aligned", eVar3);
            valueMap.put("none", 0);
            valueMap.put("chain", 3);
            valueMap.put("aligned", 2);
        }

        public e() {
            throw null;
        }

        public static e valueOf(String str) {
            return (e) Enum.valueOf(e.class, str);
        }

        public static e[] values() {
            return (e[]) $VALUES.clone();
        }
    }

    public C8047f() {
        HashMap<Object, InterfaceC8046e> map = new HashMap<>();
        this.f27988c = map;
        this.f27989d = new HashMap<>();
        this.f27990e = new HashMap<>();
        C8042a c8042a = new C8042a(this);
        this.f27991f = c8042a;
        this.f27992g = 0;
        this.f27993h = new ArrayList<>();
        this.f27994i = new ArrayList<>();
        this.f27995j = true;
        c8042a.f27923a = 0;
        map.put(0, c8042a);
    }

    /* JADX INFO: renamed from: a */
    public final void m10595a(Object obj) {
        this.f27993h.add(obj);
        this.f27995j = true;
    }

    /* JADX INFO: renamed from: b */
    public final C8042a m10596b(Object obj) {
        HashMap<Object, InterfaceC8046e> map = this.f27988c;
        InterfaceC8046e interfaceC8046e = map.get(obj);
        Object obj2 = interfaceC8046e;
        if (interfaceC8046e == null) {
            C8042a c8042a = new C8042a(this);
            map.put(obj, c8042a);
            c8042a.f27923a = obj;
            obj2 = c8042a;
        }
        if (obj2 instanceof C8042a) {
            return (C8042a) obj2;
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public int mo8847c(Float f10) {
        return Math.round(f10.floatValue());
    }

    /* JADX INFO: renamed from: d */
    public final C8385h m10597d(int i10, String str) {
        C8042a c8042aM10596b = m10596b(str);
        Object obj = c8042aM10596b.f27927c;
        if (obj == null || !(obj instanceof C8385h)) {
            C8385h c8385h = new C8385h(this);
            c8385h.f29142b = i10;
            c8385h.f29147g = str;
            c8042aM10596b.f27927c = c8385h;
            c8042aM10596b.mo10565a(c8385h.mo10566b());
        }
        return (C8385h) c8042aM10596b.f27927c;
    }

    /* JADX INFO: renamed from: e */
    public final C8045d m10598e(d dVar) {
        C8045d c8386i;
        StringBuilder sb2 = new StringBuilder("__HELPER_KEY_");
        int i10 = this.f27992g;
        this.f27992g = i10 + 1;
        String strM2677b = C1592m.m2677b(i10, "__", sb2);
        HashMap<Object, C8045d> map = this.f27989d;
        C8045d c8045d = map.get(strM2677b);
        C8045d c8045d2 = c8045d;
        if (c8045d == null) {
            switch (dVar.ordinal()) {
                case 0:
                    c8386i = new C8386i(this, d.HORIZONTAL_CHAIN);
                    break;
                case 1:
                    c8386i = new C8387j(this, d.VERTICAL_CHAIN);
                    break;
                case 2:
                    C8378a c8378a = new C8378a(this, d.ALIGN_VERTICALLY);
                    c8378a.f29088n0 = 0.5f;
                    c8386i = c8378a;
                    break;
                case 3:
                    C8379b c8379b = new C8379b(this, d.ALIGN_VERTICALLY);
                    c8379b.f29089n0 = 0.5f;
                    c8386i = c8379b;
                    break;
                case 4:
                    c8386i = new C8380c(this);
                    break;
                case 5:
                default:
                    c8386i = new C8045d(this, dVar);
                    break;
                case 6:
                case 7:
                    c8386i = new C8383f(this, dVar);
                    break;
                case 8:
                case 9:
                case 10:
                    c8386i = new C8384g(this, dVar);
                    break;
            }
            c8386i.f27923a = strM2677b;
            map.put(strM2677b, c8386i);
            c8045d2 = c8386i;
        }
        return c8045d2;
    }
}
