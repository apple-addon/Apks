package com.apple.android.music.utils;

import ai.C8541r;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4111l;
import p394Sh.AbstractC6205a;

/* JADX INFO: renamed from: com.apple.android.music.utils.R0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15518R0 extends AbstractC6205a<Object> {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C4111l f52547b;

    public C15518R0(C4111l c4111l) {
        this.f52547b = c4111l;
    }

    @Override // p1000zh.InterfaceC25925k
    /* JADX INFO: renamed from: c */
    public final void mo1744c(Object t9) {
        C19981l.m26525g(t9, "t");
        dispose();
        C4111l c4111l = this.f52547b;
        if (c4111l.isActive()) {
            c4111l.resumeWith(t9);
        }
    }

    @Override // p1000zh.InterfaceC25925k
    public final void onError(Throwable e10) {
        C19981l.m26525g(e10, "e");
        C4111l c4111l = this.f52547b;
        if (c4111l.isActive()) {
            c4111l.resumeWith(C8541r.m11033a(e10));
        } else {
            e10.getMessage();
        }
    }

    @Override // p1000zh.InterfaceC25925k
    /* JADX INFO: renamed from: b */
    public final void mo1743b() {
    }
}
