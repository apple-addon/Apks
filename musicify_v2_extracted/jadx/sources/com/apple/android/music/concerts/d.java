package com.apple.android.music.concerts;

import android.content.Intent;
import android.net.Uri;
import kotlin.Unit;
import kotlin.jvm.internal.C5267k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d extends C5267k implements p308oi.l<String, Unit> {
    @Override // p308oi.l
    public final Unit invoke(String str) {
        String p8 = str;
        kotlin.jvm.internal.l.g(p8, "p0");
        ConcertDetailsFragment concertDetailsFragment = (ConcertDetailsFragment) this.receiver;
        int i10 = ConcertDetailsFragment.f42721g;
        concertDetailsFragment.getClass();
        concertDetailsFragment.requireContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(p8)));
        return Unit.f62964a;
    }
}
