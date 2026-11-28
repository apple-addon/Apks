package com.apple.android.music.common;

import com.apple.android.music.model.notifications.InappPayload;
import p083Dh.InterfaceC0875g;

/* JADX INFO: renamed from: com.apple.android.music.common.M0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11515M0 implements InterfaceC0875g<InappPayload, C11558O0> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C11558O0 f41688a;

    public C11515M0(C11558O0 c11558o0) {
        this.f41688a = c11558o0;
    }

    @Override // p083Dh.InterfaceC0875g
    /* JADX INFO: renamed from: apply */
    public final C11558O0 mo32311apply(InappPayload inappPayload) throws Throwable {
        InappPayload inappPayload2 = inappPayload;
        C11558O0 c11558o0 = this.f41688a;
        c11558o0.f41795f = true;
        if (inappPayload2 == null || inappPayload2.getCommandPayload() == null || inappPayload2.getCommandPayload().getParameters() == null) {
            c11558o0.f43897b = false;
            return c11558o0;
        }
        c11558o0.f41796g = inappPayload2;
        c11558o0.f43897b = true;
        c11558o0.f41794e = 1113;
        return c11558o0;
    }
}
