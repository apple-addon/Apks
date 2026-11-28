package com.google.android.material.tabs;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import p491Xe.C7829b;
import p855rf.C22957A;

/* JADX INFO: renamed from: com.google.android.material.tabs.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C17679a {
    /* JADX INFO: renamed from: a */
    public static RectF m22533a(TabLayout tabLayout, View view) {
        if (view == null) {
            return new RectF();
        }
        if (tabLayout.f56588j0 || !(view instanceof TabLayout.C17677i)) {
            return new RectF(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
        TabLayout.C17677i c17677i = (TabLayout.C17677i) view;
        int contentWidth = c17677i.getContentWidth();
        int contentHeight = c17677i.getContentHeight();
        int iM29277c = (int) C22957A.m29277c(c17677i.getContext(), 24);
        if (contentWidth < iM29277c) {
            contentWidth = iM29277c;
        }
        int right = (c17677i.getRight() + c17677i.getLeft()) / 2;
        int bottom = (c17677i.getBottom() + c17677i.getTop()) / 2;
        int i10 = contentWidth / 2;
        return new RectF(right - i10, bottom - (contentHeight / 2), i10 + right, (right / 2) + bottom);
    }

    /* JADX INFO: renamed from: b */
    public void mo2452b(TabLayout tabLayout, View view, View view2, float f10, Drawable drawable) {
        RectF rectFM22533a = m22533a(tabLayout, view);
        RectF rectFM22533a2 = m22533a(tabLayout, view2);
        drawable.setBounds(C7829b.m10267c(f10, (int) rectFM22533a.left, (int) rectFM22533a2.left), drawable.getBounds().top, C7829b.m10267c(f10, (int) rectFM22533a.right, (int) rectFM22533a2.right), drawable.getBounds().bottom);
    }
}
