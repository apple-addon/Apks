package p048c2;

import V1.g;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import p070d2.i;
import p070d2.o;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f36393b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f36394c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f36395d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f36396e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public d f36397f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public g f36400i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HashSet<d> f36392a = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f36398g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f36399h = Integer.MIN_VALUE;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ a[] $VALUES;
        public static final a BASELINE;
        public static final a BOTTOM;
        public static final a CENTER;
        public static final a CENTER_X;
        public static final a CENTER_Y;
        public static final a LEFT;
        public static final a NONE;
        public static final a RIGHT;
        public static final a TOP;

        static {
            a aVar = new a("NONE", 0);
            NONE = aVar;
            a aVar2 = new a("LEFT", 1);
            LEFT = aVar2;
            a aVar3 = new a("TOP", 2);
            TOP = aVar3;
            a aVar4 = new a("RIGHT", 3);
            RIGHT = aVar4;
            a aVar5 = new a("BOTTOM", 4);
            BOTTOM = aVar5;
            a aVar6 = new a("BASELINE", 5);
            BASELINE = aVar6;
            a aVar7 = new a("CENTER", 6);
            CENTER = aVar7;
            a aVar8 = new a("CENTER_X", 7);
            CENTER_X = aVar8;
            a aVar9 = new a("CENTER_Y", 8);
            CENTER_Y = aVar9;
            $VALUES = new a[]{aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8, aVar9};
        }

        public a() {
            throw null;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    public d(e eVar, a aVar) {
        this.f36395d = eVar;
        this.f36396e = aVar;
    }

    public final void a(d dVar, int i10) {
        b(dVar, i10, Integer.MIN_VALUE, false);
    }

    public final boolean b(d dVar, int i10, int i11, boolean z10) {
        if (dVar == null) {
            j();
            return true;
        }
        if (!z10 && !i(dVar)) {
            return false;
        }
        this.f36397f = dVar;
        if (dVar.f36392a == null) {
            dVar.f36392a = new HashSet<>();
        }
        HashSet<d> hashSet = this.f36397f.f36392a;
        if (hashSet != null) {
            hashSet.add(this);
        }
        this.f36398g = i10;
        this.f36399h = i11;
        return true;
    }

    public final void c(int i10, o oVar, ArrayList arrayList) {
        HashSet<d> hashSet = this.f36392a;
        if (hashSet != null) {
            Iterator<d> it = hashSet.iterator();
            while (it.hasNext()) {
                i.a(it.next().f36395d, i10, arrayList, oVar);
            }
        }
    }

    public final int d() {
        if (this.f36394c) {
            return this.f36393b;
        }
        return 0;
    }

    public final int e() {
        d dVar;
        if (this.f36395d.f36446j0 == 8) {
            return 0;
        }
        int i10 = this.f36399h;
        return (i10 == Integer.MIN_VALUE || (dVar = this.f36397f) == null || dVar.f36395d.f36446j0 != 8) ? this.f36398g : i10;
    }

    public final d f() {
        a aVar = this.f36396e;
        int iOrdinal = aVar.ordinal();
        e eVar = this.f36395d;
        switch (iOrdinal) {
            case 0:
            case 5:
            case 6:
            case 7:
            case 8:
                return null;
            case 1:
                return eVar.f36413M;
            case 2:
                return eVar.f36414N;
            case 3:
                return eVar.f36411K;
            case 4:
                return eVar.f36412L;
            default:
                throw new AssertionError(aVar.name());
        }
    }

    public final boolean g() {
        HashSet<d> hashSet = this.f36392a;
        if (hashSet == null) {
            return false;
        }
        Iterator<d> it = hashSet.iterator();
        while (it.hasNext()) {
            if (it.next().f().h()) {
                return true;
            }
        }
        return false;
    }

    public final boolean h() {
        return this.f36397f != null;
    }

    public final boolean i(d dVar) {
        if (dVar == null) {
            return false;
        }
        a aVar = this.f36396e;
        e eVar = dVar.f36395d;
        a aVar2 = dVar.f36396e;
        if (aVar2 == aVar) {
            return aVar != a.BASELINE || (eVar.f36406F && this.f36395d.f36406F);
        }
        switch (aVar.ordinal()) {
            case 0:
            case 7:
            case 8:
                return false;
            case 1:
            case 3:
                boolean z10 = aVar2 == a.LEFT || aVar2 == a.RIGHT;
                if (eVar instanceof h) {
                    return z10 || aVar2 == a.CENTER_X;
                }
                return z10;
            case 2:
            case 4:
                boolean z11 = aVar2 == a.TOP || aVar2 == a.BOTTOM;
                if (eVar instanceof h) {
                    return z11 || aVar2 == a.CENTER_Y;
                }
                return z11;
            case 5:
                return (aVar2 == a.LEFT || aVar2 == a.RIGHT) ? false : true;
            case 6:
                return (aVar2 == a.BASELINE || aVar2 == a.CENTER_X || aVar2 == a.CENTER_Y) ? false : true;
            default:
                throw new AssertionError(aVar.name());
        }
    }

    public final void j() {
        HashSet<d> hashSet;
        d dVar = this.f36397f;
        if (dVar != null && (hashSet = dVar.f36392a) != null) {
            hashSet.remove(this);
            if (this.f36397f.f36392a.size() == 0) {
                this.f36397f.f36392a = null;
            }
        }
        this.f36392a = null;
        this.f36397f = null;
        this.f36398g = 0;
        this.f36399h = Integer.MIN_VALUE;
        this.f36394c = false;
        this.f36393b = 0;
    }

    public final void k() {
        g gVar = this.f36400i;
        if (gVar == null) {
            this.f36400i = new g(g.a.UNRESTRICTED);
        } else {
            gVar.g();
        }
    }

    public final void l(int i10) {
        this.f36393b = i10;
        this.f36394c = true;
    }

    public final String toString() {
        return this.f36395d.f36449l0 + ":" + this.f36396e.toString();
    }
}
