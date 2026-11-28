package p330q;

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
import java.util.Objects;

/* JADX INFO: renamed from: q.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C5744x extends Spinner {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @SuppressLint({"ResourceType"})
    public static final int[] f68880j = {R.attr.spinnerMode};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C5725d f68881a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f68882b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C5743w f68883c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public SpinnerAdapter f68884d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f68885e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g f68886f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f68887g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Rect f68888h;

    /* JADX INFO: renamed from: q.x$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            C5744x c5744x = C5744x.this;
            if (!c5744x.getInternalPopup().b()) {
                c5744x.f68886f.k(c5744x.getTextDirection(), c5744x.getTextAlignment());
            }
            ViewTreeObserver viewTreeObserver = c5744x.getViewTreeObserver();
            if (viewTreeObserver != null) {
                viewTreeObserver.removeOnGlobalLayoutListener(this);
            }
        }
    }

    /* JADX INFO: renamed from: q.x$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        public static void a(ThemedSpinnerAdapter themedSpinnerAdapter, Resources.Theme theme) {
            if (Objects.equals(themedSpinnerAdapter.getDropDownViewTheme(), theme)) {
                return;
            }
            themedSpinnerAdapter.setDropDownViewTheme(theme);
        }
    }

    /* JADX INFO: renamed from: q.x$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d implements ListAdapter, SpinnerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public SpinnerAdapter f68894a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ListAdapter f68895b;

        @Override // android.widget.ListAdapter
        public final boolean areAllItemsEnabled() {
            ListAdapter listAdapter = this.f68895b;
            if (listAdapter != null) {
                return listAdapter.areAllItemsEnabled();
            }
            return true;
        }

        @Override // android.widget.Adapter
        public final int getCount() {
            SpinnerAdapter spinnerAdapter = this.f68894a;
            if (spinnerAdapter == null) {
                return 0;
            }
            return spinnerAdapter.getCount();
        }

        @Override // android.widget.SpinnerAdapter
        public final View getDropDownView(int i10, View view, ViewGroup viewGroup) {
            SpinnerAdapter spinnerAdapter = this.f68894a;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getDropDownView(i10, view, viewGroup);
        }

        @Override // android.widget.Adapter
        public final Object getItem(int i10) {
            SpinnerAdapter spinnerAdapter = this.f68894a;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getItem(i10);
        }

        @Override // android.widget.Adapter
        public final long getItemId(int i10) {
            SpinnerAdapter spinnerAdapter = this.f68894a;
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
            SpinnerAdapter spinnerAdapter = this.f68894a;
            return spinnerAdapter != null && spinnerAdapter.hasStableIds();
        }

        @Override // android.widget.Adapter
        public final boolean isEmpty() {
            return getCount() == 0;
        }

        @Override // android.widget.ListAdapter
        public final boolean isEnabled(int i10) {
            ListAdapter listAdapter = this.f68895b;
            if (listAdapter != null) {
                return listAdapter.isEnabled(i10);
            }
            return true;
        }

        @Override // android.widget.Adapter
        public final void registerDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.f68894a;
            if (spinnerAdapter != null) {
                spinnerAdapter.registerDataSetObserver(dataSetObserver);
            }
        }

        @Override // android.widget.Adapter
        public final void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.f68894a;
            if (spinnerAdapter != null) {
                spinnerAdapter.unregisterDataSetObserver(dataSetObserver);
            }
        }
    }

    /* JADX INFO: renamed from: q.x$e */
    /* JADX INFO: compiled from: MusicApp */
    public class e extends K implements g {

        /* JADX INFO: renamed from: c0, reason: collision with root package name */
        public CharSequence f68896c0;

        /* JADX INFO: renamed from: d0, reason: collision with root package name */
        public d f68897d0;

        /* JADX INFO: renamed from: e0, reason: collision with root package name */
        public final Rect f68898e0;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        public int f68899f0;

        /* JADX INFO: renamed from: q.x$e$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements AdapterView.OnItemClickListener {
            public a() {
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
                e eVar = e.this;
                C5744x.this.setSelection(i10);
                C5744x c5744x = C5744x.this;
                if (c5744x.getOnItemClickListener() != null) {
                    c5744x.performItemClick(view, i10, eVar.f68897d0.getItemId(i10));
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
                C5744x c5744x = C5744x.this;
                eVar.getClass();
                if (!c5744x.isAttachedToWindow() || !c5744x.getGlobalVisibleRect(eVar.f68898e0)) {
                    eVar.dismiss();
                } else {
                    eVar.s();
                    eVar.a();
                }
            }
        }

        /* JADX INFO: renamed from: q.x$e$c */
        /* JADX INFO: compiled from: MusicApp */
        public class c implements PopupWindow.OnDismissListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ b f68903a;

            public c(b bVar) {
                this.f68903a = bVar;
            }

            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                ViewTreeObserver viewTreeObserver = C5744x.this.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeGlobalOnLayoutListener(this.f68903a);
                }
            }
        }

        public e(Context context, AttributeSet attributeSet, int i10) {
            super(context, attributeSet, i10);
            this.f68898e0 = new Rect();
            this.f68705L = C5744x.this;
            this.f68716a0 = true;
            this.f68718b0.setFocusable(true);
            this.f68706M = new a();
        }

        @Override // p330q.C5744x.g
        public final CharSequence f() {
            return this.f68896c0;
        }

        @Override // p330q.C5744x.g
        public final void h(CharSequence charSequence) {
            this.f68896c0 = charSequence;
        }

        @Override // p330q.C5744x.g
        public final void j(int i10) {
            this.f68899f0 = i10;
        }

        @Override // p330q.C5744x.g
        public final void k(int i10, int i11) {
            ViewTreeObserver viewTreeObserver;
            C5738q c5738q = this.f68718b0;
            boolean zIsShowing = c5738q.isShowing();
            s();
            this.f68718b0.setInputMethodMode(2);
            a();
            G g10 = this.f68719c;
            g10.setChoiceMode(1);
            g10.setTextDirection(i10);
            g10.setTextAlignment(i11);
            C5744x c5744x = C5744x.this;
            int selectedItemPosition = c5744x.getSelectedItemPosition();
            G g11 = this.f68719c;
            if (c5738q.isShowing() && g11 != null) {
                g11.setListSelectionHidden(false);
                g11.setSelection(selectedItemPosition);
                if (g11.getChoiceMode() != 0) {
                    g11.setItemChecked(selectedItemPosition, true);
                }
            }
            if (zIsShowing || (viewTreeObserver = c5744x.getViewTreeObserver()) == null) {
                return;
            }
            b bVar = new b();
            viewTreeObserver.addOnGlobalLayoutListener(bVar);
            this.f68718b0.setOnDismissListener(new c(bVar));
        }

        @Override // p330q.K, p330q.C5744x.g
        public final void n(ListAdapter listAdapter) {
            super.n(listAdapter);
            this.f68897d0 = (d) listAdapter;
        }

        public final void s() {
            int i10;
            C5738q c5738q = this.f68718b0;
            Drawable background = c5738q.getBackground();
            C5744x c5744x = C5744x.this;
            Rect rect = c5744x.f68888h;
            if (background != null) {
                background.getPadding(rect);
                i10 = c5744x.getLayoutDirection() == 1 ? rect.right : -rect.left;
            } else {
                i10 = 0;
                rect.right = 0;
                rect.left = 0;
            }
            int paddingLeft = c5744x.getPaddingLeft();
            int paddingRight = c5744x.getPaddingRight();
            int width = c5744x.getWidth();
            int i11 = c5744x.f68887g;
            if (i11 == -2) {
                int iA = c5744x.a(this.f68897d0, c5738q.getBackground());
                int i12 = (c5744x.getContext().getResources().getDisplayMetrics().widthPixels - rect.left) - rect.right;
                if (iA > i12) {
                    iA = i12;
                }
                r(Math.max(iA, (width - paddingLeft) - paddingRight));
            } else if (i11 == -1) {
                r((width - paddingLeft) - paddingRight);
            } else {
                r(i11);
            }
            this.f68722f = c5744x.getLayoutDirection() == 1 ? (((width - paddingRight) - this.f68721e) - this.f68899f0) + i10 : paddingLeft + this.f68899f0 + i10;
        }
    }

    /* JADX INFO: renamed from: q.x$f */
    /* JADX INFO: compiled from: MusicApp */
    public static class f extends View.BaseSavedState {
        public static final Parcelable.Creator<f> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f68905a;

        /* JADX INFO: renamed from: q.x$f$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements Parcelable.Creator<f> {
            @Override // android.os.Parcelable.Creator
            public final f createFromParcel(Parcel parcel) {
                f fVar = new f(parcel);
                fVar.f68905a = parcel.readByte() != 0;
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
            parcel.writeByte(this.f68905a ? (byte) 1 : (byte) 0);
        }
    }

    /* JADX INFO: renamed from: q.x$g */
    /* JADX INFO: compiled from: MusicApp */
    public interface g {
        boolean b();

        int c();

        void dismiss();

        void e(int i10);

        CharSequence f();

        Drawable g();

        void h(CharSequence charSequence);

        void i(int i10);

        void j(int i10);

        void k(int i10, int i11);

        int l();

        void n(ListAdapter listAdapter);

        void p(Drawable drawable);
    }

    public C5744x(Context context) {
        this(context, null);
    }

    public final int a(SpinnerAdapter spinnerAdapter, Drawable drawable) {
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
        Rect rect = this.f68888h;
        drawable.getPadding(rect);
        return rect.left + rect.right + iMax2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C5725d c5725d = this.f68881a;
        if (c5725d != null) {
            c5725d.a();
        }
    }

    @Override // android.widget.Spinner
    public int getDropDownHorizontalOffset() {
        g gVar = this.f68886f;
        return gVar != null ? gVar.c() : super.getDropDownHorizontalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownVerticalOffset() {
        g gVar = this.f68886f;
        return gVar != null ? gVar.l() : super.getDropDownVerticalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownWidth() {
        return this.f68886f != null ? this.f68887g : super.getDropDownWidth();
    }

    public final g getInternalPopup() {
        return this.f68886f;
    }

    @Override // android.widget.Spinner
    public Drawable getPopupBackground() {
        g gVar = this.f68886f;
        return gVar != null ? gVar.g() : super.getPopupBackground();
    }

    @Override // android.widget.Spinner
    public Context getPopupContext() {
        return this.f68882b;
    }

    @Override // android.widget.Spinner
    public CharSequence getPrompt() {
        g gVar = this.f68886f;
        return gVar != null ? gVar.f() : super.getPrompt();
    }

    public ColorStateList getSupportBackgroundTintList() {
        C5725d c5725d = this.f68881a;
        if (c5725d != null) {
            return c5725d.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C5725d c5725d = this.f68881a;
        if (c5725d != null) {
            return c5725d.c();
        }
        return null;
    }

    @Override // android.widget.Spinner, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        g gVar = this.f68886f;
        if (gVar == null || !gVar.b()) {
            return;
        }
        gVar.dismiss();
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (this.f68886f == null || View.MeasureSpec.getMode(i10) != Integer.MIN_VALUE) {
            return;
        }
        setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), a(getAdapter(), getBackground())), View.MeasureSpec.getSize(i10)), getMeasuredHeight());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        ViewTreeObserver viewTreeObserver;
        f fVar = (f) parcelable;
        super.onRestoreInstanceState(fVar.getSuperState());
        if (!fVar.f68905a || (viewTreeObserver = getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(new a());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final Parcelable onSaveInstanceState() {
        f fVar = new f(super.onSaveInstanceState());
        g gVar = this.f68886f;
        fVar.f68905a = gVar != null && gVar.b();
        return fVar;
    }

    @Override // android.widget.Spinner, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        C5743w c5743w = this.f68883c;
        if (c5743w == null || !c5743w.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.widget.Spinner, android.view.View
    public final boolean performClick() {
        g gVar = this.f68886f;
        if (gVar == null) {
            return super.performClick();
        }
        if (gVar.b()) {
            return true;
        }
        this.f68886f.k(getTextDirection(), getTextAlignment());
        return true;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C5725d c5725d = this.f68881a;
        if (c5725d != null) {
            c5725d.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        C5725d c5725d = this.f68881a;
        if (c5725d != null) {
            c5725d.f(i10);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownHorizontalOffset(int i10) {
        g gVar = this.f68886f;
        if (gVar == null) {
            super.setDropDownHorizontalOffset(i10);
        } else {
            gVar.j(i10);
            gVar.e(i10);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownVerticalOffset(int i10) {
        g gVar = this.f68886f;
        if (gVar != null) {
            gVar.i(i10);
        } else {
            super.setDropDownVerticalOffset(i10);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownWidth(int i10) {
        if (this.f68886f != null) {
            this.f68887g = i10;
        } else {
            super.setDropDownWidth(i10);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundDrawable(Drawable drawable) {
        g gVar = this.f68886f;
        if (gVar != null) {
            gVar.p(drawable);
        } else {
            super.setPopupBackgroundDrawable(drawable);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundResource(int i10) {
        setPopupBackgroundDrawable(Bj.a.f(getPopupContext(), i10));
    }

    @Override // android.widget.Spinner
    public void setPrompt(CharSequence charSequence) {
        g gVar = this.f68886f;
        if (gVar != null) {
            gVar.h(charSequence);
        } else {
            super.setPrompt(charSequence);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C5725d c5725d = this.f68881a;
        if (c5725d != null) {
            c5725d.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C5725d c5725d = this.f68881a;
        if (c5725d != null) {
            c5725d.i(mode);
        }
    }

    public C5744x(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.apple.android.music.R.attr.spinnerStyle);
    }

    @Override // android.widget.AdapterView
    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        if (!this.f68885e) {
            this.f68884d = spinnerAdapter;
            return;
        }
        super.setAdapter(spinnerAdapter);
        g gVar = this.f68886f;
        if (gVar != null) {
            Context context = this.f68882b;
            if (context == null) {
                context = getContext();
            }
            Resources.Theme theme = context.getTheme();
            d dVar = new d();
            dVar.f68894a = spinnerAdapter;
            if (spinnerAdapter instanceof ListAdapter) {
                dVar.f68895b = (ListAdapter) spinnerAdapter;
            }
            if (theme != null) {
                if (spinnerAdapter instanceof ThemedSpinnerAdapter) {
                    b.a((ThemedSpinnerAdapter) spinnerAdapter, theme);
                } else if (spinnerAdapter instanceof T) {
                    T t9 = (T) spinnerAdapter;
                    if (t9.getDropDownViewTheme() == null) {
                        t9.a();
                    }
                }
            }
            gVar.n(dVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x0060  */
    /* JADX WARN: Code duplicated, block: B:28:0x0091  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:34:0x00be  */
    public C5744x(Context context, AttributeSet attributeSet, int i10) throws Throwable {
        TypedArray typedArrayObtainStyledAttributes;
        CharSequence[] textArray;
        SpinnerAdapter spinnerAdapter;
        super(context, attributeSet, i10);
        this.f68888h = new Rect();
        S.a(this, getContext());
        int[] iArr = p191j.a.w;
        X xF = X.f(context, attributeSet, iArr, i10);
        this.f68881a = new C5725d(this);
        TypedArray typedArray = xF.f68786b;
        int resourceId = typedArray.getResourceId(4, 0);
        if (resourceId != 0) {
            this.f68882b = new p289o.d(context, resourceId);
        } else {
            this.f68882b = context;
        }
        int i11 = -1;
        TypedArray typedArray2 = null;
        try {
            typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f68880j, i10, 0);
            try {
                if (typedArrayObtainStyledAttributes.hasValue(0)) {
                    i11 = typedArrayObtainStyledAttributes.getInt(0, 0);
                }
            } catch (Exception unused) {
                if (typedArrayObtainStyledAttributes != null) {
                }
                if (i11 != 0) {
                    c cVar = new c();
                    this.f68886f = cVar;
                    cVar.f68892c = typedArray.getString(2);
                } else if (i11 == 1) {
                    e eVar = new e(this.f68882b, attributeSet, i10);
                    X xF2 = X.f(this.f68882b, attributeSet, iArr, i10);
                    this.f68887g = xF2.f68786b.getLayoutDimension(3, -2);
                    eVar.p(xF2.b(1));
                    eVar.f68896c0 = typedArray.getString(2);
                    xF2.g();
                    this.f68886f = eVar;
                    this.f68883c = new C5743w(this, this, eVar);
                }
                textArray = typedArray.getTextArray(0);
                if (textArray != null) {
                    ArrayAdapter arrayAdapter = new ArrayAdapter(context, R.layout.simple_spinner_item, textArray);
                    arrayAdapter.setDropDownViewResource(com.apple.android.music.R.layout.support_simple_spinner_dropdown_item);
                    setAdapter((SpinnerAdapter) arrayAdapter);
                }
                xF.g();
                this.f68885e = true;
                spinnerAdapter = this.f68884d;
                if (spinnerAdapter != null) {
                    setAdapter(spinnerAdapter);
                    this.f68884d = null;
                }
                this.f68881a.d(attributeSet, i10);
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
            this.f68886f = cVar2;
            cVar2.f68892c = typedArray.getString(2);
        } else if (i11 == 1) {
            e eVar2 = new e(this.f68882b, attributeSet, i10);
            X xF3 = X.f(this.f68882b, attributeSet, iArr, i10);
            this.f68887g = xF3.f68786b.getLayoutDimension(3, -2);
            eVar2.p(xF3.b(1));
            eVar2.f68896c0 = typedArray.getString(2);
            xF3.g();
            this.f68886f = eVar2;
            this.f68883c = new C5743w(this, this, eVar2);
        }
        textArray = typedArray.getTextArray(0);
        if (textArray != null) {
            ArrayAdapter arrayAdapter2 = new ArrayAdapter(context, R.layout.simple_spinner_item, textArray);
            arrayAdapter2.setDropDownViewResource(com.apple.android.music.R.layout.support_simple_spinner_dropdown_item);
            setAdapter((SpinnerAdapter) arrayAdapter2);
        }
        xF.g();
        this.f68885e = true;
        spinnerAdapter = this.f68884d;
        if (spinnerAdapter != null) {
            setAdapter(spinnerAdapter);
            this.f68884d = null;
        }
        this.f68881a.d(attributeSet, i10);
    }

    /* JADX INFO: renamed from: q.x$c */
    /* JADX INFO: compiled from: MusicApp */
    public class c implements g, DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public androidx.appcompat.app.d f68890a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public d f68891b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public CharSequence f68892c;

        public c() {
        }

        @Override // p330q.C5744x.g
        public final boolean b() {
            androidx.appcompat.app.d dVar = this.f68890a;
            if (dVar != null) {
                return dVar.isShowing();
            }
            return false;
        }

        @Override // p330q.C5744x.g
        public final int c() {
            return 0;
        }

        @Override // p330q.C5744x.g
        public final void dismiss() {
            androidx.appcompat.app.d dVar = this.f68890a;
            if (dVar != null) {
                dVar.dismiss();
                this.f68890a = null;
            }
        }

        @Override // p330q.C5744x.g
        public final CharSequence f() {
            return this.f68892c;
        }

        @Override // p330q.C5744x.g
        public final Drawable g() {
            return null;
        }

        @Override // p330q.C5744x.g
        public final void h(CharSequence charSequence) {
            this.f68892c = charSequence;
        }

        @Override // p330q.C5744x.g
        public final void k(int i10, int i11) {
            if (this.f68891b == null) {
                return;
            }
            C5744x c5744x = C5744x.this;
            androidx.appcompat.app.d.a aVar = new androidx.appcompat.app.d.a(c5744x.getPopupContext());
            CharSequence charSequence = this.f68892c;
            if (charSequence != null) {
                aVar.setTitle(charSequence);
            }
            d dVar = this.f68891b;
            int selectedItemPosition = c5744x.getSelectedItemPosition();
            AlertController.b bVar = aVar.f29340a;
            bVar.f29323m = dVar;
            bVar.f29324n = this;
            bVar.f29329s = selectedItemPosition;
            bVar.f29328r = true;
            androidx.appcompat.app.d dVarCreate = aVar.create();
            this.f68890a = dVarCreate;
            AlertController.RecycleListView recycleListView = dVarCreate.f29339f.f29290f;
            recycleListView.setTextDirection(i10);
            recycleListView.setTextAlignment(i11);
            this.f68890a.show();
        }

        @Override // p330q.C5744x.g
        public final int l() {
            return 0;
        }

        @Override // p330q.C5744x.g
        public final void n(ListAdapter listAdapter) {
            this.f68891b = (d) listAdapter;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i10) {
            C5744x c5744x = C5744x.this;
            c5744x.setSelection(i10);
            if (c5744x.getOnItemClickListener() != null) {
                c5744x.performItemClick(null, i10, this.f68891b.getItemId(i10));
            }
            dismiss();
        }

        @Override // p330q.C5744x.g
        public final void e(int i10) {
        }

        @Override // p330q.C5744x.g
        public final void i(int i10) {
        }

        @Override // p330q.C5744x.g
        public final void j(int i10) {
        }

        @Override // p330q.C5744x.g
        public final void p(Drawable drawable) {
        }
    }
}
