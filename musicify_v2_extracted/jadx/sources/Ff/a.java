package Ff;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.material.tabs.TabLayout;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends com.google.android.material.tabs.a {
    @Override // com.google.android.material.tabs.a
    public final void b(TabLayout tabLayout, View view, View view2, float f10, Drawable drawable) {
        float fSin;
        float fCos;
        RectF rectFA = com.google.android.material.tabs.a.a(tabLayout, view);
        RectF rectFA2 = com.google.android.material.tabs.a.a(tabLayout, view2);
        if (rectFA.left < rectFA2.left) {
            double d10 = (((double) f10) * 3.141592653589793d) / 2.0d;
            fSin = (float) (1.0d - Math.cos(d10));
            fCos = (float) Math.sin(d10);
        } else {
            double d11 = (((double) f10) * 3.141592653589793d) / 2.0d;
            fSin = (float) Math.sin(d11);
            fCos = (float) (1.0d - Math.cos(d11));
        }
        drawable.setBounds(Xe.b.c(fSin, (int) rectFA.left, (int) rectFA2.left), drawable.getBounds().top, Xe.b.c(fCos, (int) rectFA.right, (int) rectFA2.right), drawable.getBounds().bottom);
    }
}
