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
import androidx.fragment.app.AbstractC8989G;
import androidx.fragment.app.C9008a;
import androidx.fragment.app.DialogFragment;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.ViewOnClickListenerC10960b0;
import com.google.android.exoplayer2.C16311C;
import com.google.android.material.internal.CheckableImageButton;
import java.util.Calendar;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import nf.C20870a;
import p037Bf.C0385g;
import p041Bj.C0433a;
import p111F2.C1236a;
import p472We.C7477a;
import p767mf.ViewOnTouchListenerC20655a;
import p943x2.C24861E;
import p943x2.C24873Q;
import p943x2.C24875T;
import p943x2.C24878W;
import p943x2.C24900v;
import p956xf.C25115b;

/* JADX INFO: renamed from: com.google.android.material.datepicker.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17606r<S> extends DialogFragment {

    /* JADX INFO: renamed from: H */
    public int f56149H;

    /* JADX INFO: renamed from: L */
    public int f56150L;

    /* JADX INFO: renamed from: M */
    public CharSequence f56151M;

    /* JADX INFO: renamed from: Q */
    public int f56152Q;

    /* JADX INFO: renamed from: T */
    public CharSequence f56153T;

    /* JADX INFO: renamed from: U */
    public int f56154U;

    /* JADX INFO: renamed from: V */
    public CharSequence f56155V;

    /* JADX INFO: renamed from: W */
    public int f56156W;

    /* JADX INFO: renamed from: X */
    public CharSequence f56157X;

    /* JADX INFO: renamed from: Y */
    public TextView f56158Y;

    /* JADX INFO: renamed from: Z */
    public TextView f56159Z;

    /* JADX INFO: renamed from: a0 */
    public CheckableImageButton f56161a0;

    /* JADX INFO: renamed from: b0 */
    public C0385g f56163b0;

    /* JADX INFO: renamed from: c0 */
    public Button f56165c0;

    /* JADX INFO: renamed from: d0 */
    public boolean f56167d0;

    /* JADX INFO: renamed from: e */
    public int f56168e;

    /* JADX INFO: renamed from: e0 */
    public CharSequence f56169e0;

    /* JADX INFO: renamed from: f */
    public InterfaceC17592d<S> f56170f;

    /* JADX INFO: renamed from: f0 */
    public CharSequence f56171f0;

    /* JADX INFO: renamed from: g */
    public AbstractC17582A<S> f56172g;

    /* JADX INFO: renamed from: h */
    public C17589a f56173h;

    /* JADX INFO: renamed from: j */
    public AbstractC17594f f56174j;

    /* JADX INFO: renamed from: k */
    public C17598j<S> f56175k;

    /* JADX INFO: renamed from: l */
    public int f56176l;

    /* JADX INFO: renamed from: x */
    public CharSequence f56177x;

    /* JADX INFO: renamed from: y */
    public boolean f56178y;

    /* JADX INFO: renamed from: a */
    public final LinkedHashSet<InterfaceC17608t<? super S>> f56160a = new LinkedHashSet<>();

    /* JADX INFO: renamed from: b */
    public final LinkedHashSet<View.OnClickListener> f56162b = new LinkedHashSet<>();

    /* JADX INFO: renamed from: c */
    public final LinkedHashSet<DialogInterface.OnCancelListener> f56164c = new LinkedHashSet<>();

    /* JADX INFO: renamed from: d */
    public final LinkedHashSet<DialogInterface.OnDismissListener> f56166d = new LinkedHashSet<>();

    /* JADX INFO: renamed from: com.google.android.material.datepicker.r$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            C17606r c17606r = C17606r.this;
            for (InterfaceC17608t<? super S> interfaceC17608t : c17606r.f56160a) {
                c17606r.m22381d1().m22375X();
                interfaceC17608t.m22385a();
            }
            c17606r.dismiss();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.r$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            C17606r c17606r = C17606r.this;
            Iterator<View.OnClickListener> it = c17606r.f56162b.iterator();
            while (it.hasNext()) {
                it.next().onClick(view);
            }
            c17606r.dismiss();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.r$c */
    /* JADX INFO: compiled from: MusicApp */
    public class c extends AbstractC17614z<S> {
        public c() {
        }

        @Override // com.google.android.material.datepicker.AbstractC17614z
        /* JADX INFO: renamed from: a */
        public final void mo22384a(S s10) {
            C17606r c17606r = C17606r.this;
            InterfaceC17592d<S> interfaceC17592dM22381d1 = c17606r.m22381d1();
            c17606r.getContext();
            String strM22371O = interfaceC17592dM22381d1.m22371O();
            TextView textView = c17606r.f56159Z;
            InterfaceC17592d<S> interfaceC17592dM22381d2 = c17606r.m22381d1();
            c17606r.requireContext();
            textView.setContentDescription(interfaceC17592dM22381d2.m22369J());
            c17606r.f56159Z.setText(strM22371O);
            c17606r.f56165c0.setEnabled(c17606r.m22381d1().m22373U());
        }
    }

    /* JADX INFO: renamed from: e1 */
    public static int m22379e1(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_content_padding);
        Calendar calendarM22361d = C17586E.m22361d();
        calendarM22361d.set(5, 1);
        Calendar calendarM22360c = C17586E.m22360c(calendarM22361d);
        calendarM22360c.get(2);
        calendarM22360c.get(1);
        int maximum = calendarM22360c.getMaximum(7);
        calendarM22360c.getActualMaximum(5);
        calendarM22360c.getTimeInMillis();
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.mtrl_calendar_day_width) * maximum;
        return ((maximum - 1) * resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_month_horizontal_padding)) + dimensionPixelSize + (dimensionPixelOffset * 2);
    }

    /* JADX INFO: renamed from: f1 */
    public static boolean m22380f1(Context context, int i10) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(C25115b.m31231c(R.attr.materialCalendarStyle, context, C17598j.class.getCanonicalName()).data, new int[]{i10});
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        return z10;
    }

    /* JADX INFO: renamed from: d1 */
    public final InterfaceC17592d<S> m22381d1() {
        if (this.f56170f == null) {
            this.f56170f = (InterfaceC17592d) getArguments().getParcelable("DATE_SELECTOR_KEY");
        }
        return this.f56170f;
    }

    /* JADX INFO: renamed from: g1 */
    public final void m22382g1() {
        requireContext();
        int iM22368F = this.f56168e;
        if (iM22368F == 0) {
            iM22368F = m22381d1().m22368F();
        }
        InterfaceC17592d<S> interfaceC17592dM22381d1 = m22381d1();
        C17589a c17589a = this.f56173h;
        AbstractC17594f abstractC17594f = this.f56174j;
        C17609u c17598j = new C17598j<>();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", iM22368F);
        bundle.putParcelable("GRID_SELECTOR_KEY", interfaceC17592dM22381d1);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", c17589a);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", abstractC17594f);
        bundle.putParcelable("CURRENT_MONTH_KEY", c17589a.f56094d);
        c17598j.setArguments(bundle);
        this.f56175k = c17598j;
        if (this.f56149H == 1) {
            InterfaceC17592d<S> interfaceC17592dM22381d2 = m22381d1();
            C17589a c17589a2 = this.f56173h;
            C17609u c17609u = new C17609u();
            Bundle bundle2 = new Bundle();
            bundle2.putInt("THEME_RES_ID_KEY", iM22368F);
            bundle2.putParcelable("DATE_SELECTOR_KEY", interfaceC17592dM22381d2);
            bundle2.putParcelable("CALENDAR_CONSTRAINTS_KEY", c17589a2);
            c17609u.setArguments(bundle2);
            c17598j = c17609u;
        }
        this.f56172g = c17598j;
        this.f56158Y.setText((this.f56149H == 1 && getResources().getConfiguration().orientation == 2) ? this.f56171f0 : this.f56169e0);
        InterfaceC17592d<S> interfaceC17592dM22381d3 = m22381d1();
        getContext();
        String strM22371O = interfaceC17592dM22381d3.m22371O();
        TextView textView = this.f56159Z;
        InterfaceC17592d<S> interfaceC17592dM22381d4 = m22381d1();
        requireContext();
        textView.setContentDescription(interfaceC17592dM22381d4.m22369J());
        this.f56159Z.setText(strM22371O);
        AbstractC8989G childFragmentManager = getChildFragmentManager();
        childFragmentManager.getClass();
        C9008a c9008a = new C9008a(childFragmentManager);
        c9008a.m12269e(R.id.mtrl_calendar_frame, this.f56172g, null);
        c9008a.m12298i();
        this.f56172g.mo22357d1(new c());
    }

    /* JADX INFO: renamed from: h1 */
    public final void m22383h1(CheckableImageButton checkableImageButton) {
        this.f56161a0.setContentDescription(this.f56149H == 1 ? checkableImageButton.getContext().getString(R.string.mtrl_picker_toggle_to_calendar_input_mode) : checkableImageButton.getContext().getString(R.string.mtrl_picker_toggle_to_text_input_mode));
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnCancelListener> it = this.f56164c.iterator();
        while (it.hasNext()) {
            it.next().onCancel(dialogInterface);
        }
        super.onCancel(dialogInterface);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.f56168e = bundle.getInt("OVERRIDE_THEME_RES_ID");
        this.f56170f = (InterfaceC17592d) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.f56173h = (C17589a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.f56174j = (AbstractC17594f) bundle.getParcelable("DAY_VIEW_DECORATOR_KEY");
        this.f56176l = bundle.getInt("TITLE_TEXT_RES_ID_KEY");
        this.f56177x = bundle.getCharSequence("TITLE_TEXT_KEY");
        this.f56149H = bundle.getInt("INPUT_MODE_KEY");
        this.f56150L = bundle.getInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY");
        this.f56151M = bundle.getCharSequence("POSITIVE_BUTTON_TEXT_KEY");
        this.f56152Q = bundle.getInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY");
        this.f56153T = bundle.getCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY");
        this.f56154U = bundle.getInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY");
        this.f56155V = bundle.getCharSequence("NEGATIVE_BUTTON_TEXT_KEY");
        this.f56156W = bundle.getInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY");
        this.f56157X = bundle.getCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY");
        CharSequence text = this.f56177x;
        if (text == null) {
            text = requireContext().getResources().getText(this.f56176l);
        }
        this.f56169e0 = text;
        if (text != null) {
            CharSequence[] charSequenceArrSplit = TextUtils.split(String.valueOf(text), "\n");
            if (charSequenceArrSplit.length > 1) {
                text = charSequenceArrSplit[0];
            }
        } else {
            text = null;
        }
        this.f56171f0 = text;
    }

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        Context contextRequireContext = requireContext();
        requireContext();
        int iM22368F = this.f56168e;
        if (iM22368F == 0) {
            iM22368F = m22381d1().m22368F();
        }
        Dialog dialog = new Dialog(contextRequireContext, iM22368F);
        Context context = dialog.getContext();
        this.f56178y = m22380f1(context, android.R.attr.windowFullscreen);
        this.f56163b0 = new C0385g(context, null, R.attr.materialCalendarStyle, R.style.Widget_MaterialComponents_MaterialCalendar);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, C7477a.f25340A, R.attr.materialCalendarStyle, R.style.Widget_MaterialComponents_MaterialCalendar);
        int color = typedArrayObtainStyledAttributes.getColor(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.f56163b0.m665k(context);
        this.f56163b0.m667m(ColorStateList.valueOf(color));
        C0385g c0385g = this.f56163b0;
        View decorView = dialog.getWindow().getDecorView();
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        c0385g.m666l(C24861E.d.m30935d(decorView));
        return dialog;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(this.f56178y ? R.layout.mtrl_picker_fullscreen : R.layout.mtrl_picker_dialog, viewGroup);
        Context context = viewInflate.getContext();
        if (this.f56178y) {
            viewInflate.findViewById(R.id.mtrl_calendar_frame).setLayoutParams(new LinearLayout.LayoutParams(m22379e1(context), -2));
        } else {
            viewInflate.findViewById(R.id.mtrl_calendar_main_pane).setLayoutParams(new LinearLayout.LayoutParams(m22379e1(context), -1));
        }
        TextView textView = (TextView) viewInflate.findViewById(R.id.mtrl_picker_header_selection_text);
        this.f56159Z = textView;
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        textView.setAccessibilityLiveRegion(1);
        this.f56161a0 = (CheckableImageButton) viewInflate.findViewById(R.id.mtrl_picker_header_toggle);
        this.f56158Y = (TextView) viewInflate.findViewById(R.id.mtrl_picker_title_text);
        this.f56161a0.setTag("TOGGLE_BUTTON_TAG");
        CheckableImageButton checkableImageButton = this.f56161a0;
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{android.R.attr.state_checked}, C0433a.m810f(context, R.drawable.material_ic_calendar_black_24dp));
        stateListDrawable.addState(new int[0], C0433a.m810f(context, R.drawable.material_ic_edit_black_24dp));
        checkableImageButton.setImageDrawable(stateListDrawable);
        this.f56161a0.setChecked(this.f56149H != 0);
        C24861E.m30926k(this.f56161a0, null);
        m22383h1(this.f56161a0);
        this.f56161a0.setOnClickListener(new ViewOnClickListenerC10960b0(this, 1));
        this.f56165c0 = (Button) viewInflate.findViewById(R.id.confirm_button);
        if (m22381d1().m22373U()) {
            this.f56165c0.setEnabled(true);
        } else {
            this.f56165c0.setEnabled(false);
        }
        this.f56165c0.setTag("CONFIRM_BUTTON_TAG");
        CharSequence charSequence = this.f56151M;
        if (charSequence != null) {
            this.f56165c0.setText(charSequence);
        } else {
            int i10 = this.f56150L;
            if (i10 != 0) {
                this.f56165c0.setText(i10);
            }
        }
        CharSequence charSequence2 = this.f56153T;
        if (charSequence2 != null) {
            this.f56165c0.setContentDescription(charSequence2);
        } else if (this.f56152Q != 0) {
            this.f56165c0.setContentDescription(getContext().getResources().getText(this.f56152Q));
        }
        this.f56165c0.setOnClickListener(new a());
        Button button = (Button) viewInflate.findViewById(R.id.cancel_button);
        button.setTag("CANCEL_BUTTON_TAG");
        CharSequence charSequence3 = this.f56155V;
        if (charSequence3 != null) {
            button.setText(charSequence3);
        } else {
            int i11 = this.f56154U;
            if (i11 != 0) {
                button.setText(i11);
            }
        }
        CharSequence charSequence4 = this.f56157X;
        if (charSequence4 != null) {
            button.setContentDescription(charSequence4);
        } else if (this.f56156W != 0) {
            button.setContentDescription(getContext().getResources().getText(this.f56156W));
        }
        button.setOnClickListener(new b());
        return viewInflate;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnDismissListener> it = this.f56166d.iterator();
        while (it.hasNext()) {
            it.next().onDismiss(dialogInterface);
        }
        ViewGroup viewGroup = (ViewGroup) getView();
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        super.onDismiss(dialogInterface);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("OVERRIDE_THEME_RES_ID", this.f56168e);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.f56170f);
        C17589a c17589a = this.f56173h;
        C17589a.b bVar = new C17589a.b();
        int i10 = C17589a.b.f56098c;
        int i11 = C17589a.b.f56098c;
        bVar.f56100b = new C17593e(Long.MIN_VALUE);
        long j10 = c17589a.f56091a.f56194f;
        long j11 = c17589a.f56092b.f56194f;
        bVar.f56099a = Long.valueOf(c17589a.f56094d.f56194f);
        C17589a.c cVar = c17589a.f56093c;
        bVar.f56100b = cVar;
        C17598j<S> c17598j = this.f56175k;
        C17610v c17610v = c17598j == null ? null : c17598j.f56128f;
        if (c17610v != null) {
            bVar.f56099a = Long.valueOf(c17610v.f56194f);
        }
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable("DEEP_COPY_VALIDATOR_KEY", cVar);
        C17610v c17610vM22387n = C17610v.m22387n(j10);
        C17610v c17610vM22387n2 = C17610v.m22387n(j11);
        C17589a.c cVar2 = (C17589a.c) bundle2.getParcelable("DEEP_COPY_VALIDATOR_KEY");
        Long l = bVar.f56099a;
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", new C17589a(c17610vM22387n, c17610vM22387n2, cVar2, l != null ? C17610v.m22387n(l.longValue()) : null, c17589a.f56095e));
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", this.f56174j);
        bundle.putInt("TITLE_TEXT_RES_ID_KEY", this.f56176l);
        bundle.putCharSequence("TITLE_TEXT_KEY", this.f56177x);
        bundle.putInt("INPUT_MODE_KEY", this.f56149H);
        bundle.putInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY", this.f56150L);
        bundle.putCharSequence("POSITIVE_BUTTON_TEXT_KEY", this.f56151M);
        bundle.putInt("POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", this.f56152Q);
        bundle.putCharSequence("POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY", this.f56153T);
        bundle.putInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY", this.f56154U);
        bundle.putCharSequence("NEGATIVE_BUTTON_TEXT_KEY", this.f56155V);
        bundle.putInt("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY", this.f56156W);
        bundle.putCharSequence("NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY", this.f56157X);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onStart() {
        super.onStart();
        Window window = requireDialog().getWindow();
        if (this.f56178y) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(this.f56163b0);
            if (!this.f56167d0) {
                View viewFindViewById = requireView().findViewById(R.id.fullscreen_header);
                ColorStateList colorStateListM27437a = C20870a.m27437a(viewFindViewById.getBackground());
                Integer numValueOf = colorStateListM27437a != null ? Integer.valueOf(colorStateListM27437a.getDefaultColor()) : null;
                boolean z10 = numValueOf == null || numValueOf.intValue() == 0;
                int iM2154f = C1236a.m2154f(window.getContext(), android.R.attr.colorBackground, -16777216);
                if (z10) {
                    numValueOf = Integer.valueOf(iM2154f);
                }
                C24875T.m30975a(window, false);
                window.getContext();
                window.getContext();
                window.setStatusBarColor(0);
                window.setNavigationBarColor(0);
                boolean z11 = C1236a.m2157i(0) || C1236a.m2157i(numValueOf.intValue());
                C24900v c24900v = new C24900v(window.getDecorView());
                C24878W.a cVar = Build.VERSION.SDK_INT >= 35 ? new C24878W.c(window, c24900v) : new C24878W.a(window, c24900v);
                Window window2 = cVar.f84686c;
                WindowInsetsController windowInsetsController = cVar.f84684a;
                if (z11) {
                    if (window2 != null) {
                        cVar.m31027d(C16311C.ROLE_FLAG_EASY_TO_READ);
                    }
                    windowInsetsController.setSystemBarsAppearance(8, 8);
                } else {
                    if (window2 != null) {
                        cVar.m31028e(C16311C.ROLE_FLAG_EASY_TO_READ);
                    }
                    windowInsetsController.setSystemBarsAppearance(0, 8);
                }
                boolean z12 = C1236a.m2157i(0) || C1236a.m2157i(iM2154f);
                C24900v c24900v2 = new C24900v(window.getDecorView());
                C24878W.a cVar2 = Build.VERSION.SDK_INT >= 35 ? new C24878W.c(window, c24900v2) : new C24878W.a(window, c24900v2);
                Window window3 = cVar2.f84686c;
                WindowInsetsController windowInsetsController2 = cVar2.f84684a;
                if (z12) {
                    if (window3 != null) {
                        cVar2.m31027d(16);
                    }
                    windowInsetsController2.setSystemBarsAppearance(16, 16);
                } else {
                    if (window3 != null) {
                        cVar2.m31028e(16);
                    }
                    windowInsetsController2.setSystemBarsAppearance(0, 16);
                }
                C17607s c17607s = new C17607s(viewFindViewById, viewFindViewById.getLayoutParams().height, viewFindViewById.getPaddingTop());
                WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                C24861E.d.m30944m(viewFindViewById, c17607s);
                this.f56167d0 = true;
            }
        } else {
            window.setLayout(-2, -2);
            int dimensionPixelOffset = getResources().getDimensionPixelOffset(R.dimen.mtrl_calendar_dialog_background_inset);
            Rect rect = new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            window.setBackgroundDrawable(new InsetDrawable((Drawable) this.f56163b0, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset));
            window.getDecorView().setOnTouchListener(new ViewOnTouchListenerC20655a(requireDialog(), rect));
        }
        m22382g1();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onStop() {
        this.f56172g.f56083a.clear();
        super.onStop();
    }
}
