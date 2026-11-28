package com.apple.android.music.common;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ConnectSharedContentImageView extends p330q.C5736o implements com.apple.android.music.common.InterfaceC3450b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f40404d;

    public ConnectSharedContentImageView(android.content.Context r1) {
            r0 = this;
            r0.<init>(r1)
            r1 = 1065353216(0x3f800000, float:1.0)
            r0.f40404d = r1
            return
    }

    public ConnectSharedContentImageView(android.content.Context r1, android.util.AttributeSet r2) {
            r0 = this;
            r0.<init>(r1, r2)
            r1 = 1065353216(0x3f800000, float:1.0)
            r0.f40404d = r1
            return
    }

    public ConnectSharedContentImageView(android.content.Context r4, android.util.AttributeSet r5, int r6) {
            r3 = this;
            r3.<init>(r4, r5, r6)
            r0 = 1065353216(0x3f800000, float:1.0)
            r3.f40404d = r0
            android.content.res.Resources$Theme r4 = r4.getTheme()
            int[] r1 = com.apple.android.music.P0.f38141e
            r2 = 0
            android.content.res.TypedArray r4 = r4.obtainStyledAttributes(r5, r1, r6, r2)
            float r4 = r4.getFloat(r2, r0)
            r3.f40404d = r4
            return
    }

    @Override // com.apple.android.music.common.InterfaceC3450b
    public final void e() {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.common.InterfaceC3450b
    public final void f(p015ad.h r1, p199j7.a r2, java.lang.String r3, java.lang.String r4) {
            r0 = this;
            r0.h(r1, r2, r3)
            return
    }

    @Override // com.apple.android.music.common.InterfaceC3450b
    public final void g(p015ad.h r1, java.lang.String... r2) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.common.InterfaceC3450b
    public final void h(p015ad.h r3, p199j7.a r4, java.lang.String r5) {
            r2 = this;
            i7.e$c r0 = new i7.e$c
            r1 = 0
            r0.<init>(r5, r2, r1)
            r0.f59703d = r3
            r0.f59704e = r4
            p179i7.e.f(r0)
            return
    }

    @Override // android.view.View
    public final void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
            r0 = this;
            super.onLayout(r1, r2, r3, r4, r5)
            return
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int r2, int r3) {
            r1 = this;
            float r0 = r1.f40404d
            android.util.Pair r2 = W7.e.a(r0, r2, r3)
            java.lang.Object r3 = r2.first
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            java.lang.Object r2 = r2.second
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            super.onMeasure(r3, r2)
            return
    }

    public void setAspectRatio(float r3) {
            r2 = this;
            r0 = 0
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 <= 0) goto L18
            float r0 = r2.f40404d
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r1 > 0) goto Lf
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 >= 0) goto L18
        Lf:
            r2.f40404d = r3
            r3 = 0
            r2.setBottom(r3)
            r2.forceLayout()
        L18:
            return
    }

    @Override // com.apple.android.music.common.InterfaceC3450b
    public void setBackgroundColor(java.lang.String r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.common.InterfaceC3450b
    public void setCircularImage(boolean r1) {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.common.InterfaceC3450b
    public void setPlaceholderId(int r1) {
            r0 = this;
            return
    }
}
