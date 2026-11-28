package com.apple.android.music.common;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Pair;
import p330q.C5736o;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ConnectSharedContentImageView extends C5736o implements InterfaceC3450b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f40404d;

    public ConnectSharedContentImageView(Context context) {
        super(context);
        this.f40404d = 1.0f;
    }

    @Override // com.apple.android.music.common.InterfaceC3450b
    public final void f(p015ad.h hVar, p199j7.a aVar, String str, String str2) {
        h(hVar, aVar, str);
    }

    @Override // com.apple.android.music.common.InterfaceC3450b
    public final void h(p015ad.h hVar, p199j7.a aVar, String str) {
        i7.e.c cVar = new i7.e.c(str, this, null);
        cVar.f59703d = hVar;
        cVar.f59704e = aVar;
        p179i7.e.f(cVar);
    }

    @Override // android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i10, int i11) {
        Pair pairA = W7.e.a(this.f40404d, i10, i11);
        super.onMeasure(((Integer) pairA.first).intValue(), ((Integer) pairA.second).intValue());
    }

    public void setAspectRatio(float f10) {
        if (f10 > 0.0f) {
            float f11 = this.f40404d;
            if (f10 > f11 || f10 < f11) {
                this.f40404d = f10;
                setBottom(0);
                forceLayout();
            }
        }
    }

    public ConnectSharedContentImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f40404d = 1.0f;
    }

    public ConnectSharedContentImageView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f40404d = 1.0f;
        this.f40404d = context.getTheme().obtainStyledAttributes(attributeSet, com.apple.android.music.P0.f38141e, i10, 0).getFloat(0, 1.0f);
    }

    @Override // com.apple.android.music.common.InterfaceC3450b
    public final void e() {
    }

    @Override // com.apple.android.music.common.InterfaceC3450b
    public void setBackgroundColor(String str) {
    }

    @Override // com.apple.android.music.common.InterfaceC3450b
    public void setCircularImage(boolean z10) {
    }

    @Override // com.apple.android.music.common.InterfaceC3450b
    public void setPlaceholderId(int i10) {
    }

    @Override // com.apple.android.music.common.InterfaceC3450b
    public final void g(p015ad.h hVar, String... strArr) {
    }
}
