package com.apple.android.music.icloud2.fragment;

import com.apple.android.music.R;
import com.google.android.gms.internal.measurement.C17167h0;
import kotlin.Unit;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C12524h extends C19980k implements InterfaceC21222a<Unit> {
    @Override // p803oi.InterfaceC21222a
    public final Unit invoke() {
        FamilyInfoFragment familyInfoFragment = (FamilyInfoFragment) this.receiver;
        int i10 = FamilyInfoFragment.f44578e;
        String string = familyInfoFragment.getString(R.string.account_payment_information);
        C19981l.m26524f(string, "getString(...)");
        C17167h0.m21480h(familyInfoFragment, string, "edit-address");
        return Unit.f64582a;
    }
}
