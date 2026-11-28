package p207jf;

import android.animation.TypeEvaluator;
import android.graphics.drawable.Drawable;
import android.util.Property;
import p242la.C5335f0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface e extends jf.d.a {

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements TypeEvaluator<d> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f61192b = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final d f61193a = new d();

        @Override // android.animation.TypeEvaluator
        public final d evaluate(float f10, d dVar, d dVar2) {
            d dVar3 = dVar;
            d dVar4 = dVar2;
            float fD = C5335f0.D(dVar3.f61196a, dVar4.f61196a, f10);
            float fD2 = C5335f0.D(dVar3.f61197b, dVar4.f61197b, f10);
            float fD3 = C5335f0.D(dVar3.f61198c, dVar4.f61198c, f10);
            d dVar5 = this.f61193a;
            dVar5.f61196a = fD;
            dVar5.f61197b = fD2;
            dVar5.f61198c = fD3;
            return dVar5;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends Property<e, d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f61194a = new b(d.class, "circularReveal");

        @Override // android.util.Property
        public final d get(e eVar) {
            return eVar.getRevealInfo();
        }

        @Override // android.util.Property
        public final void set(e eVar, d dVar) {
            eVar.setRevealInfo(dVar);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c extends Property<e, Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f61195a = new c(Integer.class, "circularRevealScrimColor");

        @Override // android.util.Property
        public final Integer get(e eVar) {
            return Integer.valueOf(eVar.getCircularRevealScrimColor());
        }

        @Override // android.util.Property
        public final void set(e eVar, Integer num) {
            eVar.setCircularRevealScrimColor(num.intValue());
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f61196a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f61197b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f61198c;

        public d() {
        }

        public d(float f10, float f11, float f12) {
            this.f61196a = f10;
            this.f61197b = f11;
            this.f61198c = f12;
        }

        public d(d dVar) {
            this(dVar.f61196a, dVar.f61197b, dVar.f61198c);
        }
    }

    void a();

    void b();

    int getCircularRevealScrimColor();

    d getRevealInfo();

    void setCircularRevealOverlayDrawable(Drawable drawable);

    void setCircularRevealScrimColor(int i10);

    void setRevealInfo(d dVar);
}
