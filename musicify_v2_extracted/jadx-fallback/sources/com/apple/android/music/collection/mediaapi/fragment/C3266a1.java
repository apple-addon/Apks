package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.a1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3266a1 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39081a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f39082b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f39083c;

    public /* synthetic */ C3266a1(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f39081a = r2
            r0.f39082b = r1
            r0.f39083c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r10) {
            r9 = this;
            int r0 = r9.f39081a
            switch(r0) {
                case 0: goto L41;
                case 1: goto L32;
                default: goto L5;
            }
        L5:
            r1 = r10
            X0.c r1 = (X0.c) r1
            r1.Z1()
            V0.i0 r3 = new V0.i0
            java.lang.Object r10 = r9.f39083c
            w0.T1 r10 = (p446w0.T1) r10
            I.c<V0.y, I.r> r10 = r10.f78595a0
            kotlin.jvm.internal.l.d(r10)
            java.lang.Object r10 = r10.d()
            V0.y r10 = (V0.C2558y) r10
            long r4 = r10.f23313a
            r3.<init>(r4)
            java.lang.Object r9 = r9.f39082b
            r2 = r9
            V0.k r2 = (V0.C2545k) r2
            r6 = 0
            r7 = 0
            r4 = 0
            r5 = 0
            r8 = 60
            X0.e.A(r1, r2, r3, r4, r5, r6, r7, r8)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L32:
            o5.a r10 = (p295o5.a) r10
            java.lang.Object r0 = r9.f39082b
            com.apple.android.music.data.emoji.db.dao.EmojiGroupDao_Impl r0 = (com.apple.android.music.data.emoji.db.dao.EmojiGroupDao_Impl) r0
            java.lang.Object r9 = r9.f39083c
            com.apple.android.music.data.emoji.db.entities.EmojiGroup[] r9 = (com.apple.android.music.data.emoji.db.entities.EmojiGroup[]) r9
            kotlin.Unit r9 = com.apple.android.music.data.emoji.db.dao.EmojiGroupDao_Impl.c(r0, r9, r10)
            return r9
        L41:
            java.lang.Integer r10 = (java.lang.Integer) r10
            int r10 = r10.intValue()
            java.lang.Object r0 = r9.f39082b
            T0.o r0 = (T0.InterfaceC2347o) r0
            r1 = 0
            r0.x(r1)
            java.lang.Object r9 = r9.f39083c
            z0.r0 r9 = (p506z0.InterfaceC6996r0) r9
            r9.f(r10)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
    }
}
