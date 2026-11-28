package Hf;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.apple.android.music.R;
import p330q.A;
import p480xf.b;
import p480xf.c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class a extends A {
    public a(Context context) {
        this(context, null);
    }

    @Override // p330q.A, android.widget.TextView
    public final void setTextAppearance(Context context, int i10) {
        super.setTextAppearance(context, i10);
        if (b.b(R.attr.textAppearanceLineHeightEnabled, context, true)) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(i10, We.a.f25011G);
            Context context2 = getContext();
            int[] iArr = {1, 2};
            int iC = -1;
            for (int i11 = 0; i11 < 2 && iC < 0; i11++) {
                iC = c.c(context2, typedArrayObtainStyledAttributes, iArr[i11], -1);
            }
            typedArrayObtainStyledAttributes.recycle();
            if (iC >= 0) {
                setLineHeight(iC);
            }
        }
    }

    public a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, android.R.attr.textViewStyle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context, AttributeSet attributeSet, int i10) {
        super(If.a.a(context, attributeSet, i10, 0), attributeSet, i10);
        Context context2 = getContext();
        if (b.b(R.attr.textAppearanceLineHeightEnabled, context2, true)) {
            Resources.Theme theme = context2.getTheme();
            int[] iArr = We.a.f25012H;
            TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, iArr, i10, 0);
            int[] iArr2 = {1, 2};
            int iC = -1;
            for (int i11 = 0; i11 < 2 && iC < 0; i11++) {
                iC = c.c(context2, typedArrayObtainStyledAttributes, iArr2[i11], -1);
            }
            typedArrayObtainStyledAttributes.recycle();
            if (iC != -1) {
                return;
            }
            TypedArray typedArrayObtainStyledAttributes2 = theme.obtainStyledAttributes(attributeSet, iArr, i10, 0);
            int resourceId = typedArrayObtainStyledAttributes2.getResourceId(0, -1);
            typedArrayObtainStyledAttributes2.recycle();
            if (resourceId != -1) {
                TypedArray typedArrayObtainStyledAttributes3 = theme.obtainStyledAttributes(resourceId, We.a.f25011G);
                Context context3 = getContext();
                int[] iArr3 = {1, 2};
                int iC2 = -1;
                for (int i12 = 0; i12 < 2 && iC2 < 0; i12++) {
                    iC2 = c.c(context3, typedArrayObtainStyledAttributes3, iArr3[i12], -1);
                }
                typedArrayObtainStyledAttributes3.recycle();
                if (iC2 >= 0) {
                    setLineHeight(iC2);
                }
            }
        }
    }
}
