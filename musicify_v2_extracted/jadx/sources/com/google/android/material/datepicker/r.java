package com.google.android.material.datepicker;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsetsController;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.C2853a;
import androidx.fragment.app.DialogFragment;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.ViewOnClickListenerC3268b0;
import com.google.android.material.internal.CheckableImageButton;
import java.util.Calendar;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import p468x2.C6777v;
import p468x2.Q;
import p468x2.T;
import p468x2.W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class r<S> extends DialogFragment {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public int f54693H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public int f54694L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public CharSequence f54695M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public int f54696Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public CharSequence f54697T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public int f54698U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public CharSequence f54699V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public int f54700W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public CharSequence f54701X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public TextView f54702Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public TextView f54703Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public CheckableImageButton f54705a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public Bf.g f54707b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public Button f54709c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public boolean f54711d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f54712e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public CharSequence f54713e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public InterfaceC4846d<S> f54714f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public CharSequence f54715f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public A<S> f54716g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C4843a f54717h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public AbstractC4848f f54718j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public j<S> f54719k;
    public int l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public CharSequence f54720x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f54721y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashSet<t<? super S>> f54704a = new LinkedHashSet<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashSet<View.OnClickListener> f54706b = new LinkedHashSet<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashSet<DialogInterface.OnCancelListener> f54708c = new LinkedHashSet<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashSet<DialogInterface.OnDismissListener> f54710d = new LinkedHashSet<>();

    /* JADX INFO: compiled from: MusicApp */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            r rVar = r.this;
            for (t<? super S> tVar : rVar.f54704a) {
                rVar.d1().X();
                tVar.a();
            }
            rVar.dismiss();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            r rVar = r.this;
            Iterator<View.OnClickListener> it = rVar.f54706b.iterator();
            while (it.hasNext()) {
                it.next().onClick(view);
            }
            rVar.dismiss();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c extends z<S> {
        public c() {
        }

        @Override // com.google.android.material.datepicker.z
        public final void a(S s10) {
            r rVar = r.this;
            InterfaceC4846d<S> interfaceC4846dD1 = rVar.d1();
            rVar.getContext();
            String strO = interfaceC4846dD1.O();
            TextView textView = rVar.f54703Z;
            InterfaceC4846d<S> interfaceC4846dD2 = rVar.d1();
            rVar.requireContext();
            textView.setContentDescription(interfaceC4846dD2.J());
            rVar.f54703Z.setText(strO);
            rVar.f54709c0.setEnabled(rVar.d1().U());
        }
    }

    public static int e1(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_content_padding);
        Calendar calendarD = E.d();
        calendarD.set(5, 1);
        Calendar calendarC = E.c(calendarD);
        calendarC.get(2);
        calendarC.get(1);
        int maximum = calendarC.getMaximum(7);
        calendarC.getActualMaximum(5);
        calendarC.getTimeInMillis();
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.mtrl_calendar_day_width) * maximum;
        return ((maximum - 1) * resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_month_horizontal_padding)) + dimensionPixelSize + (dimensionPixelOffset * 2);
    }

    public static boolean f1(Context context, int i10) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(p480xf.b.c(R.attr.materialCalendarStyle, context, j.class.getCanonicalName()).data, new int[]{i10});
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        return z10;
    }

    public final InterfaceC4846d<S> d1() {
        if (this.f54714f == null) {
            this.f54714f = (InterfaceC4846d) getArguments().getParcelable("DATE_SELECTOR_KEY");
        }
        return this.f54714f;
    }

    public final void g1() {
        requireContext();
        int iF = this.f54712e;
        if (iF == 0) {
            iF = d1().F();
        }
        InterfaceC4846d<S> interfaceC4846dD1 = d1();
        C4843a c4843a = this.f54717h;
        AbstractC4848f abstractC4848f = this.f54718j;
        u jVar = new j<>();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", iF);
        bundle.putParcelable("GRID_SELECTOR_KEY", interfaceC4846dD1);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", c4843a);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", abstractC4848f);
        bundle.putParcelable("CURRENT_MONTH_KEY", c4843a.f54639d);
        jVar.setArguments(bundle);
        this.f54719k = jVar;
        if (this.f54693H == 1) {
            InterfaceC4846d<S> interfaceC4846dD2 = d1();
            C4843a c4843a2 = this.f54717h;
            u uVar = new u();
            Bundle bundle2 = new Bundle();
            bundle2.putInt("THEME_RES_ID_KEY", iF);
            bundle2.putParcelable("DATE_SELECTOR_KEY", interfaceC4846dD2);
            bundle2.putParcelable("CALENDAR_CONSTRAINTS_KEY", c4843a2);
            uVar.setArguments(bundle2);
            jVar = uVar;
        }
        this.f54716g = jVar;
        this.f54702Y.setText((this.f54693H == 1 && getResources().getConfiguration().orientation == 2) ? this.f54715f0 : this.f54713e0);
        InterfaceC4846d<S> interfaceC4846dD3 = d1();
        getContext();
        String strO = interfaceC4846dD3.O();
        TextView textView = this.f54703Z;
        InterfaceC4846d<S> interfaceC4846dD4 = d1();
        requireContext();
        textView.setContentDescription(interfaceC4846dD4.J());
        this.f54703Z.setText(strO);
        androidx.fragment.app.G childFragmentManager = getChildFragmentManager();
        childFragmentManager.getClass();
        C2853a c2853a = new C2853a(childFragmentManager);
        c2853a.e(R.id.mtrl_calendar_frame, this.f54716g, null);
        c2853a.i();
        this.f54716g.d1(new c());
    }

    public final void h1(CheckableImageButton checkableImageButton) {
        this.f54705a0.setContentDescription(this.f54693H == 1 ? checkableImageButton.getContext().getString(R.string.mtrl_picker_toggle_to_calendar_input_mode) : checkableImageButton.getContext().getString(R.string.mtrl_picker_toggle_to_text_input_mode));
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnCancelListener> it = this.f54708c.iterator();
        while (it.hasNext()) {
            it.next().onCancel(dialogInterface);
        }
        super.onCancel(dialogInterface);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.f54712e = bundle.getInt("OVERRIDE_THEME_RES_ID");
        this.f54714f = (InterfaceC4846d) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.f54717h = (C4843a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.f54718j = (AbstractC4848f) bundle.getParcelable("DAY_VIEW_DECORATOR_KEY");
        this.l = bundle.getInt("TITLE_TEXT_RES_ID_KEY");
        this.f54720x = bundle.getCharSequence("TITLE_TEXT_KEY");
        this.f54693H = bundle.getInt("INPUT_MODE_KEY");
        this.f54694L = bundle.getInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY");
        this.f54695M = bundle.getCharSequence("POSITIVE_BUTTON_TEXT_KEY");
        this.f54696Q = bundle.getInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY");
        this.f54697T = bundle.getCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY");
        this.f54698U = bundle.getInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY");
        this.f54699V = bundle.getCharSequence("NEGATIVE_BUTTON_TEXT_KEY");
        this.f54700W = bundle.getInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY");
        this.f54701X = bundle.getCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY");
        CharSequence text = this.f54720x;
        if (text == null) {
            text = requireContext().getResources().getText(this.l);
        }
        this.f54713e0 = text;
        if (text != null) {
            CharSequence[] charSequenceArrSplit = TextUtils.split(String.valueOf(text), "\n");
            if (charSequenceArrSplit.length > 1) {
                text = charSequenceArrSplit[0];
            }
        } else {
            text = null;
        }
        this.f54715f0 = text;
    }

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        Context contextRequireContext = requireContext();
        requireContext();
        int iF = this.f54712e;
        if (iF == 0) {
            iF = d1().F();
        }
        Dialog dialog = new Dialog(contextRequireContext, iF);
        Context context = dialog.getContext();
        this.f54721y = f1(context, android.R.attr.windowFullscreen);
        this.f54707b0 = new Bf.g(context, null, R.attr.materialCalendarStyle, R.style.Widget_MaterialComponents_MaterialCalendar);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, We.a.f25005A, R.attr.materialCalendarStyle, R.style.Widget_MaterialComponents_MaterialCalendar);
        int color = typedArrayObtainStyledAttributes.getColor(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.f54707b0.k(context);
        this.f54707b0.m(ColorStateList.valueOf(color));
        Bf.g gVar = this.f54707b0;
        View decorView = dialog.getWindow().getDecorView();
        WeakHashMap<View, Q> weakHashMap = p468x2.E.f82782a;
        gVar.l(x2.E.d.d(decorView));
        return dialog;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(this.f54721y ? R.layout.mtrl_picker_fullscreen : R.layout.mtrl_picker_dialog, viewGroup);
        Context context = viewInflate.getContext();
        if (this.f54721y) {
            viewInflate.findViewById(R.id.mtrl_calendar_frame).setLayoutParams(new LinearLayout.LayoutParams(e1(context), -2));
        } else {
            viewInflate.findViewById(R.id.mtrl_calendar_main_pane).setLayoutParams(new LinearLayout.LayoutParams(e1(context), -1));
        }
        TextView textView = (TextView) viewInflate.findViewById(R.id.mtrl_picker_header_selection_text);
        this.f54703Z = textView;
        WeakHashMap<View, Q> weakHashMap = p468x2.E.f82782a;
        textView.setAccessibilityLiveRegion(1);
        this.f54705a0 = (CheckableImageButton) viewInflate.findViewById(R.id.mtrl_picker_header_toggle);
        this.f54702Y = (TextView) viewInflate.findViewById(R.id.mtrl_picker_title_text);
        this.f54705a0.setTag("TOGGLE_BUTTON_TAG");
        CheckableImageButton checkableImageButton = this.f54705a0;
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{android.R.attr.state_checked}, Bj.a.f(context, R.drawable.material_ic_calendar_black_24dp));
        stateListDrawable.addState(new int[0], Bj.a.f(context, R.drawable.material_ic_edit_black_24dp));
        checkableImageButton.setImageDrawable(stateListDrawable);
        this.f54705a0.setChecked(this.f54693H != 0);
        p468x2.E.k(this.f54705a0, null);
        h1(this.f54705a0);
        this.f54705a0.setOnClickListener(new ViewOnClickListenerC3268b0(this, 1));
        this.f54709c0 = (Button) viewInflate.findViewById(R.id.confirm_button);
        if (d1().U()) {
            this.f54709c0.setEnabled(true);
        } else {
            this.f54709c0.setEnabled(false);
        }
        this.f54709c0.setTag("CONFIRM_BUTTON_TAG");
        CharSequence charSequence = this.f54695M;
        if (charSequence != null) {
            this.f54709c0.setText(charSequence);
        } else {
            int i10 = this.f54694L;
            if (i10 != 0) {
                this.f54709c0.setText(i10);
            }
        }
        CharSequence charSequence2 = this.f54697T;
        if (charSequence2 != null) {
            this.f54709c0.setContentDescription(charSequence2);
        } else if (this.f54696Q != 0) {
            this.f54709c0.setContentDescription(getContext().getResources().getText(this.f54696Q));
        }
        this.f54709c0.setOnClickListener(new a());
        Button button = (Button) viewInflate.findViewById(R.id.cancel_button);
        button.setTag("CANCEL_BUTTON_TAG");
        CharSequence charSequence3 = this.f54699V;
        if (charSequence3 != null) {
            button.setText(charSequence3);
        } else {
            int i11 = this.f54698U;
            if (i11 != 0) {
                button.setText(i11);
            }
        }
        CharSequence charSequence4 = this.f54701X;
        if (charSequence4 != null) {
            button.setContentDescription(charSequence4);
        } else if (this.f54700W != 0) {
            button.setContentDescription(getContext().getResources().getText(this.f54700W));
        }
        button.setOnClickListener(new b());
        return viewInflate;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnDismissListener> it = this.f54710d.iterator();
        while (it.hasNext()) {
            it.next().onDismiss(dialogInterface);
        }
        ViewGroup viewGroup = (ViewGroup) getView();
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        super.onDismiss(dialogInterface);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("OVERRIDE_THEME_RES_ID", this.f54712e);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.f54714f);
        C4843a c4843a = this.f54717h;
        C4843a.b bVar = new C4843a.b();
        int i10 = C4843a.b.f54643c;
        int i11 = C4843a.b.f54643c;
        bVar.f54645b = new C4847e(Long.MIN_VALUE);
        long j10 = c4843a.f54636a.f54737f;
        long j11 = c4843a.f54637b.f54737f;
        bVar.f54644a = Long.valueOf(c4843a.f54639d.f54737f);
        C4843a.c cVar = c4843a.f54638c;
        bVar.f54645b = cVar;
        j<S> jVar = this.f54719k;
        v vVar = jVar == null ? null : jVar.f54673f;
        if (vVar != null) {
            bVar.f54644a = Long.valueOf(vVar.f54737f);
        }
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable("DEEP_COPY_VALIDATOR_KEY", cVar);
        v vVarN = v.n(j10);
        v vVarN2 = v.n(j11);
        C4843a.c cVar2 = (C4843a.c) bundle2.getParcelable("DEEP_COPY_VALIDATOR_KEY");
        Long l = bVar.f54644a;
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", new C4843a(vVarN, vVarN2, cVar2, l != null ? v.n(l.longValue()) : null, c4843a.f54640e));
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", this.f54718j);
        bundle.putInt("TITLE_TEXT_RES_ID_KEY", this.l);
        bundle.putCharSequence("TITLE_TEXT_KEY", this.f54720x);
        bundle.putInt("INPUT_MODE_KEY", this.f54693H);
        bundle.putInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY", this.f54694L);
        bundle.putCharSequence("POSITIVE_BUTTON_TEXT_KEY", this.f54695M);
        bundle.putInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", this.f54696Q);
        bundle.putCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY", this.f54697T);
        bundle.putInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY", this.f54698U);
        bundle.putCharSequence("NEGATIVE_BUTTON_TEXT_KEY", this.f54699V);
        bundle.putInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", this.f54700W);
        bundle.putCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY", this.f54701X);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStart() {
        super.onStart();
        Window window = requireDialog().getWindow();
        if (this.f54721y) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(this.f54707b0);
            if (!this.f54711d0) {
                View viewFindViewById = requireView().findViewById(R.id.fullscreen_header);
                ColorStateList colorStateListA = p284nf.a.a(viewFindViewById.getBackground());
                Integer numValueOf = colorStateListA != null ? Integer.valueOf(colorStateListA.getDefaultColor()) : null;
                boolean z10 = numValueOf == null || numValueOf.intValue() == 0;
                int iF = F2.a.f(window.getContext(), android.R.attr.colorBackground, -16777216);
                if (z10) {
                    numValueOf = Integer.valueOf(iF);
                }
                T.a(window, false);
                window.getContext();
                window.getContext();
                window.setStatusBarColor(0);
                window.setNavigationBarColor(0);
                boolean z11 = F2.a.i(0) || F2.a.i(numValueOf.intValue());
                C6777v c6777v = new C6777v(window.getDecorView());
                W.a cVar = Build.VERSION.SDK_INT >= 35 ? new W.c(window, c6777v) : new W.a(window, c6777v);
                Window window2 = cVar.f82837c;
                WindowInsetsController windowInsetsController = cVar.f82835a;
                if (z11) {
                    if (window2 != null) {
                        cVar.d(com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ);
                    }
                    windowInsetsController.setSystemBarsAppearance(8, 8);
                } else {
                    if (window2 != null) {
                        cVar.e(com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ);
                    }
                    windowInsetsController.setSystemBarsAppearance(0, 8);
                }
                boolean z12 = F2.a.i(0) || F2.a.i(iF);
                C6777v c6777v2 = new C6777v(window.getDecorView());
                W.a cVar2 = Build.VERSION.SDK_INT >= 35 ? new W.c(window, c6777v2) : new W.a(window, c6777v2);
                Window window3 = cVar2.f82837c;
                WindowInsetsController windowInsetsController2 = cVar2.f82835a;
                if (z12) {
                    if (window3 != null) {
                        cVar2.d(16);
                    }
                    windowInsetsController2.setSystemBarsAppearance(16, 16);
                } else {
                    if (window3 != null) {
                        cVar2.e(16);
                    }
                    windowInsetsController2.setSystemBarsAppearance(0, 16);
                }
                s sVar = new s(viewFindViewById, viewFindViewById.getLayoutParams().height, viewFindViewById.getPaddingTop());
                WeakHashMap<View, Q> weakHashMap = p468x2.E.f82782a;
                x2.E.d.m(viewFindViewById, sVar);
                this.f54711d0 = true;
            }
        } else {
            window.setLayout(-2, -2);
            int dimensionPixelOffset = getResources().getDimensionPixelOffset(R.dimen.mtrl_calendar_dialog_background_inset);
            Rect rect = new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            window.setBackgroundDrawable(new InsetDrawable((Drawable) this.f54707b0, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset));
            window.getDecorView().setOnTouchListener(new p266mf.a(requireDialog(), rect));
        }
        g1();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStop() {
        this.f54716g.f54628a.clear();
        super.onStop();
    }
}
