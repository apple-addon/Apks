package com.google.android.datatransport.cct;

import Fd.c;
import Id.d;
import Id.h;
import Id.m;
import androidx.annotation.Keep;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Keep
public class CctBackendFactory implements d {
    @Override // Id.d
    public m create(h hVar) {
        return new c(hVar.a(), hVar.d(), hVar.c());
    }
}
