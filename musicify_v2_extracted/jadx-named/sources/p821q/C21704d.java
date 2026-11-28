package p821q;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import java.util.WeakHashMap;
import p701j.C19253a;
import p943x2.C24861E;
import p943x2.C24873Q;

/* JADX INFO: renamed from: q.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21704d {

    /* JADX INFO: renamed from: a */
    public final View f70504a;

    /* JADX INFO: renamed from: d */
    public C21693V f70507d;

    /* JADX INFO: renamed from: e */
    public C21693V f70508e;

    /* JADX INFO: renamed from: f */
    public C21693V f70509f;

    /* JADX INFO: renamed from: c */
    public int f70506c = -1;

    /* JADX INFO: renamed from: b */
    public final C21712j f70505b = C21712j.m28406a();

    public C21704d(View view) {
        this.f70504a = view;
    }

    /* JADX INFO: renamed from: a */
    public final void m28392a() {
        View view = this.f70504a;
        Drawable background = view.getBackground();
        if (background != null) {
            if (this.f70507d != null) {
                if (this.f70509f == null) {
                    this.f70509f = new C21693V();
                }
                C21693V c21693v = this.f70509f;
                c21693v.f70476a = null;
                c21693v.f70479d = false;
                c21693v.f70477b = null;
                c21693v.f70478c = false;
                WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                ColorStateList colorStateListM30933b = C24861E.d.m30933b(view);
                if (colorStateListM30933b != null) {
                    c21693v.f70479d = true;
                    c21693v.f70476a = colorStateListM30933b;
                }
                PorterDuff.Mode modeM30934c = C24861E.d.m30934c(view);
                if (modeM30934c != null) {
                    c21693v.f70478c = true;
                    c21693v.f70477b = modeM30934c;
                }
                if (c21693v.f70479d || c21693v.f70478c) {
                    C21712j.m28409e(background, c21693v, view.getDrawableState());
                    return;
                }
            }
            C21693V c21693v2 = this.f70508e;
            if (c21693v2 != null) {
                C21712j.m28409e(background, c21693v2, view.getDrawableState());
                return;
            }
            C21693V c21693v3 = this.f70507d;
            if (c21693v3 != null) {
                C21712j.m28409e(background, c21693v3, view.getDrawableState());
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final ColorStateList m28393b() {
        C21693V c21693v = this.f70508e;
        if (c21693v != null) {
            return c21693v.f70476a;
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final PorterDuff.Mode m28394c() {
        C21693V c21693v = this.f70508e;
        if (c21693v != null) {
            return c21693v.f70477b;
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final void m28395d(AttributeSet attributeSet, int i10) {
        ColorStateList colorStateListM28366f;
        View view = this.f70504a;
        Context context = view.getContext();
        int[] iArr = C19253a.f61510B;
        C21695X c21695xM28380f = C21695X.m28380f(context, attributeSet, iArr, i10);
        TypedArray typedArray = c21695xM28380f.f70481b;
        View view2 = this.f70504a;
        Context context2 = view2.getContext();
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        C24861E.i.m30959b(view2, context2, iArr, attributeSet, c21695xM28380f.f70481b, i10, 0);
        try {
            if (typedArray.hasValue(0)) {
                this.f70506c = typedArray.getResourceId(0, -1);
                C21712j c21712j = this.f70505b;
                Context context3 = view.getContext();
                int i11 = this.f70506c;
                synchronized (c21712j) {
                    colorStateListM28366f = c21712j.f70535a.m28366f(context3, i11);
                }
                if (colorStateListM28366f != null) {
                    m28398g(colorStateListM28366f);
                }
            }
            if (typedArray.hasValue(1)) {
                C24861E.d.m30940i(view, c21695xM28380f.m28381a(1));
            }
            if (typedArray.hasValue(2)) {
                C24861E.d.m30941j(view, C21678F.m28338c(typedArray.getInt(2, -1), null));
            }
            c21695xM28380f.m28385g();
        } catch (Throwable th2) {
            c21695xM28380f.m28385g();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m28396e() {
        this.f70506c = -1;
        m28398g(null);
        m28392a();
    }

    /* JADX INFO: renamed from: f */
    public final void m28397f(int i10) {
        ColorStateList colorStateListM28366f;
        this.f70506c = i10;
        C21712j c21712j = this.f70505b;
        if (c21712j != null) {
            Context context = this.f70504a.getContext();
            synchronized (c21712j) {
                colorStateListM28366f = c21712j.f70535a.m28366f(context, i10);
            }
        } else {
            colorStateListM28366f = null;
        }
        m28398g(colorStateListM28366f);
        m28392a();
    }

    /* JADX INFO: renamed from: g */
    public final void m28398g(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f70507d == null) {
                this.f70507d = new C21693V();
            }
            C21693V c21693v = this.f70507d;
            c21693v.f70476a = colorStateList;
            c21693v.f70479d = true;
        } else {
            this.f70507d = null;
        }
        m28392a();
    }

    /* JADX INFO: renamed from: h */
    public final void m28399h(ColorStateList colorStateList) {
        if (this.f70508e == null) {
            this.f70508e = new C21693V();
        }
        C21693V c21693v = this.f70508e;
        c21693v.f70476a = colorStateList;
        c21693v.f70479d = true;
        m28392a();
    }

    /* JADX INFO: renamed from: i */
    public final void m28400i(PorterDuff.Mode mode) {
        if (this.f70508e == null) {
            this.f70508e = new C21693V();
        }
        C21693V c21693v = this.f70508e;
        c21693v.f70477b = mode;
        c21693v.f70478c = true;
        m28392a();
    }
}
