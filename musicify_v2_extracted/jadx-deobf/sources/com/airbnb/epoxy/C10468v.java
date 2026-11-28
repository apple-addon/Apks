package com.airbnb.epoxy;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: com.airbnb.epoxy.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C10468v extends RecyclerView.AbstractC9412m {

    /* JADX INFO: renamed from: a */
    public int f38170a;

    /* JADX INFO: renamed from: b */
    public boolean f38171b;

    /* JADX INFO: renamed from: c */
    public boolean f38172c;

    /* JADX INFO: renamed from: d */
    public boolean f38173d;

    /* JADX INFO: renamed from: e */
    public boolean f38174e;

    /* JADX INFO: renamed from: f */
    public boolean f38175f;

    /* JADX INFO: renamed from: g */
    public boolean f38176g;

    /* JADX INFO: renamed from: h */
    public boolean f38177h;

    /* JADX INFO: renamed from: i */
    public boolean f38178i;

    /* JADX INFO: renamed from: j */
    public boolean f38179j;

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9412m
    /* JADX INFO: renamed from: f */
    public final void mo13264f(Rect rect, View view, RecyclerView recyclerView, RecyclerView.C9425z c9425z) {
        boolean z10;
        boolean z11;
        rect.setEmpty();
        recyclerView.getClass();
        int iM13434M = RecyclerView.m13434M(view);
        if (iM13434M == -1) {
            return;
        }
        RecyclerView.AbstractC9413n layoutManager = recyclerView.getLayoutManager();
        int iMo8627d = recyclerView.getAdapter().mo8627d();
        this.f38173d = iM13434M == 0;
        int i10 = iMo8627d - 1;
        this.f38174e = iM13434M == i10;
        this.f38172c = layoutManager.mo13412r();
        this.f38171b = layoutManager.mo13414s();
        boolean z12 = layoutManager instanceof GridLayoutManager;
        this.f38175f = z12;
        if (z12) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            GridLayoutManager.AbstractC9388c abstractC9388c = gridLayoutManager.f33564n0;
            int iMo13363f = abstractC9388c.mo13363f(iM13434M);
            int i11 = gridLayoutManager.f33559i0;
            int iMo13362e = abstractC9388c.mo13362e(iM13434M, i11);
            this.f38176g = iMo13362e == 0;
            this.f38177h = iMo13362e + iMo13363f == i11;
            int i12 = 0;
            int iMo13363f2 = 0;
            while (true) {
                if (i12 > iM13434M) {
                    z10 = true;
                    break;
                }
                iMo13363f2 += abstractC9388c.mo13363f(i12);
                if (iMo13363f2 > i11) {
                    z10 = false;
                    break;
                }
                i12++;
            }
            this.f38178i = z10;
            if (z10) {
                z11 = false;
                break;
            }
            int iMo13363f3 = 0;
            while (true) {
                if (i10 < iM13434M) {
                    z11 = true;
                    break;
                }
                iMo13363f3 += abstractC9388c.mo13363f(i10);
                if (iMo13363f3 > i11) {
                    z11 = false;
                    break;
                }
                i10--;
            }
            this.f38179j = z11;
        }
        boolean z13 = this.f38175f;
        boolean z14 = !z13 ? !this.f38172c || this.f38173d : (!this.f38172c || this.f38178i) && (!this.f38171b || this.f38176g);
        boolean z15 = !z13 ? !this.f38172c || this.f38174e : (!this.f38172c || this.f38179j) && (!this.f38171b || this.f38177h);
        boolean z16 = !z13 ? !this.f38171b || this.f38173d : (!this.f38172c || this.f38176g) && (!this.f38171b || this.f38178i);
        boolean z17 = !z13 ? !this.f38171b || this.f38174e : (!this.f38172c || this.f38177h) && (!this.f38171b || this.f38179j);
        boolean z18 = this.f38172c;
        boolean z19 = (layoutManager instanceof LinearLayoutManager) && ((LinearLayoutManager) layoutManager).f33590V;
        boolean z20 = layoutManager.m13589U() == 1;
        if (z18 && z20) {
            z19 = !z19;
        }
        if (!z19) {
            boolean z21 = z15;
            z15 = z14;
            z14 = z21;
        } else if (!this.f38172c) {
            boolean z22 = z16;
            z16 = z17;
            z17 = z22;
            boolean z23 = z15;
            z15 = z14;
            z14 = z23;
        }
        int i13 = this.f38170a / 2;
        rect.right = z14 ? i13 : 0;
        rect.left = z15 ? i13 : 0;
        rect.top = z16 ? i13 : 0;
        rect.bottom = z17 ? i13 : 0;
    }
}
