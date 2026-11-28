package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class N0 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f38802b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f38803c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f38804d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p020ai.InterfaceC2826f f38805e;

    public /* synthetic */ N0(O0.i r2, p506z0.T r3, H0.h r4, int r5) {
            r1 = this;
            r0 = 1
            r1.f38801a = r0
            r1.<init>()
            r1.f38803c = r2
            r1.f38804d = r3
            r1.f38805e = r4
            r1.f38802b = r5
            return
    }

    public /* synthetic */ N0(com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r1, p337q7.k r2, int r3, p308oi.a r4, int r5) {
            r0 = this;
            r5 = 0
            r0.f38801a = r5
            r0.<init>()
            r0.f38803c = r1
            r0.f38804d = r2
            r0.f38802b = r3
            r0.f38805e = r4
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r7, java.lang.Object r8) {
            r6 = this;
            java.lang.Object r0 = r6.f38804d
            java.lang.Object r1 = r6.f38803c
            ai.f r2 = r6.f38805e
            int r3 = r6.f38801a
            switch(r3) {
                case 0: goto L26;
                default: goto Lb;
            }
        Lb:
            z0.n r7 = (p506z0.InterfaceC6988n) r7
            java.lang.Integer r8 = (java.lang.Integer) r8
            r8.getClass()
            int r6 = r6.f38802b
            r6 = r6 | 1
            int r6 = com.apple.android.music.library3.librarypin.o.m(r6)
            H0.h r2 = (H0.h) r2
            O0.i r1 = (O0.i) r1
            z0.T r0 = (p506z0.T) r0
            p172i0.g.a(r1, r0, r2, r7, r6)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L26:
            r4 = r7
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Integer r8 = (java.lang.Integer) r8
            r8.getClass()
            java.util.HashMap<java.lang.String, java.lang.String> r7 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.f38861e
            r7 = 385(0x181, float:5.4E-43)
            int r5 = com.apple.android.music.library3.librarypin.o.m(r7)
            q7.k r0 = (p337q7.k) r0
            int r6 = r6.f38802b
            r3 = r2
            oi.a r3 = (p308oi.a) r3
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r1 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment) r1
            r2 = r1
            r1 = r0
            r0 = r2
            r2 = r6
            r0.t1(r1, r2, r3, r4, r5)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
