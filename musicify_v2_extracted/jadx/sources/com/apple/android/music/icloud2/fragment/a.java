package com.apple.android.music.icloud2.fragment;

import com.apple.android.music.icloud2.model.AddNewMemberViewModel;
import kotlin.Unit;
import kotlin.jvm.internal.C5267k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a extends C5267k implements p308oi.l<String, Unit> {
    @Override // p308oi.l
    public final Unit invoke(String str) {
        String p8 = str;
        kotlin.jvm.internal.l.g(p8, "p0");
        ((AddNewMemberViewModel) this.receiver).search(p8);
        return Unit.f62964a;
    }
}
