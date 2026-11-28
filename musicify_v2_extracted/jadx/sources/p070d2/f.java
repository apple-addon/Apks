package p070d2;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class f implements d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p f56537d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f56539f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f56540g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p f56534a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f56535b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f56536c = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f56538e = a.UNKNOWN;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f56541h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public g f56542i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f56543j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f56544k = new ArrayList();
    public final ArrayList l = new ArrayList();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ a[] $VALUES;
        public static final a BASELINE;
        public static final a BOTTOM;
        public static final a HORIZONTAL_DIMENSION;
        public static final a LEFT;
        public static final a RIGHT;
        public static final a TOP;
        public static final a UNKNOWN;
        public static final a VERTICAL_DIMENSION;

        static {
            a aVar = new a("UNKNOWN", 0);
            UNKNOWN = aVar;
            a aVar2 = new a("HORIZONTAL_DIMENSION", 1);
            HORIZONTAL_DIMENSION = aVar2;
            a aVar3 = new a("VERTICAL_DIMENSION", 2);
            VERTICAL_DIMENSION = aVar3;
            a aVar4 = new a("LEFT", 3);
            LEFT = aVar4;
            a aVar5 = new a("RIGHT", 4);
            RIGHT = aVar5;
            a aVar6 = new a("TOP", 5);
            TOP = aVar6;
            a aVar7 = new a("BOTTOM", 6);
            BOTTOM = aVar7;
            a aVar8 = new a("BASELINE", 7);
            BASELINE = aVar8;
            $VALUES = new a[]{aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8};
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

    public f(p pVar) {
        this.f56537d = pVar;
    }

    @Override // p070d2.d
    public final void a(d dVar) {
        ArrayList<f> arrayList = this.l;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (!((f) it.next()).f56543j) {
                return;
            }
        }
        this.f56536c = true;
        p pVar = this.f56534a;
        if (pVar != null) {
            pVar.a(this);
        }
        if (this.f56535b) {
            this.f56537d.a(this);
            return;
        }
        f fVar = null;
        int i10 = 0;
        for (f fVar2 : arrayList) {
            if (!(fVar2 instanceof g)) {
                i10++;
                fVar = fVar2;
            }
        }
        if (fVar != null && i10 == 1 && fVar.f56543j) {
            g gVar = this.f56542i;
            if (gVar != null) {
                if (!gVar.f56543j) {
                    return;
                } else {
                    this.f56539f = this.f56541h * gVar.f56540g;
                }
            }
            d(fVar.f56540g + this.f56539f);
        }
        p pVar2 = this.f56534a;
        if (pVar2 != null) {
            pVar2.a(this);
        }
    }

    public final void b(p pVar) {
        this.f56544k.add(pVar);
        if (this.f56543j) {
            pVar.a(pVar);
        }
    }

    public final void c() {
        this.l.clear();
        this.f56544k.clear();
        this.f56543j = false;
        this.f56540g = 0;
        this.f56536c = false;
        this.f56535b = false;
    }

    public void d(int i10) {
        if (this.f56543j) {
            return;
        }
        this.f56543j = true;
        this.f56540g = i10;
        for (d dVar : this.f56544k) {
            dVar.a(dVar);
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f56537d.f56560b.f36449l0);
        sb2.append(":");
        sb2.append(this.f56538e);
        sb2.append("(");
        sb2.append(this.f56543j ? Integer.valueOf(this.f56540g) : "unresolved");
        sb2.append(") <t=");
        sb2.append(this.l.size());
        sb2.append(":d=");
        sb2.append(this.f56544k.size());
        sb2.append(">");
        return sb2.toString();
    }
}
