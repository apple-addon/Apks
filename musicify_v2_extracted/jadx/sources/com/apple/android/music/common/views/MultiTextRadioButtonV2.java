package com.apple.android.music.common.views;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import com.apple.android.music.P0;
import com.apple.android.music.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0014\u0010\u000e¨\u0006\u0015"}, d2 = {"Lcom/apple/android/music/common/views/MultiTextRadioButtonV2;", "Landroid/widget/RelativeLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "b", "", "setChecked", "(Z)V", "Landroid/view/View$OnClickListener;", "l", "setOnClickListener", "(Landroid/view/View$OnClickListener;)V", "enabled", "setEnabled", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MultiTextRadioButtonV2 extends RelativeLayout {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final /* synthetic */ int f42395x = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f42396a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f42397b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f42398c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f42399d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f42400e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final RadioButton f42401f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final View f42402g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f42403h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final CustomTextView f42404j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final CustomTextView f42405k;
    public boolean l;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MultiTextRadioButtonV2(Context context) {
        this(context, null, 6, 0);
        kotlin.jvm.internal.l.g(context, "context");
    }

    @Override // android.view.View
    public final boolean isEnabled() {
        return this.l;
    }

    public final void setChecked(boolean b10) {
        if (this.l) {
            RadioButton radioButton = this.f42401f;
            kotlin.jvm.internal.l.d(radioButton);
            radioButton.setChecked(b10);
            this.f42403h = b10;
            if (getParent() instanceof RadioGroup) {
                ViewParent parent = getParent();
                kotlin.jvm.internal.l.e(parent, "null cannot be cast to non-null type android.widget.RadioGroup");
                ((RadioGroup) parent).check(getId());
            }
            boolean z10 = this.f42403h;
            int i10 = this.f42399d;
            if (!z10) {
                CustomTextView customTextView = this.f42405k;
                kotlin.jvm.internal.l.d(customTextView);
                customTextView.setTextColor(getContext().getColor(i10));
                return;
            }
            CustomTextView customTextView2 = this.f42405k;
            kotlin.jvm.internal.l.d(customTextView2);
            Context context = getContext();
            int i11 = this.f42400e;
            if (i11 != 0) {
                i10 = i11;
            }
            customTextView2.setTextColor(context.getColor(i10));
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean enabled) {
        this.l = enabled;
        RadioButton radioButton = this.f42401f;
        kotlin.jvm.internal.l.d(radioButton);
        radioButton.setEnabled(enabled);
        CustomTextView customTextView = this.f42405k;
        kotlin.jvm.internal.l.d(customTextView);
        customTextView.setEnabled(enabled);
        CustomTextView customTextView2 = this.f42404j;
        kotlin.jvm.internal.l.d(customTextView2);
        customTextView2.setEnabled(enabled);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener l) {
        ViewOnClickListenerC3543h0 viewOnClickListenerC3543h0 = new ViewOnClickListenerC3543h0(this, 0, l);
        super.setOnClickListener(viewOnClickListenerC3543h0);
        RadioButton radioButton = this.f42401f;
        kotlin.jvm.internal.l.d(radioButton);
        radioButton.setOnClickListener(viewOnClickListenerC3543h0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MultiTextRadioButtonV2(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        kotlin.jvm.internal.l.g(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiTextRadioButtonV2(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        kotlin.jvm.internal.l.g(context, "context");
        this.l = true;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, P0.f38148m);
            kotlin.jvm.internal.l.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            this.f42397b = typedArrayObtainStyledAttributes.getResourceId(2, 0);
            this.f42398c = typedArrayObtainStyledAttributes.getResourceId(1, 0);
            this.f42399d = typedArrayObtainStyledAttributes.getResourceId(3, R.color.label_color);
            this.f42400e = typedArrayObtainStyledAttributes.getResourceId(4, R.color.label_color);
            this.f42396a = typedArrayObtainStyledAttributes.getBoolean(0, false);
        }
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.onboarding_list_d, (ViewGroup) this, true);
        this.f42402g = viewInflate;
        View viewFindViewById = viewInflate != null ? viewInflate.findViewById(R.id.title) : null;
        kotlin.jvm.internal.l.e(viewFindViewById, "null cannot be cast to non-null type com.apple.android.music.common.views.CustomTextView");
        this.f42405k = (CustomTextView) viewFindViewById;
        View view = this.f42402g;
        View viewFindViewById2 = view != null ? view.findViewById(R.id.sub_title) : null;
        kotlin.jvm.internal.l.e(viewFindViewById2, "null cannot be cast to non-null type com.apple.android.music.common.views.CustomTextView");
        this.f42404j = (CustomTextView) viewFindViewById2;
        View view2 = this.f42402g;
        View viewFindViewById3 = view2 != null ? view2.findViewById(R.id.radio_btn) : null;
        kotlin.jvm.internal.l.e(viewFindViewById3, "null cannot be cast to non-null type android.widget.RadioButton");
        RadioButton radioButton = (RadioButton) viewFindViewById3;
        this.f42401f = radioButton;
        radioButton.setId(getId());
        int i11 = this.f42397b;
        if (i11 != 0) {
            CustomTextView customTextView = this.f42405k;
            kotlin.jvm.internal.l.d(customTextView);
            customTextView.setText(i11);
        }
        boolean z10 = this.f42403h;
        int i12 = this.f42399d;
        if (z10) {
            CustomTextView customTextView2 = this.f42405k;
            kotlin.jvm.internal.l.d(customTextView2);
            Context context2 = getContext();
            int i13 = this.f42400e;
            customTextView2.setTextColor(context2.getColor(i13 != 0 ? i13 : i12));
        } else {
            CustomTextView customTextView3 = this.f42405k;
            kotlin.jvm.internal.l.d(customTextView3);
            customTextView3.setTextColor(getContext().getColor(i12));
        }
        int i14 = this.f42398c;
        if (i14 != 0) {
            CustomTextView customTextView4 = this.f42404j;
            kotlin.jvm.internal.l.d(customTextView4);
            customTextView4.setText(i14);
        } else {
            CustomTextView customTextView5 = this.f42404j;
            kotlin.jvm.internal.l.d(customTextView5);
            customTextView5.setVisibility(8);
        }
        RadioButton radioButton2 = this.f42401f;
        kotlin.jvm.internal.l.d(radioButton2);
        radioButton2.setChecked(this.f42396a);
    }

    public /* synthetic */ MultiTextRadioButtonV2(Context context, AttributeSet attributeSet, int i10, int i11) {
        this(context, (i10 & 2) != 0 ? null : attributeSet, 0);
    }
}
