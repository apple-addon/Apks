package p124Ff;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.material.tabs.C17679a;
import com.google.android.material.tabs.TabLayout;
import p491Xe.C7829b;

/* JADX INFO: renamed from: Ff.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1426a extends C17679a {
    @Override // com.google.android.material.tabs.C17679a
    /* JADX INFO: renamed from: b */
    public final void mo2452b(TabLayout tabLayout, View view, View view2, float f10, Drawable drawable) {
        float fSin;
        float fCos;
        RectF rectFM22533a = C17679a.m22533a(tabLayout, view);
        RectF rectFM22533a2 = C17679a.m22533a(tabLayout, view2);
        if (rectFM22533a.left < rectFM22533a2.left) {
            double d10 = (((double) f10) * 3.141592653589793d) / 2.0d;
            fSin = (float) (1.0d - Math.cos(d10));
            fCos = (float) Math.sin(d10);
        } else {
            double d11 = (((double) f10) * 3.141592653589793d) / 2.0d;
            fSin = (float) Math.sin(d11);
            fCos = (float) (1.0d - Math.cos(d11));
        }
        drawable.setBounds(C7829b.m10267c(fSin, (int) rectFM22533a.left, (int) rectFM22533a2.left), drawable.getBounds().top, C7829b.m10267c(fCos, (int) rectFM22533a.right, (int) rectFM22533a2.right), drawable.getBounds().bottom);
    }
}
