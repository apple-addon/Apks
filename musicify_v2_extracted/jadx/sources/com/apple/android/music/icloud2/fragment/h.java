package com.apple.android.music.icloud2.fragment;

import com.apple.android.music.R;
import com.google.android.gms.internal.measurement.C4609h0;
import kotlin.Unit;
import kotlin.jvm.internal.C5267k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h extends C5267k implements p308oi.a<Unit> {
    @Override // p308oi.a
    public final Unit invoke() {
        FamilyInfoFragment familyInfoFragment = (FamilyInfoFragment) this.receiver;
        int i10 = FamilyInfoFragment.f43360e;
        String string = familyInfoFragment.getString(R.string.account_payment_information);
        kotlin.jvm.internal.l.f(string, "getString(...)");
        C4609h0.h(familyInfoFragment, string, "edit-address");
        return Unit.f62964a;
    }
}
