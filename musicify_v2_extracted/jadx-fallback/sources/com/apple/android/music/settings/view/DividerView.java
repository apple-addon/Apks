package com.apple.android.music.settings.view;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class DividerView extends android.view.View {
    public DividerView(android.content.Context r3) {
            r2 = this;
            r0 = 0
            r1 = 0
            r2.<init>(r3, r0, r1)
            return
    }

    public DividerView(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r3, r0)
            return
    }

    public DividerView(android.content.Context r1, android.util.AttributeSet r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2, r3)
            android.content.res.Resources r1 = r0.getResources()
            r2 = 2131100748(0x7f06044c, float:1.7813886E38)
            int r1 = r1.getColor(r2)
            r0.setBackgroundColor(r1)
            return
    }

    @Override // android.view.View
    public final void onMeasure(int r2, int r3) {
            r1 = this;
            r3 = 1056964608(0x3f000000, float:0.5)
            android.content.Context r0 = r1.getContext()
            float r3 = com.apple.android.music.utils.f1.b(r3, r0)
            int r3 = (int) r3
            r0 = 1073741824(0x40000000, float:2.0)
            int r3 = android.view.View.MeasureSpec.makeMeasureSpec(r3, r0)
            super.onMeasure(r2, r3)
            return
    }
}
