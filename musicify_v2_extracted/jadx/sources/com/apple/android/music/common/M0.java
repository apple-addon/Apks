package com.apple.android.music.common;

import com.apple.android.music.model.notifications.InappPayload;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class M0 implements Dh.g<InappPayload, O0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ O0 f40502a;

    public M0(O0 o10) {
        this.f40502a = o10;
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public final O0 mo3apply(InappPayload inappPayload) throws Throwable {
        InappPayload inappPayload2 = inappPayload;
        O0 o10 = this.f40502a;
        o10.f40609f = true;
        if (inappPayload2 == null || inappPayload2.getCommandPayload() == null || inappPayload2.getCommandPayload().getParameters() == null) {
            o10.f42691b = false;
            return o10;
        }
        o10.f40610g = inappPayload2;
        o10.f42691b = true;
        o10.f40608e = 1113;
        return o10;
    }
}
