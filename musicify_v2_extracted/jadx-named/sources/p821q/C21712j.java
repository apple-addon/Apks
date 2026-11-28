package p821q;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import com.apple.android.music.R;
import p742l2.C20117a;
import p771n2.C20727a;

/* JADX INFO: renamed from: q.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21712j {

    /* JADX INFO: renamed from: b */
    public static final PorterDuff.Mode f70533b = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: c */
    public static C21712j f70534c;

    /* JADX INFO: renamed from: a */
    public C21686N f70535a;

    /* JADX INFO: renamed from: q.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a {

        /* JADX INFO: renamed from: a */
        public final int[] f70536a = {R.drawable.abc_textfield_search_default_mtrl_alpha, R.drawable.abc_textfield_default_mtrl_alpha, R.drawable.abc_ab_share_pack_mtrl_alpha};

        /* JADX INFO: renamed from: b */
        public final int[] f70537b = {R.drawable.abc_ic_commit_search_api_mtrl_alpha, R.drawable.abc_seekbar_tick_mark_material, R.drawable.abc_ic_menu_share_mtrl_alpha, R.drawable.abc_ic_menu_copy_mtrl_am_alpha, R.drawable.abc_ic_menu_cut_mtrl_alpha, R.drawable.abc_ic_menu_selectall_mtrl_alpha, R.drawable.abc_ic_menu_paste_mtrl_am_alpha};

        /* JADX INFO: renamed from: c */
        public final int[] f70538c = {R.drawable.abc_textfield_activated_mtrl_alpha, R.drawable.abc_textfield_search_activated_mtrl_alpha, R.drawable.abc_cab_background_top_mtrl_alpha, R.drawable.abc_text_cursor_material, R.drawable.abc_text_select_handle_left_mtrl, R.drawable.abc_text_select_handle_middle_mtrl, R.drawable.abc_text_select_handle_right_mtrl};

        /* JADX INFO: renamed from: d */
        public final int[] f70539d = {R.drawable.abc_popup_background_mtrl_mult, R.drawable.abc_cab_background_internal_bg, R.drawable.abc_menu_hardkey_panel_mtrl_mult};

        /* JADX INFO: renamed from: e */
        public final int[] f70540e = {R.drawable.abc_tab_indicator_material, R.drawable.abc_textfield_search_material};

        /* JADX INFO: renamed from: f */
        public final int[] f70541f = {R.drawable.abc_btn_check_material, R.drawable.abc_btn_radio_material, R.drawable.abc_btn_check_material_anim, R.drawable.abc_btn_radio_material_anim};

        /* JADX INFO: renamed from: a */
        public static boolean m28411a(int i10, int[] iArr) {
            for (int i11 : iArr) {
                if (i11 == i10) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: b */
        public static ColorStateList m28412b(Context context, int i10) {
            int iM28375c = C21690S.m28375c(context, R.attr.colorControlHighlight);
            int iM28374b = C21690S.m28374b(context, R.attr.colorButtonNormal);
            int[] iArr = C21690S.f70469b;
            int[] iArr2 = C21690S.f70471d;
            int iM27291g = C20727a.m27291g(iM28375c, i10);
            return new ColorStateList(new int[][]{iArr, iArr2, C21690S.f70470c, C21690S.f70473f}, new int[]{iM28374b, iM27291g, C20727a.m27291g(iM28375c, i10), i10});
        }

        /* JADX INFO: renamed from: c */
        public static LayerDrawable m28413c(C21686N c21686n, Context context, int i10) {
            BitmapDrawable bitmapDrawable;
            BitmapDrawable bitmapDrawable2;
            BitmapDrawable bitmapDrawable3;
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(i10);
            Drawable drawableM28365d = c21686n.m28365d(context, R.drawable.abc_star_black_48dp);
            Drawable drawableM28365d2 = c21686n.m28365d(context, R.drawable.abc_star_half_black_48dp);
            if ((drawableM28365d instanceof BitmapDrawable) && drawableM28365d.getIntrinsicWidth() == dimensionPixelSize && drawableM28365d.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable = (BitmapDrawable) drawableM28365d;
                bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
            } else {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                drawableM28365d.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                drawableM28365d.draw(canvas);
                bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
                bitmapDrawable2 = new BitmapDrawable(bitmapCreateBitmap);
            }
            bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
            if ((drawableM28365d2 instanceof BitmapDrawable) && drawableM28365d2.getIntrinsicWidth() == dimensionPixelSize && drawableM28365d2.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable3 = (BitmapDrawable) drawableM28365d2;
            } else {
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
                drawableM28365d2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                drawableM28365d2.draw(canvas2);
                bitmapDrawable3 = new BitmapDrawable(bitmapCreateBitmap2);
            }
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
            layerDrawable.setId(0, android.R.id.background);
            layerDrawable.setId(1, android.R.id.secondaryProgress);
            layerDrawable.setId(2, android.R.id.progress);
            return layerDrawable;
        }

        /* JADX INFO: renamed from: e */
        public static void m28414e(Drawable drawable, int i10, PorterDuff.Mode mode) {
            Drawable drawableMutate = drawable.mutate();
            if (mode == null) {
                mode = C21712j.f70533b;
            }
            drawableMutate.setColorFilter(C21712j.m28407c(i10, mode));
        }

        /* JADX INFO: renamed from: d */
        public final ColorStateList m28415d(Context context, int i10) {
            if (i10 == R.drawable.abc_edit_text_material) {
                return C20117a.m26662b(context, R.color.abc_tint_edittext);
            }
            if (i10 == R.drawable.abc_switch_track_mtrl_alpha) {
                return C20117a.m26662b(context, R.color.abc_tint_switch_track);
            }
            if (i10 != R.drawable.abc_switch_thumb_material) {
                if (i10 == R.drawable.abc_btn_default_mtrl_shape) {
                    return m28412b(context, C21690S.m28375c(context, R.attr.colorButtonNormal));
                }
                if (i10 == R.drawable.abc_btn_borderless_material) {
                    return m28412b(context, 0);
                }
                if (i10 == R.drawable.abc_btn_colored_material) {
                    return m28412b(context, C21690S.m28375c(context, R.attr.colorAccent));
                }
                if (i10 == R.drawable.abc_spinner_mtrl_am_alpha || i10 == R.drawable.abc_spinner_textfield_background_material) {
                    return C20117a.m26662b(context, R.color.abc_tint_spinner);
                }
                if (m28411a(i10, this.f70537b)) {
                    return C21690S.m28376d(context, R.attr.colorControlNormal);
                }
                if (m28411a(i10, this.f70540e)) {
                    return C20117a.m26662b(context, R.color.abc_tint_default);
                }
                if (m28411a(i10, this.f70541f)) {
                    return C20117a.m26662b(context, R.color.abc_tint_btn_checkable);
                }
                if (i10 == R.drawable.abc_seekbar_thumb_material) {
                    return C20117a.m26662b(context, R.color.abc_tint_seek_thumb);
                }
                return null;
            }
            int[][] iArr = new int[3][];
            int[] iArr2 = new int[3];
            ColorStateList colorStateListM28376d = C21690S.m28376d(context, R.attr.colorSwitchThumbNormal);
            if (colorStateListM28376d == null || !colorStateListM28376d.isStateful()) {
                iArr[0] = C21690S.f70469b;
                iArr2[0] = C21690S.m28374b(context, R.attr.colorSwitchThumbNormal);
                iArr[1] = C21690S.f70472e;
                iArr2[1] = C21690S.m28375c(context, R.attr.colorControlActivated);
                iArr[2] = C21690S.f70473f;
                iArr2[2] = C21690S.m28375c(context, R.attr.colorSwitchThumbNormal);
            } else {
                int[] iArr3 = C21690S.f70469b;
                iArr[0] = iArr3;
                iArr2[0] = colorStateListM28376d.getColorForState(iArr3, 0);
                iArr[1] = C21690S.f70472e;
                iArr2[1] = C21690S.m28375c(context, R.attr.colorControlActivated);
                iArr[2] = C21690S.f70473f;
                iArr2[2] = colorStateListM28376d.getDefaultColor();
            }
            return new ColorStateList(iArr, iArr2);
        }
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C21712j m28406a() {
        try {
            if (f70534c == null) {
                m28408d();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f70534c;
    }

    /* JADX INFO: renamed from: c */
    public static synchronized PorterDuffColorFilter m28407c(int i10, PorterDuff.Mode mode) {
        return C21686N.m28362e(i10, mode);
    }

    /* JADX INFO: renamed from: d */
    public static synchronized void m28408d() {
        if (f70534c == null) {
            C21712j c21712j = new C21712j();
            f70534c = c21712j;
            c21712j.f70535a = C21686N.m28361b();
            C21686N c21686n = f70534c.f70535a;
            a aVar = new a();
            synchronized (c21686n) {
                c21686n.f70440e = aVar;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m28409e(Drawable drawable, C21693V c21693v, int[] iArr) {
        PorterDuff.Mode mode = C21686N.f70433f;
        int[] state = drawable.getState();
        if (drawable.mutate() == drawable) {
            if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
                drawable.setState(new int[0]);
                drawable.setState(state);
            }
            boolean z10 = c21693v.f70479d;
            if (!z10 && !c21693v.f70478c) {
                drawable.clearColorFilter();
                return;
            }
            PorterDuffColorFilter porterDuffColorFilterM28362e = null;
            ColorStateList colorStateList = z10 ? c21693v.f70476a : null;
            PorterDuff.Mode mode2 = c21693v.f70478c ? c21693v.f70477b : C21686N.f70433f;
            if (colorStateList != null && mode2 != null) {
                porterDuffColorFilterM28362e = C21686N.m28362e(colorStateList.getColorForState(iArr, 0), mode2);
            }
            drawable.setColorFilter(porterDuffColorFilterM28362e);
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized Drawable m28410b(Context context, int i10) {
        return this.f70535a.m28365d(context, i10);
    }
}
