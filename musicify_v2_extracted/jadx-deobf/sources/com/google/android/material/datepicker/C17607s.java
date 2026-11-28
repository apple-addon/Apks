package com.google.android.material.datepicker;

import android.view.View;
import p943x2.C24877V;
import p943x2.InterfaceC24895q;

/* JADX INFO: renamed from: com.google.android.material.datepicker.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17607s implements InterfaceC24895q {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f56182a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ View f56183b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f56184c;

    public C17607s(View view, int i10, int i11) {
        this.f56182a = i10;
        this.f56183b = view;
        this.f56184c = i11;
    }

    @Override // p943x2.InterfaceC24895q
    /* JADX INFO: renamed from: f */
    public final C24877V mo223f(View view, C24877V c24877v) {
        int i10 = c24877v.f84666a.mo30999g(519).f67327b;
        View view2 = this.f56183b;
        int i11 = this.f56182a;
        if (i11 >= 0) {
            view2.getLayoutParams().height = i11 + i10;
            view2.setLayoutParams(view2.getLayoutParams());
        }
        view2.setPadding(view2.getPaddingLeft(), this.f56184c + i10, view2.getPaddingRight(), view2.getPaddingBottom());
        return c24877v;
    }
}
