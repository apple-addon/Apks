package com.google.android.datatransport.cct;

import androidx.annotation.Keep;
import p122Fd.C1416c;
import p184Id.AbstractC2376h;
import p184Id.InterfaceC2372d;
import p184Id.InterfaceC2381m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Keep
public class CctBackendFactory implements InterfaceC2372d {
    @Override // p184Id.InterfaceC2372d
    public InterfaceC2381m create(AbstractC2376h abstractC2376h) {
        return new C1416c(abstractC2376h.mo3740a(), abstractC2376h.mo3743d(), abstractC2376h.mo3742c());
    }
}
