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
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import p468x2.C6757a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j<S> extends A<S> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public View f54668H;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f54669b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public InterfaceC4846d<S> f54670c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C4843a f54671d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public AbstractC4848f f54672e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public v f54673f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public d f54674g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C4845c f54675h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public RecyclerView f54676j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public RecyclerView f54677k;
    public View l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public View f54678x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public View f54679y;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends C6757a {
        @Override // p468x2.C6757a
        public final void d(View view, p488y2.j jVar) {
            this.f82839a.onInitializeAccessibilityNodeInfo(view, jVar.f84798a);
            jVar.i(null);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b extends C {

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        public final /* synthetic */ int f54680h0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i10, int i11) {
            super(i10);
            this.f54680h0 = i11;
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        public final void U0(RecyclerView.z zVar, int[] iArr) {
            int i10 = this.f54680h0;
            j jVar = j.this;
            if (i10 == 0) {
                iArr[0] = jVar.f54677k.getWidth();
                iArr[1] = jVar.f54677k.getWidth();
            } else {
                iArr[0] = jVar.f54677k.getHeight();
                iArr[1] = jVar.f54677k.getHeight();
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c {
        public c() {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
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

    @Override // com.google.android.material.datepicker.A
    public final void d1(r.c cVar) {
        this.f54628a.add(cVar);
    }

    public final void e1(v vVar) {
        y yVar = (y) this.f54677k.getAdapter();
        int iP = yVar.f54749d.f54636a.p(vVar);
        int iP2 = iP - yVar.f54749d.f54636a.p(this.f54673f);
        boolean z10 = Math.abs(iP2) > 3;
        boolean z11 = iP2 > 0;
        this.f54673f = vVar;
        if (z10 && z11) {
            this.f54677k.q0(iP - 3);
            this.f54677k.post(new i(this, iP));
        } else if (!z10) {
            this.f54677k.post(new i(this, iP));
        } else {
            this.f54677k.q0(iP + 3);
            this.f54677k.post(new i(this, iP));
        }
    }

    public final void f1(d dVar) {
        this.f54674g = dVar;
        if (dVar == d.YEAR) {
            this.f54676j.getLayoutManager().H0(this.f54673f.f54734c - ((G) this.f54676j.getAdapter()).f54632d.f54671d.f54636a.f54734c);
            this.f54679y.setVisibility(0);
            this.f54668H.setVisibility(8);
            this.l.setVisibility(8);
            this.f54678x.setVisibility(8);
            return;
        }
        if (dVar == d.DAY) {
            this.f54679y.setVisibility(8);
            this.f54668H.setVisibility(0);
            this.l.setVisibility(0);
            this.f54678x.setVisibility(0);
            e1(this.f54673f);
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.f54669b = bundle.getInt("THEME_RES_ID_KEY");
        this.f54670c = (InterfaceC4846d) bundle.getParcelable("GRID_SELECTOR_KEY");
        this.f54671d = (C4843a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.f54672e = (AbstractC4848f) bundle.getParcelable("DAY_VIEW_DECORATOR_KEY");
        this.f54673f = (v) bundle.getParcelable("CURRENT_MONTH_KEY");
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i10;
        int i11;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(getContext(), this.f54669b);
        this.f54675h = new C4845c(contextThemeWrapper);
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        v vVar = this.f54671d.f54636a;
        if (r.f1(contextThemeWrapper, R.attr.windowFullscreen)) {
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
        int i12 = w.f54739g;
        viewInflate.setMinimumHeight(dimensionPixelOffset + dimensionPixelSize + (resources.getDimensionPixelOffset(com.apple.android.music.R.dimen.mtrl_calendar_month_vertical_padding) * (i12 - 1)) + (resources.getDimensionPixelSize(com.apple.android.music.R.dimen.mtrl_calendar_day_height) * i12) + resources.getDimensionPixelOffset(com.apple.android.music.R.dimen.mtrl_calendar_bottom_padding));
        GridView gridView = (GridView) viewInflate.findViewById(com.apple.android.music.R.id.mtrl_calendar_days_of_week);
        p468x2.E.k(gridView, new a());
        int i13 = this.f54671d.f54640e;
        gridView.setAdapter((ListAdapter) (i13 > 0 ? new C4849g(i13) : new C4849g()));
        gridView.setNumColumns(vVar.f54735d);
        gridView.setEnabled(false);
        this.f54677k = (RecyclerView) viewInflate.findViewById(com.apple.android.music.R.id.mtrl_calendar_months);
        getContext();
        this.f54677k.setLayoutManager(new b(i11, i11));
        this.f54677k.setTag("MONTHS_VIEW_GROUP_TAG");
        y yVar = new y(contextThemeWrapper, this.f54670c, this.f54671d, this.f54672e, new c());
        this.f54677k.setAdapter(yVar);
        int integer = contextThemeWrapper.getResources().getInteger(com.apple.android.music.R.integer.mtrl_calendar_year_selector_span);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(com.apple.android.music.R.id.mtrl_calendar_year_selector_frame);
        this.f54676j = recyclerView;
        if (recyclerView != null) {
            recyclerView.setHasFixedSize(true);
            this.f54676j.setLayoutManager(new GridLayoutManager(integer, 1));
            this.f54676j.setAdapter(new G(this));
            this.f54676j.g(new l(this));
        }
        if (viewInflate.findViewById(com.apple.android.music.R.id.month_navigation_fragment_toggle) != null) {
            MaterialButton materialButton = (MaterialButton) viewInflate.findViewById(com.apple.android.music.R.id.month_navigation_fragment_toggle);
            materialButton.setTag("SELECTOR_TOGGLE_TAG");
            p468x2.E.k(materialButton, new m(this));
            View viewFindViewById = viewInflate.findViewById(com.apple.android.music.R.id.month_navigation_previous);
            this.l = viewFindViewById;
            viewFindViewById.setTag("NAVIGATION_PREV_TAG");
            View viewFindViewById2 = viewInflate.findViewById(com.apple.android.music.R.id.month_navigation_next);
            this.f54678x = viewFindViewById2;
            viewFindViewById2.setTag("NAVIGATION_NEXT_TAG");
            this.f54679y = viewInflate.findViewById(com.apple.android.music.R.id.mtrl_calendar_year_selector_frame);
            this.f54668H = viewInflate.findViewById(com.apple.android.music.R.id.mtrl_calendar_day_selector_frame);
            f1(d.DAY);
            materialButton.setText(this.f54673f.o());
            this.f54677k.j(new n(this, yVar, materialButton));
            materialButton.setOnClickListener(new o(this));
            this.f54678x.setOnClickListener(new p(this, yVar));
            this.l.setOnClickListener(new h(this, yVar));
        }
        if (!r.f1(contextThemeWrapper, R.attr.windowFullscreen)) {
            new androidx.recyclerview.widget.A().b(this.f54677k);
        }
        this.f54677k.q0(yVar.f54749d.f54636a.p(this.f54673f));
        p468x2.E.k(this.f54677k, new k());
        return viewInflate;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.f54669b);
        bundle.putParcelable("GRID_SELECTOR_KEY", this.f54670c);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f54671d);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", this.f54672e);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.f54673f);
    }
}
