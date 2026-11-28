package p519Z1;

import java.util.HashMap;
import p195J3.C2446B;
import p459W1.C7384a;
import p573c2.C10111e;

/* JADX INFO: renamed from: Z1.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8048g {

    /* JADX INFO: renamed from: a */
    public final C10111e f27996a;

    /* JADX INFO: renamed from: b */
    public int f27997b;

    /* JADX INFO: renamed from: c */
    public int f27998c;

    /* JADX INFO: renamed from: d */
    public int f27999d;

    /* JADX INFO: renamed from: e */
    public int f28000e;

    /* JADX INFO: renamed from: f */
    public float f28001f;

    /* JADX INFO: renamed from: g */
    public float f28002g;

    /* JADX INFO: renamed from: h */
    public float f28003h;

    /* JADX INFO: renamed from: i */
    public float f28004i;

    /* JADX INFO: renamed from: j */
    public float f28005j;

    /* JADX INFO: renamed from: k */
    public float f28006k;

    /* JADX INFO: renamed from: l */
    public float f28007l;

    /* JADX INFO: renamed from: m */
    public float f28008m;

    /* JADX INFO: renamed from: n */
    public float f28009n;

    /* JADX INFO: renamed from: o */
    public float f28010o;

    /* JADX INFO: renamed from: p */
    public float f28011p;

    /* JADX INFO: renamed from: q */
    public int f28012q;

    /* JADX INFO: renamed from: r */
    public final HashMap<String, C7384a> f28013r;

    public C8048g() {
        this.f27996a = null;
        this.f27997b = 0;
        this.f27998c = 0;
        this.f27999d = 0;
        this.f28000e = 0;
        this.f28001f = Float.NaN;
        this.f28002g = Float.NaN;
        this.f28003h = Float.NaN;
        this.f28004i = Float.NaN;
        this.f28005j = Float.NaN;
        this.f28006k = Float.NaN;
        this.f28007l = Float.NaN;
        this.f28008m = Float.NaN;
        this.f28009n = Float.NaN;
        this.f28010o = Float.NaN;
        this.f28011p = Float.NaN;
        this.f28012q = 0;
        this.f28013r = new HashMap<>();
    }

    /* JADX INFO: renamed from: a */
    public static void m10600a(float f10, String str, StringBuilder sb2) {
        if (Float.isNaN(f10)) {
            return;
        }
        sb2.append(str);
        sb2.append(": ");
        sb2.append(f10);
        sb2.append(",\n");
    }

    /* JADX INFO: renamed from: b */
    public static void m10601b(int i10, String str, StringBuilder sb2) {
        C2446B.m3850e(sb2, str, ": ", i10, ",\n");
    }

    /* JADX INFO: renamed from: c */
    public final void m10602c(C8048g c8048g) {
        if (c8048g == null) {
            return;
        }
        this.f28001f = c8048g.f28001f;
        this.f28002g = c8048g.f28002g;
        this.f28003h = c8048g.f28003h;
        this.f28004i = c8048g.f28004i;
        this.f28005j = c8048g.f28005j;
        this.f28006k = c8048g.f28006k;
        this.f28007l = c8048g.f28007l;
        this.f28008m = c8048g.f28008m;
        this.f28009n = c8048g.f28009n;
        this.f28010o = c8048g.f28010o;
        this.f28011p = c8048g.f28011p;
        this.f28012q = c8048g.f28012q;
        HashMap<String, C7384a> map = this.f28013r;
        map.clear();
        for (C7384a c7384a : c8048g.f28013r.values()) {
            String str = c7384a.f25054a;
            C7384a c7384a2 = new C7384a();
            c7384a2.f25056c = Integer.MIN_VALUE;
            c7384a2.f25057d = Float.NaN;
            c7384a2.f25054a = str;
            c7384a2.f25055b = c7384a.f25055b;
            c7384a2.f25056c = c7384a.f25056c;
            c7384a2.f25057d = c7384a.f25057d;
            map.put(str, c7384a2);
        }
    }

    public C8048g(C10111e c10111e) {
        this.f27996a = null;
        this.f27997b = 0;
        this.f27998c = 0;
        this.f27999d = 0;
        this.f28000e = 0;
        this.f28001f = Float.NaN;
        this.f28002g = Float.NaN;
        this.f28003h = Float.NaN;
        this.f28004i = Float.NaN;
        this.f28005j = Float.NaN;
        this.f28006k = Float.NaN;
        this.f28007l = Float.NaN;
        this.f28008m = Float.NaN;
        this.f28009n = Float.NaN;
        this.f28010o = Float.NaN;
        this.f28011p = Float.NaN;
        this.f28012q = 0;
        this.f28013r = new HashMap<>();
        this.f27996a = c10111e;
    }

    public C8048g(C8048g c8048g) {
        this.f27996a = null;
        this.f27997b = 0;
        this.f27998c = 0;
        this.f27999d = 0;
        this.f28000e = 0;
        this.f28001f = Float.NaN;
        this.f28002g = Float.NaN;
        this.f28003h = Float.NaN;
        this.f28004i = Float.NaN;
        this.f28005j = Float.NaN;
        this.f28006k = Float.NaN;
        this.f28007l = Float.NaN;
        this.f28008m = Float.NaN;
        this.f28009n = Float.NaN;
        this.f28010o = Float.NaN;
        this.f28011p = Float.NaN;
        this.f28012q = 0;
        this.f28013r = new HashMap<>();
        this.f27996a = c8048g.f27996a;
        this.f27997b = c8048g.f27997b;
        this.f27998c = c8048g.f27998c;
        this.f27999d = c8048g.f27999d;
        this.f28000e = c8048g.f28000e;
        m10602c(c8048g);
    }
}
