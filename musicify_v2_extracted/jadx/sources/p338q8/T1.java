package p338q8;

import C9.C1011d;
import I.E0;
import O.C1769p0;
import Sb.C2305w;
import U.x;
import U5.D;
import Ve.p;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewManager;
import android.view.ViewParent;
import android.view.animation.PathInterpolator;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.viewmodel.EnumC3347a;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.utils.F;
import com.google.android.material.card.MaterialCardView;
import java.util.List;
import kotlin.jvm.internal.l;
import p258m7.d;
import p258m7.g;
import p258m7.i;
import p468x2.ViewTreeObserverOnPreDrawListenerC6775t;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class T1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final PathInterpolator f71163a = new PathInterpolator(0.49f, 0.0f, 0.65f, 1.0f);

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f71164a;

        static {
            int[] iArr = new int[EnumC3347a.values().length];
            try {
                iArr[EnumC3347a.ADD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC3347a.DOWNLOAD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC3347a.DOWNLOADED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC3347a.DOWNLOADING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC3347a.LOADING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f71164a = iArr;
        }
    }

    public static final void a(CustomTextView view, boolean z10, boolean z11, CharSequence charSequence) {
        l.g(view, "view");
        b(view, z10, charSequence);
        c(view, z11, charSequence);
    }

    public static final void b(CustomTextView view, boolean z10, CharSequence charSequence) {
        l.g(view, "view");
        if (charSequence == null) {
            charSequence = "";
        }
        view.f42247j = z10;
        view.f42245g = charSequence;
        if (view.getLayout() != null) {
            view.i();
        } else {
            ViewTreeObserverOnPreDrawListenerC6775t.a(view, new p(new C2305w(view, 1), view));
        }
    }

    public static final void c(CustomTextView view, boolean z10, CharSequence charSequence) {
        l.g(view, "view");
        if (charSequence == null) {
            charSequence = "";
        }
        view.f42242L = z10;
        view.f42245g = charSequence;
        if (view.getLayout() != null) {
            view.i();
        } else {
            ViewTreeObserverOnPreDrawListenerC6775t.a(view, new p(new E0(view, 4), view));
        }
    }

    public static final int[] d(int i10, int i11) {
        int[] iArr = new int[20];
        for (int i12 = 0; i12 < 20; i12++) {
            iArr[i12] = p272n2.a.c(f71163a.getInterpolation(i12 / 19.0f), i10, i11);
        }
        return iArr;
    }

    public static int e(Context context, Boolean bool, int i10, Integer num, p308oi.l lVar, int i11) {
        if ((i11 & 8) != 0) {
            num = null;
        }
        if (bool == null) {
            return context.getColor(i10);
        }
        int[][] iArr = d.l;
        int iIntValue = ((Number) lVar.invoke(d.b.a(bool.booleanValue()))).intValue();
        return num != null ? F.a(num.intValue(), iIntValue, bool.booleanValue()) : iIntValue;
    }

    public static final void f(View view, Boolean bool, Integer num) {
        l.g(view, "view");
        Context context = view.getContext();
        l.f(context, "getContext(...)");
        view.setBackgroundTintList(ColorStateList.valueOf(e(context, bool, R.color.quaternary_fill_color, num, new x(2), 16)));
    }

    public static final void g(View view, Boolean bool) {
        l.g(view, "view");
        if (bool == null) {
            return;
        }
        Context context = view.getContext();
        l.f(context, "getContext(...)");
        int iE = e(context, bool, R.color.quaternary_label_color, null, new C1769p0(6), 16);
        TypedValue typedValue = new TypedValue();
        view.getContext().getTheme().resolveAttribute(android.R.attr.selectableItemBackground, typedValue, true);
        Drawable drawable = view.getContext().getDrawable(typedValue.resourceId);
        Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
        if (drawableMutate instanceof RippleDrawable) {
            ((RippleDrawable) drawableMutate).setColor(ColorStateList.valueOf(iE));
        } else if (drawableMutate != null) {
            drawableMutate.setTint(iE);
        }
        view.setBackground(drawableMutate);
    }

    public static final void h(TextView view, Boolean bool, Integer num) {
        l.g(view, "view");
        Context context = view.getContext();
        l.f(context, "getContext(...)");
        int iE = e(context, bool, R.color.secondary_label_color, num, new D(3), 16);
        int[][] iArr = d.l;
        view.setCompoundDrawableTintList(new ColorStateList(d.l, new int[]{F.e(0.3f, iE), iE}));
    }

    public static final void i(View view, Boolean bool) {
        l.g(view, "view");
        Context context = view.getContext();
        l.f(context, "getContext(...)");
        view.setBackgroundColor(e(context, bool, R.color.translucent_separator_color, null, new C1011d(4), 16));
    }

    public static final void j(TextView view, Boolean bool) {
        int color;
        l.g(view, "view");
        Context context = view.getContext();
        l.f(context, "getContext(...)");
        if (bool == null) {
            color = context.getColor(R.color.label_color);
        } else {
            int[][] iArr = d.l;
            d it = d.b.a(bool.booleanValue());
            l.g(it, "it");
            color = it.f65124a;
        }
        view.setTextColor(color);
    }

    public static final void k(TextView view, Boolean bool, Integer num) {
        int iA;
        l.g(view, "view");
        Context context = view.getContext();
        l.f(context, "getContext(...)");
        if (bool == null) {
            iA = context.getColor(R.color.secondary_label_color);
        } else {
            int[][] iArr = d.l;
            d it = d.b.a(bool.booleanValue());
            l.g(it, "it");
            int i10 = it.f65125b;
            iA = num != null ? F.a(num.intValue(), i10, bool.booleanValue()) : i10;
        }
        view.setTextColor(iA);
    }

    public static final void l(MaterialCardView cardView, Integer num, Boolean bool) {
        l.g(cardView, "cardView");
        if (num != null) {
            int i10 = (int) (1 * cardView.getResources().getDisplayMetrics().density);
            cardView.setStrokeColor(g.a(num.intValue(), bool.booleanValue()));
            cardView.setStrokeWidth(i10);
        }
    }

    public static final void m(View view, Integer num) {
        l.g(view, "view");
        if (num == null) {
            view.setBackground(null);
            return;
        }
        int iIntValue = num.intValue();
        F.f51085a.getClass();
        int iE = F.e(com.apple.android.music.library3.librarypin.p.l(1.0f - com.apple.android.music.library3.librarypin.p.l(F.m(new F.e(Color.red(iIntValue), Color.green(iIntValue), Color.blue(iIntValue))).f51094a, new p425ui.a(0.0f, 1.0f), new i.b(), false), new p425ui.a(0.15f, 0.73f), i.a.f65156a, false) - 0.0f, -16777216);
        float f10 = view.getContext().getResources().getDisplayMetrics().density;
        float f11 = f10 * 8.0f;
        float f12 = f10 * 3.0f;
        float f13 = 8.0f * f10;
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.setClipChildren(false);
        }
        view.setLayerType(1, null);
        view.setBackground(new U1(f10, f11, f12, f13, iE));
    }

    public static final void n(View view, Float f10) {
        l.g(view, "view");
        if (f10 != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
            ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams;
            ((ViewGroup.MarginLayoutParams) bVar).height = 0;
            bVar.f30208M = 2;
            float fFloatValue = f10.floatValue();
            if (fFloatValue < 0.0f) {
                fFloatValue = 0.0f;
            }
            if (fFloatValue > 1.0f) {
                fFloatValue = 1.0f;
            }
            bVar.f30214S = fFloatValue;
            l.a(fFloatValue, f10);
            view.setLayoutParams(bVar);
        }
    }

    public static final void o(CustomTextView view, Boolean bool, Integer num) {
        int iA;
        l.g(view, "view");
        Context context = view.getContext();
        l.f(context, "getContext(...)");
        if (bool == null) {
            iA = context.getColor(R.color.system_gray);
        } else {
            int[][] iArr = d.l;
            d it = d.b.a(bool.booleanValue());
            l.g(it, "it");
            int i10 = it.f65125b;
            iA = num != null ? F.a(num.intValue(), i10, bool.booleanValue()) : i10;
        }
        view.setExplicitBadgeColor(Integer.valueOf(iA));
    }

    public static final void p(CustomTextView view, Boolean bool, Integer num, Integer num2) {
        int iA;
        l.g(view, "view");
        Context context = view.getContext();
        l.f(context, "getContext(...)");
        if (num2 != null) {
            iA = num2.intValue();
        } else if (bool == null) {
            iA = context.getColor(R.color.color_primary);
        } else {
            int[][] iArr = d.l;
            d it = d.b.a(bool.booleanValue());
            l.g(it, "it");
            int i10 = it.f65125b;
            iA = num != null ? F.a(num.intValue(), i10, bool.booleanValue()) : i10;
        }
        view.setFavoriteTintColor(Integer.valueOf(iA));
    }

    public static final void q(View view, Integer num, Integer num2) {
        l.g(view, "view");
        if (num == null || num2 == null) {
            return;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
        gradientDrawable.setColors(new int[]{num.intValue(), num2.intValue()});
        view.setBackground(gradientDrawable);
    }

    public static final void r(View view, float f10) {
        l.g(view, "view");
        if (view.getLayoutParams() instanceof ConstraintLayout.b) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
            ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams;
            bVar.f30201F = f10;
            view.setLayoutParams(bVar);
        }
    }

    public static final void s(View linearLayout, List<? extends View> list) {
        l.g(linearLayout, "linearLayout");
        if (list != null) {
            LinearLayout linearLayout2 = linearLayout instanceof LinearLayout ? (LinearLayout) linearLayout : null;
            if (linearLayout2 != null) {
                linearLayout2.removeAllViews();
                for (View view : list) {
                    ViewParent parent = view.getParent();
                    ViewManager viewManager = parent instanceof ViewManager ? (ViewManager) parent : null;
                    if (viewManager != null) {
                        viewManager.removeView(view);
                    }
                    view.setId(View.generateViewId());
                    linearLayout2.addView(view);
                }
            }
        }
    }
}
