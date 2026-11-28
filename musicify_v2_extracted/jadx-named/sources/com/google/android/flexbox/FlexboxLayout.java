package com.google.android.flexbox;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.exoplayer2.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import p118F9.C1357c;
import p432Ud.C6755c;
import p432Ud.C6756d;
import p432Ud.InterfaceC6753a;
import p432Ud.InterfaceC6754b;
import p943x2.C24861E;
import p943x2.C24873Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class FlexboxLayout extends ViewGroup implements InterfaceC6753a {

    /* JADX INFO: renamed from: H */
    public SparseIntArray f54037H;

    /* JADX INFO: renamed from: L */
    public final C16477a f54038L;

    /* JADX INFO: renamed from: M */
    public List<C6755c> f54039M;

    /* JADX INFO: renamed from: Q */
    public final C16477a.a f54040Q;

    /* JADX INFO: renamed from: a */
    public int f54041a;

    /* JADX INFO: renamed from: b */
    public int f54042b;

    /* JADX INFO: renamed from: c */
    public int f54043c;

    /* JADX INFO: renamed from: d */
    public int f54044d;

    /* JADX INFO: renamed from: e */
    public int f54045e;

    /* JADX INFO: renamed from: f */
    public int f54046f;

    /* JADX INFO: renamed from: g */
    public Drawable f54047g;

    /* JADX INFO: renamed from: h */
    public Drawable f54048h;

    /* JADX INFO: renamed from: j */
    public int f54049j;

    /* JADX INFO: renamed from: k */
    public int f54050k;

    /* JADX INFO: renamed from: l */
    public int f54051l;

    /* JADX INFO: renamed from: x */
    public int f54052x;

    /* JADX INFO: renamed from: y */
    public int[] f54053y;

    /* JADX INFO: renamed from: com.google.android.flexbox.FlexboxLayout$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class C16472a extends ViewGroup.MarginLayoutParams implements InterfaceC6754b {
        public static final Parcelable.Creator<C16472a> CREATOR = new a();

        /* JADX INFO: renamed from: a */
        public int f54054a;

        /* JADX INFO: renamed from: b */
        public float f54055b;

        /* JADX INFO: renamed from: c */
        public float f54056c;

        /* JADX INFO: renamed from: d */
        public int f54057d;

        /* JADX INFO: renamed from: e */
        public float f54058e;

        /* JADX INFO: renamed from: f */
        public int f54059f;

        /* JADX INFO: renamed from: g */
        public int f54060g;

        /* JADX INFO: renamed from: h */
        public int f54061h;

        /* JADX INFO: renamed from: j */
        public int f54062j;

        /* JADX INFO: renamed from: k */
        public boolean f54063k;

        /* JADX INFO: renamed from: com.google.android.flexbox.FlexboxLayout$a$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements Parcelable.Creator<C16472a> {
            @Override // android.os.Parcelable.Creator
            public final C16472a createFromParcel(Parcel parcel) {
                C16472a c16472a = new C16472a(0, 0);
                c16472a.f54054a = 1;
                c16472a.f54055b = 0.0f;
                c16472a.f54056c = 1.0f;
                c16472a.f54057d = -1;
                c16472a.f54058e = -1.0f;
                c16472a.f54059f = -1;
                c16472a.f54060g = -1;
                c16472a.f54061h = 16777215;
                c16472a.f54062j = 16777215;
                c16472a.f54054a = parcel.readInt();
                c16472a.f54055b = parcel.readFloat();
                c16472a.f54056c = parcel.readFloat();
                c16472a.f54057d = parcel.readInt();
                c16472a.f54058e = parcel.readFloat();
                c16472a.f54059f = parcel.readInt();
                c16472a.f54060g = parcel.readInt();
                c16472a.f54061h = parcel.readInt();
                c16472a.f54062j = parcel.readInt();
                c16472a.f54063k = parcel.readByte() != 0;
                ((ViewGroup.MarginLayoutParams) c16472a).bottomMargin = parcel.readInt();
                ((ViewGroup.MarginLayoutParams) c16472a).leftMargin = parcel.readInt();
                ((ViewGroup.MarginLayoutParams) c16472a).rightMargin = parcel.readInt();
                ((ViewGroup.MarginLayoutParams) c16472a).topMargin = parcel.readInt();
                ((ViewGroup.MarginLayoutParams) c16472a).height = parcel.readInt();
                ((ViewGroup.MarginLayoutParams) c16472a).width = parcel.readInt();
                return c16472a;
            }

            @Override // android.os.Parcelable.Creator
            public final C16472a[] newArray(int i10) {
                return new C16472a[i10];
            }
        }

        @Override // p432Ud.InterfaceC6754b
        /* JADX INFO: renamed from: A */
        public final int mo9068A() {
            return this.f54059f;
        }

        @Override // p432Ud.InterfaceC6754b
        /* JADX INFO: renamed from: B */
        public final int mo9069B() {
            return ((ViewGroup.MarginLayoutParams) this).topMargin;
        }

        @Override // p432Ud.InterfaceC6754b
        /* JADX INFO: renamed from: D */
        public final void mo9070D(int i10) {
            this.f54060g = i10;
        }

        @Override // p432Ud.InterfaceC6754b
        /* JADX INFO: renamed from: E */
        public final float mo9071E() {
            return this.f54055b;
        }

        @Override // p432Ud.InterfaceC6754b
        /* JADX INFO: renamed from: I */
        public final float mo9072I() {
            return this.f54058e;
        }

        @Override // p432Ud.InterfaceC6754b
        /* JADX INFO: renamed from: K */
        public final boolean mo9073K() {
            return this.f54063k;
        }

        @Override // p432Ud.InterfaceC6754b
        /* JADX INFO: renamed from: N */
        public final int mo9074N() {
            return this.f54061h;
        }

        @Override // p432Ud.InterfaceC6754b
        /* JADX INFO: renamed from: Q */
        public final void mo9075Q(int i10) {
            this.f54059f = i10;
        }

        @Override // p432Ud.InterfaceC6754b
        /* JADX INFO: renamed from: R */
        public final int mo9076R() {
            return ((ViewGroup.MarginLayoutParams) this).bottomMargin;
        }

        @Override // p432Ud.InterfaceC6754b
        /* JADX INFO: renamed from: T */
        public final int mo9077T() {
            return ((ViewGroup.MarginLayoutParams) this).leftMargin;
        }

        @Override // p432Ud.InterfaceC6754b
        /* JADX INFO: renamed from: W */
        public final int mo9078W() {
            return ((ViewGroup.MarginLayoutParams) this).rightMargin;
        }

        @Override // p432Ud.InterfaceC6754b
        /* JADX INFO: renamed from: Y */
        public final int mo9079Y() {
            return this.f54060g;
        }

        @Override // p432Ud.InterfaceC6754b
        /* JADX INFO: renamed from: Z */
        public final int mo9080Z() {
            return this.f54062j;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // p432Ud.InterfaceC6754b
        /* JADX INFO: renamed from: e */
        public final int mo9081e() {
            return ((ViewGroup.MarginLayoutParams) this).height;
        }

        @Override // p432Ud.InterfaceC6754b
        /* JADX INFO: renamed from: g */
        public final int mo9082g() {
            return ((ViewGroup.MarginLayoutParams) this).width;
        }

        @Override // p432Ud.InterfaceC6754b
        public final int getOrder() {
            return this.f54054a;
        }

        @Override // p432Ud.InterfaceC6754b
        /* JADX INFO: renamed from: s */
        public final int mo9083s() {
            return this.f54057d;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f54054a);
            parcel.writeFloat(this.f54055b);
            parcel.writeFloat(this.f54056c);
            parcel.writeInt(this.f54057d);
            parcel.writeFloat(this.f54058e);
            parcel.writeInt(this.f54059f);
            parcel.writeInt(this.f54060g);
            parcel.writeInt(this.f54061h);
            parcel.writeInt(this.f54062j);
            parcel.writeByte(this.f54063k ? (byte) 1 : (byte) 0);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).height);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).width);
        }

        @Override // p432Ud.InterfaceC6754b
        /* JADX INFO: renamed from: y */
        public final float mo9084y() {
            return this.f54056c;
        }
    }

    public FlexboxLayout(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: a */
    public final void m20270a(Canvas canvas, boolean z10, boolean z11) {
        int paddingLeft = getPaddingLeft();
        int iMax = Math.max(0, (getWidth() - getPaddingRight()) - paddingLeft);
        int size = this.f54039M.size();
        for (int i10 = 0; i10 < size; i10++) {
            C6755c c6755c = this.f54039M.get(i10);
            for (int i11 = 0; i11 < c6755c.f22924h; i11++) {
                int i12 = c6755c.f22931o + i11;
                View viewM20274o = m20274o(i12);
                if (viewM20274o != null && viewM20274o.getVisibility() != 8) {
                    C16472a c16472a = (C16472a) viewM20274o.getLayoutParams();
                    if (m20275p(i12, i11)) {
                        m20273n(canvas, z10 ? viewM20274o.getRight() + ((ViewGroup.MarginLayoutParams) c16472a).rightMargin : (viewM20274o.getLeft() - ((ViewGroup.MarginLayoutParams) c16472a).leftMargin) - this.f54052x, c6755c.f22918b, c6755c.f22923g);
                    }
                    if (i11 == c6755c.f22924h - 1 && (this.f54050k & 4) > 0) {
                        m20273n(canvas, z10 ? (viewM20274o.getLeft() - ((ViewGroup.MarginLayoutParams) c16472a).leftMargin) - this.f54052x : viewM20274o.getRight() + ((ViewGroup.MarginLayoutParams) c16472a).rightMargin, c6755c.f22918b, c6755c.f22923g);
                    }
                }
            }
            if (m20276q(i10)) {
                m20272m(canvas, paddingLeft, z11 ? c6755c.f22920d : c6755c.f22918b - this.f54051l, iMax);
            }
            if (m20277r(i10) && (this.f54049j & 4) > 0) {
                m20272m(canvas, paddingLeft, z11 ? c6755c.f22918b - this.f54051l : c6755c.f22920d, iMax);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public final void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (this.f54037H == null) {
            this.f54037H = new SparseIntArray(getChildCount());
        }
        SparseIntArray sparseIntArray = this.f54037H;
        C16477a c16477a = this.f54038L;
        InterfaceC6753a interfaceC6753a = c16477a.f54117a;
        int flexItemCount = interfaceC6753a.getFlexItemCount();
        ArrayList arrayListM20311f = c16477a.m20311f(flexItemCount);
        C16477a.b bVar = new C16477a.b();
        if (view == null || !(layoutParams instanceof InterfaceC6754b)) {
            bVar.f54125b = 1;
        } else {
            bVar.f54125b = ((InterfaceC6754b) layoutParams).getOrder();
        }
        if (i10 == -1 || i10 == flexItemCount || i10 >= interfaceC6753a.getFlexItemCount()) {
            bVar.f54124a = flexItemCount;
        } else {
            bVar.f54124a = i10;
            for (int i11 = i10; i11 < flexItemCount; i11++) {
                ((C16477a.b) arrayListM20311f.get(i11)).f54124a++;
            }
        }
        arrayListM20311f.add(bVar);
        this.f54053y = C16477a.m20306r(flexItemCount + 1, arrayListM20311f, sparseIntArray);
        super.addView(view, i10, layoutParams);
    }

    @Override // p432Ud.InterfaceC6753a
    /* JADX INFO: renamed from: b */
    public final void mo9058b(View view, int i10, int i11, C6755c c6755c) {
        if (m20275p(i10, i11)) {
            if (mo9067l()) {
                int i12 = c6755c.f22921e;
                int i13 = this.f54052x;
                c6755c.f22921e = i12 + i13;
                c6755c.f22922f += i13;
                return;
            }
            int i14 = c6755c.f22921e;
            int i15 = this.f54051l;
            c6755c.f22921e = i14 + i15;
            c6755c.f22922f += i15;
        }
    }

    @Override // p432Ud.InterfaceC6753a
    /* JADX INFO: renamed from: c */
    public final int mo9059c(int i10, int i11, int i12) {
        return ViewGroup.getChildMeasureSpec(i10, i11, i12);
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C16472a;
    }

    @Override // p432Ud.InterfaceC6753a
    /* JADX INFO: renamed from: d */
    public final View mo9060d(int i10) {
        return getChildAt(i10);
    }

    @Override // p432Ud.InterfaceC6753a
    /* JADX INFO: renamed from: e */
    public final int mo9061e(int i10, int i11, int i12) {
        return ViewGroup.getChildMeasureSpec(i10, i11, i12);
    }

    /* JADX INFO: renamed from: f */
    public final void m20271f(Canvas canvas, boolean z10, boolean z11) {
        int paddingTop = getPaddingTop();
        int iMax = Math.max(0, (getHeight() - getPaddingBottom()) - paddingTop);
        int size = this.f54039M.size();
        for (int i10 = 0; i10 < size; i10++) {
            C6755c c6755c = this.f54039M.get(i10);
            for (int i11 = 0; i11 < c6755c.f22924h; i11++) {
                int i12 = c6755c.f22931o + i11;
                View viewM20274o = m20274o(i12);
                if (viewM20274o != null && viewM20274o.getVisibility() != 8) {
                    C16472a c16472a = (C16472a) viewM20274o.getLayoutParams();
                    if (m20275p(i12, i11)) {
                        m20272m(canvas, c6755c.f22917a, z11 ? viewM20274o.getBottom() + ((ViewGroup.MarginLayoutParams) c16472a).bottomMargin : (viewM20274o.getTop() - ((ViewGroup.MarginLayoutParams) c16472a).topMargin) - this.f54051l, c6755c.f22923g);
                    }
                    if (i11 == c6755c.f22924h - 1 && (this.f54049j & 4) > 0) {
                        m20272m(canvas, c6755c.f22917a, z11 ? (viewM20274o.getTop() - ((ViewGroup.MarginLayoutParams) c16472a).topMargin) - this.f54051l : viewM20274o.getBottom() + ((ViewGroup.MarginLayoutParams) c16472a).bottomMargin, c6755c.f22923g);
                    }
                }
            }
            if (m20276q(i10)) {
                m20273n(canvas, z10 ? c6755c.f22919c : c6755c.f22917a - this.f54052x, paddingTop, iMax);
            }
            if (m20277r(i10) && (this.f54050k & 4) > 0) {
                m20273n(canvas, z10 ? c6755c.f22917a - this.f54052x : c6755c.f22919c, paddingTop, iMax);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        C16472a c16472a = new C16472a(context, attributeSet);
        c16472a.f54054a = 1;
        c16472a.f54055b = 0.0f;
        c16472a.f54056c = 1.0f;
        c16472a.f54057d = -1;
        c16472a.f54058e = -1.0f;
        c16472a.f54059f = -1;
        c16472a.f54060g = -1;
        c16472a.f54061h = 16777215;
        c16472a.f54062j = 16777215;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6756d.f22936b);
        c16472a.f54054a = typedArrayObtainStyledAttributes.getInt(8, 1);
        c16472a.f54055b = typedArrayObtainStyledAttributes.getFloat(2, 0.0f);
        c16472a.f54056c = typedArrayObtainStyledAttributes.getFloat(3, 1.0f);
        c16472a.f54057d = typedArrayObtainStyledAttributes.getInt(0, -1);
        c16472a.f54058e = typedArrayObtainStyledAttributes.getFraction(1, 1, 1, -1.0f);
        c16472a.f54059f = typedArrayObtainStyledAttributes.getDimensionPixelSize(7, -1);
        c16472a.f54060g = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, -1);
        c16472a.f54061h = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, 16777215);
        c16472a.f54062j = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, 16777215);
        c16472a.f54063k = typedArrayObtainStyledAttributes.getBoolean(9, false);
        typedArrayObtainStyledAttributes.recycle();
        return c16472a;
    }

    @Override // p432Ud.InterfaceC6753a
    public int getAlignContent() {
        return this.f54045e;
    }

    @Override // p432Ud.InterfaceC6753a
    public int getAlignItems() {
        return this.f54044d;
    }

    public Drawable getDividerDrawableHorizontal() {
        return this.f54047g;
    }

    public Drawable getDividerDrawableVertical() {
        return this.f54048h;
    }

    @Override // p432Ud.InterfaceC6753a
    public int getFlexDirection() {
        return this.f54041a;
    }

    @Override // p432Ud.InterfaceC6753a
    public int getFlexItemCount() {
        return getChildCount();
    }

    public List<C6755c> getFlexLines() {
        ArrayList arrayList = new ArrayList(this.f54039M.size());
        for (C6755c c6755c : this.f54039M) {
            if (c6755c.m9085a() != 0) {
                arrayList.add(c6755c);
            }
        }
        return arrayList;
    }

    @Override // p432Ud.InterfaceC6753a
    public List<C6755c> getFlexLinesInternal() {
        return this.f54039M;
    }

    @Override // p432Ud.InterfaceC6753a
    public int getFlexWrap() {
        return this.f54042b;
    }

    public int getJustifyContent() {
        return this.f54043c;
    }

    @Override // p432Ud.InterfaceC6753a
    public int getLargestMainSize() {
        Iterator<C6755c> it = this.f54039M.iterator();
        int iMax = Integer.MIN_VALUE;
        while (it.hasNext()) {
            iMax = Math.max(iMax, it.next().f22921e);
        }
        return iMax;
    }

    @Override // p432Ud.InterfaceC6753a
    public int getMaxLine() {
        return this.f54046f;
    }

    public int getShowDividerHorizontal() {
        return this.f54049j;
    }

    public int getShowDividerVertical() {
        return this.f54050k;
    }

    @Override // p432Ud.InterfaceC6753a
    public int getSumOfCrossSize() {
        int size = this.f54039M.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            C6755c c6755c = this.f54039M.get(i11);
            if (m20276q(i11)) {
                i10 += mo9067l() ? this.f54051l : this.f54052x;
            }
            if (m20277r(i11)) {
                i10 += mo9067l() ? this.f54051l : this.f54052x;
            }
            i10 += c6755c.f22923g;
        }
        return i10;
    }

    @Override // p432Ud.InterfaceC6753a
    /* JADX INFO: renamed from: h */
    public final int mo9063h(View view) {
        return 0;
    }

    @Override // p432Ud.InterfaceC6753a
    /* JADX INFO: renamed from: i */
    public final void mo9064i(C6755c c6755c) {
        if (mo9067l()) {
            if ((this.f54050k & 4) > 0) {
                int i10 = c6755c.f22921e;
                int i11 = this.f54052x;
                c6755c.f22921e = i10 + i11;
                c6755c.f22922f += i11;
                return;
            }
            return;
        }
        if ((this.f54049j & 4) > 0) {
            int i12 = c6755c.f22921e;
            int i13 = this.f54051l;
            c6755c.f22921e = i12 + i13;
            c6755c.f22922f += i13;
        }
    }

    @Override // p432Ud.InterfaceC6753a
    /* JADX INFO: renamed from: j */
    public final View mo9065j(int i10) {
        return m20274o(i10);
    }

    @Override // p432Ud.InterfaceC6753a
    /* JADX INFO: renamed from: k */
    public final int mo9066k(View view, int i10, int i11) {
        int i12;
        int i13;
        if (mo9067l()) {
            i12 = m20275p(i10, i11) ? this.f54052x : 0;
            if ((this.f54050k & 4) <= 0) {
                return i12;
            }
            i13 = this.f54052x;
        } else {
            i12 = m20275p(i10, i11) ? this.f54051l : 0;
            if ((this.f54049j & 4) <= 0) {
                return i12;
            }
            i13 = this.f54051l;
        }
        return i12 + i13;
    }

    @Override // p432Ud.InterfaceC6753a
    /* JADX INFO: renamed from: l */
    public final boolean mo9067l() {
        int i10 = this.f54041a;
        return i10 == 0 || i10 == 1;
    }

    /* JADX INFO: renamed from: m */
    public final void m20272m(Canvas canvas, int i10, int i11, int i12) {
        Drawable drawable = this.f54047g;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(i10, i11, i12 + i10, this.f54051l + i11);
        this.f54047g.draw(canvas);
    }

    /* JADX INFO: renamed from: n */
    public final void m20273n(Canvas canvas, int i10, int i11, int i12) {
        Drawable drawable = this.f54048h;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(i10, i11, this.f54052x + i10, i12 + i11);
        this.f54048h.draw(canvas);
    }

    /* JADX INFO: renamed from: o */
    public final View m20274o(int i10) {
        if (i10 < 0) {
            return null;
        }
        int[] iArr = this.f54053y;
        if (i10 >= iArr.length) {
            return null;
        }
        return getChildAt(iArr[i10]);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.f54048h == null && this.f54047g == null) {
            return;
        }
        if (this.f54049j == 0 && this.f54050k == 0) {
            return;
        }
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        int layoutDirection = getLayoutDirection();
        int i10 = this.f54041a;
        if (i10 == 0) {
            m20270a(canvas, layoutDirection == 1, this.f54042b == 2);
            return;
        }
        if (i10 == 1) {
            m20270a(canvas, layoutDirection != 1, this.f54042b == 2);
            return;
        }
        if (i10 == 2) {
            boolean z10 = layoutDirection == 1;
            if (this.f54042b == 2) {
                z10 = !z10;
            }
            m20271f(canvas, z10, false);
            return;
        }
        if (i10 != 3) {
            return;
        }
        boolean z11 = layoutDirection == 1;
        if (this.f54042b == 2) {
            z11 = !z11;
        }
        m20271f(canvas, z11, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        boolean z11;
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        int layoutDirection = getLayoutDirection();
        int i14 = this.f54041a;
        if (i14 == 0) {
            m20278s(layoutDirection == 1, i10, i11, i12, i13);
            return;
        }
        if (i14 == 1) {
            m20278s(layoutDirection != 1, i10, i11, i12, i13);
            return;
        }
        if (i14 == 2) {
            z11 = layoutDirection == 1;
            if (this.f54042b == 2) {
                z11 = !z11;
            }
            m20279t(i10, i11, i12, i13, z11, false);
            return;
        }
        if (i14 != 3) {
            throw new IllegalStateException("Invalid flex direction is set: " + this.f54041a);
        }
        z11 = layoutDirection == 1;
        if (this.f54042b == 2) {
            z11 = !z11;
        }
        m20279t(i10, i11, i12, i13, z11, true);
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        if (this.f54037H == null) {
            this.f54037H = new SparseIntArray(getChildCount());
        }
        SparseIntArray sparseIntArray = this.f54037H;
        C16477a c16477a = this.f54038L;
        InterfaceC6753a interfaceC6753a = c16477a.f54117a;
        int flexItemCount = interfaceC6753a.getFlexItemCount();
        if (sparseIntArray.size() != flexItemCount) {
            SparseIntArray sparseIntArray2 = this.f54037H;
            int flexItemCount2 = c16477a.f54117a.getFlexItemCount();
            this.f54053y = C16477a.m20306r(flexItemCount2, c16477a.m20311f(flexItemCount2), sparseIntArray2);
            break;
        }
        for (int i12 = 0; i12 < flexItemCount; i12++) {
            View viewMo9060d = interfaceC6753a.mo9060d(i12);
            if (viewMo9060d != null && ((InterfaceC6754b) viewMo9060d.getLayoutParams()).getOrder() != sparseIntArray.get(i12)) {
                SparseIntArray sparseIntArray3 = this.f54037H;
                int flexItemCount3 = c16477a.f54117a.getFlexItemCount();
                this.f54053y = C16477a.m20306r(flexItemCount3, c16477a.m20311f(flexItemCount3), sparseIntArray3);
                break;
            }
        }
        int i13 = this.f54041a;
        C16477a.a aVar = this.f54040Q;
        if (i13 != 0 && i13 != 1) {
            if (i13 != 2 && i13 != 3) {
                throw new IllegalStateException("Invalid value for the flex direction is set: " + this.f54041a);
            }
            this.f54039M.clear();
            aVar.f54122a = null;
            aVar.f54123b = 0;
            this.f54038L.m20308b(this.f54040Q, i11, i10, Log.LOG_LEVEL_OFF, 0, -1, null);
            this.f54039M = aVar.f54122a;
            c16477a.m20313h(i10, i11, 0);
            c16477a.m20312g(i10, i11, getPaddingRight() + getPaddingLeft());
            c16477a.m20325u(0);
            m20280u(this.f54041a, i10, i11, aVar.f54123b);
            return;
        }
        this.f54039M.clear();
        aVar.f54122a = null;
        aVar.f54123b = 0;
        this.f54038L.m20308b(this.f54040Q, i10, i11, Log.LOG_LEVEL_OFF, 0, -1, null);
        this.f54039M = aVar.f54122a;
        c16477a.m20313h(i10, i11, 0);
        if (this.f54044d == 3) {
            for (C6755c c6755c : this.f54039M) {
                int iMax = Integer.MIN_VALUE;
                for (int i14 = 0; i14 < c6755c.f22924h; i14++) {
                    View viewM20274o = m20274o(c6755c.f22931o + i14);
                    if (viewM20274o != null && viewM20274o.getVisibility() != 8) {
                        C16472a c16472a = (C16472a) viewM20274o.getLayoutParams();
                        iMax = this.f54042b != 2 ? Math.max(iMax, viewM20274o.getMeasuredHeight() + Math.max(c6755c.f22928l - viewM20274o.getBaseline(), ((ViewGroup.MarginLayoutParams) c16472a).topMargin) + ((ViewGroup.MarginLayoutParams) c16472a).bottomMargin) : Math.max(iMax, viewM20274o.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c16472a).topMargin + Math.max(viewM20274o.getBaseline() + (c6755c.f22928l - viewM20274o.getMeasuredHeight()), ((ViewGroup.MarginLayoutParams) c16472a).bottomMargin));
                    }
                }
                c6755c.f22923g = iMax;
            }
        }
        c16477a.m20312g(i10, i11, getPaddingBottom() + getPaddingTop());
        c16477a.m20325u(0);
        m20280u(this.f54041a, i10, i11, aVar.f54123b);
    }

    /* JADX INFO: renamed from: p */
    public final boolean m20275p(int i10, int i11) {
        for (int i12 = 1; i12 <= i11; i12++) {
            View viewM20274o = m20274o(i10 - i12);
            if (viewM20274o != null && viewM20274o.getVisibility() != 8) {
                if (mo9067l()) {
                    return (this.f54050k & 2) != 0;
                }
                return (this.f54049j & 2) != 0;
            }
        }
        if (mo9067l()) {
            return (this.f54050k & 1) != 0;
        }
        return (this.f54049j & 1) != 0;
    }

    /* JADX INFO: renamed from: q */
    public final boolean m20276q(int i10) {
        if (i10 >= 0 && i10 < this.f54039M.size()) {
            for (int i11 = 0; i11 < i10; i11++) {
                if (this.f54039M.get(i11).m9085a() > 0) {
                    if (mo9067l()) {
                        return (this.f54049j & 2) != 0;
                    }
                    return (this.f54050k & 2) != 0;
                }
            }
            if (mo9067l()) {
                return (this.f54049j & 1) != 0;
            }
            if ((this.f54050k & 1) != 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: r */
    public final boolean m20277r(int i10) {
        if (i10 >= 0 && i10 < this.f54039M.size()) {
            for (int i11 = i10 + 1; i11 < this.f54039M.size(); i11++) {
                if (this.f54039M.get(i11).m9085a() > 0) {
                    return false;
                }
            }
            if (mo9067l()) {
                return (this.f54049j & 4) != 0;
            }
            if ((this.f54050k & 4) != 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:49:0x0108  */
    /* JADX WARN: Code duplicated, block: B:51:0x0112  */
    /* JADX WARN: Code duplicated, block: B:57:0x0126  */
    /* JADX WARN: Code duplicated, block: B:60:0x012c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x012e  */
    /* JADX WARN: Code duplicated, block: B:63:0x0151  */
    /* JADX WARN: Code duplicated, block: B:64:0x0172  */
    /* JADX WARN: Code duplicated, block: B:66:0x017e  */
    /* JADX WARN: Code duplicated, block: B:67:0x0199  */
    /* JADX WARN: Code duplicated, block: B:70:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:72:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:74:0x01ea  */
    /* JADX INFO: renamed from: s */
    public final void m20278s(boolean z10, int i10, int i11, int i12, int i13) {
        float measuredWidth;
        float f10;
        float f11;
        float fMax;
        int i14;
        int i15;
        View viewM20274o;
        boolean z11;
        int i16;
        float f12;
        float f13;
        int i17;
        float f14;
        int i18;
        View view;
        C6755c c6755c;
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int i19 = i12 - i10;
        int paddingBottom = (i13 - i11) - getPaddingBottom();
        int paddingTop = getPaddingTop();
        int size = this.f54039M.size();
        for (int i20 = 0; i20 < size; i20++) {
            C6755c c6755c2 = this.f54039M.get(i20);
            if (m20276q(i20)) {
                int i21 = this.f54051l;
                paddingBottom -= i21;
                paddingTop += i21;
            }
            int i22 = paddingBottom;
            int i23 = this.f54043c;
            char c10 = 4;
            int i24 = 2;
            boolean z12 = true;
            if (i23 == 0) {
                measuredWidth = paddingLeft;
                f10 = i19 - paddingRight;
            } else if (i23 != 1) {
                if (i23 == 2) {
                    int i25 = c6755c2.f22921e;
                    measuredWidth = paddingLeft + ((i19 - i25) / 2.0f);
                    f10 = (i19 - paddingRight) - ((i19 - i25) / 2.0f);
                } else if (i23 == 3) {
                    measuredWidth = paddingLeft;
                    int iM9085a = c6755c2.m9085a();
                    f11 = (i19 - c6755c2.f22921e) / (iM9085a != 1 ? iM9085a - 1 : 1.0f);
                    f10 = i19 - paddingRight;
                } else if (i23 == 4) {
                    int iM9085a2 = c6755c2.m9085a();
                    float f15 = iM9085a2 != 0 ? (i19 - c6755c2.f22921e) / iM9085a2 : 0.0f;
                    float f16 = f15 / 2.0f;
                    measuredWidth = paddingLeft + f16;
                    float f17 = (i19 - paddingRight) - f16;
                    f11 = f15;
                    f10 = f17;
                } else {
                    if (i23 != 5) {
                        throw new IllegalStateException("Invalid justifyContent is set: " + this.f54043c);
                    }
                    int iM9085a3 = c6755c2.m9085a();
                    f11 = iM9085a3 != 0 ? (i19 - c6755c2.f22921e) / (iM9085a3 + 1) : 0.0f;
                    measuredWidth = paddingLeft + f11;
                    f10 = (i19 - paddingRight) - f11;
                }
                fMax = Math.max(f11, 0.0f);
                i14 = 0;
                while (i14 < c6755c2.f22924h) {
                    i15 = c6755c2.f22931o + i14;
                    viewM20274o = m20274o(i15);
                    char c11 = c10;
                    if (viewM20274o != null) {
                        z11 = z12;
                        if (viewM20274o.getVisibility() == 8) {
                            z11 = z11;
                        } else {
                            C16472a c16472a = (C16472a) viewM20274o.getLayoutParams();
                            f12 = measuredWidth + ((ViewGroup.MarginLayoutParams) c16472a).leftMargin;
                            f13 = f10 - ((ViewGroup.MarginLayoutParams) c16472a).rightMargin;
                            if (m20275p(i15, i14)) {
                                int i26 = this.f54052x;
                                float f18 = i26;
                                f12 += f18;
                                f13 -= f18;
                                i17 = i26;
                            } else {
                                i17 = 0;
                            }
                            f14 = f13;
                            if (i14 == c6755c2.f22924h - 1 || (this.f54050k & 4) <= 0) {
                                i18 = 0;
                            } else {
                                i18 = this.f54052x;
                            }
                            if (this.f54042b == i24) {
                                if (z10) {
                                    view = viewM20274o;
                                    this.f54038L.m20320o(view, c6755c2, Math.round(f14) - viewM20274o.getMeasuredWidth(), i22 - viewM20274o.getMeasuredHeight(), Math.round(f14), i22);
                                } else {
                                    view = viewM20274o;
                                    this.f54038L.m20320o(view, c6755c2, Math.round(f12), i22 - view.getMeasuredHeight(), view.getMeasuredWidth() + Math.round(f12), i22);
                                }
                                i16 = i22;
                            } else {
                                i24 = i24;
                                i14 = i14;
                                i16 = i22;
                                view = viewM20274o;
                                z11 = z11;
                                if (z10) {
                                    this.f54038L.m20320o(view, c6755c2, Math.round(f14) - view.getMeasuredWidth(), paddingTop, Math.round(f14), view.getMeasuredHeight() + paddingTop);
                                } else {
                                    int i27 = paddingTop;
                                    this.f54038L.m20320o(view, c6755c2, Math.round(f12), i27, view.getMeasuredWidth() + Math.round(f12), view.getMeasuredHeight() + i27);
                                    paddingTop = i27;
                                }
                            }
                            measuredWidth = f12 + view.getMeasuredWidth() + fMax + ((ViewGroup.MarginLayoutParams) c16472a).rightMargin;
                            float measuredWidth2 = f14 - ((view.getMeasuredWidth() + fMax) + ((ViewGroup.MarginLayoutParams) c16472a).leftMargin);
                            if (z10) {
                                c6755c = c6755c2;
                                c6755c.m9086b(view, i18, 0, i17, 0);
                            } else {
                                c6755c = c6755c2;
                                c6755c.m9086b(view, i17, 0, i18, 0);
                            }
                            c6755c2 = c6755c;
                            f10 = measuredWidth2;
                        }
                        i14++;
                        c10 = c11;
                        z12 = z11;
                        i24 = i24;
                        i22 = i16;
                    } else {
                        z11 = z12;
                    }
                    i24 = i24;
                    i14 = i14;
                    i16 = i22;
                    i14++;
                    c10 = c11;
                    z12 = z11;
                    i24 = i24;
                    i22 = i16;
                }
                int i28 = c6755c2.f22923g;
                paddingTop += i28;
                paddingBottom = i22 - i28;
            } else {
                int i29 = c6755c2.f22921e;
                f10 = i29 - paddingLeft;
                measuredWidth = (i19 - i29) + paddingRight;
            }
            f11 = 0.0f;
            fMax = Math.max(f11, 0.0f);
            i14 = 0;
            while (i14 < c6755c2.f22924h) {
                i15 = c6755c2.f22931o + i14;
                viewM20274o = m20274o(i15);
                char c12 = c10;
                if (viewM20274o != null) {
                    z11 = z12;
                    if (viewM20274o.getVisibility() == 8) {
                        z11 = z11;
                    } else {
                        C16472a c16472a2 = (C16472a) viewM20274o.getLayoutParams();
                        f12 = measuredWidth + ((ViewGroup.MarginLayoutParams) c16472a2).leftMargin;
                        f13 = f10 - ((ViewGroup.MarginLayoutParams) c16472a2).rightMargin;
                        if (m20275p(i15, i14)) {
                            int i210 = this.f54052x;
                            float f19 = i210;
                            f12 += f19;
                            f13 -= f19;
                            i17 = i210;
                        } else {
                            i17 = 0;
                        }
                        f14 = f13;
                        if (i14 == c6755c2.f22924h - 1) {
                            i18 = 0;
                        } else {
                            i18 = 0;
                        }
                        if (this.f54042b == i24) {
                            if (z10) {
                                view = viewM20274o;
                                this.f54038L.m20320o(view, c6755c2, Math.round(f14) - viewM20274o.getMeasuredWidth(), i22 - viewM20274o.getMeasuredHeight(), Math.round(f14), i22);
                            } else {
                                view = viewM20274o;
                                this.f54038L.m20320o(view, c6755c2, Math.round(f12), i22 - view.getMeasuredHeight(), view.getMeasuredWidth() + Math.round(f12), i22);
                            }
                            i16 = i22;
                        } else {
                            i24 = i24;
                            i14 = i14;
                            i16 = i22;
                            view = viewM20274o;
                            z11 = z11;
                            if (z10) {
                                this.f54038L.m20320o(view, c6755c2, Math.round(f14) - view.getMeasuredWidth(), paddingTop, Math.round(f14), view.getMeasuredHeight() + paddingTop);
                            } else {
                                int i211 = paddingTop;
                                this.f54038L.m20320o(view, c6755c2, Math.round(f12), i211, view.getMeasuredWidth() + Math.round(f12), view.getMeasuredHeight() + i211);
                                paddingTop = i211;
                            }
                        }
                        measuredWidth = f12 + view.getMeasuredWidth() + fMax + ((ViewGroup.MarginLayoutParams) c16472a2).rightMargin;
                        float measuredWidth3 = f14 - ((view.getMeasuredWidth() + fMax) + ((ViewGroup.MarginLayoutParams) c16472a2).leftMargin);
                        if (z10) {
                            c6755c = c6755c2;
                            c6755c.m9086b(view, i18, 0, i17, 0);
                        } else {
                            c6755c = c6755c2;
                            c6755c.m9086b(view, i17, 0, i18, 0);
                        }
                        c6755c2 = c6755c;
                        f10 = measuredWidth3;
                    }
                    i14++;
                    c10 = c12;
                    z12 = z11;
                    i24 = i24;
                    i22 = i16;
                } else {
                    z11 = z12;
                }
                i24 = i24;
                i14 = i14;
                i16 = i22;
                i14++;
                c10 = c12;
                z12 = z11;
                i24 = i24;
                i22 = i16;
            }
            int i212 = c6755c2.f22923g;
            paddingTop += i212;
            paddingBottom = i22 - i212;
        }
    }

    public void setAlignContent(int i10) {
        if (this.f54045e != i10) {
            this.f54045e = i10;
            requestLayout();
        }
    }

    public void setAlignItems(int i10) {
        if (this.f54044d != i10) {
            this.f54044d = i10;
            requestLayout();
        }
    }

    public void setDividerDrawable(Drawable drawable) {
        setDividerDrawableHorizontal(drawable);
        setDividerDrawableVertical(drawable);
    }

    public void setDividerDrawableHorizontal(Drawable drawable) {
        if (drawable == this.f54047g) {
            return;
        }
        this.f54047g = drawable;
        if (drawable != null) {
            this.f54051l = drawable.getIntrinsicHeight();
        } else {
            this.f54051l = 0;
        }
        if (this.f54047g == null && this.f54048h == null) {
            setWillNotDraw(true);
        } else {
            setWillNotDraw(false);
        }
        requestLayout();
    }

    public void setDividerDrawableVertical(Drawable drawable) {
        if (drawable == this.f54048h) {
            return;
        }
        this.f54048h = drawable;
        if (drawable != null) {
            this.f54052x = drawable.getIntrinsicWidth();
        } else {
            this.f54052x = 0;
        }
        if (this.f54047g == null && this.f54048h == null) {
            setWillNotDraw(true);
        } else {
            setWillNotDraw(false);
        }
        requestLayout();
    }

    public void setFlexDirection(int i10) {
        if (this.f54041a != i10) {
            this.f54041a = i10;
            requestLayout();
        }
    }

    @Override // p432Ud.InterfaceC6753a
    public void setFlexLines(List<C6755c> list) {
        this.f54039M = list;
    }

    public void setFlexWrap(int i10) {
        if (this.f54042b != i10) {
            this.f54042b = i10;
            requestLayout();
        }
    }

    public void setJustifyContent(int i10) {
        if (this.f54043c != i10) {
            this.f54043c = i10;
            requestLayout();
        }
    }

    public void setMaxLine(int i10) {
        if (this.f54046f != i10) {
            this.f54046f = i10;
            requestLayout();
        }
    }

    public void setShowDivider(int i10) {
        setShowDividerVertical(i10);
        setShowDividerHorizontal(i10);
    }

    public void setShowDividerHorizontal(int i10) {
        if (i10 != this.f54049j) {
            this.f54049j = i10;
            requestLayout();
        }
    }

    public void setShowDividerVertical(int i10) {
        if (i10 != this.f54050k) {
            this.f54050k = i10;
            requestLayout();
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:46:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:50:0x0107  */
    /* JADX WARN: Code duplicated, block: B:56:0x0119  */
    /* JADX WARN: Code duplicated, block: B:58:0x011d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x011f  */
    /* JADX WARN: Code duplicated, block: B:61:0x0142  */
    /* JADX WARN: Code duplicated, block: B:62:0x0162  */
    /* JADX WARN: Code duplicated, block: B:64:0x016b  */
    /* JADX WARN: Code duplicated, block: B:65:0x0187  */
    /* JADX WARN: Code duplicated, block: B:68:0x01be  */
    /* JADX WARN: Code duplicated, block: B:70:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:72:0x01d6  */
    /* JADX INFO: renamed from: t */
    public final void m20279t(int i10, int i11, int i12, int i13, boolean z10, boolean z11) {
        float measuredHeight;
        float f10;
        float f11;
        float fMax;
        int i14;
        int i15;
        View viewM20274o;
        boolean z12;
        int i16;
        float f12;
        float f13;
        int i17;
        float f14;
        int i18;
        View view;
        C6755c c6755c;
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int paddingRight = getPaddingRight();
        int paddingLeft = getPaddingLeft();
        int i19 = i13 - i11;
        int i20 = (i12 - i10) - paddingRight;
        int size = this.f54039M.size();
        for (int i21 = 0; i21 < size; i21++) {
            C6755c c6755c2 = this.f54039M.get(i21);
            if (m20276q(i21)) {
                int i22 = this.f54052x;
                paddingLeft += i22;
                i20 -= i22;
            }
            int i23 = i20;
            int i24 = this.f54043c;
            boolean z13 = true;
            int i25 = 4;
            if (i24 == 0) {
                measuredHeight = paddingTop;
                f10 = i19 - paddingBottom;
            } else if (i24 != 1) {
                if (i24 == 2) {
                    float f15 = (i19 - c6755c2.f22921e) / 2.0f;
                    measuredHeight = paddingTop + f15;
                    f10 = (i19 - paddingBottom) - f15;
                } else if (i24 == 3) {
                    measuredHeight = paddingTop;
                    int iM9085a = c6755c2.m9085a();
                    f11 = (i19 - c6755c2.f22921e) / (iM9085a != 1 ? iM9085a - 1 : 1.0f);
                    f10 = i19 - paddingBottom;
                } else if (i24 == 4) {
                    int iM9085a2 = c6755c2.m9085a();
                    f11 = iM9085a2 != 0 ? (i19 - c6755c2.f22921e) / iM9085a2 : 0.0f;
                    float f16 = f11 / 2.0f;
                    measuredHeight = paddingTop + f16;
                    f10 = (i19 - paddingBottom) - f16;
                } else {
                    if (i24 != 5) {
                        throw new IllegalStateException("Invalid justifyContent is set: " + this.f54043c);
                    }
                    int iM9085a3 = c6755c2.m9085a();
                    f11 = iM9085a3 != 0 ? (i19 - c6755c2.f22921e) / (iM9085a3 + 1) : 0.0f;
                    measuredHeight = paddingTop + f11;
                    f10 = (i19 - paddingBottom) - f11;
                }
                fMax = Math.max(f11, 0.0f);
                i14 = 0;
                while (i14 < c6755c2.f22924h) {
                    i15 = c6755c2.f22931o + i14;
                    viewM20274o = m20274o(i15);
                    if (viewM20274o != null) {
                        z12 = z13;
                        if (viewM20274o.getVisibility() == 8) {
                            C16472a c16472a = (C16472a) viewM20274o.getLayoutParams();
                            f12 = measuredHeight + ((ViewGroup.MarginLayoutParams) c16472a).topMargin;
                            f13 = f10 - ((ViewGroup.MarginLayoutParams) c16472a).bottomMargin;
                            if (m20275p(i15, i14)) {
                                i17 = this.f54051l;
                                float f17 = i17;
                                f12 += f17;
                                f13 -= f17;
                            } else {
                                i17 = 0;
                            }
                            f14 = f13;
                            if (i14 == c6755c2.f22924h - 1 || (this.f54049j & i25) <= 0) {
                                i18 = 0;
                            } else {
                                i18 = this.f54051l;
                            }
                            if (z10) {
                                if (z11) {
                                    view = viewM20274o;
                                    this.f54038L.m20321p(view, c6755c2, true, i23 - viewM20274o.getMeasuredWidth(), Math.round(f14) - viewM20274o.getMeasuredHeight(), i23, Math.round(f14));
                                } else {
                                    view = viewM20274o;
                                    this.f54038L.m20321p(view, c6755c2, true, i23 - view.getMeasuredWidth(), Math.round(f12), i23, view.getMeasuredHeight() + Math.round(f12));
                                }
                                i16 = i23;
                            } else {
                                i25 = i25;
                                i14 = i14;
                                view = viewM20274o;
                                i16 = i23;
                                if (z11) {
                                    this.f54038L.m20321p(view, c6755c2, false, paddingLeft, Math.round(f14) - view.getMeasuredHeight(), view.getMeasuredWidth() + paddingLeft, Math.round(f14));
                                } else {
                                    int i26 = paddingLeft;
                                    this.f54038L.m20321p(view, c6755c2, false, i26, Math.round(f12), view.getMeasuredWidth() + i26, view.getMeasuredHeight() + Math.round(f12));
                                    paddingLeft = i26;
                                }
                            }
                            measuredHeight = f12 + view.getMeasuredHeight() + fMax + ((ViewGroup.MarginLayoutParams) c16472a).bottomMargin;
                            float measuredHeight2 = f14 - ((view.getMeasuredHeight() + fMax) + ((ViewGroup.MarginLayoutParams) c16472a).topMargin);
                            if (z11) {
                                c6755c = c6755c2;
                                c6755c.m9086b(view, 0, i18, 0, i17);
                            } else {
                                c6755c = c6755c2;
                                c6755c.m9086b(view, 0, i17, 0, i18);
                            }
                            c6755c2 = c6755c;
                            f10 = measuredHeight2;
                        }
                        i14++;
                        z13 = z12;
                        i25 = i25;
                        i23 = i16;
                    } else {
                        z12 = z13;
                    }
                    i25 = i25;
                    i14 = i14;
                    i16 = i23;
                    i14++;
                    z13 = z12;
                    i25 = i25;
                    i23 = i16;
                }
                int i27 = c6755c2.f22923g;
                paddingLeft += i27;
                i20 = i23 - i27;
            } else {
                int i28 = c6755c2.f22921e;
                f10 = i28 - paddingTop;
                measuredHeight = (i19 - i28) + paddingBottom;
            }
            f11 = 0.0f;
            fMax = Math.max(f11, 0.0f);
            i14 = 0;
            while (i14 < c6755c2.f22924h) {
                i15 = c6755c2.f22931o + i14;
                viewM20274o = m20274o(i15);
                if (viewM20274o != null) {
                    z12 = z13;
                    if (viewM20274o.getVisibility() == 8) {
                        C16472a c16472a2 = (C16472a) viewM20274o.getLayoutParams();
                        f12 = measuredHeight + ((ViewGroup.MarginLayoutParams) c16472a2).topMargin;
                        f13 = f10 - ((ViewGroup.MarginLayoutParams) c16472a2).bottomMargin;
                        if (m20275p(i15, i14)) {
                            i17 = this.f54051l;
                            float f18 = i17;
                            f12 += f18;
                            f13 -= f18;
                        } else {
                            i17 = 0;
                        }
                        f14 = f13;
                        if (i14 == c6755c2.f22924h - 1) {
                            i18 = 0;
                        } else {
                            i18 = 0;
                        }
                        if (z10) {
                            if (z11) {
                                view = viewM20274o;
                                this.f54038L.m20321p(view, c6755c2, true, i23 - viewM20274o.getMeasuredWidth(), Math.round(f14) - viewM20274o.getMeasuredHeight(), i23, Math.round(f14));
                            } else {
                                view = viewM20274o;
                                this.f54038L.m20321p(view, c6755c2, true, i23 - view.getMeasuredWidth(), Math.round(f12), i23, view.getMeasuredHeight() + Math.round(f12));
                            }
                            i16 = i23;
                        } else {
                            i25 = i25;
                            i14 = i14;
                            view = viewM20274o;
                            i16 = i23;
                            if (z11) {
                                this.f54038L.m20321p(view, c6755c2, false, paddingLeft, Math.round(f14) - view.getMeasuredHeight(), view.getMeasuredWidth() + paddingLeft, Math.round(f14));
                            } else {
                                int i29 = paddingLeft;
                                this.f54038L.m20321p(view, c6755c2, false, i29, Math.round(f12), view.getMeasuredWidth() + i29, view.getMeasuredHeight() + Math.round(f12));
                                paddingLeft = i29;
                            }
                        }
                        measuredHeight = f12 + view.getMeasuredHeight() + fMax + ((ViewGroup.MarginLayoutParams) c16472a2).bottomMargin;
                        float measuredHeight3 = f14 - ((view.getMeasuredHeight() + fMax) + ((ViewGroup.MarginLayoutParams) c16472a2).topMargin);
                        if (z11) {
                            c6755c = c6755c2;
                            c6755c.m9086b(view, 0, i18, 0, i17);
                        } else {
                            c6755c = c6755c2;
                            c6755c.m9086b(view, 0, i17, 0, i18);
                        }
                        c6755c2 = c6755c;
                        f10 = measuredHeight3;
                    }
                    i14++;
                    z13 = z12;
                    i25 = i25;
                    i23 = i16;
                } else {
                    z12 = z13;
                }
                i25 = i25;
                i14 = i14;
                i16 = i23;
                i14++;
                z13 = z12;
                i25 = i25;
                i23 = i16;
            }
            int i210 = c6755c2.f22923g;
            paddingLeft += i210;
            i20 = i23 - i210;
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m20280u(int i10, int i11, int i12, int i13) {
        int paddingBottom;
        int largestMainSize;
        int iResolveSizeAndState;
        int iResolveSizeAndState2;
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        int mode2 = View.MeasureSpec.getMode(i12);
        int size2 = View.MeasureSpec.getSize(i12);
        if (i10 == 0 || i10 == 1) {
            paddingBottom = getPaddingBottom() + getPaddingTop() + getSumOfCrossSize();
            largestMainSize = getLargestMainSize();
        } else {
            if (i10 != 2 && i10 != 3) {
                throw new IllegalArgumentException(C1357c.m2282a(i10, "Invalid flex direction: "));
            }
            paddingBottom = getLargestMainSize();
            largestMainSize = getPaddingRight() + getPaddingLeft() + getSumOfCrossSize();
        }
        if (mode == Integer.MIN_VALUE) {
            if (size < largestMainSize) {
                i13 = View.combineMeasuredStates(i13, 16777216);
            } else {
                size = largestMainSize;
            }
            iResolveSizeAndState = View.resolveSizeAndState(size, i11, i13);
        } else if (mode == 0) {
            iResolveSizeAndState = View.resolveSizeAndState(largestMainSize, i11, i13);
        } else {
            if (mode != 1073741824) {
                throw new IllegalStateException(C1357c.m2282a(mode, "Unknown width mode is set: "));
            }
            if (size < largestMainSize) {
                i13 = View.combineMeasuredStates(i13, 16777216);
            }
            iResolveSizeAndState = View.resolveSizeAndState(size, i11, i13);
        }
        if (mode2 == Integer.MIN_VALUE) {
            if (size2 < paddingBottom) {
                i13 = View.combineMeasuredStates(i13, 256);
            } else {
                size2 = paddingBottom;
            }
            iResolveSizeAndState2 = View.resolveSizeAndState(size2, i12, i13);
        } else if (mode2 == 0) {
            iResolveSizeAndState2 = View.resolveSizeAndState(paddingBottom, i12, i13);
        } else {
            if (mode2 != 1073741824) {
                throw new IllegalStateException(C1357c.m2282a(mode2, "Unknown height mode is set: "));
            }
            if (size2 < paddingBottom) {
                i13 = View.combineMeasuredStates(i13, 256);
            }
            iResolveSizeAndState2 = View.resolveSizeAndState(size2, i12, i13);
        }
        setMeasuredDimension(iResolveSizeAndState, iResolveSizeAndState2);
    }

    public FlexboxLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FlexboxLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f54046f = -1;
        this.f54038L = new C16477a(this);
        this.f54039M = new ArrayList();
        this.f54040Q = new C16477a.a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6756d.f22935a, i10, 0);
        this.f54041a = typedArrayObtainStyledAttributes.getInt(5, 0);
        this.f54042b = typedArrayObtainStyledAttributes.getInt(6, 0);
        this.f54043c = typedArrayObtainStyledAttributes.getInt(7, 0);
        this.f54044d = typedArrayObtainStyledAttributes.getInt(1, 0);
        this.f54045e = typedArrayObtainStyledAttributes.getInt(0, 0);
        this.f54046f = typedArrayObtainStyledAttributes.getInt(8, -1);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(2);
        if (drawable != null) {
            setDividerDrawableHorizontal(drawable);
            setDividerDrawableVertical(drawable);
        }
        Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(3);
        if (drawable2 != null) {
            setDividerDrawableHorizontal(drawable2);
        }
        Drawable drawable3 = typedArrayObtainStyledAttributes.getDrawable(4);
        if (drawable3 != null) {
            setDividerDrawableVertical(drawable3);
        }
        int i11 = typedArrayObtainStyledAttributes.getInt(9, 0);
        if (i11 != 0) {
            this.f54050k = i11;
            this.f54049j = i11;
        }
        int i12 = typedArrayObtainStyledAttributes.getInt(11, 0);
        if (i12 != 0) {
            this.f54050k = i12;
        }
        int i13 = typedArrayObtainStyledAttributes.getInt(10, 0);
        if (i13 != 0) {
            this.f54049j = i13;
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof C16472a) {
            C16472a c16472a = (C16472a) layoutParams;
            C16472a c16472a2 = new C16472a(c16472a);
            c16472a2.f54054a = 1;
            c16472a2.f54055b = 0.0f;
            c16472a2.f54056c = 1.0f;
            c16472a2.f54057d = -1;
            c16472a2.f54058e = -1.0f;
            c16472a2.f54059f = -1;
            c16472a2.f54060g = -1;
            c16472a2.f54061h = 16777215;
            c16472a2.f54062j = 16777215;
            c16472a2.f54054a = c16472a.f54054a;
            c16472a2.f54055b = c16472a.f54055b;
            c16472a2.f54056c = c16472a.f54056c;
            c16472a2.f54057d = c16472a.f54057d;
            c16472a2.f54058e = c16472a.f54058e;
            c16472a2.f54059f = c16472a.f54059f;
            c16472a2.f54060g = c16472a.f54060g;
            c16472a2.f54061h = c16472a.f54061h;
            c16472a2.f54062j = c16472a.f54062j;
            c16472a2.f54063k = c16472a.f54063k;
            return c16472a2;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            C16472a c16472a3 = new C16472a((ViewGroup.MarginLayoutParams) layoutParams);
            c16472a3.f54054a = 1;
            c16472a3.f54055b = 0.0f;
            c16472a3.f54056c = 1.0f;
            c16472a3.f54057d = -1;
            c16472a3.f54058e = -1.0f;
            c16472a3.f54059f = -1;
            c16472a3.f54060g = -1;
            c16472a3.f54061h = 16777215;
            c16472a3.f54062j = 16777215;
            return c16472a3;
        }
        C16472a c16472a4 = new C16472a(layoutParams);
        c16472a4.f54054a = 1;
        c16472a4.f54055b = 0.0f;
        c16472a4.f54056c = 1.0f;
        c16472a4.f54057d = -1;
        c16472a4.f54058e = -1.0f;
        c16472a4.f54059f = -1;
        c16472a4.f54060g = -1;
        c16472a4.f54061h = 16777215;
        c16472a4.f54062j = 16777215;
        return c16472a4;
    }

    @Override // p432Ud.InterfaceC6753a
    /* JADX INFO: renamed from: g */
    public final void mo9062g(View view, int i10) {
    }
}
