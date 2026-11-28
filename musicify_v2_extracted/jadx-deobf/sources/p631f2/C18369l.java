package p631f2;

import android.graphics.Rect;
import android.view.View;
import androidx.constraintlayout.widget.C8837a;
import androidx.constraintlayout.widget.C8839c;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Objects;
import p479X1.C7576c;
import p612e2.AbstractC18230d;

/* JADX INFO: renamed from: f2.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18369l implements Comparable<C18369l> {

    /* JADX INFO: renamed from: c */
    public int f59104c;

    /* JADX INFO: renamed from: a */
    public float f59102a = 1.0f;

    /* JADX INFO: renamed from: b */
    public int f59103b = 0;

    /* JADX INFO: renamed from: d */
    public float f59105d = 0.0f;

    /* JADX INFO: renamed from: e */
    public float f59106e = 0.0f;

    /* JADX INFO: renamed from: f */
    public float f59107f = 0.0f;

    /* JADX INFO: renamed from: g */
    public float f59108g = 0.0f;

    /* JADX INFO: renamed from: h */
    public float f59109h = 1.0f;

    /* JADX INFO: renamed from: j */
    public float f59110j = 1.0f;

    /* JADX INFO: renamed from: k */
    public float f59111k = Float.NaN;

    /* JADX INFO: renamed from: l */
    public float f59112l = Float.NaN;

    /* JADX INFO: renamed from: x */
    public float f59113x = 0.0f;

    /* JADX INFO: renamed from: y */
    public float f59114y = 0.0f;

    /* JADX INFO: renamed from: H */
    public float f59098H = 0.0f;

    /* JADX INFO: renamed from: L */
    public float f59099L = Float.NaN;

    /* JADX INFO: renamed from: M */
    public float f59100M = Float.NaN;

    /* JADX INFO: renamed from: Q */
    public final LinkedHashMap<String, C8837a> f59101Q = new LinkedHashMap<>();

    /* JADX INFO: renamed from: g */
    public static boolean m24477g(float f10, float f11) {
        if (Float.isNaN(f10) || Float.isNaN(f11)) {
            return Float.isNaN(f10) != Float.isNaN(f11);
        }
        return Math.abs(f10 - f11) > 1.0E-6f;
    }

    /* JADX INFO: renamed from: a */
    public final void m24478a(HashMap<String, AbstractC18230d> map, int i10) {
        for (String str : map.keySet()) {
            AbstractC18230d abstractC18230d = map.get(str);
            str.getClass();
            switch (str) {
                case "rotationX":
                    abstractC18230d.mo10081b(Float.isNaN(this.f59107f) ? 0.0f : this.f59107f, i10);
                    break;
                case "rotationY":
                    abstractC18230d.mo10081b(Float.isNaN(this.f59108g) ? 0.0f : this.f59108g, i10);
                    break;
                case "translationX":
                    abstractC18230d.mo10081b(Float.isNaN(this.f59113x) ? 0.0f : this.f59113x, i10);
                    break;
                case "translationY":
                    abstractC18230d.mo10081b(Float.isNaN(this.f59114y) ? 0.0f : this.f59114y, i10);
                    break;
                case "translationZ":
                    abstractC18230d.mo10081b(Float.isNaN(this.f59098H) ? 0.0f : this.f59098H, i10);
                    break;
                case "progress":
                    abstractC18230d.mo10081b(Float.isNaN(this.f59100M) ? 0.0f : this.f59100M, i10);
                    break;
                case "scaleX":
                    abstractC18230d.mo10081b(Float.isNaN(this.f59109h) ? 1.0f : this.f59109h, i10);
                    break;
                case "scaleY":
                    abstractC18230d.mo10081b(Float.isNaN(this.f59110j) ? 1.0f : this.f59110j, i10);
                    break;
                case "transformPivotX":
                    abstractC18230d.mo10081b(Float.isNaN(this.f59111k) ? 0.0f : this.f59111k, i10);
                    break;
                case "transformPivotY":
                    abstractC18230d.mo10081b(Float.isNaN(this.f59112l) ? 0.0f : this.f59112l, i10);
                    break;
                case "rotation":
                    abstractC18230d.mo10081b(Float.isNaN(this.f59106e) ? 0.0f : this.f59106e, i10);
                    break;
                case "elevation":
                    abstractC18230d.mo10081b(Float.isNaN(this.f59105d) ? 0.0f : this.f59105d, i10);
                    break;
                case "transitionPathRotate":
                    abstractC18230d.mo10081b(Float.isNaN(this.f59099L) ? 0.0f : this.f59099L, i10);
                    break;
                case "alpha":
                    abstractC18230d.mo10081b(Float.isNaN(this.f59102a) ? 1.0f : this.f59102a, i10);
                    break;
                default:
                    if (!str.startsWith("CUSTOM")) {
                        break;
                    } else {
                        String str2 = str.split(",")[1];
                        LinkedHashMap<String, C8837a> linkedHashMap = this.f59101Q;
                        if (linkedHashMap.containsKey(str2)) {
                            C8837a c8837a = linkedHashMap.get(str2);
                            if (abstractC18230d instanceof AbstractC18230d.b) {
                                ((AbstractC18230d.b) abstractC18230d).f58600f.append(i10, c8837a);
                            } else {
                                c8837a.m11548a();
                                Objects.toString(abstractC18230d);
                            }
                        }
                        break;
                    }
                    break;
            }
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(C18369l c18369l) {
        c18369l.getClass();
        return Float.compare(0.0f, 0.0f);
    }

    /* JADX INFO: renamed from: e */
    public final void m24479e(View view) {
        this.f59104c = view.getVisibility();
        this.f59102a = view.getVisibility() != 0 ? 0.0f : view.getAlpha();
        this.f59105d = view.getElevation();
        this.f59106e = view.getRotation();
        this.f59107f = view.getRotationX();
        this.f59108g = view.getRotationY();
        this.f59109h = view.getScaleX();
        this.f59110j = view.getScaleY();
        this.f59111k = view.getPivotX();
        this.f59112l = view.getPivotY();
        this.f59113x = view.getTranslationX();
        this.f59114y = view.getTranslationY();
        this.f59098H = view.getTranslationZ();
    }

    /* JADX INFO: renamed from: n */
    public final void m24480n(Rect rect, C8839c c8839c, int i10, int i11) {
        rect.width();
        rect.height();
        C8839c.a aVarM11572i = c8839c.m11572i(i11);
        C8839c.d dVar = aVarM11572i.f30746c;
        int i12 = dVar.f30849c;
        this.f59103b = i12;
        int i13 = dVar.f30848b;
        this.f59104c = i13;
        this.f59102a = (i13 == 0 || i12 != 0) ? dVar.f30850d : 0.0f;
        C8839c.e eVar = aVarM11572i.f30749f;
        boolean z10 = eVar.f30865m;
        this.f59105d = eVar.f30866n;
        this.f59106e = eVar.f30854b;
        this.f59107f = eVar.f30855c;
        this.f59108g = eVar.f30856d;
        this.f59109h = eVar.f30857e;
        this.f59110j = eVar.f30858f;
        this.f59111k = eVar.f30859g;
        this.f59112l = eVar.f30860h;
        this.f59113x = eVar.f30862j;
        this.f59114y = eVar.f30863k;
        this.f59098H = eVar.f30864l;
        C8839c.c cVar = aVarM11572i.f30747d;
        C7576c.m10067c(cVar.f30837d);
        this.f59099L = cVar.f30841h;
        this.f59100M = aVarM11572i.f30746c.f30851e;
        for (String str : aVarM11572i.f30750g.keySet()) {
            C8837a c8837a = aVarM11572i.f30750g.get(str);
            c8837a.getClass();
            int i14 = C8837a.a.f30726a[c8837a.f30720c.ordinal()];
            if (i14 != 1 && i14 != 2 && i14 != 3) {
                this.f59101Q.put(str, c8837a);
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
            float f10 = this.f59106e + 90.0f;
            this.f59106e = f10;
            if (f10 > 180.0f) {
                this.f59106e = f10 - 360.0f;
                return;
            }
            return;
        }
        this.f59106e -= 90.0f;
    }
}
