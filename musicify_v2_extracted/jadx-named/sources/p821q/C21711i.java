package p821q;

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
import p041Bj.C0433a;
import p701j.C19253a;
import p943x2.C24861E;
import p943x2.C24873Q;

/* JADX INFO: renamed from: q.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21711i {

    /* JADX INFO: renamed from: a */
    public final CompoundButton f70527a;

    /* JADX INFO: renamed from: b */
    public ColorStateList f70528b = null;

    /* JADX INFO: renamed from: c */
    public PorterDuff.Mode f70529c = null;

    /* JADX INFO: renamed from: d */
    public boolean f70530d = false;

    /* JADX INFO: renamed from: e */
    public boolean f70531e = false;

    /* JADX INFO: renamed from: f */
    public boolean f70532f;

    public C21711i(CompoundButton compoundButton) {
        this.f70527a = compoundButton;
    }

    /* JADX INFO: renamed from: a */
    public final void m28404a() {
        CompoundButton compoundButton = this.f70527a;
        Drawable buttonDrawable = compoundButton.getButtonDrawable();
        if (buttonDrawable != null) {
            if (this.f70530d || this.f70531e) {
                Drawable drawableMutate = buttonDrawable.mutate();
                if (this.f70530d) {
                    drawableMutate.setTintList(this.f70528b);
                }
                if (this.f70531e) {
                    drawableMutate.setTintMode(this.f70529c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(compoundButton.getDrawableState());
                }
                compoundButton.setButtonDrawable(drawableMutate);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m28405b(AttributeSet attributeSet, int i10) {
        int resourceId;
        int resourceId2;
        CompoundButton compoundButton = this.f70527a;
        Context context = compoundButton.getContext();
        int[] iArr = C19253a.f61524m;
        C21695X c21695xM28380f = C21695X.m28380f(context, attributeSet, iArr, i10);
        TypedArray typedArray = c21695xM28380f.f70481b;
        Context context2 = compoundButton.getContext();
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        C24861E.i.m30959b(compoundButton, context2, iArr, attributeSet, c21695xM28380f.f70481b, i10, 0);
        try {
            if (typedArray.hasValue(1) && (resourceId2 = typedArray.getResourceId(1, 0)) != 0) {
                try {
                    compoundButton.setButtonDrawable(C0433a.m810f(compoundButton.getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                    if (typedArray.hasValue(0)) {
                        compoundButton.setButtonDrawable(C0433a.m810f(compoundButton.getContext(), resourceId));
                    }
                }
            } else if (typedArray.hasValue(0) && (resourceId = typedArray.getResourceId(0, 0)) != 0) {
                compoundButton.setButtonDrawable(C0433a.m810f(compoundButton.getContext(), resourceId));
            }
            if (typedArray.hasValue(2)) {
                compoundButton.setButtonTintList(c21695xM28380f.m28381a(2));
            }
            if (typedArray.hasValue(3)) {
                compoundButton.setButtonTintMode(C21678F.m28338c(typedArray.getInt(3, -1), null));
            }
        } finally {
            c21695xM28380f.m28385g();
        }
    }
}
