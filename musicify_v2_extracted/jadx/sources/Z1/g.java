package Z1;

import J3.B;
import java.util.HashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p048c2.e f27605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f27606b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f27607c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f27608d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f27609e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f27610f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f27611g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f27612h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f27613i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f27614j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f27615k;
    public float l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f27616m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f27617n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f27618o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f27619p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f27620q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final HashMap<String, W1.a> f27621r;

    public g() {
        this.f27605a = null;
        this.f27606b = 0;
        this.f27607c = 0;
        this.f27608d = 0;
        this.f27609e = 0;
        this.f27610f = Float.NaN;
        this.f27611g = Float.NaN;
        this.f27612h = Float.NaN;
        this.f27613i = Float.NaN;
        this.f27614j = Float.NaN;
        this.f27615k = Float.NaN;
        this.l = Float.NaN;
        this.f27616m = Float.NaN;
        this.f27617n = Float.NaN;
        this.f27618o = Float.NaN;
        this.f27619p = Float.NaN;
        this.f27620q = 0;
        this.f27621r = new HashMap<>();
    }

    public static void a(float f10, String str, StringBuilder sb2) {
        if (Float.isNaN(f10)) {
            return;
        }
        sb2.append(str);
        sb2.append(": ");
        sb2.append(f10);
        sb2.append(",\n");
    }

    public static void b(int i10, String str, StringBuilder sb2) {
        B.e(sb2, str, ": ", i10, ",\n");
    }

    public final void c(g gVar) {
        if (gVar == null) {
            return;
        }
        this.f27610f = gVar.f27610f;
        this.f27611g = gVar.f27611g;
        this.f27612h = gVar.f27612h;
        this.f27613i = gVar.f27613i;
        this.f27614j = gVar.f27614j;
        this.f27615k = gVar.f27615k;
        this.l = gVar.l;
        this.f27616m = gVar.f27616m;
        this.f27617n = gVar.f27617n;
        this.f27618o = gVar.f27618o;
        this.f27619p = gVar.f27619p;
        this.f27620q = gVar.f27620q;
        HashMap<String, W1.a> map = this.f27621r;
        map.clear();
        for (W1.a aVar : gVar.f27621r.values()) {
            String str = aVar.f24729a;
            W1.a aVar2 = new W1.a();
            aVar2.f24731c = Integer.MIN_VALUE;
            aVar2.f24732d = Float.NaN;
            aVar2.f24729a = str;
            aVar2.f24730b = aVar.f24730b;
            aVar2.f24731c = aVar.f24731c;
            aVar2.f24732d = aVar.f24732d;
            map.put(str, aVar2);
        }
    }

    public g(p048c2.e eVar) {
        this.f27605a = null;
        this.f27606b = 0;
        this.f27607c = 0;
        this.f27608d = 0;
        this.f27609e = 0;
        this.f27610f = Float.NaN;
        this.f27611g = Float.NaN;
        this.f27612h = Float.NaN;
        this.f27613i = Float.NaN;
        this.f27614j = Float.NaN;
        this.f27615k = Float.NaN;
        this.l = Float.NaN;
        this.f27616m = Float.NaN;
        this.f27617n = Float.NaN;
        this.f27618o = Float.NaN;
        this.f27619p = Float.NaN;
        this.f27620q = 0;
        this.f27621r = new HashMap<>();
        this.f27605a = eVar;
    }

    public g(g gVar) {
        this.f27605a = null;
        this.f27606b = 0;
        this.f27607c = 0;
        this.f27608d = 0;
        this.f27609e = 0;
        this.f27610f = Float.NaN;
        this.f27611g = Float.NaN;
        this.f27612h = Float.NaN;
        this.f27613i = Float.NaN;
        this.f27614j = Float.NaN;
        this.f27615k = Float.NaN;
        this.l = Float.NaN;
        this.f27616m = Float.NaN;
        this.f27617n = Float.NaN;
        this.f27618o = Float.NaN;
        this.f27619p = Float.NaN;
        this.f27620q = 0;
        this.f27621r = new HashMap<>();
        this.f27605a = gVar.f27605a;
        this.f27606b = gVar.f27606b;
        this.f27607c = gVar.f27607c;
        this.f27608d = gVar.f27608d;
        this.f27609e = gVar.f27609e;
        c(gVar);
    }
}
