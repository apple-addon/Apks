package p165Hf;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.apple.android.music.R;
import p186If.C2395a;
import p472We.C7477a;
import p821q.C21673A;
import p956xf.C25115b;
import p956xf.C25116c;

/* JADX INFO: renamed from: Hf.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C1966a extends C21673A {
    public C1966a(Context context) {
        this(context, null);
    }

    @Override // p821q.C21673A, android.widget.TextView
    public final void setTextAppearance(Context context, int i10) {
        super.setTextAppearance(context, i10);
        if (C25115b.m31230b(R.attr.textAppearanceLineHeightEnabled, context, true)) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(i10, C7477a.f25346G);
            Context context2 = getContext();
            int[] iArr = {1, 2};
            int iM31234c = -1;
            for (int i11 = 0; i11 < 2 && iM31234c < 0; i11++) {
                iM31234c = C25116c.m31234c(context2, typedArrayObtainStyledAttributes, iArr[i11], -1);
            }
            typedArrayObtainStyledAttributes.recycle();
            if (iM31234c >= 0) {
                setLineHeight(iM31234c);
            }
        }
    }

    public C1966a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, android.R.attr.textViewStyle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1966a(Context context, AttributeSet attributeSet, int i10) {
        super(C2395a.m3770a(context, attributeSet, i10, 0), attributeSet, i10);
        Context context2 = getContext();
        if (C25115b.m31230b(R.attr.textAppearanceLineHeightEnabled, context2, true)) {
            Resources.Theme theme = context2.getTheme();
            int[] iArr = C7477a.f25347H;
            TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, iArr, i10, 0);
            int[] iArr2 = {1, 2};
            int iM31234c = -1;
            for (int i11 = 0; i11 < 2 && iM31234c < 0; i11++) {
                iM31234c = C25116c.m31234c(context2, typedArrayObtainStyledAttributes, iArr2[i11], -1);
            }
            typedArrayObtainStyledAttributes.recycle();
            if (iM31234c != -1) {
                return;
            }
            TypedArray typedArrayObtainStyledAttributes2 = theme.obtainStyledAttributes(attributeSet, iArr, i10, 0);
            int resourceId = typedArrayObtainStyledAttributes2.getResourceId(0, -1);
            typedArrayObtainStyledAttributes2.recycle();
            if (resourceId != -1) {
                TypedArray typedArrayObtainStyledAttributes3 = theme.obtainStyledAttributes(resourceId, C7477a.f25346G);
                Context context3 = getContext();
                int[] iArr3 = {1, 2};
                int iM31234c2 = -1;
                for (int i12 = 0; i12 < 2 && iM31234c2 < 0; i12++) {
                    iM31234c2 = C25116c.m31234c(context3, typedArrayObtainStyledAttributes3, iArr3[i12], -1);
                }
                typedArrayObtainStyledAttributes3.recycle();
                if (iM31234c2 >= 0) {
                    setLineHeight(iM31234c2);
                }
            }
        }
    }
}
