package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3280f0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f39136b;

    public /* synthetic */ C3280f0(java.lang.String r1, int r2) {
            r0 = this;
            r0.f39135a = r2
            r0.f39136b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r2) {
            r1 = this;
            java.lang.String r0 = r1.f39136b
            int r1 = r1.f39135a
            w1.L r2 = (p447w1.L) r2
            switch(r1) {
                case 0: goto Lf;
                default: goto L9;
            }
        L9:
            p447w1.H.l(r0, r2)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        Lf:
            java.util.HashMap<java.lang.String, java.lang.String> r1 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment.f38841g
            java.lang.String r1 = "$this$clearAndSetSemantics"
            kotlin.jvm.internal.l.g(r2, r1)
            if (r0 == 0) goto L1b
            p447w1.H.h(r0, r2)
        L1b:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
