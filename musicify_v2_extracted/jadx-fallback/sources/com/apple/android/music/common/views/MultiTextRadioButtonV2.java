package com.apple.android.music.common.views;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0014\u0010\u000e¨\u0006\u0015"}, d2 = {"Lcom/apple/android/music/common/views/MultiTextRadioButtonV2;", "Landroid/widget/RelativeLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "b", "", "setChecked", "(Z)V", "Landroid/view/View$OnClickListener;", "l", "setOnClickListener", "(Landroid/view/View$OnClickListener;)V", "enabled", "setEnabled", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MultiTextRadioButtonV2 extends android.widget.RelativeLayout {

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
    public final android.widget.RadioButton f42401f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final android.view.View f42402g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f42403h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f42404j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f42405k;
    public boolean l;

    public MultiTextRadioButtonV2(android.content.Context r4) {
            r3 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r4, r0)
            r0 = 0
            r1 = 0
            r2 = 6
            r3.<init>(r4, r0, r2, r1)
            return
    }

    public MultiTextRadioButtonV2(android.content.Context r3, android.util.AttributeSet r4) {
            r2 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r3, r0)
            r0 = 4
            r1 = 0
            r2.<init>(r3, r4, r0, r1)
            return
    }

    public MultiTextRadioButtonV2(android.content.Context r4, android.util.AttributeSet r5, int r6) {
            r3 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r4, r0)
            r3.<init>(r4, r5, r6)
            r6 = 1
            r3.l = r6
            if (r5 == 0) goto L3d
            int[] r0 = com.apple.android.music.P0.f38148m
            android.content.res.TypedArray r5 = r4.obtainStyledAttributes(r5, r0)
            java.lang.String r0 = "obtainStyledAttributes(...)"
            kotlin.jvm.internal.l.f(r5, r0)
            r0 = 2
            r1 = 0
            int r0 = r5.getResourceId(r0, r1)
            r3.f42397b = r0
            int r0 = r5.getResourceId(r6, r1)
            r3.f42398c = r0
            r0 = 3
            r2 = 2131099919(0x7f06010f, float:1.7812205E38)
            int r0 = r5.getResourceId(r0, r2)
            r3.f42399d = r0
            r0 = 4
            int r0 = r5.getResourceId(r0, r2)
            r3.f42400e = r0
            boolean r5 = r5.getBoolean(r1, r1)
            r3.f42396a = r5
        L3d:
            android.view.LayoutInflater r4 = android.view.LayoutInflater.from(r4)
            r5 = 2131559580(0x7f0d049c, float:1.8744508E38)
            android.view.View r4 = r4.inflate(r5, r3, r6)
            r3.f42402g = r4
            r5 = 0
            if (r4 == 0) goto L55
            r6 = 2131364567(0x7f0a0ad7, float:1.8348975E38)
            android.view.View r4 = r4.findViewById(r6)
            goto L56
        L55:
            r4 = r5
        L56:
            java.lang.String r6 = "null cannot be cast to non-null type com.apple.android.music.common.views.CustomTextView"
            kotlin.jvm.internal.l.e(r4, r6)
            com.apple.android.music.common.views.CustomTextView r4 = (com.apple.android.music.common.views.CustomTextView) r4
            r3.f42405k = r4
            android.view.View r4 = r3.f42402g
            if (r4 == 0) goto L6b
            r0 = 2131364448(0x7f0a0a60, float:1.8348733E38)
            android.view.View r4 = r4.findViewById(r0)
            goto L6c
        L6b:
            r4 = r5
        L6c:
            kotlin.jvm.internal.l.e(r4, r6)
            com.apple.android.music.common.views.CustomTextView r4 = (com.apple.android.music.common.views.CustomTextView) r4
            r3.f42404j = r4
            android.view.View r4 = r3.f42402g
            if (r4 == 0) goto L7e
            r5 = 2131364129(0x7f0a0921, float:1.8348086E38)
            android.view.View r5 = r4.findViewById(r5)
        L7e:
            java.lang.String r4 = "null cannot be cast to non-null type android.widget.RadioButton"
            kotlin.jvm.internal.l.e(r5, r4)
            android.widget.RadioButton r5 = (android.widget.RadioButton) r5
            r3.f42401f = r5
            int r4 = r3.getId()
            r5.setId(r4)
            int r4 = r3.f42397b
            if (r4 == 0) goto L9a
            com.apple.android.music.common.views.CustomTextView r5 = r3.f42405k
            kotlin.jvm.internal.l.d(r5)
            r5.setText(r4)
        L9a:
            boolean r4 = r3.f42403h
            int r5 = r3.f42399d
            if (r4 == 0) goto Lb6
            com.apple.android.music.common.views.CustomTextView r4 = r3.f42405k
            kotlin.jvm.internal.l.d(r4)
            android.content.Context r6 = r3.getContext()
            int r0 = r3.f42400e
            if (r0 == 0) goto Lae
            r5 = r0
        Lae:
            int r5 = r6.getColor(r5)
            r4.setTextColor(r5)
            goto Lc6
        Lb6:
            com.apple.android.music.common.views.CustomTextView r4 = r3.f42405k
            kotlin.jvm.internal.l.d(r4)
            android.content.Context r6 = r3.getContext()
            int r5 = r6.getColor(r5)
            r4.setTextColor(r5)
        Lc6:
            int r4 = r3.f42398c
            if (r4 == 0) goto Ld3
            com.apple.android.music.common.views.CustomTextView r5 = r3.f42404j
            kotlin.jvm.internal.l.d(r5)
            r5.setText(r4)
            goto Ldd
        Ld3:
            com.apple.android.music.common.views.CustomTextView r4 = r3.f42404j
            kotlin.jvm.internal.l.d(r4)
            r5 = 8
            r4.setVisibility(r5)
        Ldd:
            android.widget.RadioButton r4 = r3.f42401f
            kotlin.jvm.internal.l.d(r4)
            boolean r3 = r3.f42396a
            r4.setChecked(r3)
            return
    }

    public /* synthetic */ MultiTextRadioButtonV2(android.content.Context r1, android.util.AttributeSet r2, int r3, int r4) {
            r0 = this;
            r3 = r3 & 2
            if (r3 == 0) goto L5
            r2 = 0
        L5:
            r3 = 0
            r0.<init>(r1, r2, r3)
            return
    }

    @Override // android.view.View
    public final boolean isEnabled() {
            r0 = this;
            boolean r0 = r0.l
            return r0
    }

    public final void setChecked(boolean r3) {
            r2 = this;
            boolean r0 = r2.l
            if (r0 != 0) goto L5
            return
        L5:
            android.widget.RadioButton r0 = r2.f42401f
            kotlin.jvm.internal.l.d(r0)
            r0.setChecked(r3)
            r2.f42403h = r3
            android.view.ViewParent r3 = r2.getParent()
            boolean r3 = r3 instanceof android.widget.RadioGroup
            if (r3 == 0) goto L29
            android.view.ViewParent r3 = r2.getParent()
            java.lang.String r0 = "null cannot be cast to non-null type android.widget.RadioGroup"
            kotlin.jvm.internal.l.e(r3, r0)
            android.widget.RadioGroup r3 = (android.widget.RadioGroup) r3
            int r0 = r2.getId()
            r3.check(r0)
        L29:
            boolean r3 = r2.f42403h
            int r0 = r2.f42399d
            if (r3 == 0) goto L45
            com.apple.android.music.common.views.CustomTextView r3 = r2.f42405k
            kotlin.jvm.internal.l.d(r3)
            android.content.Context r1 = r2.getContext()
            int r2 = r2.f42400e
            if (r2 == 0) goto L3d
            r0 = r2
        L3d:
            int r2 = r1.getColor(r0)
            r3.setTextColor(r2)
            return
        L45:
            com.apple.android.music.common.views.CustomTextView r3 = r2.f42405k
            kotlin.jvm.internal.l.d(r3)
            android.content.Context r2 = r2.getContext()
            int r2 = r2.getColor(r0)
            r3.setTextColor(r2)
            return
    }

    @Override // android.view.View
    public void setEnabled(boolean r2) {
            r1 = this;
            r1.l = r2
            android.widget.RadioButton r0 = r1.f42401f
            kotlin.jvm.internal.l.d(r0)
            r0.setEnabled(r2)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f42405k
            kotlin.jvm.internal.l.d(r0)
            r0.setEnabled(r2)
            com.apple.android.music.common.views.CustomTextView r1 = r1.f42404j
            kotlin.jvm.internal.l.d(r1)
            r1.setEnabled(r2)
            return
    }

    @Override // android.view.View
    public void setOnClickListener(android.view.View.OnClickListener r3) {
            r2 = this;
            com.apple.android.music.common.views.h0 r0 = new com.apple.android.music.common.views.h0
            r1 = 0
            r0.<init>(r2, r1, r3)
            super.setOnClickListener(r0)
            android.widget.RadioButton r2 = r2.f42401f
            kotlin.jvm.internal.l.d(r2)
            r2.setOnClickListener(r0)
            return
    }
}
