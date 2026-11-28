package Z1;

import G8.m;
import I3.W;
import a2.h;
import a2.i;
import a2.j;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public W f27595a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f27596b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap<Object, Z1.e> f27597c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap<Object, Z1.d> f27598d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap<String, ArrayList<String>> f27599e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Z1.a f27600f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f27601g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList<Object> f27602h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList<p048c2.e> f27603i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f27604j;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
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

        public static int a(String str) {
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

    public f() {
        HashMap<Object, Z1.e> map = new HashMap<>();
        this.f27597c = map;
        this.f27598d = new HashMap<>();
        this.f27599e = new HashMap<>();
        Z1.a aVar = new Z1.a(this);
        this.f27600f = aVar;
        this.f27601g = 0;
        this.f27602h = new ArrayList<>();
        this.f27603i = new ArrayList<>();
        this.f27604j = true;
        aVar.f27535a = 0;
        map.put(0, aVar);
    }

    public final void a(Object obj) {
        this.f27602h.add(obj);
        this.f27604j = true;
    }

    public final Z1.a b(Object obj) {
        HashMap<Object, Z1.e> map = this.f27597c;
        Z1.e eVar = map.get(obj);
        Object obj2 = eVar;
        if (eVar == null) {
            Z1.a aVar = new Z1.a(this);
            map.put(obj, aVar);
            aVar.f27535a = obj;
            obj2 = aVar;
        }
        if (obj2 instanceof Z1.a) {
            return (Z1.a) obj2;
        }
        return null;
    }

    public int c(Float f10) {
        return Math.round(f10.floatValue());
    }

    public final h d(int i10, String str) {
        Z1.a aVarB = b(str);
        Object obj = aVarB.f27539c;
        if (obj == null || !(obj instanceof h)) {
            h hVar = new h(this);
            hVar.f28734b = i10;
            hVar.f28739g = str;
            aVarB.f27539c = hVar;
            aVarB.a(hVar.b());
        }
        return (h) aVarB.f27539c;
    }

    public final Z1.d e(d dVar) {
        Z1.d iVar;
        StringBuilder sb2 = new StringBuilder("__HELPER_KEY_");
        int i10 = this.f27601g;
        this.f27601g = i10 + 1;
        String strB = m.b(i10, "__", sb2);
        HashMap<Object, Z1.d> map = this.f27598d;
        Z1.d dVar2 = map.get(strB);
        Z1.d dVar3 = dVar2;
        if (dVar2 == null) {
            switch (dVar.ordinal()) {
                case 0:
                    iVar = new i(this, d.HORIZONTAL_CHAIN);
                    break;
                case 1:
                    iVar = new j(this, d.VERTICAL_CHAIN);
                    break;
                case 2:
                    a2.a aVar = new a2.a(this, d.ALIGN_VERTICALLY);
                    aVar.f28680n0 = 0.5f;
                    iVar = aVar;
                    break;
                case 3:
                    a2.b bVar = new a2.b(this, d.ALIGN_VERTICALLY);
                    bVar.f28681n0 = 0.5f;
                    iVar = bVar;
                    break;
                case 4:
                    iVar = new a2.c(this);
                    break;
                case 5:
                default:
                    iVar = new Z1.d(this, dVar);
                    break;
                case 6:
                case 7:
                    iVar = new a2.f(this, dVar);
                    break;
                case 8:
                case 9:
                case 10:
                    iVar = new a2.g(this, dVar);
                    break;
            }
            iVar.f27535a = strB;
            map.put(strB, iVar);
            dVar3 = iVar;
        }
        return dVar3;
    }
}
