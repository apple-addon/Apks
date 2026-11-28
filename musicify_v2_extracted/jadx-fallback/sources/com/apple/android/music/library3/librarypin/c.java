package com.apple.android.music.library3.librarypin;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44677a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.l f44678b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f44679c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f44680d;

    public /* synthetic */ c(p308oi.a r2, p308oi.l r3, com.apple.android.music.mediaapi.models.MediaEntity r4) {
            r1 = this;
            r0 = 0
            r1.f44677a = r0
            r1.<init>()
            r1.f44680d = r2
            r1.f44678b = r3
            r1.f44679c = r4
            return
    }

    public /* synthetic */ c(p308oi.l r2, com.apple.android.music.mediaapi.models.MediaEntity r3, com.apple.android.music.mediaapi.models.MediaEntity r4) {
            r1 = this;
            r0 = 1
            r1.f44677a = r0
            r1.<init>()
            r1.f44678b = r2
            r1.f44679c = r3
            r1.f44680d = r4
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r1 = this;
            int r0 = r1.f44677a
            switch(r0) {
                case 0: goto L15;
                default: goto L5;
            }
        L5:
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r1.f44679c
            if (r0 != 0) goto Ld
            java.lang.Object r0 = r1.f44680d
            com.apple.android.music.mediaapi.models.MediaEntity r0 = (com.apple.android.music.mediaapi.models.MediaEntity) r0
        Ld:
            oi.l r1 = r1.f44678b
            r1.invoke(r0)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L15:
            java.lang.Object r0 = r1.f44680d
            oi.a r0 = (p308oi.a) r0
            r0.invoke()
            oi.l r0 = r1.f44678b
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r1.f44679c
            r0.invoke(r1)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
