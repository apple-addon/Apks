package p821q;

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
import p108F.C1204c0;
import p108F.C1226u;
import p108F.C1228w;
import p925w5.C24317f;

/* JADX INFO: renamed from: q.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21686N {

    /* JADX INFO: renamed from: g */
    public static C21686N f70434g;

    /* JADX INFO: renamed from: a */
    public WeakHashMap<Context, C1204c0<ColorStateList>> f70436a;

    /* JADX INFO: renamed from: b */
    public final WeakHashMap<Context, C1226u<WeakReference<Drawable.ConstantState>>> f70437b = new WeakHashMap<>(0);

    /* JADX INFO: renamed from: c */
    public TypedValue f70438c;

    /* JADX INFO: renamed from: d */
    public boolean f70439d;

    /* JADX INFO: renamed from: e */
    public C21712j.a f70440e;

    /* JADX INFO: renamed from: f */
    public static final PorterDuff.Mode f70433f = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: h */
    public static final a f70435h = new a(6);

    /* JADX INFO: renamed from: q.N$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends C1228w<Integer, PorterDuffColorFilter> {
    }

    /* JADX INFO: renamed from: b */
    public static synchronized C21686N m28361b() {
        try {
            if (f70434g == null) {
                f70434g = new C21686N();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f70434g;
    }

    /* JADX INFO: renamed from: e */
    public static synchronized PorterDuffColorFilter m28362e(int i10, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilterM2135c;
        a aVar = f70435h;
        aVar.getClass();
        int i11 = (31 + i10) * 31;
        porterDuffColorFilterM2135c = aVar.m2135c(Integer.valueOf(mode.hashCode() + i11));
        if (porterDuffColorFilterM2135c == null) {
            porterDuffColorFilterM2135c = new PorterDuffColorFilter(i10, mode);
            aVar.m2136d(Integer.valueOf(mode.hashCode() + i11), porterDuffColorFilterM2135c);
        }
        return porterDuffColorFilterM2135c;
    }

    /* JADX INFO: renamed from: a */
    public final Drawable m28363a(Context context, int i10) {
        Drawable drawableNewDrawable;
        WeakReference<Drawable.ConstantState> weakReferenceM2125b;
        if (this.f70438c == null) {
            this.f70438c = new TypedValue();
        }
        TypedValue typedValue = this.f70438c;
        context.getResources().getValue(i10, typedValue, true);
        long j10 = (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
        synchronized (this) {
            C1226u<WeakReference<Drawable.ConstantState>> c1226u = this.f70437b.get(context);
            drawableNewDrawable = null;
            if (c1226u != null && (weakReferenceM2125b = c1226u.m2125b(j10)) != null) {
                Drawable.ConstantState constantState = weakReferenceM2125b.get();
                if (constantState != null) {
                    drawableNewDrawable = constantState.newDrawable(context.getResources());
                } else {
                    c1226u.m2130j(j10);
                }
            }
        }
        if (drawableNewDrawable != null) {
            return drawableNewDrawable;
        }
        LayerDrawable layerDrawableM28413c = null;
        if (this.f70440e != null) {
            if (i10 == R.drawable.abc_cab_background_top_material) {
                layerDrawableM28413c = new LayerDrawable(new Drawable[]{m28365d(context, R.drawable.abc_cab_background_internal_bg), m28365d(context, R.drawable.abc_cab_background_top_mtrl_alpha)});
            } else if (i10 == R.drawable.abc_ratingbar_material) {
                layerDrawableM28413c = C21712j.a.m28413c(this, context, R.dimen.abc_star_big);
            } else if (i10 == R.drawable.abc_ratingbar_indicator_material) {
                layerDrawableM28413c = C21712j.a.m28413c(this, context, R.dimen.abc_star_medium);
            } else if (i10 == R.drawable.abc_ratingbar_small_material) {
                layerDrawableM28413c = C21712j.a.m28413c(this, context, R.dimen.abc_star_small);
            }
        }
        if (layerDrawableM28413c == null) {
            return layerDrawableM28413c;
        }
        layerDrawableM28413c.setChangingConfigurations(typedValue.changingConfigurations);
        synchronized (this) {
            try {
                Drawable.ConstantState constantState2 = layerDrawableM28413c.getConstantState();
                if (constantState2 != null) {
                    C1226u<WeakReference<Drawable.ConstantState>> c1226u2 = this.f70437b.get(context);
                    if (c1226u2 == null) {
                        c1226u2 = new C1226u<>();
                        this.f70437b.put(context, c1226u2);
                    }
                    c1226u2.m2129i(j10, new WeakReference<>(constantState2));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return layerDrawableM28413c;
    }

    /* JADX INFO: renamed from: c */
    public final synchronized Drawable m28364c(int i10, Context context, boolean z10) {
        Drawable drawableM28363a;
        try {
            if (!this.f70439d) {
                this.f70439d = true;
                Drawable drawableM28365d = m28365d(context, R.drawable.abc_vector_test);
                if (drawableM28365d == null || (!(drawableM28365d instanceof C24317f) && !"android.graphics.drawable.VectorDrawable".equals(drawableM28365d.getClass().getName()))) {
                    this.f70439d = false;
                    throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
                }
            }
            drawableM28363a = m28363a(context, i10);
            if (drawableM28363a == null) {
                drawableM28363a = context.getDrawable(i10);
            }
            if (drawableM28363a != null) {
                drawableM28363a = m28367g(context, i10, z10, drawableM28363a);
            }
            if (drawableM28363a != null) {
                C21678F.m28336a(drawableM28363a);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return drawableM28363a;
    }

    /* JADX INFO: renamed from: d */
    public final synchronized Drawable m28365d(Context context, int i10) {
        return m28364c(i10, context, false);
    }

    /* JADX INFO: renamed from: f */
    public final synchronized ColorStateList m28366f(Context context, int i10) {
        ColorStateList colorStateListM2104e;
        C1204c0<ColorStateList> c1204c0;
        WeakHashMap<Context, C1204c0<ColorStateList>> weakHashMap = this.f70436a;
        ColorStateList colorStateListM28415d = null;
        colorStateListM2104e = (weakHashMap == null || (c1204c0 = weakHashMap.get(context)) == null) ? null : c1204c0.m2104e(i10);
        if (colorStateListM2104e == null) {
            C21712j.a aVar = this.f70440e;
            if (aVar != null) {
                colorStateListM28415d = aVar.m28415d(context, i10);
            }
            if (colorStateListM28415d != null) {
                if (this.f70436a == null) {
                    this.f70436a = new WeakHashMap<>();
                }
                C1204c0<ColorStateList> c1204c1 = this.f70436a.get(context);
                if (c1204c1 == null) {
                    c1204c1 = new C1204c0<>();
                    this.f70436a.put(context, c1204c1);
                }
                c1204c1.m2101a(i10, colorStateListM28415d);
            }
            colorStateListM2104e = colorStateListM28415d;
        }
        return colorStateListM2104e;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f6  */
    /* JADX INFO: renamed from: g */
    public final Drawable m28367g(Context context, int i10, boolean z10, Drawable drawable) {
        int i11;
        boolean z11;
        int iRound;
        Drawable drawableMutate;
        ColorStateList colorStateListM28366f = m28366f(context, i10);
        PorterDuff.Mode mode = null;
        if (colorStateListM28366f != null) {
            Drawable drawableMutate2 = drawable.mutate();
            drawableMutate2.setTintList(colorStateListM28366f);
            if (this.f70440e != null && i10 == R.drawable.abc_switch_thumb_material) {
                mode = PorterDuff.Mode.MULTIPLY;
            }
            if (mode != null) {
                drawableMutate2.setTintMode(mode);
            }
            return drawableMutate2;
        }
        if (this.f70440e != null) {
            if (i10 == R.drawable.abc_seekbar_track_material) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(android.R.id.background);
                int iM28375c = C21690S.m28375c(context, R.attr.colorControlNormal);
                PorterDuff.Mode mode2 = C21712j.f70533b;
                C21712j.a.m28414e(drawableFindDrawableByLayerId, iM28375c, mode2);
                C21712j.a.m28414e(layerDrawable.findDrawableByLayerId(android.R.id.secondaryProgress), C21690S.m28375c(context, R.attr.colorControlNormal), mode2);
                C21712j.a.m28414e(layerDrawable.findDrawableByLayerId(android.R.id.progress), C21690S.m28375c(context, R.attr.colorControlActivated), mode2);
                return drawable;
            }
            if (i10 == R.drawable.abc_ratingbar_material || i10 == R.drawable.abc_ratingbar_indicator_material || i10 == R.drawable.abc_ratingbar_small_material) {
                LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
                Drawable drawableFindDrawableByLayerId2 = layerDrawable2.findDrawableByLayerId(android.R.id.background);
                int iM28374b = C21690S.m28374b(context, R.attr.colorControlNormal);
                PorterDuff.Mode mode3 = C21712j.f70533b;
                C21712j.a.m28414e(drawableFindDrawableByLayerId2, iM28374b, mode3);
                C21712j.a.m28414e(layerDrawable2.findDrawableByLayerId(android.R.id.secondaryProgress), C21690S.m28375c(context, R.attr.colorControlActivated), mode3);
                C21712j.a.m28414e(layerDrawable2.findDrawableByLayerId(android.R.id.progress), C21690S.m28375c(context, R.attr.colorControlActivated), mode3);
                return drawable;
            }
        }
        C21712j.a aVar = this.f70440e;
        boolean z12 = false;
        if (aVar != null) {
            PorterDuff.Mode mode4 = C21712j.f70533b;
            if (C21712j.a.m28411a(i10, aVar.f70536a)) {
                i11 = R.attr.colorControlNormal;
            } else if (C21712j.a.m28411a(i10, aVar.f70538c)) {
                i11 = R.attr.colorControlActivated;
            } else {
                if (C21712j.a.m28411a(i10, aVar.f70539d)) {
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
                        drawableMutate.setColorFilter(C21712j.m28407c(C21690S.m28375c(context, i11), mode4));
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
                drawableMutate.setColorFilter(C21712j.m28407c(C21690S.m28375c(context, i11), mode4));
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
