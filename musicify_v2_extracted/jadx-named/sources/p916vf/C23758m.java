package p916vf;

import android.animation.ObjectAnimator;
import android.util.Property;
import java.util.ArrayList;
import p788o3.C21044b;

/* JADX INFO: renamed from: vf.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23758m extends AbstractC23754i<ObjectAnimator> {

    /* JADX INFO: renamed from: i */
    public static final a f79481i = new a(Float.class, "animationFraction");

    /* JADX INFO: renamed from: c */
    public ObjectAnimator f79482c;

    /* JADX INFO: renamed from: d */
    public final C21044b f79483d;

    /* JADX INFO: renamed from: e */
    public final C23762q f79484e;

    /* JADX INFO: renamed from: f */
    public int f79485f;

    /* JADX INFO: renamed from: g */
    public boolean f79486g;

    /* JADX INFO: renamed from: h */
    public float f79487h;

    /* JADX INFO: renamed from: vf.m$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends Property<C23758m, Float> {
        @Override // android.util.Property
        public final Float get(C23758m c23758m) {
            return Float.valueOf(c23758m.f79487h);
        }

        @Override // android.util.Property
        public final void set(C23758m c23758m, Float f10) {
            C23758m c23758m2 = c23758m;
            float fFloatValue = f10.floatValue();
            c23758m2.f79487h = fFloatValue;
            ArrayList arrayList = c23758m2.f79472b;
            ((AbstractC23753h.a) arrayList.get(0)).f79467a = 0.0f;
            float f11 = ((int) (fFloatValue * 333.0f)) / 667;
            AbstractC23753h.a aVar = (AbstractC23753h.a) arrayList.get(0);
            AbstractC23753h.a aVar2 = (AbstractC23753h.a) arrayList.get(1);
            C21044b c21044b = c23758m2.f79483d;
            float interpolation = c21044b.getInterpolation(f11);
            aVar2.f79467a = interpolation;
            aVar.f79468b = interpolation;
            AbstractC23753h.a aVar3 = (AbstractC23753h.a) arrayList.get(1);
            AbstractC23753h.a aVar4 = (AbstractC23753h.a) arrayList.get(2);
            float interpolation2 = c21044b.getInterpolation(f11 + 0.49925038f);
            aVar4.f79467a = interpolation2;
            aVar3.f79468b = interpolation2;
            ((AbstractC23753h.a) arrayList.get(2)).f79468b = 1.0f;
            if (c23758m2.f79486g && ((AbstractC23753h.a) arrayList.get(1)).f79468b < 1.0f) {
                ((AbstractC23753h.a) arrayList.get(2)).f79469c = ((AbstractC23753h.a) arrayList.get(1)).f79469c;
                ((AbstractC23753h.a) arrayList.get(1)).f79469c = ((AbstractC23753h.a) arrayList.get(0)).f79469c;
                ((AbstractC23753h.a) arrayList.get(0)).f79469c = c23758m2.f79484e.f79442c[c23758m2.f79485f];
                c23758m2.f79486g = false;
            }
            c23758m2.f79471a.invalidateSelf();
        }
    }

    public C23758m(C23762q c23762q) {
        super(3);
        this.f79485f = 1;
        this.f79484e = c23762q;
        this.f79483d = new C21044b();
    }

    @Override // p916vf.AbstractC23754i
    /* JADX INFO: renamed from: a */
    public final void mo30107a() {
        ObjectAnimator objectAnimator = this.f79482c;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // p916vf.AbstractC23754i
    /* JADX INFO: renamed from: b */
    public final void mo30108b() {
        m30116g();
    }

    @Override // p916vf.AbstractC23754i
    /* JADX INFO: renamed from: e */
    public final void mo30111e() {
        if (this.f79482c == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, f79481i, 0.0f, 1.0f);
            this.f79482c = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(333L);
            this.f79482c.setInterpolator(null);
            this.f79482c.setRepeatCount(-1);
            this.f79482c.addListener(new C23757l(this));
        }
        m30116g();
        this.f79482c.start();
    }

    /* JADX INFO: renamed from: g */
    public final void m30116g() {
        this.f79486g = true;
        this.f79485f = 1;
        for (AbstractC23753h.a aVar : this.f79472b) {
            C23762q c23762q = this.f79484e;
            aVar.f79469c = c23762q.f79442c[0];
            aVar.f79470d = c23762q.f79446g / 2;
        }
    }

    @Override // p916vf.AbstractC23754i
    /* JADX INFO: renamed from: d */
    public final void mo30110d() {
    }

    @Override // p916vf.AbstractC23754i
    /* JADX INFO: renamed from: f */
    public final void mo30112f() {
    }

    @Override // p916vf.AbstractC23754i
    /* JADX INFO: renamed from: c */
    public final void mo30109c(AbstractC23747b.c cVar) {
    }
}
