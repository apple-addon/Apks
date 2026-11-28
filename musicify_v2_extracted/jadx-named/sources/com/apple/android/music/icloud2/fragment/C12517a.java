package com.apple.android.music.icloud2.fragment;

import com.apple.android.music.icloud2.model.AddNewMemberViewModel;
import kotlin.Unit;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C12517a extends C19980k implements InterfaceC21233l<String, Unit> {
    @Override // p803oi.InterfaceC21233l
    public final Unit invoke(String str) {
        String p8 = str;
        C19981l.m26525g(p8, "p0");
        ((AddNewMemberViewModel) this.receiver).search(p8);
        return Unit.f64582a;
    }
}
