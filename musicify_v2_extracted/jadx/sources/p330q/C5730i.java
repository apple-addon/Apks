package p330q;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.CompoundButton;
import java.util.WeakHashMap;
import p191j.a;
import p468x2.E;
import p468x2.Q;

/* JADX INFO: renamed from: q.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5730i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CompoundButton f68832a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ColorStateList f68833b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public PorterDuff.Mode f68834c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f68835d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f68836e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f68837f;

    public C5730i(CompoundButton compoundButton) {
        this.f68832a = compoundButton;
    }

    public final void a() {
        CompoundButton compoundButton = this.f68832a;
        Drawable buttonDrawable = compoundButton.getButtonDrawable();
        if (buttonDrawable != null) {
            if (this.f68835d || this.f68836e) {
                Drawable drawableMutate = buttonDrawable.mutate();
                if (this.f68835d) {
                    drawableMutate.setTintList(this.f68833b);
                }
                if (this.f68836e) {
                    drawableMutate.setTintMode(this.f68834c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(compoundButton.getDrawableState());
                }
                compoundButton.setButtonDrawable(drawableMutate);
            }
        }
    }

    public final void b(AttributeSet attributeSet, int i10) {
        int resourceId;
        int resourceId2;
        CompoundButton compoundButton = this.f68832a;
        Context context = compoundButton.getContext();
        int[] iArr = a.f59955m;
        X xF = X.f(context, attributeSet, iArr, i10);
        TypedArray typedArray = xF.f68786b;
        Context context2 = compoundButton.getContext();
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        E.i.b(compoundButton, context2, iArr, attributeSet, xF.f68786b, i10, 0);
        try {
            if (typedArray.hasValue(1) && (resourceId2 = typedArray.getResourceId(1, 0)) != 0) {
                try {
                    compoundButton.setButtonDrawable(Bj.a.f(compoundButton.getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                    if (typedArray.hasValue(0)) {
                        compoundButton.setButtonDrawable(Bj.a.f(compoundButton.getContext(), resourceId));
                    }
                }
            } else if (typedArray.hasValue(0) && (resourceId = typedArray.getResourceId(0, 0)) != 0) {
                compoundButton.setButtonDrawable(Bj.a.f(compoundButton.getContext(), resourceId));
            }
            if (typedArray.hasValue(2)) {
                compoundButton.setButtonTintList(xF.a(2));
            }
            if (typedArray.hasValue(3)) {
                compoundButton.setButtonTintMode(F.c(typedArray.getInt(3, -1), null));
            }
        } finally {
            xF.g();
        }
    }
}
