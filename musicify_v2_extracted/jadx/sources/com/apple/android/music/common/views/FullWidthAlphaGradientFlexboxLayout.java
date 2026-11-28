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
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.flexbox.FlexboxLayout;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0019\u001aB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0017\u0010\u000e\u001a\f\u0012\b\u0012\u00060\rR\u00020\u00000\f¢\u0006\u0004\b\u000e\u0010\u000fR.\u0010\u0018\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u001b"}, d2 = {"Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout;", "Lcom/google/android/flexbox/FlexboxLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "Lcom/apple/android/music/common/views/FullWidthAlphaGradientFlexboxLayout$a;", "getAllMasks", "()Ljava/util/List;", "Landroid/graphics/Paint;", "value", "V", "Landroid/graphics/Paint;", "getCanvasLayerPaint", "()Landroid/graphics/Paint;", "setCanvasLayerPaint", "(Landroid/graphics/Paint;)V", "canvasLayerPaint", CarrierLinkQueryParameters.ADAM_ID, "b", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FullWidthAlphaGradientFlexboxLayout extends FlexboxLayout {

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public static final int[] f42325W = {-16777216, -16777216};

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final SparseArray<a> f42326T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final SparseArray<a> f42327U;

    /* JADX INFO: renamed from: V, reason: collision with root package name and from kotlin metadata */
    public Paint canvasLayerPaint;

    /* JADX INFO: compiled from: MusicApp */
    public final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f42329a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f42330b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f42331c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f42332d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Rect f42333e = new Rect();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Paint f42334f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int[] f42335g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float[] f42336h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public float f42337i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f42338j;

        public a(int i10, int i11, int i12, int i13) {
            this.f42329a = i10;
            this.f42330b = i11;
            this.f42331c = i12;
            this.f42332d = i13;
            Paint paint = new Paint(1);
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            this.f42334f = paint;
            this.f42335g = FullWidthAlphaGradientFlexboxLayout.f42325W;
            this.f42338j = true;
        }

        public final void a(boolean z10) {
            this.f42337i = z10 ? 1.0f : 0.0f;
        }

        public final void b(int[] colors, float[] fArr, Float f10) {
            kotlin.jvm.internal.l.g(colors, "colors");
            if (colors.length < 2) {
                throw new IllegalArgumentException("needs >= 2 number of colors");
            }
            if (fArr != null && colors.length != fArr.length) {
                throw new IllegalArgumentException("color and position arrays must be of equal length");
            }
            this.f42335g = colors;
            this.f42336h = fArr;
            if (f10 != null) {
                this.f42337i = f10.floatValue();
            }
            this.f42338j = true;
            FullWidthAlphaGradientFlexboxLayout.this.invalidate();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        private static final /* synthetic */ p169hi.a $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;
        public static final b BOTTOM;
        public static final b TOP;

        static {
            b bVar = new b("TOP", 0);
            TOP = bVar;
            b bVar2 = new b("BOTTOM", 1);
            BOTTOM = bVar2;
            b[] bVarArr = {bVar, bVar2};
            $VALUES = bVarArr;
            $ENTRIES = C4609h0.e(bVarArr);
        }

        public b() {
            throw null;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullWidthAlphaGradientFlexboxLayout(Context context) {
        super(context);
        kotlin.jvm.internal.l.g(context, "context");
        this.f42326T = new SparseArray<>();
        this.f42327U = new SparseArray<>();
    }

    public static a A(FullWidthAlphaGradientFlexboxLayout fullWidthAlphaGradientFlexboxLayout) {
        b position = b.TOP;
        fullWidthAlphaGradientFlexboxLayout.getClass();
        kotlin.jvm.internal.l.g(position, "position");
        SparseArray<a> sparseArray = fullWidthAlphaGradientFlexboxLayout.f42326T;
        if (sparseArray.size() != 0) {
            return sparseArray.valueAt(sparseArray.size() - 1);
        }
        if (position != b.BOTTOM) {
            return null;
        }
        SparseArray<a> sparseArray2 = fullWidthAlphaGradientFlexboxLayout.f42327U;
        if (sparseArray2.size() != 0) {
            return sparseArray2.valueAt(sparseArray2.size() - 1);
        }
        return null;
    }

    public final Integer B(int i10, b position) {
        kotlin.jvm.internal.l.g(position, "position");
        SparseArray<a> sparseArray = position == b.TOP ? this.f42326T : this.f42327U;
        int size = sparseArray.size();
        for (int i11 = 0; i11 < size; i11++) {
            int iKeyAt = sparseArray.keyAt(i11);
            a aVarValueAt = sparseArray.valueAt(i11);
            int i12 = aVarValueAt.f42331c;
            if (i10 <= aVarValueAt.f42332d && i12 <= i10) {
                return Integer.valueOf(iKeyAt);
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        kotlin.jvm.internal.l.g(canvas, "canvas");
        int width = getWidth();
        int height = getHeight();
        if (getVisibility() != 8 && width != 0 && height != 0) {
            SparseArray<a> sparseArray = this.f42326T;
            if (sparseArray.size() != 0) {
                SparseArray[] sparseArrayArr = {sparseArray, this.f42327U};
                for (int i10 = 0; i10 < 2; i10++) {
                    SparseArray sparseArray2 = sparseArrayArr[i10];
                    int i11 = 0;
                    while (i11 < sparseArray2.size()) {
                        int i12 = i11 + 1;
                        a aVar = (a) sparseArray2.valueAt(i11);
                        if (aVar.f42338j) {
                            FullWidthAlphaGradientFlexboxLayout fullWidthAlphaGradientFlexboxLayout = FullWidthAlphaGradientFlexboxLayout.this;
                            int width2 = fullWidthAlphaGradientFlexboxLayout.getWidth();
                            int i13 = aVar.f42329a;
                            int paddingTop = i13 > 0 ? fullWidthAlphaGradientFlexboxLayout.getPaddingTop() + i13 : 0;
                            int paddingTop2 = fullWidthAlphaGradientFlexboxLayout.getPaddingTop() + aVar.f42330b;
                            if (paddingTop2 == fullWidthAlphaGradientFlexboxLayout.getHeight() - fullWidthAlphaGradientFlexboxLayout.getPaddingBottom()) {
                                paddingTop2 = fullWidthAlphaGradientFlexboxLayout.getHeight();
                            }
                            aVar.f42333e.set(0, paddingTop, width2, paddingTop2);
                            float f10 = paddingTop;
                            aVar.f42334f.setShader(new LinearGradient(0, f10, width2, f10, aVar.f42335g, aVar.f42336h, Shader.TileMode.CLAMP));
                            aVar.f42338j = false;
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
                        a aVar2 = (a) sparseArray3.valueAt(i15);
                        Rect rect = aVar2.f42333e;
                        if (rect.left < rect.right && rect.top < rect.bottom) {
                            canvas.drawRect(rect, aVar2.f42334f);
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

    public final List<a> getAllMasks() {
        SparseArray<a> sparseArray = this.f42326T;
        int size = sparseArray.size();
        SparseArray<a> sparseArray2 = this.f42327U;
        if (size == 0 && sparseArray2.size() == 0) {
            return p042bi.x.f36258a;
        }
        ArrayList arrayList = new ArrayList();
        SparseArray[] sparseArrayArr = {sparseArray, sparseArray2};
        for (int i10 = 0; i10 < 2; i10++) {
            SparseArray sparseArray3 = sparseArrayArr[i10];
            int i11 = 0;
            while (true) {
                if (i11 < sparseArray3.size()) {
                    arrayList.add((a) sparseArray3.valueAt(i11));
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
        SparseArray[] sparseArrayArr = {this.f42326T, this.f42327U};
        for (int i14 = 0; i14 < 2; i14++) {
            p448w2.e eVar = new p448w2.e(sparseArrayArr[i14]);
            while (eVar.hasNext()) {
                ((a) eVar.next()).f42338j = true;
            }
        }
    }

    public final void setCanvasLayerPaint(Paint paint) {
        this.canvasLayerPaint = paint;
        invalidate();
    }

    @Override // android.view.View
    public final void setPadding(int i10, int i11, int i12, int i13) {
        SparseArray[] sparseArrayArr = {this.f42326T, this.f42327U};
        for (int i14 = 0; i14 < 2; i14++) {
            p448w2.e eVar = new p448w2.e(sparseArrayArr[i14]);
            while (eVar.hasNext()) {
                ((a) eVar.next()).f42338j = true;
            }
        }
        super.setPadding(i10, i11, i12, i13);
    }

    public final void v() {
        this.f42326T.clear();
        this.f42327U.clear();
    }

    public final void w(Integer num, p308oi.l<? super Ud.c, Boolean> lVar) {
        int i10;
        List<Ud.c> flexLines = getFlexLines();
        kotlin.jvm.internal.l.f(flexLines, "getFlexLines(...)");
        int i11 = 0;
        for (Ud.c cVar : flexLines) {
            int i12 = cVar.f22640o;
            b bVar = b.TOP;
            SparseArray<a> sparseArray = this.f42326T;
            if (sparseArray.get(i12) != null) {
                i10 = i11;
            } else {
                boolean z10 = num != null && (lVar == null || lVar.invoke(cVar).booleanValue());
                int iIntValue = (!z10 || num == null) ? cVar.f22633g : num.intValue();
                int i13 = cVar.f22640o;
                int i14 = i11 + iIntValue;
                i10 = i11;
                sparseArray.put(i13, new a(i11, i14, i13, (cVar.f22634h + i13) - 1));
                if (z10) {
                    int i15 = cVar.f22640o;
                    this.f42327U.put(i15, new a(i14, i10 + cVar.f22633g, i15, (cVar.f22634h + i15) - 1));
                }
            }
            i11 = i10 + cVar.f22633g;
        }
        invalidate();
    }

    public final List<a> x(b position) {
        kotlin.jvm.internal.l.g(position, "position");
        SparseArray<a> sparseArray = position == b.TOP ? this.f42326T : this.f42327U;
        if (sparseArray.size() == 0) {
            return p042bi.x.f36258a;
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

    public final a[] y(int i10, b position) {
        kotlin.jvm.internal.l.g(position, "position");
        SparseArray<a> sparseArray = position == b.TOP ? this.f42326T : this.f42327U;
        int iIndexOfKey = sparseArray.indexOfKey(i10);
        if (iIndexOfKey < 0) {
            return new a[0];
        }
        int size = sparseArray.size() - iIndexOfKey;
        a[] aVarArr = new a[size];
        for (int i11 = 0; i11 < size; i11++) {
            a aVarValueAt = sparseArray.valueAt(iIndexOfKey + i11);
            kotlin.jvm.internal.l.f(aVarValueAt, "valueAt(...)");
            aVarArr[i11] = aVarValueAt;
        }
        return aVarArr;
    }

    public final a[] z(Integer num, b position) {
        kotlin.jvm.internal.l.g(position, "position");
        SparseArray<a> sparseArray = position == b.TOP ? this.f42326T : this.f42327U;
        int iIndexOfKey = num != null ? sparseArray.indexOfKey(num.intValue()) : -1;
        if (iIndexOfKey < 0) {
            return new a[0];
        }
        int i10 = iIndexOfKey + 1;
        a[] aVarArr = new a[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            a aVarValueAt = sparseArray.valueAt(i11);
            kotlin.jvm.internal.l.f(aVarValueAt, "valueAt(...)");
            aVarArr[i11] = aVarValueAt;
        }
        return aVarArr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullWidthAlphaGradientFlexboxLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.l.g(context, "context");
        this.f42326T = new SparseArray<>();
        this.f42327U = new SparseArray<>();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullWidthAlphaGradientFlexboxLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        kotlin.jvm.internal.l.g(context, "context");
        this.f42326T = new SparseArray<>();
        this.f42327U = new SparseArray<>();
    }
}
