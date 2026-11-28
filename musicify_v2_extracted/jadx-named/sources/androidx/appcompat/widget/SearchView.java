package androidx.appcompat.widget;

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
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.search.fragments.viewpager.SearchActivityBaseFragment;
import com.google.android.exoplayer2.C16311C;
import java.util.WeakHashMap;
import p075D9.C0838o;
import p090E2.AbstractC0992a;
import p132G2.AbstractC1485a;
import p195J3.C2501h;
import p701j.C19253a;
import p784o.InterfaceC20924c;
import p821q.C21695X;
import p821q.C21701b0;
import p821q.C21702c;
import p821q.ViewOnClickListenerC21689Q;
import p943x2.C24861E;
import p943x2.C24873Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class SearchView extends LinearLayoutCompat implements InterfaceC20924c {

    /* JADX INFO: renamed from: L0 */
    public static final /* synthetic */ int f30051L0 = 0;

    /* JADX INFO: renamed from: A0 */
    public int f30052A0;

    /* JADX INFO: renamed from: B0 */
    public boolean f30053B0;

    /* JADX INFO: renamed from: C0 */
    public String f30054C0;

    /* JADX INFO: renamed from: D0 */
    public CharSequence f30055D0;

    /* JADX INFO: renamed from: E0 */
    public boolean f30056E0;

    /* JADX INFO: renamed from: F0 */
    public int f30057F0;

    /* JADX INFO: renamed from: G0 */
    public SearchableInfo f30058G0;

    /* JADX INFO: renamed from: H0 */
    public Bundle f30059H0;

    /* JADX INFO: renamed from: I0 */
    public final RunnableC8630b f30060I0;

    /* JADX INFO: renamed from: J0 */
    public final RunnableC8631c f30061J0;

    /* JADX INFO: renamed from: K0 */
    public final WeakHashMap<String, Drawable.ConstantState> f30062K0;

    /* JADX INFO: renamed from: M */
    public final SearchAutoComplete f30063M;

    /* JADX INFO: renamed from: Q */
    public final View f30064Q;

    /* JADX INFO: renamed from: T */
    public final View f30065T;

    /* JADX INFO: renamed from: U */
    public final View f30066U;

    /* JADX INFO: renamed from: V */
    public final ImageView f30067V;

    /* JADX INFO: renamed from: W */
    public final ImageView f30068W;

    /* JADX INFO: renamed from: a0 */
    public final ImageView f30069a0;

    /* JADX INFO: renamed from: b0 */
    public final ImageView f30070b0;

    /* JADX INFO: renamed from: c0 */
    public final View f30071c0;

    /* JADX INFO: renamed from: d0 */
    public C8644p f30072d0;

    /* JADX INFO: renamed from: e0 */
    public final Rect f30073e0;

    /* JADX INFO: renamed from: f0 */
    public final Rect f30074f0;

    /* JADX INFO: renamed from: g0 */
    public final int[] f30075g0;

    /* JADX INFO: renamed from: h0 */
    public final int[] f30076h0;

    /* JADX INFO: renamed from: i0 */
    public final ImageView f30077i0;

    /* JADX INFO: renamed from: j0 */
    public final Drawable f30078j0;

    /* JADX INFO: renamed from: k0 */
    public final int f30079k0;

    /* JADX INFO: renamed from: l0 */
    public final int f30080l0;

    /* JADX INFO: renamed from: m0 */
    public final Intent f30081m0;

    /* JADX INFO: renamed from: n0 */
    public final Intent f30082n0;

    /* JADX INFO: renamed from: o0 */
    public final CharSequence f30083o0;

    /* JADX INFO: renamed from: p0 */
    public InterfaceC8641m f30084p0;

    /* JADX INFO: renamed from: q0 */
    public InterfaceC8640l f30085q0;

    /* JADX INFO: renamed from: r0 */
    public View.OnFocusChangeListener f30086r0;

    /* JADX INFO: renamed from: s0 */
    public View.OnClickListener f30087s0;

    /* JADX INFO: renamed from: t0 */
    public boolean f30088t0;

    /* JADX INFO: renamed from: u0 */
    public boolean f30089u0;

    /* JADX INFO: renamed from: v0 */
    public AbstractC0992a f30090v0;

    /* JADX INFO: renamed from: w0 */
    public boolean f30091w0;

    /* JADX INFO: renamed from: x0 */
    public CharSequence f30092x0;

    /* JADX INFO: renamed from: y0 */
    public boolean f30093y0;

    /* JADX INFO: renamed from: z0 */
    public boolean f30094z0;

    /* JADX INFO: compiled from: MusicApp */
    public static class SearchAutoComplete extends C21702c {

        /* JADX INFO: renamed from: e */
        public int f30095e;

        /* JADX INFO: renamed from: f */
        public SearchView f30096f;

        /* JADX INFO: renamed from: g */
        public boolean f30097g;

        /* JADX INFO: renamed from: h */
        public final RunnableC8628a f30098h;

        /* JADX INFO: renamed from: androidx.appcompat.widget.SearchView$SearchAutoComplete$a */
        /* JADX INFO: compiled from: MusicApp */
        public class RunnableC8628a implements Runnable {
            public RunnableC8628a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                SearchAutoComplete searchAutoComplete = SearchAutoComplete.this;
                if (searchAutoComplete.f30097g) {
                    ((InputMethodManager) searchAutoComplete.getContext().getSystemService("input_method")).showSoftInput(searchAutoComplete, 0);
                    searchAutoComplete.f30097g = false;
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
                return C13449BR.hasVariation;
            }
            return 192;
        }

        @Override // android.widget.AutoCompleteTextView
        public final boolean enoughToFilter() {
            return this.f30095e <= 0 || super.enoughToFilter();
        }

        @Override // p821q.C21702c, android.widget.TextView, android.view.View
        public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
            InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
            if (this.f30097g) {
                RunnableC8628a runnableC8628a = this.f30098h;
                removeCallbacks(runnableC8628a);
                post(runnableC8628a);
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
            SearchView searchView = this.f30096f;
            searchView.m11315y(searchView.f30089u0);
            searchView.post(searchView.f30060I0);
            SearchAutoComplete searchAutoComplete = searchView.f30063M;
            if (searchAutoComplete.hasFocus()) {
                C8639k.m11316a(searchAutoComplete);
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
                        this.f30096f.clearFocus();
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
            if (z10 && this.f30096f.hasFocus() && getVisibility() == 0) {
                this.f30097g = true;
                Context context = getContext();
                int i10 = SearchView.f30051L0;
                if (context.getResources().getConfiguration().orientation == 2) {
                    C8639k.m11317b(this, 1);
                    if (enoughToFilter()) {
                        showDropDown();
                    }
                }
            }
        }

        public void setImeVisibility(boolean z10) {
            InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
            RunnableC8628a runnableC8628a = this.f30098h;
            if (!z10) {
                this.f30097g = false;
                removeCallbacks(runnableC8628a);
                inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
            } else {
                if (!inputMethodManager.isActive(this)) {
                    this.f30097g = true;
                    return;
                }
                this.f30097g = false;
                removeCallbacks(runnableC8628a);
                inputMethodManager.showSoftInput(this, 0);
            }
        }

        public void setSearchView(SearchView searchView) {
            this.f30096f = searchView;
        }

        @Override // android.widget.AutoCompleteTextView
        public void setThreshold(int i10) {
            super.setThreshold(i10);
            this.f30095e = i10;
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet) {
            this(context, attributeSet, R.attr.autoCompleteTextViewStyle);
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet, int i10) {
            super(context, attributeSet, i10);
            this.f30098h = new RunnableC8628a();
            this.f30095e = getThreshold();
        }

        @Override // android.widget.AutoCompleteTextView
        public final void performCompletion() {
        }

        @Override // android.widget.AutoCompleteTextView
        public final void replaceText(CharSequence charSequence) {
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.SearchView$b */
    /* JADX INFO: compiled from: MusicApp */
    public class RunnableC8630b implements Runnable {
        public RunnableC8630b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            SearchView.this.m11311u();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.SearchView$c */
    /* JADX INFO: compiled from: MusicApp */
    public class RunnableC8631c implements Runnable {
        public RunnableC8631c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            AbstractC0992a abstractC0992a = SearchView.this.f30090v0;
            if (abstractC0992a instanceof ViewOnClickListenerC21689Q) {
                abstractC0992a.mo1712c(null);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.SearchView$d */
    /* JADX INFO: compiled from: MusicApp */
    public class ViewOnFocusChangeListenerC8632d implements View.OnFocusChangeListener {
        public ViewOnFocusChangeListenerC8632d() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public final void onFocusChange(View view, boolean z10) {
            SearchView searchView = SearchView.this;
            View.OnFocusChangeListener onFocusChangeListener = searchView.f30086r0;
            if (onFocusChangeListener != null) {
                onFocusChangeListener.onFocusChange(searchView, z10);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.SearchView$e */
    /* JADX INFO: compiled from: MusicApp */
    public class ViewOnLayoutChangeListenerC8633e implements View.OnLayoutChangeListener {
        public ViewOnLayoutChangeListenerC8633e() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            SearchView searchView = SearchView.this;
            View view2 = searchView.f30071c0;
            if (view2.getWidth() > 1) {
                Resources resources = searchView.getContext().getResources();
                int paddingLeft = searchView.f30065T.getPaddingLeft();
                Rect rect = new Rect();
                boolean z10 = searchView.getLayoutDirection() == 1;
                int dimensionPixelSize = searchView.f30088t0 ? resources.getDimensionPixelSize(R.dimen.abc_dropdownitem_text_padding_left) + resources.getDimensionPixelSize(R.dimen.abc_dropdownitem_icon_width) : 0;
                SearchAutoComplete searchAutoComplete = searchView.f30063M;
                searchAutoComplete.getDropDownBackground().getPadding(rect);
                searchAutoComplete.setDropDownHorizontalOffset(z10 ? -rect.left : paddingLeft - (rect.left + dimensionPixelSize));
                searchAutoComplete.setDropDownWidth((((view2.getWidth() + rect.left) + rect.right) + dimensionPixelSize) - paddingLeft);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.SearchView$f */
    /* JADX INFO: compiled from: MusicApp */
    public class ViewOnClickListenerC8634f implements View.OnClickListener {
        public ViewOnClickListenerC8634f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            SearchView searchView = SearchView.this;
            ImageView imageView = searchView.f30067V;
            SearchAutoComplete searchAutoComplete = searchView.f30063M;
            if (view == imageView) {
                searchView.m11315y(false);
                searchAutoComplete.requestFocus();
                searchAutoComplete.setImeVisibility(true);
                View.OnClickListener onClickListener = searchView.f30087s0;
                if (onClickListener != null) {
                    onClickListener.onClick(searchView);
                    return;
                }
                return;
            }
            if (view == searchView.f30069a0) {
                searchView.m11304n();
                return;
            }
            if (view == searchView.f30068W) {
                searchView.m11308r();
                return;
            }
            if (view != searchView.f30070b0) {
                if (view == searchAutoComplete) {
                    C8639k.m11316a(searchAutoComplete);
                    return;
                }
                return;
            }
            SearchableInfo searchableInfo = searchView.f30058G0;
            if (searchableInfo == null) {
                return;
            }
            try {
                if (!searchableInfo.getVoiceSearchLaunchWebSearch()) {
                    if (searchableInfo.getVoiceSearchLaunchRecognizer()) {
                        searchView.getContext().startActivity(searchView.m11303m(searchView.f30082n0, searchableInfo));
                    }
                } else {
                    Intent intent = new Intent(searchView.f30081m0);
                    ComponentName searchActivity = searchableInfo.getSearchActivity();
                    intent.putExtra("calling_package", searchActivity == null ? null : searchActivity.flattenToShortString());
                    searchView.getContext().startActivity(intent);
                }
            } catch (ActivityNotFoundException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.SearchView$g */
    /* JADX INFO: compiled from: MusicApp */
    public class ViewOnKeyListenerC8635g implements View.OnKeyListener {
        public ViewOnKeyListenerC8635g() {
        }

        @Override // android.view.View.OnKeyListener
        public final boolean onKey(View view, int i10, KeyEvent keyEvent) {
            SearchView searchView = SearchView.this;
            if (searchView.f30058G0 != null) {
                SearchAutoComplete searchAutoComplete = searchView.f30063M;
                if (!searchAutoComplete.isPopupShowing() || searchAutoComplete.getListSelection() == -1) {
                    if (TextUtils.getTrimmedLength(searchAutoComplete.getText()) != 0 && keyEvent.hasNoModifiers() && keyEvent.getAction() == 1 && i10 == 66) {
                        view.cancelLongPress();
                        searchView.getContext().startActivity(searchView.m11302l("android.intent.action.SEARCH", null, null, searchAutoComplete.getText().toString()));
                        return true;
                    }
                } else if (searchView.f30058G0 != null && searchView.f30090v0 != null && keyEvent.getAction() == 0 && keyEvent.hasNoModifiers()) {
                    if (i10 == 66 || i10 == 84 || i10 == 61) {
                        searchView.m11305o(searchAutoComplete.getListSelection());
                        return true;
                    }
                    if (i10 == 21 || i10 == 22) {
                        searchAutoComplete.setSelection(i10 == 21 ? 0 : searchAutoComplete.length());
                        searchAutoComplete.setListSelection(0);
                        searchAutoComplete.clearListSelection();
                        C8639k.m11317b(searchAutoComplete, 1);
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

    /* JADX INFO: renamed from: androidx.appcompat.widget.SearchView$h */
    /* JADX INFO: compiled from: MusicApp */
    public class C8636h implements TextView.OnEditorActionListener {
        public C8636h() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
            SearchView.this.m11308r();
            return true;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.SearchView$i */
    /* JADX INFO: compiled from: MusicApp */
    public class C8637i implements AdapterView.OnItemClickListener {
        public C8637i() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public final void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
            SearchView.this.m11305o(i10);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.SearchView$k */
    /* JADX INFO: compiled from: MusicApp */
    public static class C8639k {
        /* JADX INFO: renamed from: a */
        public static void m11316a(AutoCompleteTextView autoCompleteTextView) {
            autoCompleteTextView.refreshAutoCompleteResults();
        }

        /* JADX INFO: renamed from: b */
        public static void m11317b(SearchAutoComplete searchAutoComplete, int i10) {
            searchAutoComplete.setInputMethodMode(i10);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.SearchView$l */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC8640l {
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.SearchView$m */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC8641m {
        boolean onQueryTextChange(String str);

        boolean onQueryTextSubmit(String str);
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.SearchView$n */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC8642n {
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.SearchView$o */
    /* JADX INFO: compiled from: MusicApp */
    public static class C8643o extends AbstractC1485a {
        public static final Parcelable.Creator<C8643o> CREATOR = new a();

        /* JADX INFO: renamed from: c */
        public boolean f30110c;

        /* JADX INFO: renamed from: androidx.appcompat.widget.SearchView$o$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements Parcelable.ClassLoaderCreator<C8643o> {
            @Override // android.os.Parcelable.ClassLoaderCreator
            public final C8643o createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C8643o(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i10) {
                return new C8643o[i10];
            }

            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new C8643o(parcel, null);
            }
        }

        public C8643o(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f30110c = ((Boolean) parcel.readValue(null)).booleanValue();
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("SearchView.SavedState{");
            sb2.append(Integer.toHexString(System.identityHashCode(this)));
            sb2.append(" isIconified=");
            return C2501h.m3991b(sb2, this.f30110c, "}");
        }

        @Override // p132G2.AbstractC1485a, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeValue(Boolean.valueOf(this.f30110c));
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.SearchView$p */
    /* JADX INFO: compiled from: MusicApp */
    public static class C8644p extends TouchDelegate {

        /* JADX INFO: renamed from: a */
        public final View f30111a;

        /* JADX INFO: renamed from: b */
        public final Rect f30112b;

        /* JADX INFO: renamed from: c */
        public final Rect f30113c;

        /* JADX INFO: renamed from: d */
        public final Rect f30114d;

        /* JADX INFO: renamed from: e */
        public final int f30115e;

        /* JADX INFO: renamed from: f */
        public boolean f30116f;

        public C8644p(View view, Rect rect, Rect rect2) {
            super(rect, view);
            int scaledTouchSlop = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
            this.f30115e = scaledTouchSlop;
            Rect rect3 = new Rect();
            this.f30112b = rect3;
            Rect rect4 = new Rect();
            this.f30114d = rect4;
            Rect rect5 = new Rect();
            this.f30113c = rect5;
            rect3.set(rect);
            rect4.set(rect);
            int i10 = -scaledTouchSlop;
            rect4.inset(i10, i10);
            rect5.set(rect2);
            this.f30111a = view;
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
                    z11 = this.f30116f;
                    if (z11 && !this.f30114d.contains(x10, y10)) {
                        z12 = z11;
                        z10 = false;
                    }
                } else if (action != 3) {
                    z10 = true;
                    z12 = false;
                } else {
                    z11 = this.f30116f;
                    this.f30116f = false;
                }
                z12 = z11;
                z10 = true;
            } else if (this.f30112b.contains(x10, y10)) {
                this.f30116f = true;
                z10 = true;
            } else {
                z10 = true;
                z12 = false;
            }
            if (!z12) {
                return false;
            }
            Rect rect = this.f30113c;
            View view = this.f30111a;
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
        SearchAutoComplete searchAutoComplete = this.f30063M;
        searchAutoComplete.setText(charSequence);
        searchAutoComplete.setSelection(TextUtils.isEmpty(charSequence) ? 0 : charSequence.length());
    }

    @Override // p784o.InterfaceC20924c
    /* JADX INFO: renamed from: b */
    public final void mo11300b() {
        if (this.f30056E0) {
            return;
        }
        this.f30056E0 = true;
        SearchAutoComplete searchAutoComplete = this.f30063M;
        int imeOptions = searchAutoComplete.getImeOptions();
        this.f30057F0 = imeOptions;
        searchAutoComplete.setImeOptions(imeOptions | 33554432);
        searchAutoComplete.setText("");
        setIconified(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void clearFocus() {
        this.f30094z0 = true;
        super.clearFocus();
        SearchAutoComplete searchAutoComplete = this.f30063M;
        searchAutoComplete.clearFocus();
        searchAutoComplete.setImeVisibility(false);
        this.f30094z0 = false;
    }

    @Override // p784o.InterfaceC20924c
    /* JADX INFO: renamed from: e */
    public final void mo11301e() {
        m11309s("", false);
        clearFocus();
        m11315y(true);
        this.f30063M.setImeOptions(this.f30057F0);
        this.f30056E0 = false;
    }

    public int getImeOptions() {
        return this.f30063M.getImeOptions();
    }

    public int getInputType() {
        return this.f30063M.getInputType();
    }

    public int getMaxWidth() {
        return this.f30052A0;
    }

    public CharSequence getQuery() {
        return this.f30063M.getText();
    }

    public CharSequence getQueryHint() {
        CharSequence charSequence = this.f30092x0;
        if (charSequence != null) {
            return charSequence;
        }
        SearchableInfo searchableInfo = this.f30058G0;
        return (searchableInfo == null || searchableInfo.getHintId() == 0) ? this.f30083o0 : getContext().getText(this.f30058G0.getHintId());
    }

    public int getSuggestionCommitIconResId() {
        return this.f30080l0;
    }

    public int getSuggestionRowLayout() {
        return this.f30079k0;
    }

    public AbstractC0992a getSuggestionsAdapter() {
        return this.f30090v0;
    }

    /* JADX INFO: renamed from: l */
    public final Intent m11302l(String str, Uri uri, String str2, String str3) {
        Intent intent = new Intent(str);
        intent.addFlags(268435456);
        if (uri != null) {
            intent.setData(uri);
        }
        intent.putExtra("user_query", this.f30055D0);
        if (str3 != null) {
            intent.putExtra("query", str3);
        }
        if (str2 != null) {
            intent.putExtra("intent_extra_data_key", str2);
        }
        Bundle bundle = this.f30059H0;
        if (bundle != null) {
            intent.putExtra("app_data", bundle);
        }
        intent.setComponent(this.f30058G0.getSearchActivity());
        return intent;
    }

    /* JADX INFO: renamed from: m */
    public final Intent m11303m(Intent intent, SearchableInfo searchableInfo) {
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        Intent intent2 = new Intent("android.intent.action.SEARCH");
        intent2.setComponent(searchActivity);
        PendingIntent activity = PendingIntent.getActivity(getContext(), 0, intent2, 1107296256);
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f30059H0;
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

    /* JADX INFO: renamed from: n */
    public final void m11304n() {
        SearchAutoComplete searchAutoComplete = this.f30063M;
        if (!TextUtils.isEmpty(searchAutoComplete.getText())) {
            searchAutoComplete.setText("");
            searchAutoComplete.requestFocus();
            searchAutoComplete.setImeVisibility(true);
            return;
        }
        if (this.f30088t0) {
            InterfaceC8640l interfaceC8640l = this.f30085q0;
            if (interfaceC8640l != null) {
                int i10 = SearchActivityBaseFragment.f50314x;
                SearchActivityBaseFragment searchActivityBaseFragment = (SearchActivityBaseFragment) ((C0838o) interfaceC8640l).f2825b;
                EnumC13331b.m16923v(searchActivityBaseFragment.requireContext(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SELECT, "Cancel", null);
                CustomSearchView customSearchView = searchActivityBaseFragment.f50316b;
                if (customSearchView != null) {
                    customSearchView.m11309s("", false);
                }
                searchActivityBaseFragment.f50322h = true;
                CustomSearchView customSearchView2 = searchActivityBaseFragment.f50316b;
                if (customSearchView2 != null) {
                    customSearchView2.clearFocus();
                }
            }
            clearFocus();
            m11315y(true);
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m11305o(int i10) {
        String strM28369i;
        Cursor cursor = this.f30090v0.f3169c;
        if (cursor != null && cursor.moveToPosition(i10)) {
            Intent intentM11302l = null;
            try {
                try {
                    int i11 = ViewOnClickListenerC21689Q.f70449Z;
                    String strM28369i2 = ViewOnClickListenerC21689Q.m28369i(cursor, cursor.getColumnIndex("suggest_intent_action"));
                    if (strM28369i2 == null) {
                        strM28369i2 = this.f30058G0.getSuggestIntentAction();
                    }
                    if (strM28369i2 == null) {
                        strM28369i2 = "android.intent.action.SEARCH";
                    }
                    String strM28369i3 = ViewOnClickListenerC21689Q.m28369i(cursor, cursor.getColumnIndex("suggest_intent_data"));
                    if (strM28369i3 == null) {
                        strM28369i3 = this.f30058G0.getSuggestIntentData();
                    }
                    if (strM28369i3 != null && (strM28369i = ViewOnClickListenerC21689Q.m28369i(cursor, cursor.getColumnIndex("suggest_intent_data_id"))) != null) {
                        strM28369i3 = strM28369i3 + "/" + Uri.encode(strM28369i);
                    }
                    intentM11302l = m11302l(strM28369i2, strM28369i3 == null ? null : Uri.parse(strM28369i3), ViewOnClickListenerC21689Q.m28369i(cursor, cursor.getColumnIndex("suggest_intent_extra_data")), ViewOnClickListenerC21689Q.m28369i(cursor, cursor.getColumnIndex("suggest_intent_query")));
                } catch (RuntimeException unused) {
                }
            } catch (RuntimeException unused2) {
                cursor.getPosition();
            }
            if (intentM11302l != null) {
                try {
                    getContext().startActivity(intentM11302l);
                } catch (RuntimeException unused3) {
                    intentM11302l.toString();
                }
            }
        }
        SearchAutoComplete searchAutoComplete = this.f30063M;
        searchAutoComplete.setImeVisibility(false);
        searchAutoComplete.dismissDropDown();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.f30060I0);
        post(this.f30061J0);
        super.onDetachedFromWindow();
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (z10) {
            int[] iArr = this.f30075g0;
            SearchAutoComplete searchAutoComplete = this.f30063M;
            searchAutoComplete.getLocationInWindow(iArr);
            int[] iArr2 = this.f30076h0;
            getLocationInWindow(iArr2);
            int i14 = iArr[1] - iArr2[1];
            int i15 = iArr[0] - iArr2[0];
            int width = searchAutoComplete.getWidth() + i15;
            int height = searchAutoComplete.getHeight() + i14;
            Rect rect = this.f30073e0;
            rect.set(i15, i14, width, height);
            int i16 = rect.left;
            int i17 = rect.right;
            int i18 = i13 - i11;
            Rect rect2 = this.f30074f0;
            rect2.set(i16, 0, i17, i18);
            C8644p c8644p = this.f30072d0;
            if (c8644p == null) {
                C8644p c8644p2 = new C8644p(searchAutoComplete, rect2, rect);
                this.f30072d0 = c8644p2;
                setTouchDelegate(c8644p2);
            } else {
                c8644p.f30112b.set(rect2);
                Rect rect3 = c8644p.f30114d;
                rect3.set(rect2);
                int i19 = -c8644p.f30115e;
                rect3.inset(i19, i19);
                c8644p.f30113c.set(rect);
            }
        }
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    public final void onMeasure(int i10, int i11) {
        int i12;
        if (this.f30089u0) {
            super.onMeasure(i10, i11);
            return;
        }
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        if (mode == Integer.MIN_VALUE) {
            int i13 = this.f30052A0;
            size = i13 > 0 ? Math.min(i13, size) : Math.min(getPreferredWidth(), size);
        } else if (mode == 0) {
            size = this.f30052A0;
            if (size <= 0) {
                size = getPreferredWidth();
            }
        } else if (mode == 1073741824 && (i12 = this.f30052A0) > 0) {
            size = Math.min(i12, size);
        }
        int mode2 = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i11);
        if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(getPreferredHeight(), size2);
        } else if (mode2 == 0) {
            size2 = getPreferredHeight();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, C16311C.BUFFER_FLAG_ENCRYPTED), View.MeasureSpec.makeMeasureSpec(size2, C16311C.BUFFER_FLAG_ENCRYPTED));
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C8643o)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C8643o c8643o = (C8643o) parcelable;
        super.onRestoreInstanceState(c8643o.f4562a);
        m11315y(c8643o.f30110c);
        requestLayout();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        C8643o c8643o = new C8643o(super.onSaveInstanceState());
        c8643o.f30110c = this.f30089u0;
        return c8643o;
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z10) {
        super.onWindowFocusChanged(z10);
        post(this.f30060I0);
    }

    /* JADX INFO: renamed from: p */
    public final void m11306p(int i10) {
        Editable text = this.f30063M.getText();
        Cursor cursor = this.f30090v0.f3169c;
        if (cursor == null) {
            return;
        }
        if (!cursor.moveToPosition(i10)) {
            setQuery(text);
            return;
        }
        String strMo1713d = this.f30090v0.mo1713d(cursor);
        if (strMo1713d != null) {
            setQuery(strMo1713d);
        } else {
            setQuery(text);
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m11307q(CharSequence charSequence) {
        setQuery(charSequence);
    }

    /* JADX INFO: renamed from: r */
    public final void m11308r() {
        SearchAutoComplete searchAutoComplete = this.f30063M;
        Editable text = searchAutoComplete.getText();
        if (text == null || TextUtils.getTrimmedLength(text) <= 0) {
            return;
        }
        InterfaceC8641m interfaceC8641m = this.f30084p0;
        if (interfaceC8641m != null) {
            interfaceC8641m.onQueryTextSubmit(text.toString());
        }
        if (this.f30058G0 != null) {
            getContext().startActivity(m11302l("android.intent.action.SEARCH", null, null, text.toString()));
        }
        searchAutoComplete.setImeVisibility(false);
        searchAutoComplete.dismissDropDown();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean requestFocus(int i10, Rect rect) {
        if (this.f30094z0 || !isFocusable()) {
            return false;
        }
        if (this.f30089u0) {
            return super.requestFocus(i10, rect);
        }
        boolean zRequestFocus = this.f30063M.requestFocus(i10, rect);
        if (zRequestFocus) {
            m11315y(false);
        }
        return zRequestFocus;
    }

    /* JADX INFO: renamed from: s */
    public final void m11309s(CharSequence charSequence, boolean z10) {
        SearchAutoComplete searchAutoComplete = this.f30063M;
        searchAutoComplete.setText(charSequence);
        if (charSequence != null) {
            searchAutoComplete.setSelection(searchAutoComplete.length());
            this.f30055D0 = charSequence;
        }
        if (!z10 || TextUtils.isEmpty(charSequence)) {
            return;
        }
        m11308r();
    }

    public void setAppSearchData(Bundle bundle) {
        this.f30059H0 = bundle;
    }

    public void setIconified(boolean z10) {
        if (z10) {
            m11304n();
            return;
        }
        m11315y(false);
        SearchAutoComplete searchAutoComplete = this.f30063M;
        searchAutoComplete.requestFocus();
        searchAutoComplete.setImeVisibility(true);
        View.OnClickListener onClickListener = this.f30087s0;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    public void setIconifiedByDefault(boolean z10) {
        if (this.f30088t0 == z10) {
            return;
        }
        this.f30088t0 = z10;
        m11315y(z10);
        m11312v();
    }

    public void setImeOptions(int i10) {
        this.f30063M.setImeOptions(i10);
    }

    public void setInputType(int i10) {
        this.f30063M.setInputType(i10);
    }

    public void setMaxWidth(int i10) {
        this.f30052A0 = i10;
        requestLayout();
    }

    public void setOnCloseListener(InterfaceC8640l interfaceC8640l) {
        this.f30085q0 = interfaceC8640l;
    }

    public void setOnQueryTextFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.f30086r0 = onFocusChangeListener;
    }

    public void setOnQueryTextListener(InterfaceC8641m interfaceC8641m) {
        this.f30084p0 = interfaceC8641m;
    }

    public void setOnSearchClickListener(View.OnClickListener onClickListener) {
        this.f30087s0 = onClickListener;
    }

    public void setQueryHint(CharSequence charSequence) {
        this.f30092x0 = charSequence;
        m11312v();
    }

    public void setQueryRefinementEnabled(boolean z10) {
        this.f30093y0 = z10;
        AbstractC0992a abstractC0992a = this.f30090v0;
        if (abstractC0992a instanceof ViewOnClickListenerC21689Q) {
            ((ViewOnClickListenerC21689Q) abstractC0992a).f70452M = z10 ? 2 : 1;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0098  */
    public void setSearchableInfo(SearchableInfo searchableInfo) {
        boolean z10;
        this.f30058G0 = searchableInfo;
        Intent intent = null;
        SearchAutoComplete searchAutoComplete = this.f30063M;
        if (searchableInfo != null) {
            searchAutoComplete.setThreshold(searchableInfo.getSuggestThreshold());
            searchAutoComplete.setImeOptions(this.f30058G0.getImeOptions());
            int inputType = this.f30058G0.getInputType();
            if ((inputType & 15) == 1) {
                inputType &= -65537;
                if (this.f30058G0.getSuggestAuthority() != null) {
                    inputType |= 589824;
                }
            }
            searchAutoComplete.setInputType(inputType);
            AbstractC0992a abstractC0992a = this.f30090v0;
            if (abstractC0992a != null) {
                abstractC0992a.mo1712c(null);
            }
            if (this.f30058G0.getSuggestAuthority() != null) {
                ViewOnClickListenerC21689Q viewOnClickListenerC21689Q = new ViewOnClickListenerC21689Q(getContext(), this, this.f30058G0, this.f30062K0);
                this.f30090v0 = viewOnClickListenerC21689Q;
                searchAutoComplete.setAdapter(viewOnClickListenerC21689Q);
                ((ViewOnClickListenerC21689Q) this.f30090v0).f70452M = this.f30093y0 ? 2 : 1;
            }
            m11312v();
        }
        SearchableInfo searchableInfo2 = this.f30058G0;
        if (searchableInfo2 != null && searchableInfo2.getVoiceSearchEnabled()) {
            if (this.f30058G0.getVoiceSearchLaunchWebSearch()) {
                intent = this.f30081m0;
            } else if (this.f30058G0.getVoiceSearchLaunchRecognizer()) {
                intent = this.f30082n0;
            }
            z10 = (intent == null || getContext().getPackageManager().resolveActivity(intent, C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) == null) ? false : true;
        }
        this.f30053B0 = z10;
        if (z10) {
            searchAutoComplete.setPrivateImeOptions("nm");
        }
        m11315y(this.f30089u0);
    }

    public void setSubmitButtonEnabled(boolean z10) {
        this.f30091w0 = z10;
        m11315y(this.f30089u0);
    }

    public void setSuggestionsAdapter(AbstractC0992a abstractC0992a) {
        this.f30090v0 = abstractC0992a;
        this.f30063M.setAdapter(abstractC0992a);
    }

    /* JADX INFO: renamed from: t */
    public final void m11310t() {
        boolean zIsEmpty = TextUtils.isEmpty(this.f30063M.getText());
        int i10 = (!zIsEmpty || (this.f30088t0 && !this.f30056E0)) ? 0 : 8;
        ImageView imageView = this.f30069a0;
        imageView.setVisibility(i10);
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            drawable.setState(!zIsEmpty ? ViewGroup.ENABLED_STATE_SET : ViewGroup.EMPTY_STATE_SET);
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m11311u() {
        int[] iArr = this.f30063M.hasFocus() ? ViewGroup.FOCUSED_STATE_SET : ViewGroup.EMPTY_STATE_SET;
        Drawable background = this.f30065T.getBackground();
        if (background != null) {
            background.setState(iArr);
        }
        Drawable background2 = this.f30066U.getBackground();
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
    /* JADX INFO: renamed from: v */
    public final void m11312v() {
        CharSequence queryHint = getQueryHint();
        CharSequence charSequence = queryHint;
        if (queryHint == null) {
            charSequence = "";
        }
        boolean z10 = this.f30088t0;
        SearchAutoComplete searchAutoComplete = this.f30063M;
        CharSequence charSequence2 = charSequence;
        if (z10) {
            Drawable drawable = this.f30078j0;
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

    /* JADX INFO: renamed from: w */
    public final void m11313w() {
        this.f30066U.setVisibility(((this.f30091w0 || this.f30053B0) && !this.f30089u0 && (this.f30068W.getVisibility() == 0 || this.f30070b0.getVisibility() == 0)) ? 0 : 8);
    }

    /* JADX INFO: renamed from: x */
    public final void m11314x(boolean z10) {
        boolean z11 = this.f30091w0;
        this.f30068W.setVisibility((!z11 || !(z11 || this.f30053B0) || this.f30089u0 || !hasFocus() || (!z10 && this.f30053B0)) ? 8 : 0);
    }

    /* JADX INFO: renamed from: y */
    public final void m11315y(boolean z10) {
        this.f30089u0 = z10;
        int i10 = 8;
        int i11 = z10 ? 0 : 8;
        boolean zIsEmpty = TextUtils.isEmpty(this.f30063M.getText());
        this.f30067V.setVisibility(i11);
        m11314x(!zIsEmpty);
        this.f30064Q.setVisibility(z10 ? 8 : 0);
        ImageView imageView = this.f30077i0;
        imageView.setVisibility((imageView.getDrawable() == null || this.f30088t0) ? 8 : 0);
        m11310t();
        if (this.f30053B0 && !this.f30089u0 && zIsEmpty) {
            this.f30068W.setVisibility(8);
            i10 = 0;
        }
        this.f30070b0.setVisibility(i10);
        m11313w();
    }

    public SearchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.searchViewStyle);
    }

    public SearchView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f30073e0 = new Rect();
        this.f30074f0 = new Rect();
        this.f30075g0 = new int[2];
        this.f30076h0 = new int[2];
        this.f30060I0 = new RunnableC8630b();
        this.f30061J0 = new RunnableC8631c();
        this.f30062K0 = new WeakHashMap<>();
        ViewOnClickListenerC8634f viewOnClickListenerC8634f = new ViewOnClickListenerC8634f();
        ViewOnKeyListenerC8635g viewOnKeyListenerC8635g = new ViewOnKeyListenerC8635g();
        C8636h c8636h = new C8636h();
        C8637i c8637i = new C8637i();
        C8638j c8638j = new C8638j();
        C8629a c8629a = new C8629a();
        int[] iArr = C19253a.f61533v;
        C21695X c21695xM28380f = C21695X.m28380f(context, attributeSet, iArr, i10);
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        C24861E.i.m30959b(this, context, iArr, attributeSet, c21695xM28380f.f70481b, i10, 0);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        TypedArray typedArray = c21695xM28380f.f70481b;
        layoutInflaterFrom.inflate(typedArray.getResourceId(19, R.layout.abc_search_view), (ViewGroup) this, true);
        SearchAutoComplete searchAutoComplete = (SearchAutoComplete) findViewById(R.id.search_src_text);
        this.f30063M = searchAutoComplete;
        searchAutoComplete.setSearchView(this);
        this.f30064Q = findViewById(R.id.search_edit_frame);
        View viewFindViewById = findViewById(R.id.search_plate);
        this.f30065T = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.submit_area);
        this.f30066U = viewFindViewById2;
        ImageView imageView = (ImageView) findViewById(R.id.search_button);
        this.f30067V = imageView;
        ImageView imageView2 = (ImageView) findViewById(R.id.search_go_btn);
        this.f30068W = imageView2;
        ImageView imageView3 = (ImageView) findViewById(R.id.search_close_btn);
        this.f30069a0 = imageView3;
        ImageView imageView4 = (ImageView) findViewById(R.id.search_voice_btn);
        this.f30070b0 = imageView4;
        ImageView imageView5 = (ImageView) findViewById(R.id.search_mag_icon);
        this.f30077i0 = imageView5;
        viewFindViewById.setBackground(c21695xM28380f.m28382b(20));
        viewFindViewById2.setBackground(c21695xM28380f.m28382b(25));
        imageView.setImageDrawable(c21695xM28380f.m28382b(23));
        imageView2.setImageDrawable(c21695xM28380f.m28382b(15));
        imageView3.setImageDrawable(c21695xM28380f.m28382b(12));
        imageView4.setImageDrawable(c21695xM28380f.m28382b(28));
        imageView5.setImageDrawable(c21695xM28380f.m28382b(23));
        this.f30078j0 = c21695xM28380f.m28382b(22);
        C21701b0.m28391a(imageView, getResources().getString(R.string.abc_searchview_description_search));
        this.f30079k0 = typedArray.getResourceId(26, R.layout.abc_search_dropdown_item_icons_2line);
        this.f30080l0 = typedArray.getResourceId(13, 0);
        imageView.setOnClickListener(viewOnClickListenerC8634f);
        imageView3.setOnClickListener(viewOnClickListenerC8634f);
        imageView2.setOnClickListener(viewOnClickListenerC8634f);
        imageView4.setOnClickListener(viewOnClickListenerC8634f);
        searchAutoComplete.setOnClickListener(viewOnClickListenerC8634f);
        searchAutoComplete.addTextChangedListener(c8629a);
        searchAutoComplete.setOnEditorActionListener(c8636h);
        searchAutoComplete.setOnItemClickListener(c8637i);
        searchAutoComplete.setOnItemSelectedListener(c8638j);
        searchAutoComplete.setOnKeyListener(viewOnKeyListenerC8635g);
        searchAutoComplete.setOnFocusChangeListener(new ViewOnFocusChangeListenerC8632d());
        setIconifiedByDefault(typedArray.getBoolean(18, true));
        int dimensionPixelSize = typedArray.getDimensionPixelSize(2, -1);
        if (dimensionPixelSize != -1) {
            setMaxWidth(dimensionPixelSize);
        }
        this.f30083o0 = typedArray.getText(14);
        this.f30092x0 = typedArray.getText(21);
        int i11 = typedArray.getInt(6, -1);
        if (i11 != -1) {
            setImeOptions(i11);
        }
        int i12 = typedArray.getInt(5, -1);
        if (i12 != -1) {
            setInputType(i12);
        }
        setFocusable(typedArray.getBoolean(1, true));
        c21695xM28380f.m28385g();
        Intent intent = new Intent("android.speech.action.WEB_SEARCH");
        this.f30081m0 = intent;
        intent.addFlags(268435456);
        intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
        Intent intent2 = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        this.f30082n0 = intent2;
        intent2.addFlags(268435456);
        View viewFindViewById3 = findViewById(searchAutoComplete.getDropDownAnchor());
        this.f30071c0 = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC8633e());
        }
        m11315y(this.f30088t0);
        m11312v();
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.SearchView$a */
    /* JADX INFO: compiled from: MusicApp */
    public class C8629a implements TextWatcher {
        public C8629a() {
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            SearchView searchView = SearchView.this;
            Editable text = searchView.f30063M.getText();
            searchView.f30055D0 = text;
            boolean zIsEmpty = TextUtils.isEmpty(text);
            searchView.m11314x(!zIsEmpty);
            int i13 = 8;
            if (searchView.f30053B0 && !searchView.f30089u0 && zIsEmpty) {
                searchView.f30068W.setVisibility(8);
                i13 = 0;
            }
            searchView.f30070b0.setVisibility(i13);
            searchView.m11310t();
            searchView.m11313w();
            if (searchView.f30084p0 != null && !TextUtils.equals(charSequence, searchView.f30054C0)) {
                searchView.f30084p0.onQueryTextChange(charSequence.toString());
            }
            searchView.f30054C0 = charSequence.toString();
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.SearchView$j */
    /* JADX INFO: compiled from: MusicApp */
    public class C8638j implements AdapterView.OnItemSelectedListener {
        public C8638j() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public final void onItemSelected(AdapterView<?> adapterView, View view, int i10, long j10) {
            SearchView.this.m11306p(i10);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public final void onNothingSelected(AdapterView<?> adapterView) {
        }
    }

    public void setOnSuggestionListener(InterfaceC8642n interfaceC8642n) {
    }
}
