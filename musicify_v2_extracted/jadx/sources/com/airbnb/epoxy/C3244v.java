package com.airbnb.epoxy;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: com.airbnb.epoxy.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3244v extends RecyclerView.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f37581a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f37582b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f37583c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f37584d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f37585e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f37586f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f37587g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f37588h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f37589i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f37590j;

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void f(Rect rect, View view, RecyclerView recyclerView, RecyclerView.z zVar) {
        boolean z10;
        boolean z11;
        rect.setEmpty();
        recyclerView.getClass();
        int iM = RecyclerView.M(view);
        if (iM == -1) {
            return;
        }
        RecyclerView.n layoutManager = recyclerView.getLayoutManager();
        int iD = recyclerView.getAdapter().d();
        this.f37584d = iM == 0;
        int i10 = iD - 1;
        this.f37585e = iM == i10;
        this.f37583c = layoutManager.r();
        this.f37582b = layoutManager.s();
        boolean z12 = layoutManager instanceof GridLayoutManager;
        this.f37586f = z12;
        if (z12) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            GridLayoutManager.c cVar = gridLayoutManager.f33063n0;
            int iF = cVar.f(iM);
            int i11 = gridLayoutManager.f33058i0;
            int iE = cVar.e(iM, i11);
            this.f37587g = iE == 0;
            this.f37588h = iE + iF == i11;
            int i12 = 0;
            int iF2 = 0;
            while (true) {
                if (i12 > iM) {
                    z10 = true;
                    break;
                }
                iF2 += cVar.f(i12);
                if (iF2 > i11) {
                    z10 = false;
                    break;
                }
                i12++;
            }
            this.f37589i = z10;
            if (z10) {
                z11 = false;
                break;
            }
            int iF3 = 0;
            while (true) {
                if (i10 < iM) {
                    z11 = true;
                    break;
                }
                iF3 += cVar.f(i10);
                if (iF3 > i11) {
                    z11 = false;
                    break;
                }
                i10--;
            }
            this.f37590j = z11;
        }
        boolean z13 = this.f37586f;
        boolean z14 = !z13 ? !this.f37583c || this.f37584d : (!this.f37583c || this.f37589i) && (!this.f37582b || this.f37587g);
        boolean z15 = !z13 ? !this.f37583c || this.f37585e : (!this.f37583c || this.f37590j) && (!this.f37582b || this.f37588h);
        boolean z16 = !z13 ? !this.f37582b || this.f37584d : (!this.f37583c || this.f37587g) && (!this.f37582b || this.f37589i);
        boolean z17 = !z13 ? !this.f37582b || this.f37585e : (!this.f37583c || this.f37588h) && (!this.f37582b || this.f37590j);
        boolean z18 = this.f37583c;
        boolean z19 = (layoutManager instanceof LinearLayoutManager) && ((LinearLayoutManager) layoutManager).f33089V;
        boolean z20 = layoutManager.U() == 1;
        if (z18 && z20) {
            z19 = !z19;
        }
        if (!z19) {
            boolean z21 = z15;
            z15 = z14;
            z14 = z21;
        } else if (!this.f37583c) {
            boolean z22 = z16;
            z16 = z17;
            z17 = z22;
            boolean z23 = z15;
            z15 = z14;
            z14 = z23;
        }
        int i13 = this.f37581a / 2;
        rect.right = z14 ? i13 : 0;
        rect.left = z15 ? i13 : 0;
        rect.top = z16 ? i13 : 0;
        rect.bottom = z17 ? i13 : 0;
    }
}
