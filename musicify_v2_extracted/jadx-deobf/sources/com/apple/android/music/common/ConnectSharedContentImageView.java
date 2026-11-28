package com.apple.android.music.common;

import ad.C8488h;
import android.content.Context;
import android.util.AttributeSet;
import android.util.Pair;
import com.apple.android.music.C10587P0;
import p465W7.C7423e;
import p689i7.C19120e;
import p709j7.EnumC19326a;
import p821q.C21717o;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ConnectSharedContentImageView extends C21717o implements InterfaceC11819b {

    /* JADX INFO: renamed from: d */
    public float f41587d;

    public ConnectSharedContentImageView(Context context) {
        super(context);
        this.f41587d = 1.0f;
    }

    @Override // com.apple.android.music.common.InterfaceC11819b
    /* JADX INFO: renamed from: f */
    public final void mo15758f(C8488h c8488h, EnumC19326a enumC19326a, String str, String str2) {
        mo15760h(c8488h, enumC19326a, str);
    }

    @Override // com.apple.android.music.common.InterfaceC11819b
    /* JADX INFO: renamed from: h */
    public final void mo15760h(C8488h c8488h, EnumC19326a enumC19326a, String str) {
        C19120e.c cVar = new C19120e.c(str, this, null);
        cVar.f61271d = c8488h;
        cVar.f61272e = enumC19326a;
        C19120e.m25345f(cVar);
    }

    @Override // android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i10, int i11) {
        Pair pairM9872a = C7423e.m9872a(this.f41587d, i10, i11);
        super.onMeasure(((Integer) pairM9872a.first).intValue(), ((Integer) pairM9872a.second).intValue());
    }

    public void setAspectRatio(float f10) {
        if (f10 > 0.0f) {
            float f11 = this.f41587d;
            if (f10 > f11 || f10 < f11) {
                this.f41587d = f10;
                setBottom(0);
                forceLayout();
            }
        }
    }

    public ConnectSharedContentImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f41587d = 1.0f;
    }

    public ConnectSharedContentImageView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f41587d = 1.0f;
        this.f41587d = context.getTheme().obtainStyledAttributes(attributeSet, C10587P0.f38766e, i10, 0).getFloat(0, 1.0f);
    }

    @Override // com.apple.android.music.common.InterfaceC11819b
    /* JADX INFO: renamed from: e */
    public final void mo15757e() {
    }

    @Override // com.apple.android.music.common.InterfaceC11819b
    public void setBackgroundColor(String str) {
    }

    @Override // com.apple.android.music.common.InterfaceC11819b
    public void setCircularImage(boolean z10) {
    }

    @Override // com.apple.android.music.common.InterfaceC11819b
    public void setPlaceholderId(int i10) {
    }

    @Override // com.apple.android.music.common.InterfaceC11819b
    /* JADX INFO: renamed from: g */
    public final void mo15759g(C8488h c8488h, String... strArr) {
    }
}
