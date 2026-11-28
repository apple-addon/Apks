package p776n7;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorSpace;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.util.Pair;
import bi.C10076o;
import bi.C10077p;
import bi.C10083v;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.model.CoverArtworkRecipe;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.C15566i1;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p035Bd.C0354c;
import p118F9.C1361g;
import p118F9.C1363i;
import p170I.C2084W;
import p195J3.C2446B;
import p195J3.C2480T;
import p201J9.InterfaceC2854a;
import p641fc.C18444a;
import p641fc.C18445b;
import p641fc.C18446c;
import p641fc.C18447d;
import p679hi.InterfaceC18961a;
import p808p1.AbstractC21428a;
import p837qi.C22829a;

/* JADX INFO: renamed from: n7.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C20765a {

    /* JADX INFO: renamed from: a */
    public static final C20765a f67419a = new C20765a();

    /* JADX INFO: renamed from: n7.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final String f67420a;

        /* JADX INFO: renamed from: b */
        public final int f67421b;

        /* JADX INFO: renamed from: c */
        public final List<String> f67422c;

        /* JADX INFO: renamed from: d */
        public final Integer f67423d;

        /* JADX INFO: renamed from: e */
        public final Integer f67424e;

        /* JADX INFO: renamed from: f */
        public final Drawable f67425f;

        /* JADX INFO: renamed from: g */
        public final Drawable f67426g;

        /* JADX INFO: renamed from: h */
        public final AbstractC21428a f67427h;

        /* JADX INFO: renamed from: i */
        public final List<String> f67428i;

        /* JADX INFO: renamed from: j */
        public final boolean f67429j;

        public a() {
            throw null;
        }

        public a(String str, int i10, List colors, Integer num, Integer num2, Drawable drawable, Drawable drawable2, C18447d c18447d, List list, int i11) {
            str = (i11 & 1) != 0 ? null : str;
            num2 = (i11 & 16) != 0 ? null : num2;
            drawable = (i11 & 32) != 0 ? null : drawable;
            drawable2 = (i11 & 64) != 0 ? null : drawable2;
            c18447d = (i11 & 128) != 0 ? null : c18447d;
            list = (i11 & 256) != 0 ? null : list;
            boolean z10 = (i11 & 512) == 0;
            C19981l.m26525g(colors, "colors");
            this.f67420a = str;
            this.f67421b = i10;
            this.f67422c = colors;
            this.f67423d = num;
            this.f67424e = num2;
            this.f67425f = drawable;
            this.f67426g = drawable2;
            this.f67427h = c18447d;
            this.f67428i = list;
            this.f67429j = z10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return C19981l.m26521c(this.f67420a, aVar.f67420a) && this.f67421b == aVar.f67421b && C19981l.m26521c(this.f67422c, aVar.f67422c) && C19981l.m26521c(this.f67423d, aVar.f67423d) && C19981l.m26521c(this.f67424e, aVar.f67424e) && C19981l.m26521c(this.f67425f, aVar.f67425f) && C19981l.m26521c(this.f67426g, aVar.f67426g) && C19981l.m26521c(this.f67427h, aVar.f67427h) && C19981l.m26521c(this.f67428i, aVar.f67428i) && this.f67429j == aVar.f67429j;
        }

        public final int hashCode() {
            String str = this.f67420a;
            int iM2293d = C1363i.m2293d(C2084W.m3470a(this.f67421b, (str == null ? 0 : str.hashCode()) * 31, 31), 31, this.f67422c);
            Integer num = this.f67423d;
            int iHashCode = (iM2293d + (num == null ? 0 : num.hashCode())) * 31;
            Integer num2 = this.f67424e;
            int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
            Drawable drawable = this.f67425f;
            int iHashCode3 = (iHashCode2 + (drawable == null ? 0 : drawable.hashCode())) * 31;
            Drawable drawable2 = this.f67426g;
            int iHashCode4 = (iHashCode3 + (drawable2 == null ? 0 : drawable2.hashCode())) * 31;
            AbstractC21428a abstractC21428a = this.f67427h;
            int iHashCode5 = (iHashCode4 + (abstractC21428a == null ? 0 : abstractC21428a.hashCode())) * 31;
            List<String> list = this.f67428i;
            return Boolean.hashCode(this.f67429j) + ((iHashCode5 + (list != null ? list.hashCode() : 0)) * 31);
        }

        public final String toString() {
            List<String> list = this.f67428i;
            String strM14454j0 = list != null ? C10083v.m14454j0(list, null, null, null, null, 63) : null;
            String strM14454j1 = C10083v.m14454j0(this.f67422c, null, null, null, null, 63);
            StringBuilder sb2 = new StringBuilder("ArtworkCover(playlistTitle=");
            sb2.append(this.f67420a);
            sb2.append(", backgroundColor=");
            sb2.append(this.f67424e);
            sb2.append(", artworkExpression=");
            sb2.append(this.f67421b);
            sb2.append(", backgroundDrawable=");
            sb2.append(this.f67425f);
            sb2.append(", foregroundDrawable=");
            sb2.append(this.f67426g);
            sb2.append(", textColor=");
            sb2.append(this.f67423d);
            sb2.append(", legacyArtwork=");
            sb2.append(strM14454j0);
            sb2.append(", colors=");
            return C2446B.m3847a(sb2, strM14454j1, ")");
        }
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 n7.a$b[], still in use, count: 1, list:
      (r0v1 n7.a$b[]) from 0x006c: INVOKE (r0v1 n7.a$b[]) STATIC call: com.google.android.gms.internal.measurement.h0.e(java.lang.Enum[]):hi.b A[MD:(java.lang.Enum[]):hi.b (m), WRAPPED] (LINE:109)
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: renamed from: n7.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        EXPRESSION_0(0),
        EXPRESSION_1(1),
        EXPRESSION_2(2),
        EXPRESSION_3(3),
        EXPRESSION_4(4),
        EXPRESSION_5(5),
        EXPRESSION_6(6),
        EXPRESSION_7(7),
        EXPRESSION_8(8),
        EXPRESSION_9(9);

        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
        private final int value;

        static {
            $ENTRIES = C17167h0.m21477e(bVarArr);
        }

        public b(int i10) {
            super(str, i);
            this.value = i10;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }

        /* JADX INFO: renamed from: a */
        public final int m27361a() {
            return this.value;
        }
    }

    /* JADX INFO: renamed from: n7.a$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final float f67430a;

        /* JADX INFO: renamed from: b */
        public final float f67431b;

        /* JADX INFO: renamed from: c */
        public final float f67432c;

        public c(float f10, float f11, float f12) {
            this.f67430a = f10;
            this.f67431b = f11;
            this.f67432c = f12;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return Float.compare(this.f67430a, cVar.f67430a) == 0 && Float.compare(this.f67431b, cVar.f67431b) == 0 && Float.compare(this.f67432c, cVar.f67432c) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(this.f67432c) + C1361g.m2290b(this.f67431b, Float.hashCode(this.f67430a) * 31, 31);
        }

        public final String toString() {
            return "HSB(hue=" + this.f67430a + ", saturation=" + this.f67431b + ", brightness=" + this.f67432c + ")";
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: n7.a$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
        private static final /* synthetic */ d[] $VALUES;
        public static final d CUSTOM_ARTWORK;
        public static final d FOUR_UP;
        public static final d GENERATED_ARTWORK;
        public static final d NONE;

        static {
            d dVar = new d("NONE", 0);
            NONE = dVar;
            d dVar2 = new d("CUSTOM_ARTWORK", 1);
            CUSTOM_ARTWORK = dVar2;
            d dVar3 = new d("FOUR_UP", 2);
            FOUR_UP = dVar3;
            d dVar4 = new d("GENERATED_ARTWORK", 3);
            GENERATED_ARTWORK = dVar4;
            d[] dVarArr = {dVar, dVar2, dVar3, dVar4};
            $VALUES = dVarArr;
            $ENTRIES = C17167h0.m21477e(dVarArr);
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

    /* JADX INFO: renamed from: n7.a$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t9, T t10) {
            return C13017o.m16732g(Float.valueOf(((c) t10).f67432c), Float.valueOf(((c) t9).f67432c));
        }
    }

    static {
        C19965G.f64588a.mo26494b(C20765a.class).mo26515i();
    }

    /* JADX INFO: renamed from: a */
    public static String m27357a(int i10) {
        return String.format("#%06X", Arrays.copyOf(new Object[]{Integer.valueOf(i10 & 16777215)}, 1));
    }

    @SuppressLint({"ResourceType"})
    /* JADX INFO: renamed from: b */
    public static final List<String> m27358b(MediaEntity mediaEntity) {
        String[] artworkJoeColors = mediaEntity.getArtworkJoeColors();
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
        String artworkBGColor = mediaEntity.getArtworkBGColor();
        C20765a c20765a = f67419a;
        if (artworkBGColor == null || artworkJoeColors.length < 3) {
            int color = contextM15193a.getColor(R.color.playlist_cover_default_bgcolor);
            c20765a.getClass();
            return C10076o.m14390t(m27357a(color), m27357a(contextM15193a.getColor(R.color.playlist_cover_default_text_color1)), m27357a(contextM15193a.getColor(R.color.playlist_cover_default_text_color2)), m27357a(contextM15193a.getColor(R.color.playlist_cover_default_text_color3)));
        }
        List listM14390t = C10076o.m14390t(C0001b.m5e("#", mediaEntity.getArtworkBGColor()), C0001b.m5e("#", artworkJoeColors[0]), C0001b.m5e("#", artworkJoeColors[1]), C0001b.m5e("#", artworkJoeColors[2]));
        ArrayList<c> arrayList = new ArrayList();
        Iterator it = listM14390t.iterator();
        while (it.hasNext()) {
            float[] fArr = new float[3];
            Color.colorToHSV(Color.parseColor((String) it.next()), fArr);
            arrayList.add(new c(fArr[0], fArr[1], fArr[2]));
        }
        List<c> listM14390t2 = C10076o.m14390t(new c(0.0f, 0.0f, 0.93f), new c(0.0f, 0.0f, 0.73f), new c(0.0f, 0.0f, 0.23f), new c(0.0f, 0.0f, 0.07f));
        List listM14390t3 = C10076o.m14390t(new c(0.0f, 0.35f, 0.95f), new c(0.0f, 0.75f, 1.0f), new c(0.0f, 1.0f, 0.7f), new c(0.0f, 1.0f, 0.25f));
        if (!arrayList.isEmpty()) {
            for (c cVar : arrayList) {
                float f10 = cVar.f67431b;
                if (f10 > 0.03f) {
                    float f11 = cVar.f67432c;
                    if (f10 > 0.1f || (f11 > 0.25f && f11 < 0.75f)) {
                        if (f11 > 0.06f) {
                            List listM14418E0 = C10083v.m14418E0(arrayList, new e());
                            ArrayList arrayList2 = new ArrayList(C10077p.m14397A(listM14418E0, 10));
                            int i10 = 0;
                            for (Object obj : listM14418E0) {
                                int i11 = i10 + 1;
                                if (i10 < 0) {
                                    C10076o.m14396z();
                                    throw null;
                                }
                                arrayList2.add(new c(((c) obj).f67430a, ((c) listM14390t3.get(i10)).f67431b, ((c) listM14390t3.get(i10)).f67432c));
                                i10 = i11;
                            }
                            listM14390t2 = arrayList2;
                            break;
                        }
                    }
                }
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (c cVar2 : listM14390t2) {
            int iHSVToColor = Color.HSVToColor(new float[]{C22829a.m29134b(cVar2.f67430a), cVar2.f67431b, cVar2.f67432c});
            c20765a.getClass();
            String strM27357a = m27357a(iHSVToColor);
            arrayList3.size();
            arrayList3.add(strM27357a);
        }
        return arrayList3;
    }

    /* JADX INFO: renamed from: c */
    public static int m27359c(int i10, List list) {
        Object obj = null;
        if (list != null) {
            for (Object obj2 : list) {
                if (((a) obj2).f67421b == i10) {
                    obj = obj2;
                    break;
                }
            }
            obj = (a) obj;
        }
        if (obj == null) {
            return 0;
        }
        return list.indexOf(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public static ArrayList m27360d(Context context, String str, List colors, InterfaceC2854a interfaceC2854a, d initState, String str2, List list, boolean z10) {
        List listM568l;
        List list2;
        Drawable colorDrawable;
        CoverArtworkRecipe coverArtworkRecipeMo3697v;
        C19981l.m26525g(colors, "colors");
        C19981l.m26525g(initState, "initState");
        ArrayList arrayList = new ArrayList();
        d dVar = d.CUSTOM_ARTWORK;
        if (initState == dVar) {
            listM568l = str2 != null ? C0354c.m568l(str2) : null;
            if (listM568l == null) {
                listM568l = list;
            }
        } else {
            listM568l = null;
        }
        ArrayList arrayList2 = arrayList;
        a aVar = new a(null, b.EXPRESSION_0.m27361a(), colors, null, listM568l != null ? null : Integer.valueOf(context.getColor(R.color.playlist_cover_photo_background)), null, null, null, listM568l, C13449BR.isFirst);
        if (!z10 || initState == dVar) {
            arrayList2.add(aVar);
        }
        if (initState == d.FOUR_UP) {
            list2 = colors;
            arrayList2.add(new a(null, -1, list2, null, null, null, null, null, list == null ? str2 != null ? C0354c.m568l(str2) : null : list, 753));
        } else {
            list2 = colors;
        }
        if (!list2.isEmpty()) {
            C18447d c18447d = new C18447d(context, null, 0);
            c18447d.setIncomingColors(list2);
            C18444a c18444a = new C18444a(new Drawable[0]);
            float dimension = context.getResources().getDimension(R.dimen.artwork_container_size);
            int i10 = (int) dimension;
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i10, i10, config);
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(i10, i10, config);
            Bitmap bitmapCreateBitmap3 = Bitmap.createBitmap(i10, i10, config);
            Bitmap bitmapCreateBitmap4 = Bitmap.createBitmap(i10, i10, config);
            float f10 = dimension / 2.0f;
            Canvas canvas = new Canvas(bitmapCreateBitmap2);
            Canvas canvas2 = new Canvas(bitmapCreateBitmap);
            Canvas canvas3 = new Canvas(bitmapCreateBitmap3);
            float f11 = -30;
            canvas3.rotate(f11, f10, f10);
            Canvas canvas4 = new Canvas(bitmapCreateBitmap4);
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.expression_2_bottom_oval_width);
            int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.expression_2_bottom_oval_height);
            SweepGradient sweepGradient = new SweepGradient(f10, f10, new int[]{Color.parseColor((String) list2.get(2)), Color.parseColor((String) list2.get(2)), Color.parseColor((String) list2.get(3)), Color.parseColor((String) list2.get(3)), Color.parseColor((String) list2.get(0)), Color.parseColor((String) list2.get(0)), Color.parseColor((String) list2.get(3)), Color.parseColor((String) list2.get(3)), Color.parseColor((String) list2.get(2)), Color.parseColor((String) list2.get(2)), Color.parseColor((String) list2.get(3)), C18445b.m24589a(Color.parseColor((String) list2.get(3)), 80), C18445b.m24589a(Color.parseColor((String) list2.get(3)), 50), C18445b.m24589a(Color.parseColor((String) list2.get(3)), 50), C18445b.m24589a(Color.parseColor((String) list2.get(3)), 80), Color.parseColor((String) list2.get(3)), Color.parseColor((String) list2.get(2)), Color.parseColor((String) list2.get(2))}, new float[]{0.0f, 0.02f, 0.08f, 0.14f, 0.31f, 0.34f, 0.41f, 0.43f, 0.48f, 0.53f, 0.57f, 0.62f, 0.81f, 0.84f, 0.91f, 0.93f, 0.98f, 1.0f});
            Paint paint = new Paint(4);
            paint.setShader(sweepGradient);
            float f12 = 2;
            float f13 = dimension / f12;
            canvas2.drawCircle(f13, f13, dimension, paint);
            float f14 = dimensionPixelSize / 2;
            float f15 = dimensionPixelSize2 / 2;
            RectF rectF = new RectF(f10 - f14, f10 - f15, f10 + f14, f15 + f10);
            canvas.rotate(f11, f10, f10);
            Paint paint2 = new Paint(1);
            paint2.setColor(-16777216);
            canvas.drawOval(rectF, paint2);
            Paint paint3 = new Paint(1);
            paint3.setColor(-16777216);
            canvas4.drawBitmap(bitmapCreateBitmap2, 0.0f, 0.0f, paint3);
            paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
            canvas4.drawBitmap(bitmapCreateBitmap, 0.0f, 0.0f, paint3);
            paint3.setXfermode(null);
            float dimensionPixelSize3 = context.getResources().getDimensionPixelSize(R.dimen.expression_2_middle_oval_width) / 2;
            float dimensionPixelSize4 = context.getResources().getDimensionPixelSize(R.dimen.expression_2_middle_oval_height) / 2;
            RectF rectF2 = new RectF(f10 - dimensionPixelSize3, f10 - dimensionPixelSize4, dimensionPixelSize3 + f10, f10 + dimensionPixelSize4);
            Paint paint4 = new Paint(1);
            paint4.setColor(C18445b.m24589a(Color.parseColor((String) list2.get(3)), 55));
            Paint.Style style = Paint.Style.FILL;
            paint4.setStyle(style);
            paint4.setMaskFilter(new BlurMaskFilter(170.0f, BlurMaskFilter.Blur.NORMAL));
            canvas3.drawOval(rectF2, paint4);
            Paint paint5 = new Paint(1);
            paint5.setColor(Color.parseColor((String) list2.get(0)));
            paint5.setStyle(style);
            canvas3.drawOval(rectF2, paint5);
            int dimensionPixelSize5 = context.getResources().getDimensionPixelSize(R.dimen.artwork_container_size);
            int dimensionPixelSize6 = context.getResources().getDimensionPixelSize(R.dimen.artwork_container_size);
            int[] iArr = {Color.parseColor((String) list2.get(3)), 0};
            float f16 = dimensionPixelSize5 / 2;
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            RadialGradient radialGradient = new RadialGradient(f16, 0.0f, f16, iArr, (float[]) null, tileMode);
            Paint paint6 = new Paint(1);
            paint6.setDither(true);
            paint6.setShader(radialGradient);
            canvas3.drawRect(new RectF(0.0f, 0.0f, dimensionPixelSize5, dimensionPixelSize6), paint6);
            canvas4.drawBitmap(bitmapCreateBitmap3, 0.0f, 0.0f, (Paint) null);
            bitmapCreateBitmap.recycle();
            bitmapCreateBitmap2.recycle();
            bitmapCreateBitmap3.recycle();
            C18446c c18446c = new C18446c(context, list2);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setOrientation(GradientDrawable.Orientation.TL_BR);
            gradientDrawable.setColors(new int[]{Color.parseColor((String) list2.get(3)), Color.parseColor((String) list2.get(3)), Color.parseColor((String) list2.get(0)), Color.parseColor((String) list2.get(0))}, new float[]{0.0f, 0.25f, 0.75f, 1.0f});
            c18444a.addLayer(gradientDrawable);
            a aVar2 = new a(str, b.EXPRESSION_9.m27361a(), list2, -1, null, null, null, c18447d, null, 880);
            int color = Color.parseColor((String) list2.get(0));
            float dimension2 = context.getResources().getDimension(R.dimen.artwork_container_size);
            int i11 = (int) dimension2;
            Bitmap bitmapCreateBitmap5 = Bitmap.createBitmap(i11, i11, config);
            Canvas canvas5 = new Canvas(bitmapCreateBitmap5);
            double radians = Math.toRadians(135.0d);
            double d10 = dimension2;
            float fCos = (float) (Math.cos(radians) * d10);
            float fSin = (float) (Math.sin(radians) * d10);
            Shader.TileMode tileMode2 = Shader.TileMode.REPEAT;
            LinearGradient linearGradient = new LinearGradient(dimension2, dimension2, fCos, fSin, new int[]{Color.parseColor((String) list2.get(3)), Color.parseColor((String) list2.get(0))}, new float[]{0.1f, 1.0f}, tileMode2);
            Paint paint7 = new Paint();
            paint7.setShader(linearGradient);
            canvas5.drawRect(new RectF(0.0f, 0.0f, dimension2, dimension2), paint7);
            RadialGradient radialGradient2 = new RadialGradient(dimension2, dimension2, dimension2, new int[]{Color.parseColor((String) list2.get(3)), Color.parseColor((String) list2.get(3)), 0}, new float[]{0.0f, 0.1f, 1.0f}, tileMode);
            Paint paint8 = new Paint();
            paint8.setShader(radialGradient2);
            canvas5.drawRect(new RectF(0.0f, 0.0f, dimension2, dimension2), paint8);
            RadialGradient radialGradient3 = new RadialGradient(0.0f, dimension2, dimension2, new int[]{Color.parseColor((String) list2.get(1)), 0, 0}, new float[]{0.0f, 0.9f, 1.0f}, tileMode);
            Paint paint9 = new Paint();
            paint9.setShader(radialGradient3);
            canvas5.drawRect(new RectF(0.0f, 0.0f, dimension2, dimension2), paint9);
            RadialGradient radialGradient4 = new RadialGradient(dimension2, 0.0f, dimension2, new int[]{Color.parseColor((String) list2.get(1)), 0, 0}, new float[]{0.0f, 0.9f, 1.0f}, tileMode);
            Paint paint10 = new Paint();
            paint10.setShader(radialGradient4);
            canvas5.drawRect(new RectF(0.0f, 0.0f, dimension2, dimension2), paint10);
            RadialGradient radialGradient5 = new RadialGradient(0.0f, 0.0f, dimension2, new int[]{Color.parseColor((String) list2.get(0)), 0}, new float[]{0.0f, 1.0f}, tileMode);
            Paint paint11 = new Paint();
            paint11.setShader(radialGradient5);
            canvas5.drawRect(new RectF(0.0f, 0.0f, dimension2, dimension2), paint11);
            Resources resources = context.getResources();
            C19981l.m26524f(resources, "getResources(...)");
            a aVar3 = new a(str, b.EXPRESSION_1.m27361a(), list2, -16777216, Integer.valueOf(color), null, new BitmapDrawable(resources, bitmapCreateBitmap5), null, null, 928);
            Resources resources2 = context.getResources();
            C19981l.m26524f(resources2, "getResources(...)");
            a aVar4 = new a(str, b.EXPRESSION_2.m27361a(), colors, -1, null, c18444a, new BitmapDrawable(resources2, bitmapCreateBitmap4), null, null, 912);
            int color2 = Color.parseColor((String) colors.get(3));
            float dimension3 = context.getResources().getDimension(R.dimen.artwork_container_size);
            int i12 = (int) dimension3;
            Bitmap bitmapCreateBitmap6 = Bitmap.createBitmap(i12, i12, config);
            Canvas canvas6 = new Canvas(bitmapCreateBitmap6);
            float f17 = dimension3 / f12;
            int[] iArr2 = {Color.parseColor((String) colors.get(0)), Color.parseColor((String) colors.get(0)), Color.parseColor((String) colors.get(1)), Color.parseColor((String) colors.get(2)), Color.parseColor((String) colors.get(1)), Color.parseColor((String) colors.get(1))};
            int[] iArr3 = {Color.parseColor((String) colors.get(1)), Color.parseColor((String) colors.get(1)), Color.parseColor((String) colors.get(2)), Color.parseColor((String) colors.get(1)), Color.parseColor((String) colors.get(0)), Color.parseColor((String) colors.get(0))};
            LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, dimension3, iArr2, new float[]{0.0f, 0.16f, 0.31f, 0.5f, 0.8f, 1.0f}, tileMode2);
            Paint paint12 = new Paint();
            paint12.setShader(linearGradient2);
            canvas6.drawRect(new RectF(0.0f, 0.0f, f17, dimension3), paint12);
            LinearGradient linearGradient3 = new LinearGradient(0.0f, 0.0f, 0.0f, dimension3, iArr3, new float[]{0.0f, 0.2f, 0.5f, 0.69f, 0.84f, 1.0f}, tileMode2);
            Paint paint13 = new Paint();
            paint13.setShader(linearGradient3);
            canvas6.drawRect(new RectF(f17, 0.0f, dimension3, dimension3), paint13);
            LinearGradient linearGradient4 = new LinearGradient(0.0f, 0.0f, 0.0f, f17, new int[]{Color.parseColor((String) colors.get(0)), 0}, new float[]{0.0f, 1.0f}, tileMode2);
            Paint paint14 = new Paint();
            paint14.setShader(linearGradient4);
            canvas6.drawRect(new RectF(0.0f, 0.0f, dimension3, f17), paint14);
            Resources resources3 = context.getResources();
            C19981l.m26524f(resources3, "getResources(...)");
            a aVar5 = new a(str, b.EXPRESSION_3.m27361a(), colors, -16777216, Integer.valueOf(color2), null, new BitmapDrawable(resources3, bitmapCreateBitmap6), null, null, 928);
            int color3 = Color.parseColor((String) colors.get(3));
            float dimension4 = context.getResources().getDimension(R.dimen.artwork_container_size);
            int i13 = (int) dimension4;
            Bitmap bitmapCreateBitmap7 = Bitmap.createBitmap(i13, i13, config);
            Canvas canvas7 = new Canvas(bitmapCreateBitmap7);
            float dimension5 = context.getResources().getDimension(R.dimen.expression_4_rectangles_width);
            Float[] fArr = {Float.valueOf(context.getResources().getDimension(R.dimen.expression_4_rectangle1_height)), Float.valueOf(context.getResources().getDimension(R.dimen.expression_4_rectangle2_height)), Float.valueOf(context.getResources().getDimension(R.dimen.expression_4_rectangle3_height)), Float.valueOf(context.getResources().getDimension(R.dimen.expression_4_rectangle4_height)), Float.valueOf(context.getResources().getDimension(R.dimen.expression_4_rectangle5_height)), Float.valueOf(context.getResources().getDimension(R.dimen.expression_4_rectangle6_height)), Float.valueOf(context.getResources().getDimension(R.dimen.expression_4_rectangle7_height)), Float.valueOf(context.getResources().getDimension(R.dimen.expression_4_rectangle8_height)), Float.valueOf(context.getResources().getDimension(R.dimen.expression_4_rectangle9_height))};
            float[][] fArr2 = {new float[]{0.0f, 0.5f, 1.0f}, new float[]{0.0f, 0.49f, 0.99f}, new float[]{0.0f, 0.45f, 1.0f}, new float[]{0.0f, 0.49f, 0.98f}, new float[]{0.0f, 0.59f, 0.98f}, new float[]{0.0f, 0.59f, 0.98f}, new float[]{0.0f, 0.64f, 0.98f}, new float[]{0.0f, 0.59f, 0.98f}, new float[]{0.0f, 0.59f, 0.98f}};
            int[] iArr4 = {Color.parseColor((String) colors.get(0)), Color.parseColor((String) colors.get(1)), 0};
            for (int i14 = 0; i14 < 9; i14++) {
                float fFloatValue = dimension4 - fArr[i14].floatValue();
                LinearGradient linearGradient5 = new LinearGradient(0.0f, dimension4, 0.0f, fFloatValue, iArr4, fArr2[i14], Shader.TileMode.REPEAT);
                Paint paint15 = new Paint();
                paint15.setShader(linearGradient5);
                float f18 = i14 * dimension5;
                canvas7.drawRect(new RectF(f18, fFloatValue, f18 + dimension5, dimension4), paint15);
            }
            Resources resources4 = context.getResources();
            C19981l.m26524f(resources4, "getResources(...)");
            a aVar6 = new a(str, b.EXPRESSION_4.m27361a(), colors, -1, Integer.valueOf(color3), null, new BitmapDrawable(resources4, bitmapCreateBitmap7), null, null, 928);
            float f19 = c18446c.f59630c;
            int i15 = (int) f19;
            Bitmap.Config config2 = Bitmap.Config.ARGB_8888;
            Bitmap bitmapCreateBitmap8 = Bitmap.createBitmap(i15, i15, config2);
            Canvas canvas8 = new Canvas(bitmapCreateBitmap8);
            Paint paint16 = new Paint();
            List<String> list3 = c18446c.f59629b;
            float f20 = f19 / f12;
            SweepGradient sweepGradient2 = new SweepGradient(f20, f20, new int[]{Color.parseColor(list3.get(0)), Color.parseColor(list3.get(2)), Color.parseColor(list3.get(3)), Color.parseColor(list3.get(0)), Color.parseColor(list3.get(2)), Color.parseColor(list3.get(3))}, new float[]{0.0f, 0.245f, 0.4987f, 0.4989f, 0.7499f, 0.99999f});
            Matrix matrix = new Matrix();
            matrix.preRotate(-44.44f, f20, f20);
            sweepGradient2.setLocalMatrix(matrix);
            paint16.setShader(sweepGradient2);
            float f21 = -c18446c.f59632e;
            float f22 = c18446c.f59631d;
            canvas8.drawRect(new RectF(f21, f21, f22, f22), paint16);
            Shader.TileMode tileMode3 = Shader.TileMode.REPEAT;
            LinearGradient linearGradient6 = new LinearGradient(0.0f, 0.0f, 0.0f, f20, new int[]{Color.parseColor(list3.get(0)), 0}, new float[]{0.0f, 1.0f}, tileMode3);
            Paint paint17 = new Paint();
            paint17.setShader(linearGradient6);
            canvas8.drawRect(new RectF(0.0f, 0.0f, f19, f20), paint17);
            Resources resources5 = c18446c.f59628a.getResources();
            C19981l.m26524f(resources5, "getResources(...)");
            a aVar7 = new a(str, b.EXPRESSION_5.m27361a(), colors, -16777216, null, new BitmapDrawable(resources5, bitmapCreateBitmap8), null, null, null, 976);
            float dimension6 = context.getResources().getDimension(R.dimen.artwork_container_size);
            float dimension7 = context.getResources().getDimension(R.dimen.artwork_container_size);
            int i16 = (int) dimension7;
            Bitmap bitmapCreateBitmap9 = Bitmap.createBitmap(i16, i16, config2);
            Canvas canvas9 = new Canvas(bitmapCreateBitmap9);
            LinearGradient linearGradient7 = new LinearGradient(0.0f, 0.0f, 0.0f, dimension7, new int[]{Color.parseColor((String) colors.get(3)), Color.parseColor((String) colors.get(0)), Color.parseColor((String) colors.get(1))}, new float[]{0.0f, 0.7f, 1.0f}, tileMode3);
            Paint paint18 = new Paint();
            paint18.setShader(linearGradient7);
            canvas9.drawRect(new RectF(0.0f, 0.0f, dimension7, dimension7), paint18);
            if (Build.VERSION.SDK_INT >= 31) {
                Paint paint19 = new Paint();
                Color colorValueOf = Color.valueOf(Color.parseColor((String) colors.get(3)));
                C19981l.m26524f(colorValueOf, "valueOf(...)");
                Color colorValueOf2 = Color.valueOf(Color.parseColor((String) colors.get(3)));
                C19981l.m26524f(colorValueOf2, "valueOf(...)");
                Color colorValueOf3 = Color.valueOf(Color.parseColor((String) colors.get(3)));
                C19981l.m26524f(colorValueOf3, "valueOf(...)");
                ColorSpace.Named named = ColorSpace.Named.SRGB;
                ColorSpace colorSpace = ColorSpace.get(named);
                C19981l.m26524f(colorSpace, "get(...)");
                long[] jArr = {Color.pack(colorValueOf.red(), colorValueOf.green(), colorValueOf.blue(), 1.0f, colorSpace), Color.pack(colorValueOf2.red(), colorValueOf2.green(), colorValueOf2.blue(), 1.0f, colorSpace), Color.pack(colorValueOf3.red(), colorValueOf3.green(), colorValueOf3.blue(), 0.0f, colorSpace)};
                float dimension8 = context.getResources().getDimension(R.dimen.expression6_bottom_start_x);
                float dimension9 = context.getResources().getDimension(R.dimen.expression6_bottom_start_y);
                float dimension10 = context.getResources().getDimension(R.dimen.expression6_bottom_start_radius);
                float dimension11 = dimension6 - context.getResources().getDimension(R.dimen.expression_6_bottom_end_x);
                float dimension12 = context.getResources().getDimension(R.dimen.expression_6_bottom_end_y);
                float dimension13 = context.getResources().getDimension(R.dimen.expression_6_bottom_end_radius);
                Shader.TileMode tileMode4 = Shader.TileMode.CLAMP;
                paint19.setShader(C2480T.m3954a(dimension8, dimension9, dimension10, dimension11, dimension12, dimension13, jArr, new float[]{0.0f, 0.8f, 1.0f}));
                float f23 = dimension7 / f12;
                canvas9.drawCircle(f23, f23, f23, paint19);
                Paint paint20 = new Paint();
                Color colorValueOf4 = Color.valueOf(Color.parseColor((String) colors.get(0)));
                Color colorValueOf5 = Color.valueOf(Color.parseColor((String) colors.get(0)));
                Color colorValueOf6 = Color.valueOf(Color.parseColor((String) colors.get(3)));
                Color colorValueOf7 = Color.valueOf(Color.parseColor((String) colors.get(3)));
                C19981l.m26524f(colorValueOf7, "valueOf(...)");
                ColorSpace colorSpace2 = ColorSpace.get(named);
                paint20.setShader(C2480T.m3954a(context.getResources().getDimension(R.dimen.expression6_upper_start_x), context.getResources().getDimension(R.dimen.expression6_upper_start_y), context.getResources().getDimension(R.dimen.expression6_upper_start_radius), dimension6 - context.getResources().getDimension(R.dimen.expression_6_upper_end_x), context.getResources().getDimension(R.dimen.expression_6_upper_end_y), context.getResources().getDimension(R.dimen.expression_6_upper_end_radius), new long[]{Color.pack(colorValueOf4.red(), colorValueOf4.green(), colorValueOf4.blue(), 1.0f, colorSpace2), Color.pack(colorValueOf5.red(), colorValueOf5.green(), colorValueOf5.blue(), 1.0f, colorSpace2), Color.pack(colorValueOf6.red(), colorValueOf6.green(), colorValueOf6.blue(), 0.0f, colorSpace2), Color.pack(colorValueOf7.red(), colorValueOf7.green(), colorValueOf7.blue(), 0.0f, colorSpace2)}, new float[]{0.0f, 0.45f, 0.8f, 1.0f}));
                canvas9.drawCircle(f23, f23, f23, paint20);
            } else {
                int color4 = Color.parseColor((String) colors.get(3));
                int iArgb = Color.argb(255, Color.red(color4), Color.green(color4), Color.blue(color4));
                int[] iArr5 = {iArgb, iArgb, Color.argb(0, Color.red(color4), Color.green(color4), Color.blue(color4))};
                Paint paint21 = new Paint();
                Shader.TileMode tileMode5 = Shader.TileMode.CLAMP;
                paint21.setShader(new RadialGradient(context.getResources().getDimension(R.dimen.expression_6_older_circle1_x_y), context.getResources().getDimension(R.dimen.expression_6_older_circle1_x_y), context.getResources().getDimension(R.dimen.expression_6_older_circle1_radius), iArr5, new float[]{0.0f, 0.75f, 1.0f}, tileMode5));
                float f24 = dimension7 / f12;
                canvas9.drawCircle(f24, f24, f24, paint21);
                Paint paint22 = new Paint();
                paint22.setColor(iArgb);
                canvas9.drawCircle(context.getResources().getDimension(R.dimen.expression_6_older_circle2_x), context.getResources().getDimension(R.dimen.expression_6_older_circle2_y), context.getResources().getDimension(R.dimen.expression_6_older_circle2_radius), paint22);
                int color5 = Color.parseColor((String) colors.get(0));
                int iArgb2 = Color.argb(255, Color.red(color5), Color.green(color5), Color.blue(color5));
                int[] iArr6 = {iArgb2, iArgb2, Color.argb(0, Color.red(color5), Color.green(color5), Color.blue(color5))};
                Paint paint23 = new Paint();
                paint23.setShader(new RadialGradient(context.getResources().getDimension(R.dimen.expression_6_older_circle3_x), context.getResources().getDimension(R.dimen.expression_6_older_circle3_y), context.getResources().getDimension(R.dimen.expression_6_older_circle3_radius), iArr6, new float[]{0.0f, 0.35f, 1.0f}, tileMode5));
                canvas9.drawOval(new RectF(0.0f, context.getResources().getDimension(R.dimen.expression_6_older_circle3_oval_y), dimension7, context.getResources().getDimension(R.dimen.expression_6_older_circle3_radius) + context.getResources().getDimension(R.dimen.expression_6_older_circle3_y)), paint23);
                Paint paint24 = new Paint();
                paint24.setColor(iArgb2);
                canvas9.drawCircle(context.getResources().getDimension(R.dimen.expression_6_older_circle4_x), context.getResources().getDimension(R.dimen.expression_6_older_circle4_y), context.getResources().getDimension(R.dimen.expression_6_older_circle4_radius), paint24);
            }
            Resources resources6 = context.getResources();
            C19981l.m26524f(resources6, "getResources(...)");
            a aVar8 = new a(str, b.EXPRESSION_6.m27361a(), colors, -1, null, new BitmapDrawable(resources6, bitmapCreateBitmap9), null, null, null, 976);
            float dimension14 = context.getResources().getDimension(R.dimen.artwork_container_size);
            int i17 = (int) dimension14;
            Bitmap bitmapCreateBitmap10 = Bitmap.createBitmap(i17, i17, config2);
            Canvas canvas10 = new Canvas(bitmapCreateBitmap10);
            Pair<Pair<Float, Float>, Pair<Float, Float>> pairM19455w = C15566i1.m19455w(dimension14, dimension14, 111);
            Object first = ((Pair) pairM19455w.first).first;
            C19981l.m26524f(first, "first");
            float fFloatValue2 = ((Number) first).floatValue();
            Object second = ((Pair) pairM19455w.first).second;
            C19981l.m26524f(second, "second");
            float fFloatValue3 = ((Number) second).floatValue();
            Object first2 = ((Pair) pairM19455w.second).first;
            C19981l.m26524f(first2, "first");
            float fFloatValue4 = ((Number) first2).floatValue();
            Object second2 = ((Pair) pairM19455w.second).second;
            C19981l.m26524f(second2, "second");
            LinearGradient linearGradient8 = new LinearGradient(fFloatValue2, fFloatValue3, fFloatValue4, ((Number) second2).floatValue(), new int[]{Color.parseColor((String) colors.get(0)), Color.parseColor((String) colors.get(0)), Color.parseColor((String) colors.get(1)), Color.parseColor((String) colors.get(3))}, new float[]{0.0f, 0.19f, 0.69f, 1.0f}, tileMode3);
            Paint paint25 = new Paint(1);
            paint25.setShader(linearGradient8);
            paint25.setDither(true);
            canvas10.drawRect(new RectF(0.0f, 0.0f, dimension14, dimension14), paint25);
            Resources resources7 = context.getResources();
            C19981l.m26524f(resources7, "getResources(...)");
            BitmapDrawable bitmapDrawable = new BitmapDrawable(resources7, bitmapCreateBitmap10);
            float dimension15 = context.getResources().getDimension(R.dimen.artwork_container_size);
            Drawable drawable = context.getDrawable(R.drawable.expression8_mask);
            if (drawable != null) {
                Bitmap bitmapCreateBitmap11 = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), config2);
                Canvas canvas11 = new Canvas(bitmapCreateBitmap11);
                drawable.setBounds(0, 0, canvas11.getWidth(), canvas11.getHeight());
                drawable.draw(canvas11);
                Bitmap bitmapCreateBitmap12 = Bitmap.createBitmap(bitmapCreateBitmap11.getWidth(), bitmapCreateBitmap11.getHeight(), config2);
                Canvas canvas12 = new Canvas(bitmapCreateBitmap12);
                canvas12.drawBitmap(bitmapCreateBitmap11, 0.0f, 0.0f, (Paint) null);
                Pair<Pair<Float, Float>, Pair<Float, Float>> pairM19455w2 = C15566i1.m19455w(dimension15, dimension15, 135);
                Object first3 = ((Pair) pairM19455w2.first).first;
                C19981l.m26524f(first3, "first");
                float fFloatValue5 = ((Number) first3).floatValue();
                Object second3 = ((Pair) pairM19455w2.first).second;
                C19981l.m26524f(second3, "second");
                float fFloatValue6 = ((Number) second3).floatValue();
                Object first4 = ((Pair) pairM19455w2.second).first;
                C19981l.m26524f(first4, "first");
                float fFloatValue7 = ((Number) first4).floatValue();
                Object second4 = ((Pair) pairM19455w2.second).second;
                C19981l.m26524f(second4, "second");
                LinearGradient linearGradient9 = new LinearGradient(fFloatValue5, fFloatValue6, fFloatValue7, ((Number) second4).floatValue(), new int[]{Color.parseColor((String) colors.get(0)), Color.parseColor((String) colors.get(0)), Color.parseColor((String) colors.get(1)), Color.parseColor((String) colors.get(3))}, new float[]{0.0f, 0.15f, 0.39f, 1.0f}, tileMode3);
                Paint paint26 = new Paint(1);
                paint26.setShader(linearGradient9);
                paint26.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
                paint26.setDither(true);
                canvas12.drawRect(new RectF(0.0f, 0.0f, dimension15, dimension15), paint26);
                paint26.setXfermode(null);
                int color6 = Color.parseColor((String) colors.get(1));
                float f25 = dimension15 / f12;
                LinearGradient linearGradient10 = new LinearGradient(0.0f, 0.0f, 0.0f, f25, new int[]{Color.parseColor((String) colors.get(0)), Color.argb(0, (color6 >> 16) & 255, (color6 >> 8) & 255, color6 & 255)}, new float[]{0.0f, 1.0f}, tileMode3);
                Paint paint27 = new Paint();
                paint27.setShader(linearGradient10);
                canvas12.drawRect(new RectF(0.0f, 0.0f, dimension15, f25), paint27);
                bitmapCreateBitmap11.recycle();
                Resources resources8 = context.getResources();
                C19981l.m26524f(resources8, "getResources(...)");
                colorDrawable = new BitmapDrawable(resources8, bitmapCreateBitmap12);
            } else {
                colorDrawable = new ColorDrawable(0);
            }
            a aVar9 = new a(str, b.EXPRESSION_7.m27361a(), colors, -16777216, null, bitmapDrawable, colorDrawable, null, null, 912);
            float dimension16 = context.getResources().getDimension(R.dimen.artwork_container_size);
            int i18 = (int) dimension16;
            Bitmap bitmapCreateBitmap13 = Bitmap.createBitmap(i18, i18, config2);
            Canvas canvas13 = new Canvas(bitmapCreateBitmap13);
            int color7 = Color.parseColor((String) colors.get(3));
            LinearGradient linearGradient11 = new LinearGradient(dimension16, dimension16, 0.0f, 0.0f, new int[]{Color.parseColor((String) colors.get(0)), Color.parseColor((String) colors.get(0)), Color.parseColor((String) colors.get(2)), Color.argb(((color7 >> 24) & 255) * 90, (color7 >> 16) & 255, (color7 >> 8) & 255, color7 & 255), Color.parseColor((String) colors.get(3))}, new float[]{0.0f, 0.2f, 0.5f, 0.75f, 1.0f}, tileMode3);
            Paint paint28 = new Paint();
            paint28.setShader(linearGradient11);
            canvas13.drawRect(new RectF(0.0f, 0.0f, dimension16, dimension16), paint28);
            LinearGradient linearGradient12 = new LinearGradient(0.0f, 0.0f, 0.0f, dimension16, new int[]{Color.parseColor((String) colors.get(3)), 0}, new float[]{0.04f, 0.5f}, tileMode3);
            Paint paint29 = new Paint();
            paint29.setShader(linearGradient12);
            canvas13.drawRect(new RectF(0.0f, 0.0f, dimension16, dimension16), paint29);
            Resources resources9 = context.getResources();
            C19981l.m26524f(resources9, "getResources(...)");
            BitmapDrawable bitmapDrawable2 = new BitmapDrawable(resources9, bitmapCreateBitmap13);
            String color8 = (String) colors.get(3);
            C19981l.m26525g(color8, "color");
            int dimension17 = (int) context.getResources().getDimension(R.dimen.artwork_container_size);
            Bitmap bitmapCreateBitmap14 = Bitmap.createBitmap(dimension17, dimension17, config2);
            bitmapCreateBitmap14.eraseColor(0);
            Canvas canvas14 = new Canvas(bitmapCreateBitmap14);
            canvas14.drawColor(Color.parseColor(color8));
            Paint paint30 = new Paint(1);
            paint30.setStyle(Paint.Style.FILL);
            paint30.setColor(-1);
            paint30.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            float f26 = dimension17 / 6;
            canvas14.drawCircle(f26, f26, f26, paint30);
            float f27 = 3 * f26;
            canvas14.drawCircle(f26, f27, f26, paint30);
            float f28 = 5 * f26;
            canvas14.drawCircle(f26, f28, f26, paint30);
            canvas14.drawCircle(f27, f26, f26, paint30);
            canvas14.drawCircle(f27, f27, f26, paint30);
            canvas14.drawCircle(f27, f28, f26, paint30);
            canvas14.drawCircle(f28, f26, f26, paint30);
            canvas14.drawCircle(f28, f27, f26, paint30);
            canvas14.drawCircle(f28, f28, f26, paint30);
            paint30.setXfermode(null);
            Resources resources10 = context.getResources();
            C19981l.m26524f(resources10, "getResources(...)");
            ArrayList arrayListM14392v = C10076o.m14392v(aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8, aVar9, new a(str, b.EXPRESSION_8.m27361a(), colors, -1, null, bitmapDrawable2, new BitmapDrawable(resources10, bitmapCreateBitmap14), null, null, 912));
            Integer id2 = (interfaceC2854a == null || (coverArtworkRecipeMo3697v = interfaceC2854a.mo3697v()) == null) ? null : coverArtworkRecipeMo3697v.getId();
            if (id2 != null && z10 && initState == d.GENERATED_ARTWORK) {
                arrayList2.add(arrayListM14392v.get(id2.intValue() - 1));
                return arrayList2;
            }
            arrayList2 = arrayList2;
            if (!z10) {
                arrayList2.addAll(arrayListM14392v);
            }
        }
        return arrayList2;
    }
}
