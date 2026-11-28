package p716jf;

import android.animation.TypeEvaluator;
import android.graphics.drawable.Drawable;
import android.util.Property;
import la.C20236f0;

/* JADX INFO: renamed from: jf.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC19541e extends C19540d.a {

    /* JADX INFO: renamed from: jf.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a implements TypeEvaluator<d> {

        /* JADX INFO: renamed from: b */
        public static final a f62781b = new a();

        /* JADX INFO: renamed from: a */
        public final d f62782a = new d();

        @Override // android.animation.TypeEvaluator
        public final d evaluate(float f10, d dVar, d dVar2) {
            d dVar3 = dVar;
            d dVar4 = dVar2;
            float fM26713D = C20236f0.m26713D(dVar3.f62785a, dVar4.f62785a, f10);
            float fM26713D2 = C20236f0.m26713D(dVar3.f62786b, dVar4.f62786b, f10);
            float fM26713D3 = C20236f0.m26713D(dVar3.f62787c, dVar4.f62787c, f10);
            d dVar5 = this.f62782a;
            dVar5.f62785a = fM26713D;
            dVar5.f62786b = fM26713D2;
            dVar5.f62787c = fM26713D3;
            return dVar5;
        }
    }

    /* JADX INFO: renamed from: jf.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b extends Property<InterfaceC19541e, d> {

        /* JADX INFO: renamed from: a */
        public static final b f62783a = new b(d.class, "circularReveal");

        @Override // android.util.Property
        public final d get(InterfaceC19541e interfaceC19541e) {
            return interfaceC19541e.getRevealInfo();
        }

        @Override // android.util.Property
        public final void set(InterfaceC19541e interfaceC19541e, d dVar) {
            interfaceC19541e.setRevealInfo(dVar);
        }
    }

    /* JADX INFO: renamed from: jf.e$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c extends Property<InterfaceC19541e, Integer> {

        /* JADX INFO: renamed from: a */
        public static final c f62784a = new c(Integer.class, "circularRevealScrimColor");

        @Override // android.util.Property
        public final Integer get(InterfaceC19541e interfaceC19541e) {
            return Integer.valueOf(interfaceC19541e.getCircularRevealScrimColor());
        }

        @Override // android.util.Property
        public final void set(InterfaceC19541e interfaceC19541e, Integer num) {
            interfaceC19541e.setCircularRevealScrimColor(num.intValue());
        }
    }

    /* JADX INFO: renamed from: jf.e$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d {

        /* JADX INFO: renamed from: a */
        public float f62785a;

        /* JADX INFO: renamed from: b */
        public float f62786b;

        /* JADX INFO: renamed from: c */
        public float f62787c;

        public d() {
        }

        public d(float f10, float f11, float f12) {
            this.f62785a = f10;
            this.f62786b = f11;
            this.f62787c = f12;
        }

        public d(d dVar) {
            this(dVar.f62785a, dVar.f62786b, dVar.f62787c);
        }
    }

    /* JADX INFO: renamed from: a */
    void mo25905a();

    /* JADX INFO: renamed from: b */
    void mo25906b();

    int getCircularRevealScrimColor();

    d getRevealInfo();

    void setCircularRevealOverlayDrawable(Drawable drawable);

    void setCircularRevealScrimColor(int i10);

    void setRevealInfo(d dVar);
}
