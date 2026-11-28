package androidx.appcompat.widget;

import J3.C1340h;
import android.app.PendingIntent;
import android.app.SearchableInfo;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.AutoCompleteTextView;
import android.widget.ImageView;
import android.widget.TextView;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomSearchView;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.playback.BR;
import com.apple.android.music.search.fragments.viewpager.SearchActivityBaseFragment;
import com.google.android.exoplayer2.C;
import java.util.WeakHashMap;
import p330q.C5724c;
import p330q.Q;
import p330q.X;
import p330q.b0;
import p468x2.E;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class SearchView extends LinearLayoutCompat implements p289o.c {

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    public static final /* synthetic */ int f29620L0 = 0;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public int f29621A0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public boolean f29622B0;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public String f29623C0;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public CharSequence f29624D0;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public boolean f29625E0;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    public int f29626F0;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    public SearchableInfo f29627G0;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    public Bundle f29628H0;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    public final b f29629I0;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    public final c f29630J0;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    public final WeakHashMap<String, Drawable.ConstantState> f29631K0;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final SearchAutoComplete f29632M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final View f29633Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final View f29634T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final View f29635U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final ImageView f29636V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final ImageView f29637W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final ImageView f29638a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final ImageView f29639b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final View f29640c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public p f29641d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final Rect f29642e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final Rect f29643f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final int[] f29644g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final int[] f29645h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final ImageView f29646i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final Drawable f29647j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final int f29648k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final int f29649l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final Intent f29650m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final Intent f29651n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final CharSequence f29652o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public m f29653p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public l f29654q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public View.OnFocusChangeListener f29655r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public View.OnClickListener f29656s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public boolean f29657t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public boolean f29658u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public E2.a f29659v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public boolean f29660w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public CharSequence f29661x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public boolean f29662y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public boolean f29663z0;

    /* JADX INFO: compiled from: MusicApp */
    public static class SearchAutoComplete extends C5724c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f29664e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public SearchView f29665f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f29666g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final a f29667h;

        /* JADX INFO: compiled from: MusicApp */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                SearchAutoComplete searchAutoComplete = SearchAutoComplete.this;
                if (searchAutoComplete.f29666g) {
                    ((InputMethodManager) searchAutoComplete.getContext().getSystemService("input_method")).showSoftInput(searchAutoComplete, 0);
                    searchAutoComplete.f29666g = false;
                }
            }
        }

        public SearchAutoComplete(Context context) {
            this(context, null);
        }

        private int getSearchViewTextMinWidthDp() {
            Configuration configuration = getResources().getConfiguration();
            int i10 = configuration.screenWidthDp;
            int i11 = configuration.screenHeightDp;
            if (i10 >= 960 && i11 >= 720 && configuration.orientation == 2) {
                return 256;
            }
            if (i10 >= 600) {
                return 192;
            }
            if (i10 < 640 || i11 < 480) {
                return BR.hasVariation;
            }
            return 192;
        }

        @Override // android.widget.AutoCompleteTextView
        public final boolean enoughToFilter() {
            return this.f29664e <= 0 || super.enoughToFilter();
        }

        @Override // p330q.C5724c, android.widget.TextView, android.view.View
        public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
            InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
            if (this.f29666g) {
                a aVar = this.f29667h;
                removeCallbacks(aVar);
                post(aVar);
            }
            return inputConnectionOnCreateInputConnection;
        }

        @Override // android.view.View
        public final void onFinishInflate() {
            super.onFinishInflate();
            setMinWidth((int) TypedValue.applyDimension(1, getSearchViewTextMinWidthDp(), getResources().getDisplayMetrics()));
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public final void onFocusChanged(boolean z10, int i10, Rect rect) {
            super.onFocusChanged(z10, i10, rect);
            SearchView searchView = this.f29665f;
            searchView.y(searchView.f29658u0);
            searchView.post(searchView.f29629I0);
            SearchAutoComplete searchAutoComplete = searchView.f29632M;
            if (searchAutoComplete.hasFocus()) {
                k.a(searchAutoComplete);
            }
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public final boolean onKeyPreIme(int i10, KeyEvent keyEvent) {
            if (i10 == 4) {
                if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                    KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
                    if (keyDispatcherState != null) {
                        keyDispatcherState.startTracking(keyEvent, this);
                    }
                    return true;
                }
                if (keyEvent.getAction() == 1) {
                    KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                    if (keyDispatcherState2 != null) {
                        keyDispatcherState2.handleUpEvent(keyEvent);
                    }
                    if (keyEvent.isTracking() && !keyEvent.isCanceled()) {
                        this.f29665f.clearFocus();
                        setImeVisibility(false);
                        return true;
                    }
                }
            }
            return super.onKeyPreIme(i10, keyEvent);
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public final void onWindowFocusChanged(boolean z10) {
            super.onWindowFocusChanged(z10);
            if (z10 && this.f29665f.hasFocus() && getVisibility() == 0) {
                this.f29666g = true;
                Context context = getContext();
                int i10 = SearchView.f29620L0;
                if (context.getResources().getConfiguration().orientation == 2) {
                    k.b(this, 1);
                    if (enoughToFilter()) {
                        showDropDown();
                    }
                }
            }
        }

        public void setImeVisibility(boolean z10) {
            InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
            a aVar = this.f29667h;
            if (!z10) {
                this.f29666g = false;
                removeCallbacks(aVar);
                inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
            } else {
                if (!inputMethodManager.isActive(this)) {
                    this.f29666g = true;
                    return;
                }
                this.f29666g = false;
                removeCallbacks(aVar);
                inputMethodManager.showSoftInput(this, 0);
            }
        }

        public void setSearchView(SearchView searchView) {
            this.f29665f = searchView;
        }

        @Override // android.widget.AutoCompleteTextView
        public void setThreshold(int i10) {
            super.setThreshold(i10);
            this.f29664e = i10;
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet) {
            this(context, attributeSet, R.attr.autoCompleteTextViewStyle);
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet, int i10) {
            super(context, attributeSet, i10);
            this.f29667h = new a();
            this.f29664e = getThreshold();
        }

        @Override // android.widget.AutoCompleteTextView
        public final void performCompletion() {
        }

        @Override // android.widget.AutoCompleteTextView
        public final void replaceText(CharSequence charSequence) {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            SearchView.this.u();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            E2.a aVar = SearchView.this.f29659v0;
            if (aVar instanceof Q) {
                aVar.c(null);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class d implements View.OnFocusChangeListener {
        public d() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public final void onFocusChange(View view, boolean z10) {
            SearchView searchView = SearchView.this;
            View.OnFocusChangeListener onFocusChangeListener = searchView.f29655r0;
            if (onFocusChangeListener != null) {
                onFocusChangeListener.onFocusChange(searchView, z10);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class e implements View.OnLayoutChangeListener {
        public e() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            SearchView searchView = SearchView.this;
            View view2 = searchView.f29640c0;
            if (view2.getWidth() > 1) {
                Resources resources = searchView.getContext().getResources();
                int paddingLeft = searchView.f29634T.getPaddingLeft();
                Rect rect = new Rect();
                boolean z10 = searchView.getLayoutDirection() == 1;
                int dimensionPixelSize = searchView.f29657t0 ? resources.getDimensionPixelSize(R.dimen.abc_dropdownitem_text_padding_left) + resources.getDimensionPixelSize(R.dimen.abc_dropdownitem_icon_width) : 0;
                SearchAutoComplete searchAutoComplete = searchView.f29632M;
                searchAutoComplete.getDropDownBackground().getPadding(rect);
                searchAutoComplete.setDropDownHorizontalOffset(z10 ? -rect.left : paddingLeft - (rect.left + dimensionPixelSize));
                searchAutoComplete.setDropDownWidth((((view2.getWidth() + rect.left) + rect.right) + dimensionPixelSize) - paddingLeft);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            SearchView searchView = SearchView.this;
            ImageView imageView = searchView.f29636V;
            SearchAutoComplete searchAutoComplete = searchView.f29632M;
            if (view == imageView) {
                searchView.y(false);
                searchAutoComplete.requestFocus();
                searchAutoComplete.setImeVisibility(true);
                View.OnClickListener onClickListener = searchView.f29656s0;
                if (onClickListener != null) {
                    onClickListener.onClick(searchView);
                    return;
                }
                return;
            }
            if (view == searchView.f29638a0) {
                searchView.n();
                return;
            }
            if (view == searchView.f29637W) {
                searchView.r();
                return;
            }
            if (view != searchView.f29639b0) {
                if (view == searchAutoComplete) {
                    k.a(searchAutoComplete);
                    return;
                }
                return;
            }
            SearchableInfo searchableInfo = searchView.f29627G0;
            if (searchableInfo == null) {
                return;
            }
            try {
                if (!searchableInfo.getVoiceSearchLaunchWebSearch()) {
                    if (searchableInfo.getVoiceSearchLaunchRecognizer()) {
                        searchView.getContext().startActivity(searchView.m(searchView.f29651n0, searchableInfo));
                    }
                } else {
                    Intent intent = new Intent(searchView.f29650m0);
                    ComponentName searchActivity = searchableInfo.getSearchActivity();
                    intent.putExtra("calling_package", searchActivity == null ? null : searchActivity.flattenToShortString());
                    searchView.getContext().startActivity(intent);
                }
            } catch (ActivityNotFoundException unused) {
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class g implements View.OnKeyListener {
        public g() {
        }

        @Override // android.view.View.OnKeyListener
        public final boolean onKey(View view, int i10, KeyEvent keyEvent) {
            SearchView searchView = SearchView.this;
            if (searchView.f29627G0 != null) {
                SearchAutoComplete searchAutoComplete = searchView.f29632M;
                if (!searchAutoComplete.isPopupShowing() || searchAutoComplete.getListSelection() == -1) {
                    if (TextUtils.getTrimmedLength(searchAutoComplete.getText()) != 0 && keyEvent.hasNoModifiers() && keyEvent.getAction() == 1 && i10 == 66) {
                        view.cancelLongPress();
                        searchView.getContext().startActivity(searchView.l("android.intent.action.SEARCH", null, null, searchAutoComplete.getText().toString()));
                        return true;
                    }
                } else if (searchView.f29627G0 != null && searchView.f29659v0 != null && keyEvent.getAction() == 0 && keyEvent.hasNoModifiers()) {
                    if (i10 == 66 || i10 == 84 || i10 == 61) {
                        searchView.o(searchAutoComplete.getListSelection());
                        return true;
                    }
                    if (i10 == 21 || i10 == 22) {
                        searchAutoComplete.setSelection(i10 == 21 ? 0 : searchAutoComplete.length());
                        searchAutoComplete.setListSelection(0);
                        searchAutoComplete.clearListSelection();
                        k.b(searchAutoComplete, 1);
                        if (searchAutoComplete.enoughToFilter()) {
                            searchAutoComplete.showDropDown();
                        }
                        return true;
                    }
                    if (i10 == 19) {
                        searchAutoComplete.getListSelection();
                        return false;
                    }
                }
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class h implements TextView.OnEditorActionListener {
        public h() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
            SearchView.this.r();
            return true;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class i implements AdapterView.OnItemClickListener {
        public i() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public final void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
            SearchView.this.o(i10);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class k {
        public static void a(AutoCompleteTextView autoCompleteTextView) {
            autoCompleteTextView.refreshAutoCompleteResults();
        }

        public static void b(SearchAutoComplete searchAutoComplete, int i10) {
            searchAutoComplete.setInputMethodMode(i10);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface l {
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface m {
        boolean onQueryTextChange(String str);

        boolean onQueryTextSubmit(String str);
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface n {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class o extends G2.a {
        public static final Parcelable.Creator<o> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f29679c;

        /* JADX INFO: compiled from: MusicApp */
        public class a implements Parcelable.ClassLoaderCreator<o> {
            @Override // android.os.Parcelable.ClassLoaderCreator
            public final o createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new o(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i10) {
                return new o[i10];
            }

            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new o(parcel, null);
            }
        }

        public o(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f29679c = ((Boolean) parcel.readValue(null)).booleanValue();
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("SearchView.SavedState{");
            sb2.append(Integer.toHexString(System.identityHashCode(this)));
            sb2.append(" isIconified=");
            return C1340h.b(sb2, this.f29679c, "}");
        }

        @Override // G2.a, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeValue(Boolean.valueOf(this.f29679c));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class p extends TouchDelegate {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final View f29680a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Rect f29681b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Rect f29682c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Rect f29683d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f29684e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f29685f;

        public p(View view, Rect rect, Rect rect2) {
            super(rect, view);
            int scaledTouchSlop = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
            this.f29684e = scaledTouchSlop;
            Rect rect3 = new Rect();
            this.f29681b = rect3;
            Rect rect4 = new Rect();
            this.f29683d = rect4;
            Rect rect5 = new Rect();
            this.f29682c = rect5;
            rect3.set(rect);
            rect4.set(rect);
            int i10 = -scaledTouchSlop;
            rect4.inset(i10, i10);
            rect5.set(rect2);
            this.f29680a = view;
        }

        /* JADX WARN: Code duplicated, block: B:19:0x003e  */
        @Override // android.view.TouchDelegate
        public final boolean onTouchEvent(MotionEvent motionEvent) {
            boolean z10;
            boolean z11;
            int x10 = (int) motionEvent.getX();
            int y10 = (int) motionEvent.getY();
            int action = motionEvent.getAction();
            boolean z12 = true;
            if (action != 0) {
                if (action == 1 || action == 2) {
                    z11 = this.f29685f;
                    if (z11 && !this.f29683d.contains(x10, y10)) {
                        z12 = z11;
                        z10 = false;
                    }
                } else if (action != 3) {
                    z10 = true;
                    z12 = false;
                } else {
                    z11 = this.f29685f;
                    this.f29685f = false;
                }
                z12 = z11;
                z10 = true;
            } else if (this.f29681b.contains(x10, y10)) {
                this.f29685f = true;
                z10 = true;
            } else {
                z10 = true;
                z12 = false;
            }
            if (!z12) {
                return false;
            }
            Rect rect = this.f29682c;
            View view = this.f29680a;
            if (!z10 || rect.contains(x10, y10)) {
                motionEvent.setLocation(x10 - rect.left, y10 - rect.top);
            } else {
                motionEvent.setLocation(view.getWidth() / 2, view.getHeight() / 2);
            }
            return view.dispatchTouchEvent(motionEvent);
        }
    }

    public SearchView(Context context) {
        this(context, null);
    }

    private int getPreferredHeight() {
        return getContext().getResources().getDimensionPixelSize(R.dimen.abc_search_view_preferred_height);
    }

    private int getPreferredWidth() {
        return getContext().getResources().getDimensionPixelSize(R.dimen.abc_search_view_preferred_width);
    }

    private void setQuery(CharSequence charSequence) {
        SearchAutoComplete searchAutoComplete = this.f29632M;
        searchAutoComplete.setText(charSequence);
        searchAutoComplete.setSelection(TextUtils.isEmpty(charSequence) ? 0 : charSequence.length());
    }

    @Override // p289o.c
    public final void b() {
        if (this.f29625E0) {
            return;
        }
        this.f29625E0 = true;
        SearchAutoComplete searchAutoComplete = this.f29632M;
        int imeOptions = searchAutoComplete.getImeOptions();
        this.f29626F0 = imeOptions;
        searchAutoComplete.setImeOptions(imeOptions | 33554432);
        searchAutoComplete.setText("");
        setIconified(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void clearFocus() {
        this.f29663z0 = true;
        super.clearFocus();
        SearchAutoComplete searchAutoComplete = this.f29632M;
        searchAutoComplete.clearFocus();
        searchAutoComplete.setImeVisibility(false);
        this.f29663z0 = false;
    }

    @Override // p289o.c
    public final void e() {
        s("", false);
        clearFocus();
        y(true);
        this.f29632M.setImeOptions(this.f29626F0);
        this.f29625E0 = false;
    }

    public int getImeOptions() {
        return this.f29632M.getImeOptions();
    }

    public int getInputType() {
        return this.f29632M.getInputType();
    }

    public int getMaxWidth() {
        return this.f29621A0;
    }

    public CharSequence getQuery() {
        return this.f29632M.getText();
    }

    public CharSequence getQueryHint() {
        CharSequence charSequence = this.f29661x0;
        if (charSequence != null) {
            return charSequence;
        }
        SearchableInfo searchableInfo = this.f29627G0;
        return (searchableInfo == null || searchableInfo.getHintId() == 0) ? this.f29652o0 : getContext().getText(this.f29627G0.getHintId());
    }

    public int getSuggestionCommitIconResId() {
        return this.f29649l0;
    }

    public int getSuggestionRowLayout() {
        return this.f29648k0;
    }

    public E2.a getSuggestionsAdapter() {
        return this.f29659v0;
    }

    public final Intent l(String str, Uri uri, String str2, String str3) {
        Intent intent = new Intent(str);
        intent.addFlags(268435456);
        if (uri != null) {
            intent.setData(uri);
        }
        intent.putExtra("user_query", this.f29624D0);
        if (str3 != null) {
            intent.putExtra("query", str3);
        }
        if (str2 != null) {
            intent.putExtra("intent_extra_data_key", str2);
        }
        Bundle bundle = this.f29628H0;
        if (bundle != null) {
            intent.putExtra("app_data", bundle);
        }
        intent.setComponent(this.f29627G0.getSearchActivity());
        return intent;
    }

    public final Intent m(Intent intent, SearchableInfo searchableInfo) {
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        Intent intent2 = new Intent("android.intent.action.SEARCH");
        intent2.setComponent(searchActivity);
        PendingIntent activity = PendingIntent.getActivity(getContext(), 0, intent2, 1107296256);
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f29628H0;
        if (bundle2 != null) {
            bundle.putParcelable("app_data", bundle2);
        }
        Intent intent3 = new Intent(intent);
        Resources resources = getResources();
        String string = searchableInfo.getVoiceLanguageModeId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageModeId()) : "free_form";
        String string2 = searchableInfo.getVoicePromptTextId() != 0 ? resources.getString(searchableInfo.getVoicePromptTextId()) : null;
        String string3 = searchableInfo.getVoiceLanguageId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageId()) : null;
        int voiceMaxResults = searchableInfo.getVoiceMaxResults() != 0 ? searchableInfo.getVoiceMaxResults() : 1;
        intent3.putExtra("android.speech.extra.LANGUAGE_MODEL", string);
        intent3.putExtra("android.speech.extra.PROMPT", string2);
        intent3.putExtra("android.speech.extra.LANGUAGE", string3);
        intent3.putExtra("android.speech.extra.MAX_RESULTS", voiceMaxResults);
        intent3.putExtra("calling_package", searchActivity != null ? searchActivity.flattenToShortString() : null);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT", activity);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT_BUNDLE", bundle);
        return intent3;
    }

    public final void n() {
        SearchAutoComplete searchAutoComplete = this.f29632M;
        if (!TextUtils.isEmpty(searchAutoComplete.getText())) {
            searchAutoComplete.setText("");
            searchAutoComplete.requestFocus();
            searchAutoComplete.setImeVisibility(true);
            return;
        }
        if (this.f29657t0) {
            l lVar = this.f29654q0;
            if (lVar != null) {
                int i10 = SearchActivityBaseFragment.f48948x;
                SearchActivityBaseFragment searchActivityBaseFragment = (SearchActivityBaseFragment) ((D9.o) lVar).f2823b;
                com.apple.android.music.metrics.b.v(searchActivityBaseFragment.requireContext(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SELECT, "Cancel", null);
                CustomSearchView customSearchView = searchActivityBaseFragment.f48950b;
                if (customSearchView != null) {
                    customSearchView.s("", false);
                }
                searchActivityBaseFragment.f48956h = true;
                CustomSearchView customSearchView2 = searchActivityBaseFragment.f48950b;
                if (customSearchView2 != null) {
                    customSearchView2.clearFocus();
                }
            }
            clearFocus();
            y(true);
        }
    }

    public final void o(int i10) {
        String strI;
        Cursor cursor = this.f29659v0.f3164c;
        if (cursor != null && cursor.moveToPosition(i10)) {
            Intent intentL = null;
            try {
                try {
                    int i11 = Q.f68755Z;
                    String strI2 = Q.i(cursor, cursor.getColumnIndex("suggest_intent_action"));
                    if (strI2 == null) {
                        strI2 = this.f29627G0.getSuggestIntentAction();
                    }
                    if (strI2 == null) {
                        strI2 = "android.intent.action.SEARCH";
                    }
                    String strI3 = Q.i(cursor, cursor.getColumnIndex("suggest_intent_data"));
                    if (strI3 == null) {
                        strI3 = this.f29627G0.getSuggestIntentData();
                    }
                    if (strI3 != null && (strI = Q.i(cursor, cursor.getColumnIndex("suggest_intent_data_id"))) != null) {
                        strI3 = strI3 + "/" + Uri.encode(strI);
                    }
                    intentL = l(strI2, strI3 == null ? null : Uri.parse(strI3), Q.i(cursor, cursor.getColumnIndex("suggest_intent_extra_data")), Q.i(cursor, cursor.getColumnIndex("suggest_intent_query")));
                } catch (RuntimeException unused) {
                }
            } catch (RuntimeException unused2) {
                cursor.getPosition();
            }
            if (intentL != null) {
                try {
                    getContext().startActivity(intentL);
                } catch (RuntimeException unused3) {
                    intentL.toString();
                }
            }
        }
        SearchAutoComplete searchAutoComplete = this.f29632M;
        searchAutoComplete.setImeVisibility(false);
        searchAutoComplete.dismissDropDown();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.f29629I0);
        post(this.f29630J0);
        super.onDetachedFromWindow();
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (z10) {
            int[] iArr = this.f29644g0;
            SearchAutoComplete searchAutoComplete = this.f29632M;
            searchAutoComplete.getLocationInWindow(iArr);
            int[] iArr2 = this.f29645h0;
            getLocationInWindow(iArr2);
            int i14 = iArr[1] - iArr2[1];
            int i15 = iArr[0] - iArr2[0];
            int width = searchAutoComplete.getWidth() + i15;
            int height = searchAutoComplete.getHeight() + i14;
            Rect rect = this.f29642e0;
            rect.set(i15, i14, width, height);
            int i16 = rect.left;
            int i17 = rect.right;
            int i18 = i13 - i11;
            Rect rect2 = this.f29643f0;
            rect2.set(i16, 0, i17, i18);
            p pVar = this.f29641d0;
            if (pVar == null) {
                p pVar2 = new p(searchAutoComplete, rect2, rect);
                this.f29641d0 = pVar2;
                setTouchDelegate(pVar2);
            } else {
                pVar.f29681b.set(rect2);
                Rect rect3 = pVar.f29683d;
                rect3.set(rect2);
                int i19 = -pVar.f29684e;
                rect3.inset(i19, i19);
                pVar.f29682c.set(rect);
            }
        }
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    public final void onMeasure(int i10, int i11) {
        int i12;
        if (this.f29658u0) {
            super.onMeasure(i10, i11);
            return;
        }
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        if (mode == Integer.MIN_VALUE) {
            int i13 = this.f29621A0;
            size = i13 > 0 ? Math.min(i13, size) : Math.min(getPreferredWidth(), size);
        } else if (mode == 0) {
            size = this.f29621A0;
            if (size <= 0) {
                size = getPreferredWidth();
            }
        } else if (mode == 1073741824 && (i12 = this.f29621A0) > 0) {
            size = Math.min(i12, size);
        }
        int mode2 = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i11);
        if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(getPreferredHeight(), size2);
        } else if (mode2 == 0) {
            size2 = getPreferredHeight();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, C.BUFFER_FLAG_ENCRYPTED), View.MeasureSpec.makeMeasureSpec(size2, C.BUFFER_FLAG_ENCRYPTED));
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof o)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        o oVar = (o) parcelable;
        super.onRestoreInstanceState(oVar.f4542a);
        y(oVar.f29679c);
        requestLayout();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        o oVar = new o(super.onSaveInstanceState());
        oVar.f29679c = this.f29658u0;
        return oVar;
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z10) {
        super.onWindowFocusChanged(z10);
        post(this.f29629I0);
    }

    public final void p(int i10) {
        Editable text = this.f29632M.getText();
        Cursor cursor = this.f29659v0.f3164c;
        if (cursor == null) {
            return;
        }
        if (!cursor.moveToPosition(i10)) {
            setQuery(text);
            return;
        }
        String strD = this.f29659v0.d(cursor);
        if (strD != null) {
            setQuery(strD);
        } else {
            setQuery(text);
        }
    }

    public final void q(CharSequence charSequence) {
        setQuery(charSequence);
    }

    public final void r() {
        SearchAutoComplete searchAutoComplete = this.f29632M;
        Editable text = searchAutoComplete.getText();
        if (text == null || TextUtils.getTrimmedLength(text) <= 0) {
            return;
        }
        m mVar = this.f29653p0;
        if (mVar != null) {
            mVar.onQueryTextSubmit(text.toString());
        }
        if (this.f29627G0 != null) {
            getContext().startActivity(l("android.intent.action.SEARCH", null, null, text.toString()));
        }
        searchAutoComplete.setImeVisibility(false);
        searchAutoComplete.dismissDropDown();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean requestFocus(int i10, Rect rect) {
        if (this.f29663z0 || !isFocusable()) {
            return false;
        }
        if (this.f29658u0) {
            return super.requestFocus(i10, rect);
        }
        boolean zRequestFocus = this.f29632M.requestFocus(i10, rect);
        if (zRequestFocus) {
            y(false);
        }
        return zRequestFocus;
    }

    public final void s(CharSequence charSequence, boolean z10) {
        SearchAutoComplete searchAutoComplete = this.f29632M;
        searchAutoComplete.setText(charSequence);
        if (charSequence != null) {
            searchAutoComplete.setSelection(searchAutoComplete.length());
            this.f29624D0 = charSequence;
        }
        if (!z10 || TextUtils.isEmpty(charSequence)) {
            return;
        }
        r();
    }

    public void setAppSearchData(Bundle bundle) {
        this.f29628H0 = bundle;
    }

    public void setIconified(boolean z10) {
        if (z10) {
            n();
            return;
        }
        y(false);
        SearchAutoComplete searchAutoComplete = this.f29632M;
        searchAutoComplete.requestFocus();
        searchAutoComplete.setImeVisibility(true);
        View.OnClickListener onClickListener = this.f29656s0;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    public void setIconifiedByDefault(boolean z10) {
        if (this.f29657t0 == z10) {
            return;
        }
        this.f29657t0 = z10;
        y(z10);
        v();
    }

    public void setImeOptions(int i10) {
        this.f29632M.setImeOptions(i10);
    }

    public void setInputType(int i10) {
        this.f29632M.setInputType(i10);
    }

    public void setMaxWidth(int i10) {
        this.f29621A0 = i10;
        requestLayout();
    }

    public void setOnCloseListener(l lVar) {
        this.f29654q0 = lVar;
    }

    public void setOnQueryTextFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.f29655r0 = onFocusChangeListener;
    }

    public void setOnQueryTextListener(m mVar) {
        this.f29653p0 = mVar;
    }

    public void setOnSearchClickListener(View.OnClickListener onClickListener) {
        this.f29656s0 = onClickListener;
    }

    public void setQueryHint(CharSequence charSequence) {
        this.f29661x0 = charSequence;
        v();
    }

    public void setQueryRefinementEnabled(boolean z10) {
        this.f29662y0 = z10;
        E2.a aVar = this.f29659v0;
        if (aVar instanceof Q) {
            ((Q) aVar).f68758M = z10 ? 2 : 1;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0098  */
    public void setSearchableInfo(SearchableInfo searchableInfo) {
        boolean z10;
        this.f29627G0 = searchableInfo;
        Intent intent = null;
        SearchAutoComplete searchAutoComplete = this.f29632M;
        if (searchableInfo != null) {
            searchAutoComplete.setThreshold(searchableInfo.getSuggestThreshold());
            searchAutoComplete.setImeOptions(this.f29627G0.getImeOptions());
            int inputType = this.f29627G0.getInputType();
            if ((inputType & 15) == 1) {
                inputType &= -65537;
                if (this.f29627G0.getSuggestAuthority() != null) {
                    inputType |= 589824;
                }
            }
            searchAutoComplete.setInputType(inputType);
            E2.a aVar = this.f29659v0;
            if (aVar != null) {
                aVar.c(null);
            }
            if (this.f29627G0.getSuggestAuthority() != null) {
                Q q2 = new Q(getContext(), this, this.f29627G0, this.f29631K0);
                this.f29659v0 = q2;
                searchAutoComplete.setAdapter(q2);
                ((Q) this.f29659v0).f68758M = this.f29662y0 ? 2 : 1;
            }
            v();
        }
        SearchableInfo searchableInfo2 = this.f29627G0;
        if (searchableInfo2 != null && searchableInfo2.getVoiceSearchEnabled()) {
            if (this.f29627G0.getVoiceSearchLaunchWebSearch()) {
                intent = this.f29650m0;
            } else if (this.f29627G0.getVoiceSearchLaunchRecognizer()) {
                intent = this.f29651n0;
            }
            z10 = (intent == null || getContext().getPackageManager().resolveActivity(intent, C.DEFAULT_BUFFER_SEGMENT_SIZE) == null) ? false : true;
        }
        this.f29622B0 = z10;
        if (z10) {
            searchAutoComplete.setPrivateImeOptions("nm");
        }
        y(this.f29658u0);
    }

    public void setSubmitButtonEnabled(boolean z10) {
        this.f29660w0 = z10;
        y(this.f29658u0);
    }

    public void setSuggestionsAdapter(E2.a aVar) {
        this.f29659v0 = aVar;
        this.f29632M.setAdapter(aVar);
    }

    public final void t() {
        boolean zIsEmpty = TextUtils.isEmpty(this.f29632M.getText());
        int i10 = (!zIsEmpty || (this.f29657t0 && !this.f29625E0)) ? 0 : 8;
        ImageView imageView = this.f29638a0;
        imageView.setVisibility(i10);
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            drawable.setState(!zIsEmpty ? ViewGroup.ENABLED_STATE_SET : ViewGroup.EMPTY_STATE_SET);
        }
    }

    public final void u() {
        int[] iArr = this.f29632M.hasFocus() ? ViewGroup.FOCUSED_STATE_SET : ViewGroup.EMPTY_STATE_SET;
        Drawable background = this.f29634T.getBackground();
        if (background != null) {
            background.setState(iArr);
        }
        Drawable background2 = this.f29635U.getBackground();
        if (background2 != null) {
            background2.setState(iArr);
        }
        invalidate();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void v() {
        CharSequence queryHint = getQueryHint();
        CharSequence charSequence = queryHint;
        if (queryHint == null) {
            charSequence = "";
        }
        boolean z10 = this.f29657t0;
        SearchAutoComplete searchAutoComplete = this.f29632M;
        CharSequence charSequence2 = charSequence;
        if (z10) {
            Drawable drawable = this.f29647j0;
            charSequence2 = charSequence;
            if (drawable != null) {
                int textSize = (int) (((double) searchAutoComplete.getTextSize()) * 1.25d);
                drawable.setBounds(0, 0, textSize, textSize);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("   ");
                spannableStringBuilder.setSpan(new ImageSpan(drawable), 1, 2, 33);
                spannableStringBuilder.append(charSequence);
                charSequence2 = spannableStringBuilder;
            }
        }
        searchAutoComplete.setHint(charSequence2);
    }

    public final void w() {
        this.f29635U.setVisibility(((this.f29660w0 || this.f29622B0) && !this.f29658u0 && (this.f29637W.getVisibility() == 0 || this.f29639b0.getVisibility() == 0)) ? 0 : 8);
    }

    public final void x(boolean z10) {
        boolean z11 = this.f29660w0;
        this.f29637W.setVisibility((!z11 || !(z11 || this.f29622B0) || this.f29658u0 || !hasFocus() || (!z10 && this.f29622B0)) ? 8 : 0);
    }

    public final void y(boolean z10) {
        this.f29658u0 = z10;
        int i10 = 8;
        int i11 = z10 ? 0 : 8;
        boolean zIsEmpty = TextUtils.isEmpty(this.f29632M.getText());
        this.f29636V.setVisibility(i11);
        x(!zIsEmpty);
        this.f29633Q.setVisibility(z10 ? 8 : 0);
        ImageView imageView = this.f29646i0;
        imageView.setVisibility((imageView.getDrawable() == null || this.f29657t0) ? 8 : 0);
        t();
        if (this.f29622B0 && !this.f29658u0 && zIsEmpty) {
            this.f29637W.setVisibility(8);
            i10 = 0;
        }
        this.f29639b0.setVisibility(i10);
        w();
    }

    public SearchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.searchViewStyle);
    }

    public SearchView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f29642e0 = new Rect();
        this.f29643f0 = new Rect();
        this.f29644g0 = new int[2];
        this.f29645h0 = new int[2];
        this.f29629I0 = new b();
        this.f29630J0 = new c();
        this.f29631K0 = new WeakHashMap<>();
        f fVar = new f();
        g gVar = new g();
        h hVar = new h();
        i iVar = new i();
        j jVar = new j();
        a aVar = new a();
        int[] iArr = p191j.a.f59964v;
        X xF = X.f(context, attributeSet, iArr, i10);
        WeakHashMap<View, p468x2.Q> weakHashMap = E.f82782a;
        E.i.b(this, context, iArr, attributeSet, xF.f68786b, i10, 0);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        TypedArray typedArray = xF.f68786b;
        layoutInflaterFrom.inflate(typedArray.getResourceId(19, R.layout.abc_search_view), (ViewGroup) this, true);
        SearchAutoComplete searchAutoComplete = (SearchAutoComplete) findViewById(R.id.search_src_text);
        this.f29632M = searchAutoComplete;
        searchAutoComplete.setSearchView(this);
        this.f29633Q = findViewById(R.id.search_edit_frame);
        View viewFindViewById = findViewById(R.id.search_plate);
        this.f29634T = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.submit_area);
        this.f29635U = viewFindViewById2;
        ImageView imageView = (ImageView) findViewById(R.id.search_button);
        this.f29636V = imageView;
        ImageView imageView2 = (ImageView) findViewById(R.id.search_go_btn);
        this.f29637W = imageView2;
        ImageView imageView3 = (ImageView) findViewById(R.id.search_close_btn);
        this.f29638a0 = imageView3;
        ImageView imageView4 = (ImageView) findViewById(R.id.search_voice_btn);
        this.f29639b0 = imageView4;
        ImageView imageView5 = (ImageView) findViewById(R.id.search_mag_icon);
        this.f29646i0 = imageView5;
        viewFindViewById.setBackground(xF.b(20));
        viewFindViewById2.setBackground(xF.b(25));
        imageView.setImageDrawable(xF.b(23));
        imageView2.setImageDrawable(xF.b(15));
        imageView3.setImageDrawable(xF.b(12));
        imageView4.setImageDrawable(xF.b(28));
        imageView5.setImageDrawable(xF.b(23));
        this.f29647j0 = xF.b(22);
        b0.a(imageView, getResources().getString(R.string.abc_searchview_description_search));
        this.f29648k0 = typedArray.getResourceId(26, R.layout.abc_search_dropdown_item_icons_2line);
        this.f29649l0 = typedArray.getResourceId(13, 0);
        imageView.setOnClickListener(fVar);
        imageView3.setOnClickListener(fVar);
        imageView2.setOnClickListener(fVar);
        imageView4.setOnClickListener(fVar);
        searchAutoComplete.setOnClickListener(fVar);
        searchAutoComplete.addTextChangedListener(aVar);
        searchAutoComplete.setOnEditorActionListener(hVar);
        searchAutoComplete.setOnItemClickListener(iVar);
        searchAutoComplete.setOnItemSelectedListener(jVar);
        searchAutoComplete.setOnKeyListener(gVar);
        searchAutoComplete.setOnFocusChangeListener(new d());
        setIconifiedByDefault(typedArray.getBoolean(18, true));
        int dimensionPixelSize = typedArray.getDimensionPixelSize(2, -1);
        if (dimensionPixelSize != -1) {
            setMaxWidth(dimensionPixelSize);
        }
        this.f29652o0 = typedArray.getText(14);
        this.f29661x0 = typedArray.getText(21);
        int i11 = typedArray.getInt(6, -1);
        if (i11 != -1) {
            setImeOptions(i11);
        }
        int i12 = typedArray.getInt(5, -1);
        if (i12 != -1) {
            setInputType(i12);
        }
        setFocusable(typedArray.getBoolean(1, true));
        xF.g();
        Intent intent = new Intent("android.speech.action.WEB_SEARCH");
        this.f29650m0 = intent;
        intent.addFlags(268435456);
        intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
        Intent intent2 = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        this.f29651n0 = intent2;
        intent2.addFlags(268435456);
        View viewFindViewById3 = findViewById(searchAutoComplete.getDropDownAnchor());
        this.f29640c0 = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.addOnLayoutChangeListener(new e());
        }
        y(this.f29657t0);
        v();
    }

    /* JADX INFO: compiled from: MusicApp */
    public class a implements TextWatcher {
        public a() {
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            SearchView searchView = SearchView.this;
            Editable text = searchView.f29632M.getText();
            searchView.f29624D0 = text;
            boolean zIsEmpty = TextUtils.isEmpty(text);
            searchView.x(!zIsEmpty);
            int i13 = 8;
            if (searchView.f29622B0 && !searchView.f29658u0 && zIsEmpty) {
                searchView.f29637W.setVisibility(8);
                i13 = 0;
            }
            searchView.f29639b0.setVisibility(i13);
            searchView.t();
            searchView.w();
            if (searchView.f29653p0 != null && !TextUtils.equals(charSequence, searchView.f29623C0)) {
                searchView.f29653p0.onQueryTextChange(charSequence.toString());
            }
            searchView.f29623C0 = charSequence.toString();
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class j implements AdapterView.OnItemSelectedListener {
        public j() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public final void onItemSelected(AdapterView<?> adapterView, View view, int i10, long j10) {
            SearchView.this.p(i10);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public final void onNothingSelected(AdapterView<?> adapterView) {
        }
    }

    public void setOnSuggestionListener(n nVar) {
    }
}
