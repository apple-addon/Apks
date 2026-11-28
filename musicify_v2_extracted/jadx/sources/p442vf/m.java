package p442vf;

import android.animation.ObjectAnimator;
import android.util.Property;
import java.util.ArrayList;
import p293o3.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class m extends i<ObjectAnimator> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f77720i = new a(Float.class, "animationFraction");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ObjectAnimator f77721c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f77722d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q f77723e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f77724f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f77725g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f77726h;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends Property<m, Float> {
        @Override // android.util.Property
        public final Float get(m mVar) {
            return Float.valueOf(mVar.f77726h);
        }

        @Override // android.util.Property
        public final void set(m mVar, Float f10) {
            m mVar2 = mVar;
            float fFloatValue = f10.floatValue();
            mVar2.f77726h = fFloatValue;
            ArrayList arrayList = mVar2.f77711b;
            ((h.a) arrayList.get(0)).f77706a = 0.0f;
            float f11 = ((int) (fFloatValue * 333.0f)) / 667;
            h.a aVar = (h.a) arrayList.get(0);
            h.a aVar2 = (h.a) arrayList.get(1);
            b bVar = mVar2.f77722d;
            float interpolation = bVar.getInterpolation(f11);
            aVar2.f77706a = interpolation;
            aVar.f77707b = interpolation;
            h.a aVar3 = (h.a) arrayList.get(1);
            h.a aVar4 = (h.a) arrayList.get(2);
            float interpolation2 = bVar.getInterpolation(f11 + 0.49925038f);
            aVar4.f77706a = interpolation2;
            aVar3.f77707b = interpolation2;
            ((h.a) arrayList.get(2)).f77707b = 1.0f;
            if (mVar2.f77725g && ((h.a) arrayList.get(1)).f77707b < 1.0f) {
                ((h.a) arrayList.get(2)).f77708c = ((h.a) arrayList.get(1)).f77708c;
                ((h.a) arrayList.get(1)).f77708c = ((h.a) arrayList.get(0)).f77708c;
                ((h.a) arrayList.get(0)).f77708c = mVar2.f77723e.f77682c[mVar2.f77724f];
                mVar2.f77725g = false;
            }
            mVar2.f77710a.invalidateSelf();
        }
    }

    public m(q qVar) {
        super(3);
        this.f77724f = 1;
        this.f77723e = qVar;
        this.f77722d = new b();
    }

    @Override // p442vf.i
    public final void a() {
        ObjectAnimator objectAnimator = this.f77721c;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // p442vf.i
    public final void b() {
        g();
    }

    @Override // p442vf.i
    public final void e() {
        if (this.f77721c == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, f77720i, 0.0f, 1.0f);
            this.f77721c = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(333L);
            this.f77721c.setInterpolator(null);
            this.f77721c.setRepeatCount(-1);
            this.f77721c.addListener(new l(this));
        }
        g();
        this.f77721c.start();
    }

    public final void g() {
        this.f77725g = true;
        this.f77724f = 1;
        for (h.a aVar : this.f77711b) {
            q qVar = this.f77723e;
            aVar.f77708c = qVar.f77682c[0];
            aVar.f77709d = qVar.f77686g / 2;
        }
    }

    @Override // p442vf.i
    public final void d() {
    }

    @Override // p442vf.i
    public final void f() {
    }

    @Override // p442vf.i
    public final void c(b.c cVar) {
    }
}
