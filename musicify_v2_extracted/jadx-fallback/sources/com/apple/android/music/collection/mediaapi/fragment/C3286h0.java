package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.h0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3286h0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39148a;

    public /* synthetic */ C3286h0(int r1) {
            r0 = this;
            r0.f39148a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r3) {
            r2 = this;
            int r2 = r2.f39148a
            switch(r2) {
                case 0: goto L5e;
                case 1: goto L53;
                case 2: goto L4b;
                case 3: goto L3e;
                case 4: goto Lf;
                default: goto L5;
            }
        L5:
            Y5.b$b$b r3 = (Y5.b.AbstractC0289b.C0290b) r3
            java.lang.String r2 = "state"
            kotlin.jvm.internal.l.g(r3, r2)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        Lf:
            o5.a r3 = (p295o5.a) r3
            java.lang.String r2 = "_connection"
            kotlin.jvm.internal.l.g(r3, r2)
            java.lang.String r2 = "SELECT SUM(dataSize) FROM cached_entity"
            o5.c r2 = r3.J0(r2)
            boolean r3 = r2.H0()     // Catch: java.lang.Throwable -> L34
            r0 = 0
            if (r3 == 0) goto L36
            r3 = 0
            boolean r1 = r2.N(r3)     // Catch: java.lang.Throwable -> L34
            if (r1 == 0) goto L2b
            goto L36
        L2b:
            long r0 = r2.n0(r3)     // Catch: java.lang.Throwable -> L34
            java.lang.Long r0 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Throwable -> L34
            goto L36
        L34:
            r3 = move-exception
            goto L3a
        L36:
            r2.close()
            return r0
        L3a:
            r2.close()
            throw r3
        L3e:
            J4.x r3 = (J4.C1483x) r3
            java.lang.String r2 = "it"
            kotlin.jvm.internal.l.g(r3, r2)
            r3.I()
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L4b:
            java.lang.Long r3 = (java.lang.Long) r3
            r3.longValue()
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L53:
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r2 = r3.intValue()
            java.lang.CharSequence r2 = com.apple.android.music.data.emoji.db.dao.EmojiDao.b(r2)
            return r2
        L5e:
            w1.L r3 = (p447w1.L) r3
            java.util.HashMap<java.lang.String, java.lang.String> r2 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment.f38841g
            java.lang.String r2 = "$this$clearAndSetSemantics"
            kotlin.jvm.internal.l.g(r3, r2)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
