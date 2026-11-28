package p834qf;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.util.Property;
import android.view.View;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import java.util.ArrayList;
import p279N5.C3874b0;
import p491Xe.C7829b;
import p491Xe.C7835h;
import p722k.C19614i;

/* JADX INFO: renamed from: qf.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC22805a implements InterfaceC22811g {

    /* JADX INFO: renamed from: a */
    public final Context f76008a;

    /* JADX INFO: renamed from: b */
    public final ExtendedFloatingActionButton f76009b;

    /* JADX INFO: renamed from: c */
    public final ArrayList<Animator.AnimatorListener> f76010c = new ArrayList<>();

    /* JADX INFO: renamed from: d */
    public final C19614i f76011d;

    /* JADX INFO: renamed from: e */
    public C7835h f76012e;

    /* JADX INFO: renamed from: f */
    public C7835h f76013f;

    /* JADX INFO: renamed from: qf.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends Property<ExtendedFloatingActionButton, Float> {
        public a() {
            super(Float.class, "LABEL_OPACITY_PROPERTY");
        }

        @Override // android.util.Property
        public final Float get(ExtendedFloatingActionButton extendedFloatingActionButton) {
            ExtendedFloatingActionButton extendedFloatingActionButton2 = extendedFloatingActionButton;
            return Float.valueOf(C7829b.m10265a(0.0f, 1.0f, (Color.alpha(extendedFloatingActionButton2.getCurrentTextColor()) / 255.0f) / Color.alpha(extendedFloatingActionButton2.f56229k0.getColorForState(extendedFloatingActionButton2.getDrawableState(), AbstractC22805a.this.f76009b.f56229k0.getDefaultColor()))));
        }

        @Override // android.util.Property
        public final void set(ExtendedFloatingActionButton extendedFloatingActionButton, Float f10) {
            ExtendedFloatingActionButton extendedFloatingActionButton2 = extendedFloatingActionButton;
            Float f11 = f10;
            int colorForState = extendedFloatingActionButton2.f56229k0.getColorForState(extendedFloatingActionButton2.getDrawableState(), AbstractC22805a.this.f76009b.f56229k0.getDefaultColor());
            ColorStateList colorStateListValueOf = ColorStateList.valueOf(Color.argb((int) (C7829b.m10265a(0.0f, Color.alpha(colorForState) / 255.0f, f11.floatValue()) * 255.0f), Color.red(colorForState), Color.green(colorForState), Color.blue(colorForState)));
            if (f11.floatValue() == 1.0f) {
                extendedFloatingActionButton2.m22396f(extendedFloatingActionButton2.f56229k0);
            } else {
                extendedFloatingActionButton2.m22396f(colorStateListValueOf);
            }
        }
    }

    public AbstractC22805a(ExtendedFloatingActionButton extendedFloatingActionButton, C19614i c19614i) {
        this.f76009b = extendedFloatingActionButton;
        this.f76008a = extendedFloatingActionButton.getContext();
        this.f76011d = c19614i;
    }

    /* JADX INFO: renamed from: a */
    public final AnimatorSet m29128a(C7835h c7835h) {
        ArrayList arrayList = new ArrayList();
        boolean zM10274g = c7835h.m10274g("opacity");
        ExtendedFloatingActionButton extendedFloatingActionButton = this.f76009b;
        if (zM10274g) {
            arrayList.add(c7835h.m10271d("opacity", extendedFloatingActionButton, View.ALPHA));
        }
        if (c7835h.m10274g("scale")) {
            arrayList.add(c7835h.m10271d("scale", extendedFloatingActionButton, View.SCALE_Y));
            arrayList.add(c7835h.m10271d("scale", extendedFloatingActionButton, View.SCALE_X));
        }
        if (c7835h.m10274g("width")) {
            arrayList.add(c7835h.m10271d("width", extendedFloatingActionButton, ExtendedFloatingActionButton.f56213n0));
        }
        if (c7835h.m10274g("height")) {
            arrayList.add(c7835h.m10271d("height", extendedFloatingActionButton, ExtendedFloatingActionButton.f56214o0));
        }
        if (c7835h.m10274g("paddingStart")) {
            arrayList.add(c7835h.m10271d("paddingStart", extendedFloatingActionButton, ExtendedFloatingActionButton.f56215p0));
        }
        if (c7835h.m10274g("paddingEnd")) {
            arrayList.add(c7835h.m10271d("paddingEnd", extendedFloatingActionButton, ExtendedFloatingActionButton.f56216q0));
        }
        if (c7835h.m10274g("labelOpacity")) {
            arrayList.add(c7835h.m10271d("labelOpacity", extendedFloatingActionButton, new a()));
        }
        AnimatorSet animatorSet = new AnimatorSet();
        C3874b0.m5964i(animatorSet, arrayList);
        return animatorSet;
    }

    @Override // p834qf.InterfaceC22811g
    /* JADX INFO: renamed from: c */
    public void mo22407c() {
        this.f76011d.f63254a = null;
    }

    @Override // p834qf.InterfaceC22811g
    /* JADX INFO: renamed from: g */
    public AnimatorSet mo22406g() {
        C7835h c7835h = this.f76013f;
        if (c7835h == null) {
            if (this.f76012e == null) {
                this.f76012e = C7835h.m10269b(this.f76008a, mo22405f());
            }
            c7835h = this.f76012e;
            c7835h.getClass();
        }
        return m29128a(c7835h);
    }
}
