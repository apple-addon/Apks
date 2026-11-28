package p124Ff;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.material.tabs.C17679a;
import com.google.android.material.tabs.TabLayout;
import p491Xe.C7829b;

/* JADX INFO: renamed from: Ff.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1427b extends C17679a {
    @Override // com.google.android.material.tabs.C17679a
    /* JADX INFO: renamed from: b */
    public final void mo2452b(TabLayout tabLayout, View view, View view2, float f10, Drawable drawable) {
        if (f10 >= 0.5f) {
            view = view2;
        }
        RectF rectFM22533a = C17679a.m22533a(tabLayout, view);
        float fM10266b = f10 < 0.5f ? C7829b.m10266b(1.0f, 0.0f, 0.0f, 0.5f, f10) : C7829b.m10266b(0.0f, 1.0f, 0.5f, 1.0f, f10);
        drawable.setBounds((int) rectFM22533a.left, drawable.getBounds().top, (int) rectFM22533a.right, drawable.getBounds().bottom);
        drawable.setAlpha((int) (fM10266b * 255.0f));
    }
}
