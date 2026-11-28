package com.apple.android.music.common.views;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.apple.android.music.C10587P0;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m26487d2 = {"Lcom/apple/android/music/common/views/MaxFontScaleLinearLayout;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class MaxFontScaleLinearLayout extends LinearLayout {
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MaxFontScaleLinearLayout(Context context) {
        this(context, null, 6, 0);
        C19981l.m26525g(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MaxFontScaleLinearLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        C19981l.m26525g(context, "context");
    }

    public /* synthetic */ MaxFontScaleLinearLayout(Context context, AttributeSet attributeSet, int i10, int i11) {
        this(context, (i10 & 2) != 0 ? null : attributeSet, 0);
    }

    public MaxFontScaleLinearLayout(Context context, AttributeSet attributeSet, int i10) {
        C19981l.m26525g(context, "context");
        float f10 = 1.5f;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C10587P0.f38772k, i10, 0);
            C19981l.m26524f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            try {
                f10 = typedArrayObtainStyledAttributes.getFloat(0, 1.5f);
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th2) {
                typedArrayObtainStyledAttributes.recycle();
                throw th2;
            }
        }
        Configuration configuration = new Configuration(context.getResources().getConfiguration());
        if (configuration.fontScale > f10) {
            configuration.fontScale = f10;
        }
        Context contextCreateConfigurationContext = context.createConfigurationContext(configuration);
        C19981l.m26524f(contextCreateConfigurationContext, "createConfigurationContext(...)");
        super(contextCreateConfigurationContext, attributeSet, i10);
    }
}
