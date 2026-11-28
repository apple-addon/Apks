package p113f2;

import android.graphics.Rect;
import android.view.View;
import androidx.constraintlayout.widget.a;
import androidx.constraintlayout.widget.c;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Objects;
import p092e2.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l implements Comparable<l> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f57576c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f57574a = 1.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f57575b = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f57577d = 0.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f57578e = 0.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f57579f = 0.0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f57580g = 0.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f57581h = 1.0f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f57582j = 1.0f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f57583k = Float.NaN;
    public float l = Float.NaN;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f57584x = 0.0f;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public float f57585y = 0.0f;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public float f57570H = 0.0f;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public float f57571L = Float.NaN;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public float f57572M = Float.NaN;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final LinkedHashMap<String, a> f57573Q = new LinkedHashMap<>();

    public static boolean g(float f10, float f11) {
        if (Float.isNaN(f10) || Float.isNaN(f11)) {
            return Float.isNaN(f10) != Float.isNaN(f11);
        }
        return Math.abs(f10 - f11) > 1.0E-6f;
    }

    public final void a(HashMap<String, d> map, int i10) {
        for (String str : map.keySet()) {
            d dVar = map.get(str);
            str.getClass();
            switch (str) {
                case "rotationX":
                    dVar.b(Float.isNaN(this.f57579f) ? 0.0f : this.f57579f, i10);
                    break;
                case "rotationY":
                    dVar.b(Float.isNaN(this.f57580g) ? 0.0f : this.f57580g, i10);
                    break;
                case "translationX":
                    dVar.b(Float.isNaN(this.f57584x) ? 0.0f : this.f57584x, i10);
                    break;
                case "translationY":
                    dVar.b(Float.isNaN(this.f57585y) ? 0.0f : this.f57585y, i10);
                    break;
                case "translationZ":
                    dVar.b(Float.isNaN(this.f57570H) ? 0.0f : this.f57570H, i10);
                    break;
                case "progress":
                    dVar.b(Float.isNaN(this.f57572M) ? 0.0f : this.f57572M, i10);
                    break;
                case "scaleX":
                    dVar.b(Float.isNaN(this.f57581h) ? 1.0f : this.f57581h, i10);
                    break;
                case "scaleY":
                    dVar.b(Float.isNaN(this.f57582j) ? 1.0f : this.f57582j, i10);
                    break;
                case "transformPivotX":
                    dVar.b(Float.isNaN(this.f57583k) ? 0.0f : this.f57583k, i10);
                    break;
                case "transformPivotY":
                    dVar.b(Float.isNaN(this.l) ? 0.0f : this.l, i10);
                    break;
                case "rotation":
                    dVar.b(Float.isNaN(this.f57578e) ? 0.0f : this.f57578e, i10);
                    break;
                case "elevation":
                    dVar.b(Float.isNaN(this.f57577d) ? 0.0f : this.f57577d, i10);
                    break;
                case "transitionPathRotate":
                    dVar.b(Float.isNaN(this.f57571L) ? 0.0f : this.f57571L, i10);
                    break;
                case "alpha":
                    dVar.b(Float.isNaN(this.f57574a) ? 1.0f : this.f57574a, i10);
                    break;
                default:
                    if (!str.startsWith("CUSTOM")) {
                        break;
                    } else {
                        String str2 = str.split(",")[1];
                        LinkedHashMap<String, a> linkedHashMap = this.f57573Q;
                        if (linkedHashMap.containsKey(str2)) {
                            a aVar = linkedHashMap.get(str2);
                            if (dVar instanceof d.b) {
                                ((d.b) dVar).f57087f.append(i10, aVar);
                            } else {
                                aVar.a();
                                Objects.toString(dVar);
                            }
                        }
                        break;
                    }
                    break;
            }
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(l lVar) {
        lVar.getClass();
        return Float.compare(0.0f, 0.0f);
    }

    public final void e(View view) {
        this.f57576c = view.getVisibility();
        this.f57574a = view.getVisibility() != 0 ? 0.0f : view.getAlpha();
        this.f57577d = view.getElevation();
        this.f57578e = view.getRotation();
        this.f57579f = view.getRotationX();
        this.f57580g = view.getRotationY();
        this.f57581h = view.getScaleX();
        this.f57582j = view.getScaleY();
        this.f57583k = view.getPivotX();
        this.l = view.getPivotY();
        this.f57584x = view.getTranslationX();
        this.f57585y = view.getTranslationY();
        this.f57570H = view.getTranslationZ();
    }

    public final void n(Rect rect, c cVar, int i10, int i11) {
        rect.width();
        rect.height();
        c.a aVarI = cVar.i(i11);
        c.d dVar = aVarI.f30301c;
        int i12 = dVar.f30400c;
        this.f57575b = i12;
        int i13 = dVar.f30399b;
        this.f57576c = i13;
        this.f57574a = (i13 == 0 || i12 != 0) ? dVar.f30401d : 0.0f;
        c.e eVar = aVarI.f30304f;
        boolean z10 = eVar.f30415m;
        this.f57577d = eVar.f30416n;
        this.f57578e = eVar.f30405b;
        this.f57579f = eVar.f30406c;
        this.f57580g = eVar.f30407d;
        this.f57581h = eVar.f30408e;
        this.f57582j = eVar.f30409f;
        this.f57583k = eVar.f30410g;
        this.l = eVar.f30411h;
        this.f57584x = eVar.f30413j;
        this.f57585y = eVar.f30414k;
        this.f57570H = eVar.l;
        c.C0352c c0352c = aVarI.f30302d;
        X1.c.c(c0352c.f30389d);
        this.f57571L = c0352c.f30393h;
        this.f57572M = aVarI.f30301c.f30402e;
        for (String str : aVarI.f30305g.keySet()) {
            a aVar = aVarI.f30305g.get(str);
            aVar.getClass();
            int i14 = a.C0350a.f30281a[aVar.f30275c.ordinal()];
            if (i14 != 1 && i14 != 2 && i14 != 3) {
                this.f57573Q.put(str, aVar);
            }
        }
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 != 4) {
                        return;
                    }
                }
            }
            float f10 = this.f57578e + 90.0f;
            this.f57578e = f10;
            if (f10 > 180.0f) {
                this.f57578e = f10 - 360.0f;
                return;
            }
            return;
        }
        this.f57578e -= 90.0f;
    }
}
