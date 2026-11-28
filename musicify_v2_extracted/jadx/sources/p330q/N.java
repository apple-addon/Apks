package p330q;

import F.C1112u;
import F.C1114w;
import F.c0;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.TypedValue;
import com.apple.android.music.R;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import p451w5.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class N {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static N f68740g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WeakHashMap<Context, c0<ColorStateList>> f68742a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WeakHashMap<Context, C1112u<WeakReference<Drawable.ConstantState>>> f68743b = new WeakHashMap<>(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TypedValue f68744c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f68745d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C5731j.a f68746e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final PorterDuff.Mode f68739f = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f68741h = new a(6);

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends C1114w<Integer, PorterDuffColorFilter> {
    }

    public static synchronized N b() {
        try {
            if (f68740g == null) {
                f68740g = new N();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f68740g;
    }

    public static synchronized PorterDuffColorFilter e(int i10, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilterC;
        a aVar = f68741h;
        aVar.getClass();
        int i11 = (31 + i10) * 31;
        porterDuffColorFilterC = aVar.c(Integer.valueOf(mode.hashCode() + i11));
        if (porterDuffColorFilterC == null) {
            porterDuffColorFilterC = new PorterDuffColorFilter(i10, mode);
            aVar.d(Integer.valueOf(mode.hashCode() + i11), porterDuffColorFilterC);
        }
        return porterDuffColorFilterC;
    }

    public final Drawable a(Context context, int i10) {
        Drawable drawableNewDrawable;
        WeakReference<Drawable.ConstantState> weakReferenceB;
        if (this.f68744c == null) {
            this.f68744c = new TypedValue();
        }
        TypedValue typedValue = this.f68744c;
        context.getResources().getValue(i10, typedValue, true);
        long j10 = (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
        synchronized (this) {
            C1112u<WeakReference<Drawable.ConstantState>> c1112u = this.f68743b.get(context);
            drawableNewDrawable = null;
            if (c1112u != null && (weakReferenceB = c1112u.b(j10)) != null) {
                Drawable.ConstantState constantState = weakReferenceB.get();
                if (constantState != null) {
                    drawableNewDrawable = constantState.newDrawable(context.getResources());
                } else {
                    c1112u.j(j10);
                }
            }
        }
        if (drawableNewDrawable != null) {
            return drawableNewDrawable;
        }
        LayerDrawable layerDrawableC = null;
        if (this.f68746e != null) {
            if (i10 == R.drawable.abc_cab_background_top_material) {
                layerDrawableC = new LayerDrawable(new Drawable[]{d(context, R.drawable.abc_cab_background_internal_bg), d(context, R.drawable.abc_cab_background_top_mtrl_alpha)});
            } else if (i10 == R.drawable.abc_ratingbar_material) {
                layerDrawableC = C5731j.a.c(this, context, R.dimen.abc_star_big);
            } else if (i10 == R.drawable.abc_ratingbar_indicator_material) {
                layerDrawableC = C5731j.a.c(this, context, R.dimen.abc_star_medium);
            } else if (i10 == R.drawable.abc_ratingbar_small_material) {
                layerDrawableC = C5731j.a.c(this, context, R.dimen.abc_star_small);
            }
        }
        if (layerDrawableC == null) {
            return layerDrawableC;
        }
        layerDrawableC.setChangingConfigurations(typedValue.changingConfigurations);
        synchronized (this) {
            try {
                Drawable.ConstantState constantState2 = layerDrawableC.getConstantState();
                if (constantState2 != null) {
                    C1112u<WeakReference<Drawable.ConstantState>> c1112u2 = this.f68743b.get(context);
                    if (c1112u2 == null) {
                        c1112u2 = new C1112u<>();
                        this.f68743b.put(context, c1112u2);
                    }
                    c1112u2.i(j10, new WeakReference<>(constantState2));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return layerDrawableC;
    }

    public final synchronized Drawable c(int i10, Context context, boolean z10) {
        Drawable drawableA;
        try {
            if (!this.f68745d) {
                this.f68745d = true;
                Drawable drawableD = d(context, R.drawable.abc_vector_test);
                if (drawableD == null || (!(drawableD instanceof f) && !"android.graphics.drawable.VectorDrawable".equals(drawableD.getClass().getName()))) {
                    this.f68745d = false;
                    throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
                }
            }
            drawableA = a(context, i10);
            if (drawableA == null) {
                drawableA = context.getDrawable(i10);
            }
            if (drawableA != null) {
                drawableA = g(context, i10, z10, drawableA);
            }
            if (drawableA != null) {
                F.a(drawableA);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return drawableA;
    }

    public final synchronized Drawable d(Context context, int i10) {
        return c(i10, context, false);
    }

    public final synchronized ColorStateList f(Context context, int i10) {
        ColorStateList colorStateListE;
        c0<ColorStateList> c0Var;
        WeakHashMap<Context, c0<ColorStateList>> weakHashMap = this.f68742a;
        ColorStateList colorStateListD = null;
        colorStateListE = (weakHashMap == null || (c0Var = weakHashMap.get(context)) == null) ? null : c0Var.e(i10);
        if (colorStateListE == null) {
            C5731j.a aVar = this.f68746e;
            if (aVar != null) {
                colorStateListD = aVar.d(context, i10);
            }
            if (colorStateListD != null) {
                if (this.f68742a == null) {
                    this.f68742a = new WeakHashMap<>();
                }
                c0<ColorStateList> c0Var2 = this.f68742a.get(context);
                if (c0Var2 == null) {
                    c0Var2 = new c0<>();
                    this.f68742a.put(context, c0Var2);
                }
                c0Var2.a(i10, colorStateListD);
            }
            colorStateListE = colorStateListD;
        }
        return colorStateListE;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f6  */
    public final Drawable g(Context context, int i10, boolean z10, Drawable drawable) {
        int i11;
        boolean z11;
        int iRound;
        Drawable drawableMutate;
        ColorStateList colorStateListF = f(context, i10);
        PorterDuff.Mode mode = null;
        if (colorStateListF != null) {
            Drawable drawableMutate2 = drawable.mutate();
            drawableMutate2.setTintList(colorStateListF);
            if (this.f68746e != null && i10 == R.drawable.abc_switch_thumb_material) {
                mode = PorterDuff.Mode.MULTIPLY;
            }
            if (mode != null) {
                drawableMutate2.setTintMode(mode);
            }
            return drawableMutate2;
        }
        if (this.f68746e != null) {
            if (i10 == R.drawable.abc_seekbar_track_material) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(android.R.id.background);
                int iC = S.c(context, R.attr.colorControlNormal);
                PorterDuff.Mode mode2 = C5731j.f68838b;
                C5731j.a.e(drawableFindDrawableByLayerId, iC, mode2);
                C5731j.a.e(layerDrawable.findDrawableByLayerId(android.R.id.secondaryProgress), S.c(context, R.attr.colorControlNormal), mode2);
                C5731j.a.e(layerDrawable.findDrawableByLayerId(android.R.id.progress), S.c(context, R.attr.colorControlActivated), mode2);
                return drawable;
            }
            if (i10 == R.drawable.abc_ratingbar_material || i10 == R.drawable.abc_ratingbar_indicator_material || i10 == R.drawable.abc_ratingbar_small_material) {
                LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
                Drawable drawableFindDrawableByLayerId2 = layerDrawable2.findDrawableByLayerId(android.R.id.background);
                int iB = S.b(context, R.attr.colorControlNormal);
                PorterDuff.Mode mode3 = C5731j.f68838b;
                C5731j.a.e(drawableFindDrawableByLayerId2, iB, mode3);
                C5731j.a.e(layerDrawable2.findDrawableByLayerId(android.R.id.secondaryProgress), S.c(context, R.attr.colorControlActivated), mode3);
                C5731j.a.e(layerDrawable2.findDrawableByLayerId(android.R.id.progress), S.c(context, R.attr.colorControlActivated), mode3);
                return drawable;
            }
        }
        C5731j.a aVar = this.f68746e;
        boolean z12 = false;
        if (aVar != null) {
            PorterDuff.Mode mode4 = C5731j.f68838b;
            if (C5731j.a.a(i10, aVar.f68841a)) {
                i11 = R.attr.colorControlNormal;
            } else if (C5731j.a.a(i10, aVar.f68843c)) {
                i11 = R.attr.colorControlActivated;
            } else {
                if (C5731j.a.a(i10, aVar.f68844d)) {
                    mode4 = PorterDuff.Mode.MULTIPLY;
                } else {
                    if (i10 == R.drawable.abc_list_divider_mtrl_alpha) {
                        iRound = Math.round(40.8f);
                        i11 = 16842800;
                        z11 = true;
                    } else {
                        if (i10 != R.drawable.abc_dialog_material_background) {
                            i11 = 0;
                            z11 = false;
                        }
                        iRound = -1;
                    }
                    if (z11) {
                        drawableMutate = drawable.mutate();
                        drawableMutate.setColorFilter(C5731j.c(S.c(context, i11), mode4));
                        if (iRound != -1) {
                            drawableMutate.setAlpha(iRound);
                        }
                        z12 = true;
                    }
                }
                i11 = 16842801;
            }
            z11 = true;
            iRound = -1;
            if (z11) {
                drawableMutate = drawable.mutate();
                drawableMutate.setColorFilter(C5731j.c(S.c(context, i11), mode4));
                if (iRound != -1) {
                    drawableMutate.setAlpha(iRound);
                }
                z12 = true;
            }
        }
        if (z12 || !z10) {
            return drawable;
        }
        return null;
    }
}
