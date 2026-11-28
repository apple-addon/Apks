package com.apple.android.music.mli;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45503a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f45504b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f45505c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f45506d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f45507e;

    public /* synthetic */ i(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, java.lang.Object r4, int r5) {
            r0 = this;
            r0.f45503a = r5
            r0.f45504b = r1
            r0.f45505c = r2
            r0.f45506d = r3
            r0.f45507e = r4
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r3 = this;
            int r0 = r3.f45503a
            switch(r0) {
                case 0: goto L1e;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r3.f45504b
            w0.n4 r0 = (p446w0.C6461n4) r0
            java.lang.Object r1 = r3.f45505c
            I.E r1 = (I.E) r1
            r0.f79433e = r1
            java.lang.Object r1 = r3.f45506d
            I.E r1 = (I.E) r1
            r0.f79434f = r1
            java.lang.Object r3 = r3.f45507e
            I.E r3 = (I.E) r3
            r0.f79431c = r3
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L1e:
            java.lang.Object r0 = r3.f45507e
            com.apple.android.music.mediaapi.models.mli.MliProgress$MliProgressResult r0 = (com.apple.android.music.mediaapi.models.mli.MliProgress.MliProgressResult) r0
            java.lang.Object r1 = r3.f45505c
            com.apple.android.music.mli.MLIViewModel r1 = (com.apple.android.music.mli.MLIViewModel) r1
            java.lang.Object r2 = r3.f45504b
            com.apple.android.music.mediaapi.models.mli.ProgressAction r2 = (com.apple.android.music.mediaapi.models.mli.ProgressAction) r2
            java.lang.Object r3 = r3.f45506d
            com.apple.android.music.mli.MLIViewModel$a r3 = (com.apple.android.music.mli.MLIViewModel.a) r3
            kotlin.Unit r3 = com.apple.android.music.mli.MLIViewModel.b(r2, r3, r1, r0)
            return r3
    }
}
