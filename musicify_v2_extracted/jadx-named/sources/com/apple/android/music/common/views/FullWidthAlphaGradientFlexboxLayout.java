package com.apple.android.music.common.views;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.SparseArray;
import bi.C10085x;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.flexbox.FlexboxLayout;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p432Ud.C6755c;
import p679hi.InterfaceC18961a;
import p803oi.InterfaceC21233l;
import p922w2.C24290e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0019\u001aB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0017\u0010\u000e\u001a\f\u0012\b\u0012\u00060\rR\u00020\u00000\f¢\u0006\u0004\b\u000e\u0010\u000fR.\u0010\u0018\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u001b"}, m26487d2 = {"Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;", "Lcom/google/android/flexbox/FlexboxLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;", "getAllMasks", "()Ljava/util/List;", "Landroid/graphics/Paint;", "value", "V", "Landroid/graphics/Paint;", "getCanvasLayerPaint", "()Landroid/graphics/Paint;", "setCanvasLayerPaint", "(Landroid/graphics/Paint;)V", "canvasLayerPaint", CarrierLinkQueryParameters.ADAM_ID, "b", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class FullWidthAlphaGradientFlexboxLayout extends FlexboxLayout {

    /* JADX INFO: renamed from: W */
    public static final int[] f43523W = {-16777216, -16777216};

    /* JADX INFO: renamed from: T */
    public final SparseArray<C12077a> f43524T;

    /* JADX INFO: renamed from: U */
    public final SparseArray<C12077a> f43525U;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    public Paint canvasLayerPaint;

    /* JADX INFO: renamed from: com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class C12077a {

        /* JADX INFO: renamed from: a */
        public final int f43527a;

        /* JADX INFO: renamed from: b */
        public final int f43528b;

        /* JADX INFO: renamed from: c */
        public final int f43529c;

        /* JADX INFO: renamed from: d */
        public final int f43530d;

        /* JADX INFO: renamed from: e */
        public final Rect f43531e = new Rect();

        /* JADX INFO: renamed from: f */
        public final Paint f43532f;

        /* JADX INFO: renamed from: g */
        public int[] f43533g;

        /* JADX INFO: renamed from: h */
        public float[] f43534h;

        /* JADX INFO: renamed from: i */
        public float f43535i;

        /* JADX INFO: renamed from: j */
        public boolean f43536j;

        public C12077a(int i10, int i11, int i12, int i13) {
            this.f43527a = i10;
            this.f43528b = i11;
            this.f43529c = i12;
            this.f43530d = i13;
            Paint paint = new Paint(1);
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            this.f43532f = paint;
            this.f43533g = FullWidthAlphaGradientFlexboxLayout.f43523W;
            this.f43536j = true;
        }

        /* JADX INFO: renamed from: a */
        public final void m16139a(boolean z10) {
            this.f43535i = z10 ? 1.0f : 0.0f;
        }

        /* JADX INFO: renamed from: b */
        public final void m16140b(int[] colors, float[] fArr, Float f10) {
            C19981l.m26525g(colors, "colors");
            if (colors.length < 2) {
                throw new IllegalArgumentException("needs >= 2 number of colors");
            }
            if (fArr != null && colors.length != fArr.length) {
                throw new IllegalArgumentException("color and position arrays must be of equal length");
            }
            this.f43533g = colors;
            this.f43534h = fArr;
            if (f10 != null) {
                this.f43535i = f10.floatValue();
            }
            this.f43536j = true;
            FullWidthAlphaGradientFlexboxLayout.this.invalidate();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class EnumC12078b {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
        private static final /* synthetic */ EnumC12078b[] $VALUES;
        public static final EnumC12078b BOTTOM;
        public static final EnumC12078b TOP;

        static {
            EnumC12078b enumC12078b = new EnumC12078b("TOP", 0);
            TOP = enumC12078b;
            EnumC12078b enumC12078b2 = new EnumC12078b("BOTTOM", 1);
            BOTTOM = enumC12078b2;
            EnumC12078b[] enumC12078bArr = {enumC12078b, enumC12078b2};
            $VALUES = enumC12078bArr;
            $ENTRIES = C17167h0.m21477e(enumC12078bArr);
        }

        public EnumC12078b() {
            throw null;
        }

        public static EnumC12078b valueOf(String str) {
            return (EnumC12078b) Enum.valueOf(EnumC12078b.class, str);
        }

        public static EnumC12078b[] values() {
            return (EnumC12078b[]) $VALUES.clone();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullWidthAlphaGradientFlexboxLayout(Context context) {
        super(context);
        C19981l.m26525g(context, "context");
        this.f43524T = new SparseArray<>();
        this.f43525U = new SparseArray<>();
    }

    /* JADX INFO: renamed from: A */
    public static C12077a m16132A(FullWidthAlphaGradientFlexboxLayout fullWidthAlphaGradientFlexboxLayout) {
        EnumC12078b position = EnumC12078b.TOP;
        fullWidthAlphaGradientFlexboxLayout.getClass();
        C19981l.m26525g(position, "position");
        SparseArray<C12077a> sparseArray = fullWidthAlphaGradientFlexboxLayout.f43524T;
        if (sparseArray.size() != 0) {
            return sparseArray.valueAt(sparseArray.size() - 1);
        }
        if (position != EnumC12078b.BOTTOM) {
            return null;
        }
        SparseArray<C12077a> sparseArray2 = fullWidthAlphaGradientFlexboxLayout.f43525U;
        if (sparseArray2.size() != 0) {
            return sparseArray2.valueAt(sparseArray2.size() - 1);
        }
        return null;
    }

    /* JADX INFO: renamed from: B */
    public final Integer m16133B(int i10, EnumC12078b position) {
        C19981l.m26525g(position, "position");
        SparseArray<C12077a> sparseArray = position == EnumC12078b.TOP ? this.f43524T : this.f43525U;
        int size = sparseArray.size();
        for (int i11 = 0; i11 < size; i11++) {
            int iKeyAt = sparseArray.keyAt(i11);
            C12077a c12077aValueAt = sparseArray.valueAt(i11);
            int i12 = c12077aValueAt.f43529c;
            if (i10 <= c12077aValueAt.f43530d && i12 <= i10) {
                return Integer.valueOf(iKeyAt);
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        C19981l.m26525g(canvas, "canvas");
        int width = getWidth();
        int height = getHeight();
        if (getVisibility() != 8 && width != 0 && height != 0) {
            SparseArray<C12077a> sparseArray = this.f43524T;
            if (sparseArray.size() != 0) {
                SparseArray[] sparseArrayArr = {sparseArray, this.f43525U};
                for (int i10 = 0; i10 < 2; i10++) {
                    SparseArray sparseArray2 = sparseArrayArr[i10];
                    int i11 = 0;
                    while (i11 < sparseArray2.size()) {
                        int i12 = i11 + 1;
                        C12077a c12077a = (C12077a) sparseArray2.valueAt(i11);
                        if (c12077a.f43536j) {
                            FullWidthAlphaGradientFlexboxLayout fullWidthAlphaGradientFlexboxLayout = FullWidthAlphaGradientFlexboxLayout.this;
                            int width2 = fullWidthAlphaGradientFlexboxLayout.getWidth();
                            int i13 = c12077a.f43527a;
                            int paddingTop = i13 > 0 ? fullWidthAlphaGradientFlexboxLayout.getPaddingTop() + i13 : 0;
                            int paddingTop2 = fullWidthAlphaGradientFlexboxLayout.getPaddingTop() + c12077a.f43528b;
                            if (paddingTop2 == fullWidthAlphaGradientFlexboxLayout.getHeight() - fullWidthAlphaGradientFlexboxLayout.getPaddingBottom()) {
                                paddingTop2 = fullWidthAlphaGradientFlexboxLayout.getHeight();
                            }
                            c12077a.f43531e.set(0, paddingTop, width2, paddingTop2);
                            float f10 = paddingTop;
                            c12077a.f43532f.setShader(new LinearGradient(0, f10, width2, f10, c12077a.f43533g, c12077a.f43534h, Shader.TileMode.CLAMP));
                            c12077a.f43536j = false;
                        }
                        i11 = i12;
                    }
                }
                int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), this.canvasLayerPaint);
                super.dispatchDraw(canvas);
                for (int i14 = 0; i14 < 2; i14++) {
                    SparseArray sparseArray3 = sparseArrayArr[i14];
                    int i15 = 0;
                    while (i15 < sparseArray3.size()) {
                        int i16 = i15 + 1;
                        C12077a c12077a2 = (C12077a) sparseArray3.valueAt(i15);
                        Rect rect = c12077a2.f43531e;
                        if (rect.left < rect.right && rect.top < rect.bottom) {
                            canvas.drawRect(rect, c12077a2.f43532f);
                        }
                        i15 = i16;
                    }
                }
                canvas.restoreToCount(iSaveLayer);
                return;
            }
        }
        super.dispatchDraw(canvas);
    }

    public final List<C12077a> getAllMasks() {
        SparseArray<C12077a> sparseArray = this.f43524T;
        int size = sparseArray.size();
        SparseArray<C12077a> sparseArray2 = this.f43525U;
        if (size == 0 && sparseArray2.size() == 0) {
            return C10085x.f36819a;
        }
        ArrayList arrayList = new ArrayList();
        SparseArray[] sparseArrayArr = {sparseArray, sparseArray2};
        for (int i10 = 0; i10 < 2; i10++) {
            SparseArray sparseArray3 = sparseArrayArr[i10];
            int i11 = 0;
            while (true) {
                if (i11 < sparseArray3.size()) {
                    arrayList.add((C12077a) sparseArray3.valueAt(i11));
                    i11++;
                }
            }
        }
        return arrayList;
    }

    public final Paint getCanvasLayerPaint() {
        return this.canvasLayerPaint;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        SparseArray[] sparseArrayArr = {this.f43524T, this.f43525U};
        for (int i14 = 0; i14 < 2; i14++) {
            C24290e c24290e = new C24290e(sparseArrayArr[i14]);
            while (c24290e.hasNext()) {
                ((C12077a) c24290e.next()).f43536j = true;
            }
        }
    }

    public final void setCanvasLayerPaint(Paint paint) {
        this.canvasLayerPaint = paint;
        invalidate();
    }

    @Override // android.view.View
    public final void setPadding(int i10, int i11, int i12, int i13) {
        SparseArray[] sparseArrayArr = {this.f43524T, this.f43525U};
        for (int i14 = 0; i14 < 2; i14++) {
            C24290e c24290e = new C24290e(sparseArrayArr[i14]);
            while (c24290e.hasNext()) {
                ((C12077a) c24290e.next()).f43536j = true;
            }
        }
        super.setPadding(i10, i11, i12, i13);
    }

    /* JADX INFO: renamed from: v */
    public final void m16134v() {
        this.f43524T.clear();
        this.f43525U.clear();
    }

    /* JADX INFO: renamed from: w */
    public final void m16135w(Integer num, InterfaceC21233l<? super C6755c, Boolean> interfaceC21233l) {
        int i10;
        List<C6755c> flexLines = getFlexLines();
        C19981l.m26524f(flexLines, "getFlexLines(...)");
        int i11 = 0;
        for (C6755c c6755c : flexLines) {
            int i12 = c6755c.f22931o;
            EnumC12078b enumC12078b = EnumC12078b.TOP;
            SparseArray<C12077a> sparseArray = this.f43524T;
            if (sparseArray.get(i12) != null) {
                i10 = i11;
            } else {
                boolean z10 = num != null && (interfaceC21233l == null || interfaceC21233l.invoke(c6755c).booleanValue());
                int iIntValue = (!z10 || num == null) ? c6755c.f22923g : num.intValue();
                int i13 = c6755c.f22931o;
                int i14 = i11 + iIntValue;
                i10 = i11;
                sparseArray.put(i13, new C12077a(i11, i14, i13, (c6755c.f22924h + i13) - 1));
                if (z10) {
                    int i15 = c6755c.f22931o;
                    this.f43525U.put(i15, new C12077a(i14, i10 + c6755c.f22923g, i15, (c6755c.f22924h + i15) - 1));
                }
            }
            i11 = i10 + c6755c.f22923g;
        }
        invalidate();
    }

    /* JADX INFO: renamed from: x */
    public final List<C12077a> m16136x(EnumC12078b position) {
        C19981l.m26525g(position, "position");
        SparseArray<C12077a> sparseArray = position == EnumC12078b.TOP ? this.f43524T : this.f43525U;
        if (sparseArray.size() == 0) {
            return C10085x.f36819a;
        }
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        while (true) {
            if (!(i10 < sparseArray.size())) {
                return arrayList;
            }
            arrayList.add(sparseArray.valueAt(i10));
            i10++;
        }
    }

    /* JADX INFO: renamed from: y */
    public final C12077a[] m16137y(int i10, EnumC12078b position) {
        C19981l.m26525g(position, "position");
        SparseArray<C12077a> sparseArray = position == EnumC12078b.TOP ? this.f43524T : this.f43525U;
        int iIndexOfKey = sparseArray.indexOfKey(i10);
        if (iIndexOfKey < 0) {
            return new C12077a[0];
        }
        int size = sparseArray.size() - iIndexOfKey;
        C12077a[] c12077aArr = new C12077a[size];
        for (int i11 = 0; i11 < size; i11++) {
            C12077a c12077aValueAt = sparseArray.valueAt(iIndexOfKey + i11);
            C19981l.m26524f(c12077aValueAt, "valueAt(...)");
            c12077aArr[i11] = c12077aValueAt;
        }
        return c12077aArr;
    }

    /* JADX INFO: renamed from: z */
    public final C12077a[] m16138z(Integer num, EnumC12078b position) {
        C19981l.m26525g(position, "position");
        SparseArray<C12077a> sparseArray = position == EnumC12078b.TOP ? this.f43524T : this.f43525U;
        int iIndexOfKey = num != null ? sparseArray.indexOfKey(num.intValue()) : -1;
        if (iIndexOfKey < 0) {
            return new C12077a[0];
        }
        int i10 = iIndexOfKey + 1;
        C12077a[] c12077aArr = new C12077a[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            C12077a c12077aValueAt = sparseArray.valueAt(i11);
            C19981l.m26524f(c12077aValueAt, "valueAt(...)");
            c12077aArr[i11] = c12077aValueAt;
        }
        return c12077aArr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullWidthAlphaGradientFlexboxLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C19981l.m26525g(context, "context");
        this.f43524T = new SparseArray<>();
        this.f43525U = new SparseArray<>();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullWidthAlphaGradientFlexboxLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C19981l.m26525g(context, "context");
        this.f43524T = new SparseArray<>();
        this.f43525U = new SparseArray<>();
    }
}
