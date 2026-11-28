package p829q8;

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
import com.apple.android.music.collection.mediaapi.viewmodel.EnumC11147a;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.library3.librarypin.C13018p;
import com.apple.android.music.utils.C15493F;
import com.google.android.material.card.MaterialCardView;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p053C9.C0588d;
import p170I.C2050E0;
import p293O.C4240p0;
import p389Sb.C6164w;
import p418U.C6538x;
import p424U5.C6620D;
import p452Ve.RunnableC7206p;
import p763m7.AbstractC20590i;
import p763m7.C20585d;
import p763m7.C20588g;
import p771n2.C20727a;
import p803oi.InterfaceC21233l;
import p902ui.C23530a;
import p943x2.ViewTreeObserverOnPreDrawListenerC24898t;

/* JADX INFO: renamed from: q8.T1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22193T1 {

    /* JADX INFO: renamed from: a */
    public static final PathInterpolator f72871a = new PathInterpolator(0.49f, 0.0f, 0.65f, 1.0f);

    /* JADX INFO: renamed from: q8.T1$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f72872a;

        static {
            int[] iArr = new int[EnumC11147a.values().length];
            try {
                iArr[EnumC11147a.ADD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC11147a.DOWNLOAD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC11147a.DOWNLOADED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC11147a.DOWNLOADING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC11147a.LOADING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f72872a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m28763a(CustomTextView view, boolean z10, boolean z11, CharSequence charSequence) {
        C19981l.m26525g(view, "view");
        m28764b(view, z10, charSequence);
        m28765c(view, z11, charSequence);
    }

    /* JADX INFO: renamed from: b */
    public static final void m28764b(CustomTextView view, boolean z10, CharSequence charSequence) {
        C19981l.m26525g(view, "view");
        if (charSequence == null) {
            charSequence = "";
        }
        view.f43444j = z10;
        view.f43442g = charSequence;
        if (view.getLayout() != null) {
            view.m16117i();
        } else {
            ViewTreeObserverOnPreDrawListenerC24898t.m31047a(view, new RunnableC7206p(new C6164w(view, 1), view));
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m28765c(CustomTextView view, boolean z10, CharSequence charSequence) {
        C19981l.m26525g(view, "view");
        if (charSequence == null) {
            charSequence = "";
        }
        view.f43439L = z10;
        view.f43442g = charSequence;
        if (view.getLayout() != null) {
            view.m16117i();
        } else {
            ViewTreeObserverOnPreDrawListenerC24898t.m31047a(view, new RunnableC7206p(new C2050E0(view, 4), view));
        }
    }

    /* JADX INFO: renamed from: d */
    public static final int[] m28766d(int i10, int i11) {
        int[] iArr = new int[20];
        for (int i12 = 0; i12 < 20; i12++) {
            iArr[i12] = C20727a.m27287c(f72871a.getInterpolation(i12 / 19.0f), i10, i11);
        }
        return iArr;
    }

    /* JADX INFO: renamed from: e */
    public static int m28767e(Context context, Boolean bool, int i10, Integer num, InterfaceC21233l interfaceC21233l, int i11) {
        if ((i11 & 8) != 0) {
            num = null;
        }
        if (bool == null) {
            return context.getColor(i10);
        }
        int[][] iArr = C20585d.f66773l;
        int iIntValue = ((Number) interfaceC21233l.invoke(C20585d.b.m27131a(bool.booleanValue()))).intValue();
        return num != null ? C15493F.m19321a(num.intValue(), iIntValue, bool.booleanValue()) : iIntValue;
    }

    /* JADX INFO: renamed from: f */
    public static final void m28768f(View view, Boolean bool, Integer num) {
        C19981l.m26525g(view, "view");
        Context context = view.getContext();
        C19981l.m26524f(context, "getContext(...)");
        view.setBackgroundTintList(ColorStateList.valueOf(m28767e(context, bool, R.color.quaternary_fill_color, num, new C6538x(2), 16)));
    }

    /* JADX INFO: renamed from: g */
    public static final void m28769g(View view, Boolean bool) {
        C19981l.m26525g(view, "view");
        if (bool == null) {
            return;
        }
        Context context = view.getContext();
        C19981l.m26524f(context, "getContext(...)");
        int iM28767e = m28767e(context, bool, R.color.quaternary_label_color, null, new C4240p0(6), 16);
        TypedValue typedValue = new TypedValue();
        view.getContext().getTheme().resolveAttribute(android.R.attr.selectableItemBackground, typedValue, true);
        Drawable drawable = view.getContext().getDrawable(typedValue.resourceId);
        Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
        if (drawableMutate instanceof RippleDrawable) {
            ((RippleDrawable) drawableMutate).setColor(ColorStateList.valueOf(iM28767e));
        } else if (drawableMutate != null) {
            drawableMutate.setTint(iM28767e);
        }
        view.setBackground(drawableMutate);
    }

    /* JADX INFO: renamed from: h */
    public static final void m28770h(TextView view, Boolean bool, Integer num) {
        C19981l.m26525g(view, "view");
        Context context = view.getContext();
        C19981l.m26524f(context, "getContext(...)");
        int iM28767e = m28767e(context, bool, R.color.secondary_label_color, num, new C6620D(3), 16);
        int[][] iArr = C20585d.f66773l;
        view.setCompoundDrawableTintList(new ColorStateList(C20585d.f66773l, new int[]{C15493F.m19325e(0.3f, iM28767e), iM28767e}));
    }

    /* JADX INFO: renamed from: i */
    public static final void m28771i(View view, Boolean bool) {
        C19981l.m26525g(view, "view");
        Context context = view.getContext();
        C19981l.m26524f(context, "getContext(...)");
        view.setBackgroundColor(m28767e(context, bool, R.color.translucent_separator_color, null, new C0588d(4), 16));
    }

    /* JADX INFO: renamed from: j */
    public static final void m28772j(TextView view, Boolean bool) {
        int color;
        C19981l.m26525g(view, "view");
        Context context = view.getContext();
        C19981l.m26524f(context, "getContext(...)");
        if (bool == null) {
            color = context.getColor(R.color.label_color);
        } else {
            int[][] iArr = C20585d.f66773l;
            C20585d it = C20585d.b.m27131a(bool.booleanValue());
            C19981l.m26525g(it, "it");
            color = it.f66776a;
        }
        view.setTextColor(color);
    }

    /* JADX INFO: renamed from: k */
    public static final void m28773k(TextView view, Boolean bool, Integer num) {
        int iM19321a;
        C19981l.m26525g(view, "view");
        Context context = view.getContext();
        C19981l.m26524f(context, "getContext(...)");
        if (bool == null) {
            iM19321a = context.getColor(R.color.secondary_label_color);
        } else {
            int[][] iArr = C20585d.f66773l;
            C20585d it = C20585d.b.m27131a(bool.booleanValue());
            C19981l.m26525g(it, "it");
            int i10 = it.f66777b;
            iM19321a = num != null ? C15493F.m19321a(num.intValue(), i10, bool.booleanValue()) : i10;
        }
        view.setTextColor(iM19321a);
    }

    /* JADX INFO: renamed from: l */
    public static final void m28774l(MaterialCardView cardView, Integer num, Boolean bool) {
        C19981l.m26525g(cardView, "cardView");
        if (num != null) {
            int i10 = (int) (1 * cardView.getResources().getDisplayMetrics().density);
            cardView.setStrokeColor(C20588g.m27137a(num.intValue(), bool.booleanValue()));
            cardView.setStrokeWidth(i10);
        }
    }

    /* JADX INFO: renamed from: m */
    public static final void m28775m(View view, Integer num) {
        C19981l.m26525g(view, "view");
        if (num == null) {
            view.setBackground(null);
            return;
        }
        int iIntValue = num.intValue();
        C15493F.f52463a.getClass();
        int iM19325e = C15493F.m19325e(C13018p.m16749l(1.0f - C13018p.m16749l(C15493F.m19333m(new C15493F.e(Color.red(iIntValue), Color.green(iIntValue), Color.blue(iIntValue))).f52472a, new C23530a(0.0f, 1.0f), new AbstractC20590i.b(), false), new C23530a(0.15f, 0.73f), AbstractC20590i.a.f66808a, false) - 0.0f, -16777216);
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
        view.setBackground(new C22210U1(f10, f11, f12, f13, iM19325e));
    }

    /* JADX INFO: renamed from: n */
    public static final void m28776n(View view, Float f10) {
        C19981l.m26525g(view, "view");
        if (f10 != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
            ConstraintLayout.C8835b c8835b = (ConstraintLayout.C8835b) layoutParams;
            ((ViewGroup.MarginLayoutParams) c8835b).height = 0;
            c8835b.f30651M = 2;
            float fFloatValue = f10.floatValue();
            if (fFloatValue < 0.0f) {
                fFloatValue = 0.0f;
            }
            if (fFloatValue > 1.0f) {
                fFloatValue = 1.0f;
            }
            c8835b.f30657S = fFloatValue;
            C19981l.m26519a(fFloatValue, f10);
            view.setLayoutParams(c8835b);
        }
    }

    /* JADX INFO: renamed from: o */
    public static final void m28777o(CustomTextView view, Boolean bool, Integer num) {
        int iM19321a;
        C19981l.m26525g(view, "view");
        Context context = view.getContext();
        C19981l.m26524f(context, "getContext(...)");
        if (bool == null) {
            iM19321a = context.getColor(R.color.system_gray);
        } else {
            int[][] iArr = C20585d.f66773l;
            C20585d it = C20585d.b.m27131a(bool.booleanValue());
            C19981l.m26525g(it, "it");
            int i10 = it.f66777b;
            iM19321a = num != null ? C15493F.m19321a(num.intValue(), i10, bool.booleanValue()) : i10;
        }
        view.setExplicitBadgeColor(Integer.valueOf(iM19321a));
    }

    /* JADX INFO: renamed from: p */
    public static final void m28778p(CustomTextView view, Boolean bool, Integer num, Integer num2) {
        int iM19321a;
        C19981l.m26525g(view, "view");
        Context context = view.getContext();
        C19981l.m26524f(context, "getContext(...)");
        if (num2 != null) {
            iM19321a = num2.intValue();
        } else if (bool == null) {
            iM19321a = context.getColor(R.color.color_primary);
        } else {
            int[][] iArr = C20585d.f66773l;
            C20585d it = C20585d.b.m27131a(bool.booleanValue());
            C19981l.m26525g(it, "it");
            int i10 = it.f66777b;
            iM19321a = num != null ? C15493F.m19321a(num.intValue(), i10, bool.booleanValue()) : i10;
        }
        view.setFavoriteTintColor(Integer.valueOf(iM19321a));
    }

    /* JADX INFO: renamed from: q */
    public static final void m28779q(View view, Integer num, Integer num2) {
        C19981l.m26525g(view, "view");
        if (num == null || num2 == null) {
            return;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
        gradientDrawable.setColors(new int[]{num.intValue(), num2.intValue()});
        view.setBackground(gradientDrawable);
    }

    /* JADX INFO: renamed from: r */
    public static final void m28780r(View view, float f10) {
        C19981l.m26525g(view, "view");
        if (view.getLayoutParams() instanceof ConstraintLayout.C8835b) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
            ConstraintLayout.C8835b c8835b = (ConstraintLayout.C8835b) layoutParams;
            c8835b.f30644F = f10;
            view.setLayoutParams(c8835b);
        }
    }

    /* JADX INFO: renamed from: s */
    public static final void m28781s(View linearLayout, List<? extends View> list) {
        C19981l.m26525g(linearLayout, "linearLayout");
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
