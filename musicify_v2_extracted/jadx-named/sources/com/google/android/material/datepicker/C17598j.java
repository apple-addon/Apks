package com.google.android.material.datepicker;

import android.R;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.recyclerview.widget.C9379A;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import p943x2.C24861E;
import p943x2.C24879a;
import p965y2.C25281j;

/* JADX INFO: renamed from: com.google.android.material.datepicker.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17598j<S> extends AbstractC17582A<S> {

    /* JADX INFO: renamed from: H */
    public View f56123H;

    /* JADX INFO: renamed from: b */
    public int f56124b;

    /* JADX INFO: renamed from: c */
    public InterfaceC17592d<S> f56125c;

    /* JADX INFO: renamed from: d */
    public C17589a f56126d;

    /* JADX INFO: renamed from: e */
    public AbstractC17594f f56127e;

    /* JADX INFO: renamed from: f */
    public C17610v f56128f;

    /* JADX INFO: renamed from: g */
    public d f56129g;

    /* JADX INFO: renamed from: h */
    public C17591c f56130h;

    /* JADX INFO: renamed from: j */
    public RecyclerView f56131j;

    /* JADX INFO: renamed from: k */
    public RecyclerView f56132k;

    /* JADX INFO: renamed from: l */
    public View f56133l;

    /* JADX INFO: renamed from: x */
    public View f56134x;

    /* JADX INFO: renamed from: y */
    public View f56135y;

    /* JADX INFO: renamed from: com.google.android.material.datepicker.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends C24879a {
        @Override // p943x2.C24879a
        /* JADX INFO: renamed from: d */
        public final void mo1513d(View view, C25281j c25281j) {
            this.f84688a.onInitializeAccessibilityNodeInfo(view, c25281j.f86683a);
            c25281j.m31343i(null);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.j$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b extends C17584C {

        /* JADX INFO: renamed from: h0 */
        public final /* synthetic */ int f56136h0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i10, int i11) {
            super(i10);
            this.f56136h0 = i11;
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        /* JADX INFO: renamed from: U0 */
        public final void mo13387U0(RecyclerView.C9425z c9425z, int[] iArr) {
            int i10 = this.f56136h0;
            C17598j c17598j = C17598j.this;
            if (i10 == 0) {
                iArr[0] = c17598j.f56132k.getWidth();
                iArr[1] = c17598j.f56132k.getWidth();
            } else {
                iArr[0] = c17598j.f56132k.getHeight();
                iArr[1] = c17598j.f56132k.getHeight();
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.j$c */
    /* JADX INFO: compiled from: MusicApp */
    public class c {
        public c() {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: com.google.android.material.datepicker.j$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d {
        private static final /* synthetic */ d[] $VALUES;
        public static final d DAY;
        public static final d YEAR;

        static {
            d dVar = new d("DAY", 0);
            DAY = dVar;
            d dVar2 = new d("YEAR", 1);
            YEAR = dVar2;
            $VALUES = new d[]{dVar, dVar2};
        }

        public d() {
            throw null;
        }

        public static d valueOf(String str) {
            return (d) Enum.valueOf(d.class, str);
        }

        public static d[] values() {
            return (d[]) $VALUES.clone();
        }
    }

    @Override // com.google.android.material.datepicker.AbstractC17582A
    /* JADX INFO: renamed from: d1 */
    public final void mo22357d1(C17606r.c cVar) {
        this.f56083a.add(cVar);
    }

    /* JADX INFO: renamed from: e1 */
    public final void m22377e1(C17610v c17610v) {
        C17613y c17613y = (C17613y) this.f56132k.getAdapter();
        int iM22389p = c17613y.f56206d.f56091a.m22389p(c17610v);
        int iM22389p2 = iM22389p - c17613y.f56206d.f56091a.m22389p(this.f56128f);
        boolean z10 = Math.abs(iM22389p2) > 3;
        boolean z11 = iM22389p2 > 0;
        this.f56128f = c17610v;
        if (z10 && z11) {
            this.f56132k.m13491q0(iM22389p - 3);
            this.f56132k.post(new RunnableC17597i(this, iM22389p));
        } else if (!z10) {
            this.f56132k.post(new RunnableC17597i(this, iM22389p));
        } else {
            this.f56132k.m13491q0(iM22389p + 3);
            this.f56132k.post(new RunnableC17597i(this, iM22389p));
        }
    }

    /* JADX INFO: renamed from: f1 */
    public final void m22378f1(d dVar) {
        this.f56129g = dVar;
        if (dVar == d.YEAR) {
            this.f56131j.getLayoutManager().mo13384H0(this.f56128f.f56191c - ((C17588G) this.f56131j.getAdapter()).f56087d.f56126d.f56091a.f56191c);
            this.f56135y.setVisibility(0);
            this.f56123H.setVisibility(8);
            this.f56133l.setVisibility(8);
            this.f56134x.setVisibility(8);
            return;
        }
        if (dVar == d.DAY) {
            this.f56135y.setVisibility(8);
            this.f56123H.setVisibility(0);
            this.f56133l.setVisibility(0);
            this.f56134x.setVisibility(0);
            m22377e1(this.f56128f);
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.f56124b = bundle.getInt("THEME_RES_ID_KEY");
        this.f56125c = (InterfaceC17592d) bundle.getParcelable("GRID_SELECTOR_KEY");
        this.f56126d = (C17589a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.f56127e = (AbstractC17594f) bundle.getParcelable("DAY_VIEW_DECORATOR_KEY");
        this.f56128f = (C17610v) bundle.getParcelable("CURRENT_MONTH_KEY");
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i10;
        int i11;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(getContext(), this.f56124b);
        this.f56130h = new C17591c(contextThemeWrapper);
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        C17610v c17610v = this.f56126d.f56091a;
        if (C17606r.m22380f1(contextThemeWrapper, R.attr.windowFullscreen)) {
            i10 = com.apple.android.music.R.layout.mtrl_calendar_vertical;
            i11 = 1;
        } else {
            i10 = com.apple.android.music.R.layout.mtrl_calendar_horizontal;
            i11 = 0;
        }
        View viewInflate = layoutInflaterCloneInContext.inflate(i10, viewGroup, false);
        Resources resources = requireContext().getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(com.apple.android.music.R.dimen.mtrl_calendar_navigation_bottom_padding) + resources.getDimensionPixelOffset(com.apple.android.music.R.dimen.mtrl_calendar_navigation_top_padding) + resources.getDimensionPixelSize(com.apple.android.music.R.dimen.mtrl_calendar_navigation_height);
        int dimensionPixelSize = resources.getDimensionPixelSize(com.apple.android.music.R.dimen.mtrl_calendar_days_of_week_height);
        int i12 = C17611w.f56196g;
        viewInflate.setMinimumHeight(dimensionPixelOffset + dimensionPixelSize + (resources.getDimensionPixelOffset(com.apple.android.music.R.dimen.mtrl_calendar_month_vertical_padding) * (i12 - 1)) + (resources.getDimensionPixelSize(com.apple.android.music.R.dimen.mtrl_calendar_day_height) * i12) + resources.getDimensionPixelOffset(com.apple.android.music.R.dimen.mtrl_calendar_bottom_padding));
        GridView gridView = (GridView) viewInflate.findViewById(com.apple.android.music.R.id.mtrl_calendar_days_of_week);
        C24861E.m30926k(gridView, new a());
        int i13 = this.f56126d.f56095e;
        gridView.setAdapter((ListAdapter) (i13 > 0 ? new C17595g(i13) : new C17595g()));
        gridView.setNumColumns(c17610v.f56192d);
        gridView.setEnabled(false);
        this.f56132k = (RecyclerView) viewInflate.findViewById(com.apple.android.music.R.id.mtrl_calendar_months);
        getContext();
        this.f56132k.setLayoutManager(new b(i11, i11));
        this.f56132k.setTag("MONTHS_VIEW_GROUP_TAG");
        C17613y c17613y = new C17613y(contextThemeWrapper, this.f56125c, this.f56126d, this.f56127e, new c());
        this.f56132k.setAdapter(c17613y);
        int integer = contextThemeWrapper.getResources().getInteger(com.apple.android.music.R.integer.mtrl_calendar_year_selector_span);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(com.apple.android.music.R.id.mtrl_calendar_year_selector_frame);
        this.f56131j = recyclerView;
        if (recyclerView != null) {
            recyclerView.setHasFixedSize(true);
            this.f56131j.setLayoutManager(new GridLayoutManager(integer, 1));
            this.f56131j.setAdapter(new C17588G(this));
            this.f56131j.m13472g(new C17600l(this));
        }
        if (viewInflate.findViewById(com.apple.android.music.R.id.month_navigation_fragment_toggle) != null) {
            MaterialButton materialButton = (MaterialButton) viewInflate.findViewById(com.apple.android.music.R.id.month_navigation_fragment_toggle);
            materialButton.setTag("SELECTOR_TOGGLE_TAG");
            C24861E.m30926k(materialButton, new C17601m(this));
            View viewFindViewById = viewInflate.findViewById(com.apple.android.music.R.id.month_navigation_previous);
            this.f56133l = viewFindViewById;
            viewFindViewById.setTag("NAVIGATION_PREV_TAG");
            View viewFindViewById2 = viewInflate.findViewById(com.apple.android.music.R.id.month_navigation_next);
            this.f56134x = viewFindViewById2;
            viewFindViewById2.setTag("NAVIGATION_NEXT_TAG");
            this.f56135y = viewInflate.findViewById(com.apple.android.music.R.id.mtrl_calendar_year_selector_frame);
            this.f56123H = viewInflate.findViewById(com.apple.android.music.R.id.mtrl_calendar_day_selector_frame);
            m22378f1(d.DAY);
            materialButton.setText(this.f56128f.m22388o());
            this.f56132k.m13478j(new C17602n(this, c17613y, materialButton));
            materialButton.setOnClickListener(new ViewOnClickListenerC17603o(this));
            this.f56134x.setOnClickListener(new ViewOnClickListenerC17604p(this, c17613y));
            this.f56133l.setOnClickListener(new ViewOnClickListenerC17596h(this, c17613y));
        }
        if (!C17606r.m22380f1(contextThemeWrapper, R.attr.windowFullscreen)) {
            new C9379A().mo13319b(this.f56132k);
        }
        this.f56132k.m13491q0(c17613y.f56206d.f56091a.m22389p(this.f56128f));
        C24861E.m30926k(this.f56132k, new C17599k());
        return viewInflate;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.f56124b);
        bundle.putParcelable("GRID_SELECTOR_KEY", this.f56125c);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f56126d);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", this.f56127e);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.f56128f);
    }
}
