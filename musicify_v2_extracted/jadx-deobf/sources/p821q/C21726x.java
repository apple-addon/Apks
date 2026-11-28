package p821q;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.ThemedSpinnerAdapter;
import androidx.appcompat.app.AlertController;
import androidx.appcompat.app.DialogInterfaceC8598d;
import java.util.Objects;
import p041Bj.C0433a;
import p701j.C19253a;
import p784o.C20925d;

/* JADX INFO: renamed from: q.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C21726x extends Spinner {

    /* JADX INFO: renamed from: j */
    @SuppressLint({"ResourceType"})
    public static final int[] f70576j = {R.attr.spinnerMode};

    /* JADX INFO: renamed from: a */
    public final C21704d f70577a;

    /* JADX INFO: renamed from: b */
    public final Context f70578b;

    /* JADX INFO: renamed from: c */
    public final C21725w f70579c;

    /* JADX INFO: renamed from: d */
    public SpinnerAdapter f70580d;

    /* JADX INFO: renamed from: e */
    public final boolean f70581e;

    /* JADX INFO: renamed from: f */
    public final g f70582f;

    /* JADX INFO: renamed from: g */
    public int f70583g;

    /* JADX INFO: renamed from: h */
    public final Rect f70584h;

    /* JADX INFO: renamed from: q.x$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            C21726x c21726x = C21726x.this;
            if (!c21726x.getInternalPopup().mo28432b()) {
                c21726x.f70582f.mo28440k(c21726x.getTextDirection(), c21726x.getTextAlignment());
            }
            ViewTreeObserver viewTreeObserver = c21726x.getViewTreeObserver();
            if (viewTreeObserver != null) {
                viewTreeObserver.removeOnGlobalLayoutListener(this);
            }
        }
    }

    /* JADX INFO: renamed from: q.x$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        /* JADX INFO: renamed from: a */
        public static void m28431a(ThemedSpinnerAdapter themedSpinnerAdapter, Resources.Theme theme) {
            if (Objects.equals(themedSpinnerAdapter.getDropDownViewTheme(), theme)) {
                return;
            }
            themedSpinnerAdapter.setDropDownViewTheme(theme);
        }
    }

    /* JADX INFO: renamed from: q.x$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d implements ListAdapter, SpinnerAdapter {

        /* JADX INFO: renamed from: a */
        public SpinnerAdapter f70590a;

        /* JADX INFO: renamed from: b */
        public ListAdapter f70591b;

        @Override // android.widget.ListAdapter
        public final boolean areAllItemsEnabled() {
            ListAdapter listAdapter = this.f70591b;
            if (listAdapter != null) {
                return listAdapter.areAllItemsEnabled();
            }
            return true;
        }

        @Override // android.widget.Adapter
        public final int getCount() {
            SpinnerAdapter spinnerAdapter = this.f70590a;
            if (spinnerAdapter == null) {
                return 0;
            }
            return spinnerAdapter.getCount();
        }

        @Override // android.widget.SpinnerAdapter
        public final View getDropDownView(int i10, View view, ViewGroup viewGroup) {
            SpinnerAdapter spinnerAdapter = this.f70590a;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getDropDownView(i10, view, viewGroup);
        }

        @Override // android.widget.Adapter
        public final Object getItem(int i10) {
            SpinnerAdapter spinnerAdapter = this.f70590a;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getItem(i10);
        }

        @Override // android.widget.Adapter
        public final long getItemId(int i10) {
            SpinnerAdapter spinnerAdapter = this.f70590a;
            if (spinnerAdapter == null) {
                return -1L;
            }
            return spinnerAdapter.getItemId(i10);
        }

        @Override // android.widget.Adapter
        public final int getItemViewType(int i10) {
            return 0;
        }

        @Override // android.widget.Adapter
        public final View getView(int i10, View view, ViewGroup viewGroup) {
            return getDropDownView(i10, view, viewGroup);
        }

        @Override // android.widget.Adapter
        public final int getViewTypeCount() {
            return 1;
        }

        @Override // android.widget.Adapter
        public final boolean hasStableIds() {
            SpinnerAdapter spinnerAdapter = this.f70590a;
            return spinnerAdapter != null && spinnerAdapter.hasStableIds();
        }

        @Override // android.widget.Adapter
        public final boolean isEmpty() {
            return getCount() == 0;
        }

        @Override // android.widget.ListAdapter
        public final boolean isEnabled(int i10) {
            ListAdapter listAdapter = this.f70591b;
            if (listAdapter != null) {
                return listAdapter.isEnabled(i10);
            }
            return true;
        }

        @Override // android.widget.Adapter
        public final void registerDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.f70590a;
            if (spinnerAdapter != null) {
                spinnerAdapter.registerDataSetObserver(dataSetObserver);
            }
        }

        @Override // android.widget.Adapter
        public final void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.f70590a;
            if (spinnerAdapter != null) {
                spinnerAdapter.unregisterDataSetObserver(dataSetObserver);
            }
        }
    }

    /* JADX INFO: renamed from: q.x$e */
    /* JADX INFO: compiled from: MusicApp */
    public class e extends C21683K implements g {

        /* JADX INFO: renamed from: c0 */
        public CharSequence f70592c0;

        /* JADX INFO: renamed from: d0 */
        public d f70593d0;

        /* JADX INFO: renamed from: e0 */
        public final Rect f70594e0;

        /* JADX INFO: renamed from: f0 */
        public int f70595f0;

        /* JADX INFO: renamed from: q.x$e$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements AdapterView.OnItemClickListener {
            public a() {
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
                e eVar = e.this;
                C21726x.this.setSelection(i10);
                C21726x c21726x = C21726x.this;
                if (c21726x.getOnItemClickListener() != null) {
                    c21726x.performItemClick(view, i10, eVar.f70593d0.getItemId(i10));
                }
                eVar.dismiss();
            }
        }

        /* JADX INFO: renamed from: q.x$e$b */
        /* JADX INFO: compiled from: MusicApp */
        public class b implements ViewTreeObserver.OnGlobalLayoutListener {
            public b() {
            }

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                e eVar = e.this;
                C21726x c21726x = C21726x.this;
                eVar.getClass();
                if (!c21726x.isAttachedToWindow() || !c21726x.getGlobalVisibleRect(eVar.f70594e0)) {
                    eVar.dismiss();
                } else {
                    eVar.m28443s();
                    eVar.mo11207a();
                }
            }
        }

        /* JADX INFO: renamed from: q.x$e$c */
        /* JADX INFO: compiled from: MusicApp */
        public class c implements PopupWindow.OnDismissListener {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ b f70599a;

            public c(b bVar) {
                this.f70599a = bVar;
            }

            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                ViewTreeObserver viewTreeObserver = C21726x.this.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeGlobalOnLayoutListener(this.f70599a);
                }
            }
        }

        public e(Context context, AttributeSet attributeSet, int i10) {
            super(context, attributeSet, i10);
            this.f70594e0 = new Rect();
            this.f70398L = C21726x.this;
            this.f70409a0 = true;
            this.f70411b0.setFocusable(true);
            this.f70399M = new a();
        }

        @Override // p821q.C21726x.g
        /* JADX INFO: renamed from: f */
        public final CharSequence mo28435f() {
            return this.f70592c0;
        }

        @Override // p821q.C21726x.g
        /* JADX INFO: renamed from: h */
        public final void mo28437h(CharSequence charSequence) {
            this.f70592c0 = charSequence;
        }

        @Override // p821q.C21726x.g
        /* JADX INFO: renamed from: j */
        public final void mo28439j(int i10) {
            this.f70595f0 = i10;
        }

        @Override // p821q.C21726x.g
        /* JADX INFO: renamed from: k */
        public final void mo28440k(int i10, int i11) {
            ViewTreeObserver viewTreeObserver;
            C21719q c21719q = this.f70411b0;
            boolean zIsShowing = c21719q.isShowing();
            m28443s();
            this.f70411b0.setInputMethodMode(2);
            mo11207a();
            C21679G c21679g = this.f70412c;
            c21679g.setChoiceMode(1);
            c21679g.setTextDirection(i10);
            c21679g.setTextAlignment(i11);
            C21726x c21726x = C21726x.this;
            int selectedItemPosition = c21726x.getSelectedItemPosition();
            C21679G c21679g2 = this.f70412c;
            if (c21719q.isShowing() && c21679g2 != null) {
                c21679g2.setListSelectionHidden(false);
                c21679g2.setSelection(selectedItemPosition);
                if (c21679g2.getChoiceMode() != 0) {
                    c21679g2.setItemChecked(selectedItemPosition, true);
                }
            }
            if (zIsShowing || (viewTreeObserver = c21726x.getViewTreeObserver()) == null) {
                return;
            }
            b bVar = new b();
            viewTreeObserver.addOnGlobalLayoutListener(bVar);
            this.f70411b0.setOnDismissListener(new c(bVar));
        }

        @Override // p821q.C21683K, p821q.C21726x.g
        /* JADX INFO: renamed from: n */
        public final void mo28351n(ListAdapter listAdapter) {
            super.mo28351n(listAdapter);
            this.f70593d0 = (d) listAdapter;
        }

        /* JADX INFO: renamed from: s */
        public final void m28443s() {
            int i10;
            C21719q c21719q = this.f70411b0;
            Drawable background = c21719q.getBackground();
            C21726x c21726x = C21726x.this;
            Rect rect = c21726x.f70584h;
            if (background != null) {
                background.getPadding(rect);
                i10 = c21726x.getLayoutDirection() == 1 ? rect.right : -rect.left;
            } else {
                i10 = 0;
                rect.right = 0;
                rect.left = 0;
            }
            int paddingLeft = c21726x.getPaddingLeft();
            int paddingRight = c21726x.getPaddingRight();
            int width = c21726x.getWidth();
            int i11 = c21726x.f70583g;
            if (i11 == -2) {
                int iM28430a = c21726x.m28430a(this.f70593d0, c21719q.getBackground());
                int i12 = (c21726x.getContext().getResources().getDisplayMetrics().widthPixels - rect.left) - rect.right;
                if (iM28430a > i12) {
                    iM28430a = i12;
                }
                m28354r(Math.max(iM28430a, (width - paddingLeft) - paddingRight));
            } else if (i11 == -1) {
                m28354r((width - paddingLeft) - paddingRight);
            } else {
                m28354r(i11);
            }
            this.f70415f = c21726x.getLayoutDirection() == 1 ? (((width - paddingRight) - this.f70414e) - this.f70595f0) + i10 : paddingLeft + this.f70595f0 + i10;
        }
    }

    /* JADX INFO: renamed from: q.x$f */
    /* JADX INFO: compiled from: MusicApp */
    public static class f extends View.BaseSavedState {
        public static final Parcelable.Creator<f> CREATOR = new a();

        /* JADX INFO: renamed from: a */
        public boolean f70601a;

        /* JADX INFO: renamed from: q.x$f$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements Parcelable.Creator<f> {
            @Override // android.os.Parcelable.Creator
            public final f createFromParcel(Parcel parcel) {
                f fVar = new f(parcel);
                fVar.f70601a = parcel.readByte() != 0;
                return fVar;
            }

            @Override // android.os.Parcelable.Creator
            public final f[] newArray(int i10) {
                return new f[i10];
            }
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeByte(this.f70601a ? (byte) 1 : (byte) 0);
        }
    }

    /* JADX INFO: renamed from: q.x$g */
    /* JADX INFO: compiled from: MusicApp */
    public interface g {
        /* JADX INFO: renamed from: b */
        boolean mo28432b();

        /* JADX INFO: renamed from: c */
        int mo28433c();

        void dismiss();

        /* JADX INFO: renamed from: e */
        void mo28434e(int i10);

        /* JADX INFO: renamed from: f */
        CharSequence mo28435f();

        /* JADX INFO: renamed from: g */
        Drawable mo28436g();

        /* JADX INFO: renamed from: h */
        void mo28437h(CharSequence charSequence);

        /* JADX INFO: renamed from: i */
        void mo28438i(int i10);

        /* JADX INFO: renamed from: j */
        void mo28439j(int i10);

        /* JADX INFO: renamed from: k */
        void mo28440k(int i10, int i11);

        /* JADX INFO: renamed from: l */
        int mo28441l();

        /* JADX INFO: renamed from: n */
        void mo28351n(ListAdapter listAdapter);

        /* JADX INFO: renamed from: p */
        void mo28442p(Drawable drawable);
    }

    public C21726x(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: a */
    public final int m28430a(SpinnerAdapter spinnerAdapter, Drawable drawable) {
        int i10 = 0;
        if (spinnerAdapter == null) {
            return 0;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int iMax = Math.max(0, getSelectedItemPosition());
        int iMin = Math.min(spinnerAdapter.getCount(), iMax + 15);
        View view = null;
        int iMax2 = 0;
        for (int iMax3 = Math.max(0, iMax - (15 - (iMin - iMax))); iMax3 < iMin; iMax3++) {
            int itemViewType = spinnerAdapter.getItemViewType(iMax3);
            if (itemViewType != i10) {
                view = null;
                i10 = itemViewType;
            }
            view = spinnerAdapter.getView(iMax3, view, this);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            iMax2 = Math.max(iMax2, view.getMeasuredWidth());
        }
        if (drawable == null) {
            return iMax2;
        }
        Rect rect = this.f70584h;
        drawable.getPadding(rect);
        return rect.left + rect.right + iMax2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C21704d c21704d = this.f70577a;
        if (c21704d != null) {
            c21704d.m28392a();
        }
    }

    @Override // android.widget.Spinner
    public int getDropDownHorizontalOffset() {
        g gVar = this.f70582f;
        return gVar != null ? gVar.mo28433c() : super.getDropDownHorizontalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownVerticalOffset() {
        g gVar = this.f70582f;
        return gVar != null ? gVar.mo28441l() : super.getDropDownVerticalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownWidth() {
        return this.f70582f != null ? this.f70583g : super.getDropDownWidth();
    }

    public final g getInternalPopup() {
        return this.f70582f;
    }

    @Override // android.widget.Spinner
    public Drawable getPopupBackground() {
        g gVar = this.f70582f;
        return gVar != null ? gVar.mo28436g() : super.getPopupBackground();
    }

    @Override // android.widget.Spinner
    public Context getPopupContext() {
        return this.f70578b;
    }

    @Override // android.widget.Spinner
    public CharSequence getPrompt() {
        g gVar = this.f70582f;
        return gVar != null ? gVar.mo28435f() : super.getPrompt();
    }

    public ColorStateList getSupportBackgroundTintList() {
        C21704d c21704d = this.f70577a;
        if (c21704d != null) {
            return c21704d.m28393b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C21704d c21704d = this.f70577a;
        if (c21704d != null) {
            return c21704d.m28394c();
        }
        return null;
    }

    @Override // android.widget.Spinner, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        g gVar = this.f70582f;
        if (gVar == null || !gVar.mo28432b()) {
            return;
        }
        gVar.dismiss();
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (this.f70582f == null || View.MeasureSpec.getMode(i10) != Integer.MIN_VALUE) {
            return;
        }
        setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), m28430a(getAdapter(), getBackground())), View.MeasureSpec.getSize(i10)), getMeasuredHeight());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        ViewTreeObserver viewTreeObserver;
        f fVar = (f) parcelable;
        super.onRestoreInstanceState(fVar.getSuperState());
        if (!fVar.f70601a || (viewTreeObserver = getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(new a());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final Parcelable onSaveInstanceState() {
        f fVar = new f(super.onSaveInstanceState());
        g gVar = this.f70582f;
        fVar.f70601a = gVar != null && gVar.mo28432b();
        return fVar;
    }

    @Override // android.widget.Spinner, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        C21725w c21725w = this.f70579c;
        if (c21725w == null || !c21725w.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.widget.Spinner, android.view.View
    public final boolean performClick() {
        g gVar = this.f70582f;
        if (gVar == null) {
            return super.performClick();
        }
        if (gVar.mo28432b()) {
            return true;
        }
        this.f70582f.mo28440k(getTextDirection(), getTextAlignment());
        return true;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C21704d c21704d = this.f70577a;
        if (c21704d != null) {
            c21704d.m28396e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        C21704d c21704d = this.f70577a;
        if (c21704d != null) {
            c21704d.m28397f(i10);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownHorizontalOffset(int i10) {
        g gVar = this.f70582f;
        if (gVar == null) {
            super.setDropDownHorizontalOffset(i10);
        } else {
            gVar.mo28439j(i10);
            gVar.mo28434e(i10);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownVerticalOffset(int i10) {
        g gVar = this.f70582f;
        if (gVar != null) {
            gVar.mo28438i(i10);
        } else {
            super.setDropDownVerticalOffset(i10);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownWidth(int i10) {
        if (this.f70582f != null) {
            this.f70583g = i10;
        } else {
            super.setDropDownWidth(i10);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundDrawable(Drawable drawable) {
        g gVar = this.f70582f;
        if (gVar != null) {
            gVar.mo28442p(drawable);
        } else {
            super.setPopupBackgroundDrawable(drawable);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundResource(int i10) {
        setPopupBackgroundDrawable(C0433a.m810f(getPopupContext(), i10));
    }

    @Override // android.widget.Spinner
    public void setPrompt(CharSequence charSequence) {
        g gVar = this.f70582f;
        if (gVar != null) {
            gVar.mo28437h(charSequence);
        } else {
            super.setPrompt(charSequence);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C21704d c21704d = this.f70577a;
        if (c21704d != null) {
            c21704d.m28399h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C21704d c21704d = this.f70577a;
        if (c21704d != null) {
            c21704d.m28400i(mode);
        }
    }

    public C21726x(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.apple.android.music.R.attr.spinnerStyle);
    }

    @Override // android.widget.AdapterView
    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        if (!this.f70581e) {
            this.f70580d = spinnerAdapter;
            return;
        }
        super.setAdapter(spinnerAdapter);
        g gVar = this.f70582f;
        if (gVar != null) {
            Context context = this.f70578b;
            if (context == null) {
                context = getContext();
            }
            Resources.Theme theme = context.getTheme();
            d dVar = new d();
            dVar.f70590a = spinnerAdapter;
            if (spinnerAdapter instanceof ListAdapter) {
                dVar.f70591b = (ListAdapter) spinnerAdapter;
            }
            if (theme != null) {
                if (spinnerAdapter instanceof ThemedSpinnerAdapter) {
                    b.m28431a((ThemedSpinnerAdapter) spinnerAdapter, theme);
                } else if (spinnerAdapter instanceof InterfaceC21691T) {
                    InterfaceC21691T interfaceC21691T = (InterfaceC21691T) spinnerAdapter;
                    if (interfaceC21691T.getDropDownViewTheme() == null) {
                        interfaceC21691T.m28377a();
                    }
                }
            }
            gVar.mo28351n(dVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x0060  */
    /* JADX WARN: Code duplicated, block: B:28:0x0091  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:34:0x00be  */
    public C21726x(Context context, AttributeSet attributeSet, int i10) throws Throwable {
        TypedArray typedArrayObtainStyledAttributes;
        CharSequence[] textArray;
        SpinnerAdapter spinnerAdapter;
        super(context, attributeSet, i10);
        this.f70584h = new Rect();
        C21690S.m28373a(this, getContext());
        int[] iArr = C19253a.f61534w;
        C21695X c21695xM28380f = C21695X.m28380f(context, attributeSet, iArr, i10);
        this.f70577a = new C21704d(this);
        TypedArray typedArray = c21695xM28380f.f70481b;
        int resourceId = typedArray.getResourceId(4, 0);
        if (resourceId != 0) {
            this.f70578b = new C20925d(context, resourceId);
        } else {
            this.f70578b = context;
        }
        int i11 = -1;
        TypedArray typedArray2 = null;
        try {
            typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f70576j, i10, 0);
            try {
                if (typedArrayObtainStyledAttributes.hasValue(0)) {
                    i11 = typedArrayObtainStyledAttributes.getInt(0, 0);
                }
            } catch (Exception unused) {
                if (typedArrayObtainStyledAttributes != null) {
                }
                if (i11 != 0) {
                    c cVar = new c();
                    this.f70582f = cVar;
                    cVar.f70588c = typedArray.getString(2);
                } else if (i11 == 1) {
                    e eVar = new e(this.f70578b, attributeSet, i10);
                    C21695X c21695xM28380f2 = C21695X.m28380f(this.f70578b, attributeSet, iArr, i10);
                    this.f70583g = c21695xM28380f2.f70481b.getLayoutDimension(3, -2);
                    eVar.m28352p(c21695xM28380f2.m28382b(1));
                    eVar.f70592c0 = typedArray.getString(2);
                    c21695xM28380f2.m28385g();
                    this.f70582f = eVar;
                    this.f70579c = new C21725w(this, this, eVar);
                }
                textArray = typedArray.getTextArray(0);
                if (textArray != null) {
                    ArrayAdapter arrayAdapter = new ArrayAdapter(context, R.layout.simple_spinner_item, textArray);
                    arrayAdapter.setDropDownViewResource(com.apple.android.music.R.layout.support_simple_spinner_dropdown_item);
                    setAdapter((SpinnerAdapter) arrayAdapter);
                }
                c21695xM28380f.m28385g();
                this.f70581e = true;
                spinnerAdapter = this.f70580d;
                if (spinnerAdapter != null) {
                    setAdapter(spinnerAdapter);
                    this.f70580d = null;
                }
                this.f70577a.m28395d(attributeSet, i10);
            } catch (Throwable th2) {
                th = th2;
                typedArray2 = typedArrayObtainStyledAttributes;
                if (typedArray2 != null) {
                    typedArray2.recycle();
                }
                throw th;
            }
        } catch (Exception unused2) {
            typedArrayObtainStyledAttributes = null;
        } catch (Throwable th3) {
            th = th3;
        }
        typedArrayObtainStyledAttributes.recycle();
        if (i11 != 0) {
            c cVar2 = new c();
            this.f70582f = cVar2;
            cVar2.f70588c = typedArray.getString(2);
        } else if (i11 == 1) {
            e eVar2 = new e(this.f70578b, attributeSet, i10);
            C21695X c21695xM28380f3 = C21695X.m28380f(this.f70578b, attributeSet, iArr, i10);
            this.f70583g = c21695xM28380f3.f70481b.getLayoutDimension(3, -2);
            eVar2.m28352p(c21695xM28380f3.m28382b(1));
            eVar2.f70592c0 = typedArray.getString(2);
            c21695xM28380f3.m28385g();
            this.f70582f = eVar2;
            this.f70579c = new C21725w(this, this, eVar2);
        }
        textArray = typedArray.getTextArray(0);
        if (textArray != null) {
            ArrayAdapter arrayAdapter2 = new ArrayAdapter(context, R.layout.simple_spinner_item, textArray);
            arrayAdapter2.setDropDownViewResource(com.apple.android.music.R.layout.support_simple_spinner_dropdown_item);
            setAdapter((SpinnerAdapter) arrayAdapter2);
        }
        c21695xM28380f.m28385g();
        this.f70581e = true;
        spinnerAdapter = this.f70580d;
        if (spinnerAdapter != null) {
            setAdapter(spinnerAdapter);
            this.f70580d = null;
        }
        this.f70577a.m28395d(attributeSet, i10);
    }

    /* JADX INFO: renamed from: q.x$c */
    /* JADX INFO: compiled from: MusicApp */
    public class c implements g, DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: a */
        public DialogInterfaceC8598d f70586a;

        /* JADX INFO: renamed from: b */
        public d f70587b;

        /* JADX INFO: renamed from: c */
        public CharSequence f70588c;

        public c() {
        }

        @Override // p821q.C21726x.g
        /* JADX INFO: renamed from: b */
        public final boolean mo28432b() {
            DialogInterfaceC8598d dialogInterfaceC8598d = this.f70586a;
            if (dialogInterfaceC8598d != null) {
                return dialogInterfaceC8598d.isShowing();
            }
            return false;
        }

        @Override // p821q.C21726x.g
        /* JADX INFO: renamed from: c */
        public final int mo28433c() {
            return 0;
        }

        @Override // p821q.C21726x.g
        public final void dismiss() {
            DialogInterfaceC8598d dialogInterfaceC8598d = this.f70586a;
            if (dialogInterfaceC8598d != null) {
                dialogInterfaceC8598d.dismiss();
                this.f70586a = null;
            }
        }

        @Override // p821q.C21726x.g
        /* JADX INFO: renamed from: f */
        public final CharSequence mo28435f() {
            return this.f70588c;
        }

        @Override // p821q.C21726x.g
        /* JADX INFO: renamed from: g */
        public final Drawable mo28436g() {
            return null;
        }

        @Override // p821q.C21726x.g
        /* JADX INFO: renamed from: h */
        public final void mo28437h(CharSequence charSequence) {
            this.f70588c = charSequence;
        }

        @Override // p821q.C21726x.g
        /* JADX INFO: renamed from: k */
        public final void mo28440k(int i10, int i11) {
            if (this.f70587b == null) {
                return;
            }
            C21726x c21726x = C21726x.this;
            DialogInterfaceC8598d.a aVar = new DialogInterfaceC8598d.a(c21726x.getPopupContext());
            CharSequence charSequence = this.f70588c;
            if (charSequence != null) {
                aVar.setTitle(charSequence);
            }
            d dVar = this.f70587b;
            int selectedItemPosition = c21726x.getSelectedItemPosition();
            AlertController.C8592b c8592b = aVar.f29760a;
            c8592b.f29743m = dVar;
            c8592b.f29744n = this;
            c8592b.f29749s = selectedItemPosition;
            c8592b.f29748r = true;
            DialogInterfaceC8598d dialogInterfaceC8598dCreate = aVar.create();
            this.f70586a = dialogInterfaceC8598dCreate;
            AlertController.RecycleListView recycleListView = dialogInterfaceC8598dCreate.f29759f.f29707f;
            recycleListView.setTextDirection(i10);
            recycleListView.setTextAlignment(i11);
            this.f70586a.show();
        }

        @Override // p821q.C21726x.g
        /* JADX INFO: renamed from: l */
        public final int mo28441l() {
            return 0;
        }

        @Override // p821q.C21726x.g
        /* JADX INFO: renamed from: n */
        public final void mo28351n(ListAdapter listAdapter) {
            this.f70587b = (d) listAdapter;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i10) {
            C21726x c21726x = C21726x.this;
            c21726x.setSelection(i10);
            if (c21726x.getOnItemClickListener() != null) {
                c21726x.performItemClick(null, i10, this.f70587b.getItemId(i10));
            }
            dismiss();
        }

        @Override // p821q.C21726x.g
        /* JADX INFO: renamed from: e */
        public final void mo28434e(int i10) {
        }

        @Override // p821q.C21726x.g
        /* JADX INFO: renamed from: i */
        public final void mo28438i(int i10) {
        }

        @Override // p821q.C21726x.g
        /* JADX INFO: renamed from: j */
        public final void mo28439j(int i10) {
        }

        @Override // p821q.C21726x.g
        /* JADX INFO: renamed from: p */
        public final void mo28442p(Drawable drawable) {
        }
    }
}
