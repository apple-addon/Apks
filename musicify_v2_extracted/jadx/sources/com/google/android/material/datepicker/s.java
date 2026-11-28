package com.google.android.material.datepicker;

import android.view.View;
import p468x2.InterfaceC6773q;
import p468x2.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class s implements InterfaceC6773q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f54725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f54726b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f54727c;

    public s(View view, int i10, int i11) {
        this.f54725a = i10;
        this.f54726b = view;
        this.f54727c = i11;
    }

    @Override // p468x2.InterfaceC6773q
    public final V f(View view, V v9) {
        int i10 = v9.f82818a.g(519).f65671b;
        View view2 = this.f54726b;
        int i11 = this.f54725a;
        if (i11 >= 0) {
            view2.getLayoutParams().height = i11 + i10;
            view2.setLayoutParams(view2.getLayoutParams());
        }
        view2.setPadding(view2.getPaddingLeft(), this.f54727c + i10, view2.getPaddingRight(), view2.getPaddingBottom());
        return v9;
    }
}
