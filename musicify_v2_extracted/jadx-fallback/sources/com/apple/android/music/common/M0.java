package com.apple.android.music.common;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class M0 implements Dh.g<com.apple.android.music.model.notifications.InappPayload, com.apple.android.music.common.O0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.O0 f40502a;

    public M0(com.apple.android.music.common.O0 r1) {
            r0 = this;
            r0.<init>()
            r0.f40502a = r1
            return
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public final com.apple.android.music.common.O0 mo3apply(com.apple.android.music.model.notifications.InappPayload r3) throws java.lang.Throwable {
            r2 = this;
            com.apple.android.music.model.notifications.InappPayload r3 = (com.apple.android.music.model.notifications.InappPayload) r3
            com.apple.android.music.common.O0 r2 = r2.f40502a
            r0 = 1
            r2.f40609f = r0
            if (r3 == 0) goto L22
            com.apple.android.music.model.notifications.CommandPayload r1 = r3.getCommandPayload()
            if (r1 == 0) goto L22
            com.apple.android.music.model.notifications.CommandPayload r1 = r3.getCommandPayload()
            com.apple.android.music.model.notifications.TemplateParameters r1 = r1.getParameters()
            if (r1 == 0) goto L22
            r2.f40610g = r3
            r2.f42691b = r0
            r3 = 1113(0x459, float:1.56E-42)
            r2.f40608e = r3
            return r2
        L22:
            r3 = 0
            r2.f42691b = r3
            return r2
    }
}
