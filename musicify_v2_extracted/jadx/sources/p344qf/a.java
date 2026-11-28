package p344qf;

import N5.b0;
import Xe.b;
import Xe.h;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.util.Property;
import android.view.View;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import java.util.ArrayList;
import p212k.i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f74295a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ExtendedFloatingActionButton f74296b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList<Animator.AnimatorListener> f74297c = new ArrayList<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i f74298d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public h f74299e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public h f74300f;

    /* JADX INFO: renamed from: qf.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class C0815a extends Property<ExtendedFloatingActionButton, Float> {
        public C0815a() {
            super(Float.class, "LABEL_OPACITY_PROPERTY");
        }

        @Override // android.util.Property
        public final Float get(ExtendedFloatingActionButton extendedFloatingActionButton) {
            ExtendedFloatingActionButton extendedFloatingActionButton2 = extendedFloatingActionButton;
            return Float.valueOf(b.a(0.0f, 1.0f, (Color.alpha(extendedFloatingActionButton2.getCurrentTextColor()) / 255.0f) / Color.alpha(extendedFloatingActionButton2.f54772k0.getColorForState(extendedFloatingActionButton2.getDrawableState(), a.this.f74296b.f54772k0.getDefaultColor()))));
        }

        @Override // android.util.Property
        public final void set(ExtendedFloatingActionButton extendedFloatingActionButton, Float f10) {
            ExtendedFloatingActionButton extendedFloatingActionButton2 = extendedFloatingActionButton;
            Float f11 = f10;
            int colorForState = extendedFloatingActionButton2.f54772k0.getColorForState(extendedFloatingActionButton2.getDrawableState(), a.this.f74296b.f54772k0.getDefaultColor());
            ColorStateList colorStateListValueOf = ColorStateList.valueOf(Color.argb((int) (b.a(0.0f, Color.alpha(colorForState) / 255.0f, f11.floatValue()) * 255.0f), Color.red(colorForState), Color.green(colorForState), Color.blue(colorForState)));
            if (f11.floatValue() == 1.0f) {
                extendedFloatingActionButton2.f(extendedFloatingActionButton2.f54772k0);
            } else {
                extendedFloatingActionButton2.f(colorStateListValueOf);
            }
        }
    }

    public a(ExtendedFloatingActionButton extendedFloatingActionButton, i iVar) {
        this.f74296b = extendedFloatingActionButton;
        this.f74295a = extendedFloatingActionButton.getContext();
        this.f74298d = iVar;
    }

    public final AnimatorSet a(h hVar) {
        ArrayList arrayList = new ArrayList();
        boolean zG = hVar.g("opacity");
        ExtendedFloatingActionButton extendedFloatingActionButton = this.f74296b;
        if (zG) {
            arrayList.add(hVar.d("opacity", extendedFloatingActionButton, View.ALPHA));
        }
        if (hVar.g("scale")) {
            arrayList.add(hVar.d("scale", extendedFloatingActionButton, View.SCALE_Y));
            arrayList.add(hVar.d("scale", extendedFloatingActionButton, View.SCALE_X));
        }
        if (hVar.g("width")) {
            arrayList.add(hVar.d("width", extendedFloatingActionButton, ExtendedFloatingActionButton.f54756n0));
        }
        if (hVar.g("height")) {
            arrayList.add(hVar.d("height", extendedFloatingActionButton, ExtendedFloatingActionButton.f54757o0));
        }
        if (hVar.g("paddingStart")) {
            arrayList.add(hVar.d("paddingStart", extendedFloatingActionButton, ExtendedFloatingActionButton.f54758p0));
        }
        if (hVar.g("paddingEnd")) {
            arrayList.add(hVar.d("paddingEnd", extendedFloatingActionButton, ExtendedFloatingActionButton.f54759q0));
        }
        if (hVar.g("labelOpacity")) {
            arrayList.add(hVar.d("labelOpacity", extendedFloatingActionButton, new C0815a()));
        }
        AnimatorSet animatorSet = new AnimatorSet();
        b0.i(animatorSet, arrayList);
        return animatorSet;
    }

    @Override // p344qf.g
    public void c() {
        this.f74298d.f61654a = null;
    }

    @Override // p344qf.g
    public AnimatorSet g() {
        h hVar = this.f74300f;
        if (hVar == null) {
            if (this.f74299e == null) {
                this.f74299e = h.b(this.f74295a, f());
            }
            hVar = this.f74299e;
            hVar.getClass();
        }
        return a(hVar);
    }
}
