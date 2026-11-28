package com.google.android.flexbox;

import Ud.b;
import Ud.c;
import Ud.d;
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
import p468x2.E;
import p468x2.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class FlexboxLayout extends ViewGroup implements Ud.a {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public SparseIntArray f52609H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final com.google.android.flexbox.a f52610L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public List<c> f52611M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final com.google.android.flexbox.a.C0628a f52612Q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f52613a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f52614b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f52615c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f52616d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f52617e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f52618f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Drawable f52619g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Drawable f52620h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f52621j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f52622k;
    public int l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f52623x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int[] f52624y;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends ViewGroup.MarginLayoutParams implements b {
        public static final Parcelable.Creator<a> CREATOR = new C0627a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f52625a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f52626b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f52627c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f52628d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f52629e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f52630f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f52631g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f52632h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f52633j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f52634k;

        /* JADX INFO: renamed from: com.google.android.flexbox.FlexboxLayout$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class C0627a implements Parcelable.Creator<a> {
            @Override // android.os.Parcelable.Creator
            public final a createFromParcel(Parcel parcel) {
                a aVar = new a(0, 0);
                aVar.f52625a = 1;
                aVar.f52626b = 0.0f;
                aVar.f52627c = 1.0f;
                aVar.f52628d = -1;
                aVar.f52629e = -1.0f;
                aVar.f52630f = -1;
                aVar.f52631g = -1;
                aVar.f52632h = 16777215;
                aVar.f52633j = 16777215;
                aVar.f52625a = parcel.readInt();
                aVar.f52626b = parcel.readFloat();
                aVar.f52627c = parcel.readFloat();
                aVar.f52628d = parcel.readInt();
                aVar.f52629e = parcel.readFloat();
                aVar.f52630f = parcel.readInt();
                aVar.f52631g = parcel.readInt();
                aVar.f52632h = parcel.readInt();
                aVar.f52633j = parcel.readInt();
                aVar.f52634k = parcel.readByte() != 0;
                ((ViewGroup.MarginLayoutParams) aVar).bottomMargin = parcel.readInt();
                ((ViewGroup.MarginLayoutParams) aVar).leftMargin = parcel.readInt();
                ((ViewGroup.MarginLayoutParams) aVar).rightMargin = parcel.readInt();
                ((ViewGroup.MarginLayoutParams) aVar).topMargin = parcel.readInt();
                ((ViewGroup.MarginLayoutParams) aVar).height = parcel.readInt();
                ((ViewGroup.MarginLayoutParams) aVar).width = parcel.readInt();
                return aVar;
            }

            @Override // android.os.Parcelable.Creator
            public final a[] newArray(int i10) {
                return new a[i10];
            }
        }

        @Override // Ud.b
        public final int A() {
            return this.f52630f;
        }

        @Override // Ud.b
        public final int B() {
            return ((ViewGroup.MarginLayoutParams) this).topMargin;
        }

        @Override // Ud.b
        public final void D(int i10) {
            this.f52631g = i10;
        }

        @Override // Ud.b
        public final float E() {
            return this.f52626b;
        }

        @Override // Ud.b
        public final float I() {
            return this.f52629e;
        }

        @Override // Ud.b
        public final boolean K() {
            return this.f52634k;
        }

        @Override // Ud.b
        public final int N() {
            return this.f52632h;
        }

        @Override // Ud.b
        public final void Q(int i10) {
            this.f52630f = i10;
        }

        @Override // Ud.b
        public final int R() {
            return ((ViewGroup.MarginLayoutParams) this).bottomMargin;
        }

        @Override // Ud.b
        public final int T() {
            return ((ViewGroup.MarginLayoutParams) this).leftMargin;
        }

        @Override // Ud.b
        public final int W() {
            return ((ViewGroup.MarginLayoutParams) this).rightMargin;
        }

        @Override // Ud.b
        public final int Y() {
            return this.f52631g;
        }

        @Override // Ud.b
        public final int Z() {
            return this.f52633j;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // Ud.b
        public final int e() {
            return ((ViewGroup.MarginLayoutParams) this).height;
        }

        @Override // Ud.b
        public final int g() {
            return ((ViewGroup.MarginLayoutParams) this).width;
        }

        @Override // Ud.b
        public final int getOrder() {
            return this.f52625a;
        }

        @Override // Ud.b
        public final int s() {
            return this.f52628d;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f52625a);
            parcel.writeFloat(this.f52626b);
            parcel.writeFloat(this.f52627c);
            parcel.writeInt(this.f52628d);
            parcel.writeFloat(this.f52629e);
            parcel.writeInt(this.f52630f);
            parcel.writeInt(this.f52631g);
            parcel.writeInt(this.f52632h);
            parcel.writeInt(this.f52633j);
            parcel.writeByte(this.f52634k ? (byte) 1 : (byte) 0);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).height);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).width);
        }

        @Override // Ud.b
        public final float y() {
            return this.f52627c;
        }
    }

    public FlexboxLayout(Context context) {
        this(context, null);
    }

    public final void a(Canvas canvas, boolean z10, boolean z11) {
        int paddingLeft = getPaddingLeft();
        int iMax = Math.max(0, (getWidth() - getPaddingRight()) - paddingLeft);
        int size = this.f52611M.size();
        for (int i10 = 0; i10 < size; i10++) {
            c cVar = this.f52611M.get(i10);
            for (int i11 = 0; i11 < cVar.f22634h; i11++) {
                int i12 = cVar.f22640o + i11;
                View viewO = o(i12);
                if (viewO != null && viewO.getVisibility() != 8) {
                    a aVar = (a) viewO.getLayoutParams();
                    if (p(i12, i11)) {
                        n(canvas, z10 ? viewO.getRight() + ((ViewGroup.MarginLayoutParams) aVar).rightMargin : (viewO.getLeft() - ((ViewGroup.MarginLayoutParams) aVar).leftMargin) - this.f52623x, cVar.f22628b, cVar.f22633g);
                    }
                    if (i11 == cVar.f22634h - 1 && (this.f52622k & 4) > 0) {
                        n(canvas, z10 ? (viewO.getLeft() - ((ViewGroup.MarginLayoutParams) aVar).leftMargin) - this.f52623x : viewO.getRight() + ((ViewGroup.MarginLayoutParams) aVar).rightMargin, cVar.f22628b, cVar.f22633g);
                    }
                }
            }
            if (q(i10)) {
                m(canvas, paddingLeft, z11 ? cVar.f22630d : cVar.f22628b - this.l, iMax);
            }
            if (r(i10) && (this.f52621j & 4) > 0) {
                m(canvas, paddingLeft, z11 ? cVar.f22628b - this.l : cVar.f22630d, iMax);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public final void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (this.f52609H == null) {
            this.f52609H = new SparseIntArray(getChildCount());
        }
        SparseIntArray sparseIntArray = this.f52609H;
        com.google.android.flexbox.a aVar = this.f52610L;
        Ud.a aVar2 = aVar.f52687a;
        int flexItemCount = aVar2.getFlexItemCount();
        ArrayList arrayListF = aVar.f(flexItemCount);
        com.google.android.flexbox.a.b bVar = new com.google.android.flexbox.a.b();
        if (view == null || !(layoutParams instanceof b)) {
            bVar.f52695b = 1;
        } else {
            bVar.f52695b = ((b) layoutParams).getOrder();
        }
        if (i10 == -1 || i10 == flexItemCount || i10 >= aVar2.getFlexItemCount()) {
            bVar.f52694a = flexItemCount;
        } else {
            bVar.f52694a = i10;
            for (int i11 = i10; i11 < flexItemCount; i11++) {
                ((com.google.android.flexbox.a.b) arrayListF.get(i11)).f52694a++;
            }
        }
        arrayListF.add(bVar);
        this.f52624y = com.google.android.flexbox.a.r(flexItemCount + 1, arrayListF, sparseIntArray);
        super.addView(view, i10, layoutParams);
    }

    @Override // Ud.a
    public final void b(View view, int i10, int i11, c cVar) {
        if (p(i10, i11)) {
            if (l()) {
                int i12 = cVar.f22631e;
                int i13 = this.f52623x;
                cVar.f22631e = i12 + i13;
                cVar.f22632f += i13;
                return;
            }
            int i14 = cVar.f22631e;
            int i15 = this.l;
            cVar.f22631e = i14 + i15;
            cVar.f22632f += i15;
        }
    }

    @Override // Ud.a
    public final int c(int i10, int i11, int i12) {
        return ViewGroup.getChildMeasureSpec(i10, i11, i12);
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof a;
    }

    @Override // Ud.a
    public final View d(int i10) {
        return getChildAt(i10);
    }

    @Override // Ud.a
    public final int e(int i10, int i11, int i12) {
        return ViewGroup.getChildMeasureSpec(i10, i11, i12);
    }

    public final void f(Canvas canvas, boolean z10, boolean z11) {
        int paddingTop = getPaddingTop();
        int iMax = Math.max(0, (getHeight() - getPaddingBottom()) - paddingTop);
        int size = this.f52611M.size();
        for (int i10 = 0; i10 < size; i10++) {
            c cVar = this.f52611M.get(i10);
            for (int i11 = 0; i11 < cVar.f22634h; i11++) {
                int i12 = cVar.f22640o + i11;
                View viewO = o(i12);
                if (viewO != null && viewO.getVisibility() != 8) {
                    a aVar = (a) viewO.getLayoutParams();
                    if (p(i12, i11)) {
                        m(canvas, cVar.f22627a, z11 ? viewO.getBottom() + ((ViewGroup.MarginLayoutParams) aVar).bottomMargin : (viewO.getTop() - ((ViewGroup.MarginLayoutParams) aVar).topMargin) - this.l, cVar.f22633g);
                    }
                    if (i11 == cVar.f22634h - 1 && (this.f52621j & 4) > 0) {
                        m(canvas, cVar.f22627a, z11 ? (viewO.getTop() - ((ViewGroup.MarginLayoutParams) aVar).topMargin) - this.l : viewO.getBottom() + ((ViewGroup.MarginLayoutParams) aVar).bottomMargin, cVar.f22633g);
                    }
                }
            }
            if (q(i10)) {
                n(canvas, z10 ? cVar.f22629c : cVar.f22627a - this.f52623x, paddingTop, iMax);
            }
            if (r(i10) && (this.f52622k & 4) > 0) {
                n(canvas, z10 ? cVar.f22627a - this.f52623x : cVar.f22629c, paddingTop, iMax);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        a aVar = new a(context, attributeSet);
        aVar.f52625a = 1;
        aVar.f52626b = 0.0f;
        aVar.f52627c = 1.0f;
        aVar.f52628d = -1;
        aVar.f52629e = -1.0f;
        aVar.f52630f = -1;
        aVar.f52631g = -1;
        aVar.f52632h = 16777215;
        aVar.f52633j = 16777215;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.f22645b);
        aVar.f52625a = typedArrayObtainStyledAttributes.getInt(8, 1);
        aVar.f52626b = typedArrayObtainStyledAttributes.getFloat(2, 0.0f);
        aVar.f52627c = typedArrayObtainStyledAttributes.getFloat(3, 1.0f);
        aVar.f52628d = typedArrayObtainStyledAttributes.getInt(0, -1);
        aVar.f52629e = typedArrayObtainStyledAttributes.getFraction(1, 1, 1, -1.0f);
        aVar.f52630f = typedArrayObtainStyledAttributes.getDimensionPixelSize(7, -1);
        aVar.f52631g = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, -1);
        aVar.f52632h = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, 16777215);
        aVar.f52633j = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, 16777215);
        aVar.f52634k = typedArrayObtainStyledAttributes.getBoolean(9, false);
        typedArrayObtainStyledAttributes.recycle();
        return aVar;
    }

    @Override // Ud.a
    public int getAlignContent() {
        return this.f52617e;
    }

    @Override // Ud.a
    public int getAlignItems() {
        return this.f52616d;
    }

    public Drawable getDividerDrawableHorizontal() {
        return this.f52619g;
    }

    public Drawable getDividerDrawableVertical() {
        return this.f52620h;
    }

    @Override // Ud.a
    public int getFlexDirection() {
        return this.f52613a;
    }

    @Override // Ud.a
    public int getFlexItemCount() {
        return getChildCount();
    }

    public List<c> getFlexLines() {
        ArrayList arrayList = new ArrayList(this.f52611M.size());
        for (c cVar : this.f52611M) {
            if (cVar.a() != 0) {
                arrayList.add(cVar);
            }
        }
        return arrayList;
    }

    @Override // Ud.a
    public List<c> getFlexLinesInternal() {
        return this.f52611M;
    }

    @Override // Ud.a
    public int getFlexWrap() {
        return this.f52614b;
    }

    public int getJustifyContent() {
        return this.f52615c;
    }

    @Override // Ud.a
    public int getLargestMainSize() {
        Iterator<c> it = this.f52611M.iterator();
        int iMax = Integer.MIN_VALUE;
        while (it.hasNext()) {
            iMax = Math.max(iMax, it.next().f22631e);
        }
        return iMax;
    }

    @Override // Ud.a
    public int getMaxLine() {
        return this.f52618f;
    }

    public int getShowDividerHorizontal() {
        return this.f52621j;
    }

    public int getShowDividerVertical() {
        return this.f52622k;
    }

    @Override // Ud.a
    public int getSumOfCrossSize() {
        int size = this.f52611M.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            c cVar = this.f52611M.get(i11);
            if (q(i11)) {
                i10 += l() ? this.l : this.f52623x;
            }
            if (r(i11)) {
                i10 += l() ? this.l : this.f52623x;
            }
            i10 += cVar.f22633g;
        }
        return i10;
    }

    @Override // Ud.a
    public final int h(View view) {
        return 0;
    }

    @Override // Ud.a
    public final void i(c cVar) {
        if (l()) {
            if ((this.f52622k & 4) > 0) {
                int i10 = cVar.f22631e;
                int i11 = this.f52623x;
                cVar.f22631e = i10 + i11;
                cVar.f22632f += i11;
                return;
            }
            return;
        }
        if ((this.f52621j & 4) > 0) {
            int i12 = cVar.f22631e;
            int i13 = this.l;
            cVar.f22631e = i12 + i13;
            cVar.f22632f += i13;
        }
    }

    @Override // Ud.a
    public final View j(int i10) {
        return o(i10);
    }

    @Override // Ud.a
    public final int k(View view, int i10, int i11) {
        int i12;
        int i13;
        if (l()) {
            i12 = p(i10, i11) ? this.f52623x : 0;
            if ((this.f52622k & 4) <= 0) {
                return i12;
            }
            i13 = this.f52623x;
        } else {
            i12 = p(i10, i11) ? this.l : 0;
            if ((this.f52621j & 4) <= 0) {
                return i12;
            }
            i13 = this.l;
        }
        return i12 + i13;
    }

    @Override // Ud.a
    public final boolean l() {
        int i10 = this.f52613a;
        return i10 == 0 || i10 == 1;
    }

    public final void m(Canvas canvas, int i10, int i11, int i12) {
        Drawable drawable = this.f52619g;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(i10, i11, i12 + i10, this.l + i11);
        this.f52619g.draw(canvas);
    }

    public final void n(Canvas canvas, int i10, int i11, int i12) {
        Drawable drawable = this.f52620h;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(i10, i11, this.f52623x + i10, i12 + i11);
        this.f52620h.draw(canvas);
    }

    public final View o(int i10) {
        if (i10 < 0) {
            return null;
        }
        int[] iArr = this.f52624y;
        if (i10 >= iArr.length) {
            return null;
        }
        return getChildAt(iArr[i10]);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.f52620h == null && this.f52619g == null) {
            return;
        }
        if (this.f52621j == 0 && this.f52622k == 0) {
            return;
        }
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        int layoutDirection = getLayoutDirection();
        int i10 = this.f52613a;
        if (i10 == 0) {
            a(canvas, layoutDirection == 1, this.f52614b == 2);
            return;
        }
        if (i10 == 1) {
            a(canvas, layoutDirection != 1, this.f52614b == 2);
            return;
        }
        if (i10 == 2) {
            boolean z10 = layoutDirection == 1;
            if (this.f52614b == 2) {
                z10 = !z10;
            }
            f(canvas, z10, false);
            return;
        }
        if (i10 != 3) {
            return;
        }
        boolean z11 = layoutDirection == 1;
        if (this.f52614b == 2) {
            z11 = !z11;
        }
        f(canvas, z11, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        boolean z11;
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        int layoutDirection = getLayoutDirection();
        int i14 = this.f52613a;
        if (i14 == 0) {
            s(layoutDirection == 1, i10, i11, i12, i13);
            return;
        }
        if (i14 == 1) {
            s(layoutDirection != 1, i10, i11, i12, i13);
            return;
        }
        if (i14 == 2) {
            z11 = layoutDirection == 1;
            if (this.f52614b == 2) {
                z11 = !z11;
            }
            t(i10, i11, i12, i13, z11, false);
            return;
        }
        if (i14 != 3) {
            throw new IllegalStateException("Invalid flex direction is set: " + this.f52613a);
        }
        z11 = layoutDirection == 1;
        if (this.f52614b == 2) {
            z11 = !z11;
        }
        t(i10, i11, i12, i13, z11, true);
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        if (this.f52609H == null) {
            this.f52609H = new SparseIntArray(getChildCount());
        }
        SparseIntArray sparseIntArray = this.f52609H;
        com.google.android.flexbox.a aVar = this.f52610L;
        Ud.a aVar2 = aVar.f52687a;
        int flexItemCount = aVar2.getFlexItemCount();
        if (sparseIntArray.size() != flexItemCount) {
            SparseIntArray sparseIntArray2 = this.f52609H;
            int flexItemCount2 = aVar.f52687a.getFlexItemCount();
            this.f52624y = com.google.android.flexbox.a.r(flexItemCount2, aVar.f(flexItemCount2), sparseIntArray2);
            break;
        }
        for (int i12 = 0; i12 < flexItemCount; i12++) {
            View viewD = aVar2.d(i12);
            if (viewD != null && ((b) viewD.getLayoutParams()).getOrder() != sparseIntArray.get(i12)) {
                SparseIntArray sparseIntArray3 = this.f52609H;
                int flexItemCount3 = aVar.f52687a.getFlexItemCount();
                this.f52624y = com.google.android.flexbox.a.r(flexItemCount3, aVar.f(flexItemCount3), sparseIntArray3);
                break;
            }
        }
        int i13 = this.f52613a;
        com.google.android.flexbox.a.C0628a c0628a = this.f52612Q;
        if (i13 != 0 && i13 != 1) {
            if (i13 != 2 && i13 != 3) {
                throw new IllegalStateException("Invalid value for the flex direction is set: " + this.f52613a);
            }
            this.f52611M.clear();
            c0628a.f52692a = null;
            c0628a.f52693b = 0;
            this.f52610L.b(this.f52612Q, i11, i10, Log.LOG_LEVEL_OFF, 0, -1, null);
            this.f52611M = c0628a.f52692a;
            aVar.h(i10, i11, 0);
            aVar.g(i10, i11, getPaddingRight() + getPaddingLeft());
            aVar.u(0);
            u(this.f52613a, i10, i11, c0628a.f52693b);
            return;
        }
        this.f52611M.clear();
        c0628a.f52692a = null;
        c0628a.f52693b = 0;
        this.f52610L.b(this.f52612Q, i10, i11, Log.LOG_LEVEL_OFF, 0, -1, null);
        this.f52611M = c0628a.f52692a;
        aVar.h(i10, i11, 0);
        if (this.f52616d == 3) {
            for (c cVar : this.f52611M) {
                int iMax = Integer.MIN_VALUE;
                for (int i14 = 0; i14 < cVar.f22634h; i14++) {
                    View viewO = o(cVar.f22640o + i14);
                    if (viewO != null && viewO.getVisibility() != 8) {
                        a aVar3 = (a) viewO.getLayoutParams();
                        iMax = this.f52614b != 2 ? Math.max(iMax, viewO.getMeasuredHeight() + Math.max(cVar.l - viewO.getBaseline(), ((ViewGroup.MarginLayoutParams) aVar3).topMargin) + ((ViewGroup.MarginLayoutParams) aVar3).bottomMargin) : Math.max(iMax, viewO.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) aVar3).topMargin + Math.max(viewO.getBaseline() + (cVar.l - viewO.getMeasuredHeight()), ((ViewGroup.MarginLayoutParams) aVar3).bottomMargin));
                    }
                }
                cVar.f22633g = iMax;
            }
        }
        aVar.g(i10, i11, getPaddingBottom() + getPaddingTop());
        aVar.u(0);
        u(this.f52613a, i10, i11, c0628a.f52693b);
    }

    public final boolean p(int i10, int i11) {
        for (int i12 = 1; i12 <= i11; i12++) {
            View viewO = o(i10 - i12);
            if (viewO != null && viewO.getVisibility() != 8) {
                if (l()) {
                    return (this.f52622k & 2) != 0;
                }
                return (this.f52621j & 2) != 0;
            }
        }
        if (l()) {
            return (this.f52622k & 1) != 0;
        }
        return (this.f52621j & 1) != 0;
    }

    public final boolean q(int i10) {
        if (i10 >= 0 && i10 < this.f52611M.size()) {
            for (int i11 = 0; i11 < i10; i11++) {
                if (this.f52611M.get(i11).a() > 0) {
                    if (l()) {
                        return (this.f52621j & 2) != 0;
                    }
                    return (this.f52622k & 2) != 0;
                }
            }
            if (l()) {
                return (this.f52621j & 1) != 0;
            }
            if ((this.f52622k & 1) != 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean r(int i10) {
        if (i10 >= 0 && i10 < this.f52611M.size()) {
            for (int i11 = i10 + 1; i11 < this.f52611M.size(); i11++) {
                if (this.f52611M.get(i11).a() > 0) {
                    return false;
                }
            }
            if (l()) {
                return (this.f52621j & 4) != 0;
            }
            if ((this.f52622k & 4) != 0) {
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
    public final void s(boolean z10, int i10, int i11, int i12, int i13) {
        float measuredWidth;
        float f10;
        float f11;
        float fMax;
        int i14;
        int i15;
        View viewO;
        boolean z11;
        int i16;
        float f12;
        float f13;
        int i17;
        float f14;
        int i18;
        View view;
        c cVar;
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int i19 = i12 - i10;
        int paddingBottom = (i13 - i11) - getPaddingBottom();
        int paddingTop = getPaddingTop();
        int size = this.f52611M.size();
        for (int i20 = 0; i20 < size; i20++) {
            c cVar2 = this.f52611M.get(i20);
            if (q(i20)) {
                int i21 = this.l;
                paddingBottom -= i21;
                paddingTop += i21;
            }
            int i22 = paddingBottom;
            int i23 = this.f52615c;
            char c10 = 4;
            int i24 = 2;
            boolean z12 = true;
            if (i23 == 0) {
                measuredWidth = paddingLeft;
                f10 = i19 - paddingRight;
            } else if (i23 != 1) {
                if (i23 == 2) {
                    int i25 = cVar2.f22631e;
                    measuredWidth = paddingLeft + ((i19 - i25) / 2.0f);
                    f10 = (i19 - paddingRight) - ((i19 - i25) / 2.0f);
                } else if (i23 == 3) {
                    measuredWidth = paddingLeft;
                    int iA = cVar2.a();
                    f11 = (i19 - cVar2.f22631e) / (iA != 1 ? iA - 1 : 1.0f);
                    f10 = i19 - paddingRight;
                } else if (i23 == 4) {
                    int iA2 = cVar2.a();
                    float f15 = iA2 != 0 ? (i19 - cVar2.f22631e) / iA2 : 0.0f;
                    float f16 = f15 / 2.0f;
                    measuredWidth = paddingLeft + f16;
                    float f17 = (i19 - paddingRight) - f16;
                    f11 = f15;
                    f10 = f17;
                } else {
                    if (i23 != 5) {
                        throw new IllegalStateException("Invalid justifyContent is set: " + this.f52615c);
                    }
                    int iA3 = cVar2.a();
                    f11 = iA3 != 0 ? (i19 - cVar2.f22631e) / (iA3 + 1) : 0.0f;
                    measuredWidth = paddingLeft + f11;
                    f10 = (i19 - paddingRight) - f11;
                }
                fMax = Math.max(f11, 0.0f);
                i14 = 0;
                while (i14 < cVar2.f22634h) {
                    i15 = cVar2.f22640o + i14;
                    viewO = o(i15);
                    char c11 = c10;
                    if (viewO != null) {
                        z11 = z12;
                        if (viewO.getVisibility() == 8) {
                            z11 = z11;
                        } else {
                            a aVar = (a) viewO.getLayoutParams();
                            f12 = measuredWidth + ((ViewGroup.MarginLayoutParams) aVar).leftMargin;
                            f13 = f10 - ((ViewGroup.MarginLayoutParams) aVar).rightMargin;
                            if (p(i15, i14)) {
                                int i26 = this.f52623x;
                                float f18 = i26;
                                f12 += f18;
                                f13 -= f18;
                                i17 = i26;
                            } else {
                                i17 = 0;
                            }
                            f14 = f13;
                            if (i14 == cVar2.f22634h - 1 || (this.f52622k & 4) <= 0) {
                                i18 = 0;
                            } else {
                                i18 = this.f52623x;
                            }
                            if (this.f52614b == i24) {
                                if (z10) {
                                    view = viewO;
                                    this.f52610L.o(view, cVar2, Math.round(f14) - viewO.getMeasuredWidth(), i22 - viewO.getMeasuredHeight(), Math.round(f14), i22);
                                } else {
                                    view = viewO;
                                    this.f52610L.o(view, cVar2, Math.round(f12), i22 - view.getMeasuredHeight(), view.getMeasuredWidth() + Math.round(f12), i22);
                                }
                                i16 = i22;
                            } else {
                                i24 = i24;
                                i14 = i14;
                                i16 = i22;
                                view = viewO;
                                z11 = z11;
                                if (z10) {
                                    this.f52610L.o(view, cVar2, Math.round(f14) - view.getMeasuredWidth(), paddingTop, Math.round(f14), view.getMeasuredHeight() + paddingTop);
                                } else {
                                    int i27 = paddingTop;
                                    this.f52610L.o(view, cVar2, Math.round(f12), i27, view.getMeasuredWidth() + Math.round(f12), view.getMeasuredHeight() + i27);
                                    paddingTop = i27;
                                }
                            }
                            measuredWidth = f12 + view.getMeasuredWidth() + fMax + ((ViewGroup.MarginLayoutParams) aVar).rightMargin;
                            float measuredWidth2 = f14 - ((view.getMeasuredWidth() + fMax) + ((ViewGroup.MarginLayoutParams) aVar).leftMargin);
                            if (z10) {
                                cVar = cVar2;
                                cVar.b(view, i18, 0, i17, 0);
                            } else {
                                cVar = cVar2;
                                cVar.b(view, i17, 0, i18, 0);
                            }
                            cVar2 = cVar;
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
                int i28 = cVar2.f22633g;
                paddingTop += i28;
                paddingBottom = i22 - i28;
            } else {
                int i29 = cVar2.f22631e;
                f10 = i29 - paddingLeft;
                measuredWidth = (i19 - i29) + paddingRight;
            }
            f11 = 0.0f;
            fMax = Math.max(f11, 0.0f);
            i14 = 0;
            while (i14 < cVar2.f22634h) {
                i15 = cVar2.f22640o + i14;
                viewO = o(i15);
                char c12 = c10;
                if (viewO != null) {
                    z11 = z12;
                    if (viewO.getVisibility() == 8) {
                        z11 = z11;
                    } else {
                        a aVar2 = (a) viewO.getLayoutParams();
                        f12 = measuredWidth + ((ViewGroup.MarginLayoutParams) aVar2).leftMargin;
                        f13 = f10 - ((ViewGroup.MarginLayoutParams) aVar2).rightMargin;
                        if (p(i15, i14)) {
                            int i210 = this.f52623x;
                            float f19 = i210;
                            f12 += f19;
                            f13 -= f19;
                            i17 = i210;
                        } else {
                            i17 = 0;
                        }
                        f14 = f13;
                        if (i14 == cVar2.f22634h - 1) {
                            i18 = 0;
                        } else {
                            i18 = 0;
                        }
                        if (this.f52614b == i24) {
                            if (z10) {
                                view = viewO;
                                this.f52610L.o(view, cVar2, Math.round(f14) - viewO.getMeasuredWidth(), i22 - viewO.getMeasuredHeight(), Math.round(f14), i22);
                            } else {
                                view = viewO;
                                this.f52610L.o(view, cVar2, Math.round(f12), i22 - view.getMeasuredHeight(), view.getMeasuredWidth() + Math.round(f12), i22);
                            }
                            i16 = i22;
                        } else {
                            i24 = i24;
                            i14 = i14;
                            i16 = i22;
                            view = viewO;
                            z11 = z11;
                            if (z10) {
                                this.f52610L.o(view, cVar2, Math.round(f14) - view.getMeasuredWidth(), paddingTop, Math.round(f14), view.getMeasuredHeight() + paddingTop);
                            } else {
                                int i211 = paddingTop;
                                this.f52610L.o(view, cVar2, Math.round(f12), i211, view.getMeasuredWidth() + Math.round(f12), view.getMeasuredHeight() + i211);
                                paddingTop = i211;
                            }
                        }
                        measuredWidth = f12 + view.getMeasuredWidth() + fMax + ((ViewGroup.MarginLayoutParams) aVar2).rightMargin;
                        float measuredWidth3 = f14 - ((view.getMeasuredWidth() + fMax) + ((ViewGroup.MarginLayoutParams) aVar2).leftMargin);
                        if (z10) {
                            cVar = cVar2;
                            cVar.b(view, i18, 0, i17, 0);
                        } else {
                            cVar = cVar2;
                            cVar.b(view, i17, 0, i18, 0);
                        }
                        cVar2 = cVar;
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
            int i212 = cVar2.f22633g;
            paddingTop += i212;
            paddingBottom = i22 - i212;
        }
    }

    public void setAlignContent(int i10) {
        if (this.f52617e != i10) {
            this.f52617e = i10;
            requestLayout();
        }
    }

    public void setAlignItems(int i10) {
        if (this.f52616d != i10) {
            this.f52616d = i10;
            requestLayout();
        }
    }

    public void setDividerDrawable(Drawable drawable) {
        setDividerDrawableHorizontal(drawable);
        setDividerDrawableVertical(drawable);
    }

    public void setDividerDrawableHorizontal(Drawable drawable) {
        if (drawable == this.f52619g) {
            return;
        }
        this.f52619g = drawable;
        if (drawable != null) {
            this.l = drawable.getIntrinsicHeight();
        } else {
            this.l = 0;
        }
        if (this.f52619g == null && this.f52620h == null) {
            setWillNotDraw(true);
        } else {
            setWillNotDraw(false);
        }
        requestLayout();
    }

    public void setDividerDrawableVertical(Drawable drawable) {
        if (drawable == this.f52620h) {
            return;
        }
        this.f52620h = drawable;
        if (drawable != null) {
            this.f52623x = drawable.getIntrinsicWidth();
        } else {
            this.f52623x = 0;
        }
        if (this.f52619g == null && this.f52620h == null) {
            setWillNotDraw(true);
        } else {
            setWillNotDraw(false);
        }
        requestLayout();
    }

    public void setFlexDirection(int i10) {
        if (this.f52613a != i10) {
            this.f52613a = i10;
            requestLayout();
        }
    }

    @Override // Ud.a
    public void setFlexLines(List<c> list) {
        this.f52611M = list;
    }

    public void setFlexWrap(int i10) {
        if (this.f52614b != i10) {
            this.f52614b = i10;
            requestLayout();
        }
    }

    public void setJustifyContent(int i10) {
        if (this.f52615c != i10) {
            this.f52615c = i10;
            requestLayout();
        }
    }

    public void setMaxLine(int i10) {
        if (this.f52618f != i10) {
            this.f52618f = i10;
            requestLayout();
        }
    }

    public void setShowDivider(int i10) {
        setShowDividerVertical(i10);
        setShowDividerHorizontal(i10);
    }

    public void setShowDividerHorizontal(int i10) {
        if (i10 != this.f52621j) {
            this.f52621j = i10;
            requestLayout();
        }
    }

    public void setShowDividerVertical(int i10) {
        if (i10 != this.f52622k) {
            this.f52622k = i10;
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
    public final void t(int i10, int i11, int i12, int i13, boolean z10, boolean z11) {
        float measuredHeight;
        float f10;
        float f11;
        float fMax;
        int i14;
        int i15;
        View viewO;
        boolean z12;
        int i16;
        float f12;
        float f13;
        int i17;
        float f14;
        int i18;
        View view;
        c cVar;
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int paddingRight = getPaddingRight();
        int paddingLeft = getPaddingLeft();
        int i19 = i13 - i11;
        int i20 = (i12 - i10) - paddingRight;
        int size = this.f52611M.size();
        for (int i21 = 0; i21 < size; i21++) {
            c cVar2 = this.f52611M.get(i21);
            if (q(i21)) {
                int i22 = this.f52623x;
                paddingLeft += i22;
                i20 -= i22;
            }
            int i23 = i20;
            int i24 = this.f52615c;
            boolean z13 = true;
            int i25 = 4;
            if (i24 == 0) {
                measuredHeight = paddingTop;
                f10 = i19 - paddingBottom;
            } else if (i24 != 1) {
                if (i24 == 2) {
                    float f15 = (i19 - cVar2.f22631e) / 2.0f;
                    measuredHeight = paddingTop + f15;
                    f10 = (i19 - paddingBottom) - f15;
                } else if (i24 == 3) {
                    measuredHeight = paddingTop;
                    int iA = cVar2.a();
                    f11 = (i19 - cVar2.f22631e) / (iA != 1 ? iA - 1 : 1.0f);
                    f10 = i19 - paddingBottom;
                } else if (i24 == 4) {
                    int iA2 = cVar2.a();
                    f11 = iA2 != 0 ? (i19 - cVar2.f22631e) / iA2 : 0.0f;
                    float f16 = f11 / 2.0f;
                    measuredHeight = paddingTop + f16;
                    f10 = (i19 - paddingBottom) - f16;
                } else {
                    if (i24 != 5) {
                        throw new IllegalStateException("Invalid justifyContent is set: " + this.f52615c);
                    }
                    int iA3 = cVar2.a();
                    f11 = iA3 != 0 ? (i19 - cVar2.f22631e) / (iA3 + 1) : 0.0f;
                    measuredHeight = paddingTop + f11;
                    f10 = (i19 - paddingBottom) - f11;
                }
                fMax = Math.max(f11, 0.0f);
                i14 = 0;
                while (i14 < cVar2.f22634h) {
                    i15 = cVar2.f22640o + i14;
                    viewO = o(i15);
                    if (viewO != null) {
                        z12 = z13;
                        if (viewO.getVisibility() == 8) {
                            a aVar = (a) viewO.getLayoutParams();
                            f12 = measuredHeight + ((ViewGroup.MarginLayoutParams) aVar).topMargin;
                            f13 = f10 - ((ViewGroup.MarginLayoutParams) aVar).bottomMargin;
                            if (p(i15, i14)) {
                                i17 = this.l;
                                float f17 = i17;
                                f12 += f17;
                                f13 -= f17;
                            } else {
                                i17 = 0;
                            }
                            f14 = f13;
                            if (i14 == cVar2.f22634h - 1 || (this.f52621j & i25) <= 0) {
                                i18 = 0;
                            } else {
                                i18 = this.l;
                            }
                            if (z10) {
                                if (z11) {
                                    view = viewO;
                                    this.f52610L.p(view, cVar2, true, i23 - viewO.getMeasuredWidth(), Math.round(f14) - viewO.getMeasuredHeight(), i23, Math.round(f14));
                                } else {
                                    view = viewO;
                                    this.f52610L.p(view, cVar2, true, i23 - view.getMeasuredWidth(), Math.round(f12), i23, view.getMeasuredHeight() + Math.round(f12));
                                }
                                i16 = i23;
                            } else {
                                i25 = i25;
                                i14 = i14;
                                view = viewO;
                                i16 = i23;
                                if (z11) {
                                    this.f52610L.p(view, cVar2, false, paddingLeft, Math.round(f14) - view.getMeasuredHeight(), view.getMeasuredWidth() + paddingLeft, Math.round(f14));
                                } else {
                                    int i26 = paddingLeft;
                                    this.f52610L.p(view, cVar2, false, i26, Math.round(f12), view.getMeasuredWidth() + i26, view.getMeasuredHeight() + Math.round(f12));
                                    paddingLeft = i26;
                                }
                            }
                            measuredHeight = f12 + view.getMeasuredHeight() + fMax + ((ViewGroup.MarginLayoutParams) aVar).bottomMargin;
                            float measuredHeight2 = f14 - ((view.getMeasuredHeight() + fMax) + ((ViewGroup.MarginLayoutParams) aVar).topMargin);
                            if (z11) {
                                cVar = cVar2;
                                cVar.b(view, 0, i18, 0, i17);
                            } else {
                                cVar = cVar2;
                                cVar.b(view, 0, i17, 0, i18);
                            }
                            cVar2 = cVar;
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
                int i27 = cVar2.f22633g;
                paddingLeft += i27;
                i20 = i23 - i27;
            } else {
                int i28 = cVar2.f22631e;
                f10 = i28 - paddingTop;
                measuredHeight = (i19 - i28) + paddingBottom;
            }
            f11 = 0.0f;
            fMax = Math.max(f11, 0.0f);
            i14 = 0;
            while (i14 < cVar2.f22634h) {
                i15 = cVar2.f22640o + i14;
                viewO = o(i15);
                if (viewO != null) {
                    z12 = z13;
                    if (viewO.getVisibility() == 8) {
                        a aVar2 = (a) viewO.getLayoutParams();
                        f12 = measuredHeight + ((ViewGroup.MarginLayoutParams) aVar2).topMargin;
                        f13 = f10 - ((ViewGroup.MarginLayoutParams) aVar2).bottomMargin;
                        if (p(i15, i14)) {
                            i17 = this.l;
                            float f18 = i17;
                            f12 += f18;
                            f13 -= f18;
                        } else {
                            i17 = 0;
                        }
                        f14 = f13;
                        if (i14 == cVar2.f22634h - 1) {
                            i18 = 0;
                        } else {
                            i18 = 0;
                        }
                        if (z10) {
                            if (z11) {
                                view = viewO;
                                this.f52610L.p(view, cVar2, true, i23 - viewO.getMeasuredWidth(), Math.round(f14) - viewO.getMeasuredHeight(), i23, Math.round(f14));
                            } else {
                                view = viewO;
                                this.f52610L.p(view, cVar2, true, i23 - view.getMeasuredWidth(), Math.round(f12), i23, view.getMeasuredHeight() + Math.round(f12));
                            }
                            i16 = i23;
                        } else {
                            i25 = i25;
                            i14 = i14;
                            view = viewO;
                            i16 = i23;
                            if (z11) {
                                this.f52610L.p(view, cVar2, false, paddingLeft, Math.round(f14) - view.getMeasuredHeight(), view.getMeasuredWidth() + paddingLeft, Math.round(f14));
                            } else {
                                int i29 = paddingLeft;
                                this.f52610L.p(view, cVar2, false, i29, Math.round(f12), view.getMeasuredWidth() + i29, view.getMeasuredHeight() + Math.round(f12));
                                paddingLeft = i29;
                            }
                        }
                        measuredHeight = f12 + view.getMeasuredHeight() + fMax + ((ViewGroup.MarginLayoutParams) aVar2).bottomMargin;
                        float measuredHeight3 = f14 - ((view.getMeasuredHeight() + fMax) + ((ViewGroup.MarginLayoutParams) aVar2).topMargin);
                        if (z11) {
                            cVar = cVar2;
                            cVar.b(view, 0, i18, 0, i17);
                        } else {
                            cVar = cVar2;
                            cVar.b(view, 0, i17, 0, i18);
                        }
                        cVar2 = cVar;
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
            int i210 = cVar2.f22633g;
            paddingLeft += i210;
            i20 = i23 - i210;
        }
    }

    public final void u(int i10, int i11, int i12, int i13) {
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
                throw new IllegalArgumentException(F9.c.a(i10, "Invalid flex direction: "));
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
                throw new IllegalStateException(F9.c.a(mode, "Unknown width mode is set: "));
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
                throw new IllegalStateException(F9.c.a(mode2, "Unknown height mode is set: "));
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
        this.f52618f = -1;
        this.f52610L = new com.google.android.flexbox.a(this);
        this.f52611M = new ArrayList();
        this.f52612Q = new com.google.android.flexbox.a.C0628a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, d.f22644a, i10, 0);
        this.f52613a = typedArrayObtainStyledAttributes.getInt(5, 0);
        this.f52614b = typedArrayObtainStyledAttributes.getInt(6, 0);
        this.f52615c = typedArrayObtainStyledAttributes.getInt(7, 0);
        this.f52616d = typedArrayObtainStyledAttributes.getInt(1, 0);
        this.f52617e = typedArrayObtainStyledAttributes.getInt(0, 0);
        this.f52618f = typedArrayObtainStyledAttributes.getInt(8, -1);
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
            this.f52622k = i11;
            this.f52621j = i11;
        }
        int i12 = typedArrayObtainStyledAttributes.getInt(11, 0);
        if (i12 != 0) {
            this.f52622k = i12;
        }
        int i13 = typedArrayObtainStyledAttributes.getInt(10, 0);
        if (i13 != 0) {
            this.f52621j = i13;
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof a) {
            a aVar = (a) layoutParams;
            a aVar2 = new a(aVar);
            aVar2.f52625a = 1;
            aVar2.f52626b = 0.0f;
            aVar2.f52627c = 1.0f;
            aVar2.f52628d = -1;
            aVar2.f52629e = -1.0f;
            aVar2.f52630f = -1;
            aVar2.f52631g = -1;
            aVar2.f52632h = 16777215;
            aVar2.f52633j = 16777215;
            aVar2.f52625a = aVar.f52625a;
            aVar2.f52626b = aVar.f52626b;
            aVar2.f52627c = aVar.f52627c;
            aVar2.f52628d = aVar.f52628d;
            aVar2.f52629e = aVar.f52629e;
            aVar2.f52630f = aVar.f52630f;
            aVar2.f52631g = aVar.f52631g;
            aVar2.f52632h = aVar.f52632h;
            aVar2.f52633j = aVar.f52633j;
            aVar2.f52634k = aVar.f52634k;
            return aVar2;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            a aVar3 = new a((ViewGroup.MarginLayoutParams) layoutParams);
            aVar3.f52625a = 1;
            aVar3.f52626b = 0.0f;
            aVar3.f52627c = 1.0f;
            aVar3.f52628d = -1;
            aVar3.f52629e = -1.0f;
            aVar3.f52630f = -1;
            aVar3.f52631g = -1;
            aVar3.f52632h = 16777215;
            aVar3.f52633j = 16777215;
            return aVar3;
        }
        a aVar4 = new a(layoutParams);
        aVar4.f52625a = 1;
        aVar4.f52626b = 0.0f;
        aVar4.f52627c = 1.0f;
        aVar4.f52628d = -1;
        aVar4.f52629e = -1.0f;
        aVar4.f52630f = -1;
        aVar4.f52631g = -1;
        aVar4.f52632h = 16777215;
        aVar4.f52633j = 16777215;
        return aVar4;
    }

    @Override // Ud.a
    public final void g(View view, int i10) {
    }
}
