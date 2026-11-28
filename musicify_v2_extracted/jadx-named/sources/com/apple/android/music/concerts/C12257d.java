package com.apple.android.music.concerts;

import android.content.Intent;
import android.net.Uri;
import kotlin.Unit;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: com.apple.android.music.concerts.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C12257d extends C19980k implements InterfaceC21233l<String, Unit> {
    @Override // p803oi.InterfaceC21233l
    public final Unit invoke(String str) {
        String p8 = str;
        C19981l.m26525g(p8, "p0");
        ConcertDetailsFragment concertDetailsFragment = (ConcertDetailsFragment) this.receiver;
        int i10 = ConcertDetailsFragment.f43928g;
        concertDetailsFragment.getClass();
        concertDetailsFragment.requireContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(p8)));
        return Unit.f64582a;
    }
}
