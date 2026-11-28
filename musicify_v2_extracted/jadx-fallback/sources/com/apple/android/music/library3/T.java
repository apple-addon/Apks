package com.apple.android.music.library3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class T implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44519a;

    public /* synthetic */ T(int r1) {
            r0 = this;
            r0.f44519a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r3, java.lang.Object r4) {
            r2 = this;
            int r2 = r2.f44519a
            switch(r2) {
                case 0: goto L52;
                case 1: goto L45;
                default: goto L5;
            }
        L5:
            L0.w r3 = (L0.w) r3
            U0.c r4 = (U0.c) r4
            if (r4 != 0) goto Ld
            r2 = 0
            goto L18
        Ld:
            long r2 = r4.f21743a
            r0 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            boolean r2 = U0.c.b(r2, r0)
        L18:
            if (r2 == 0) goto L1d
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            goto L44
        L1d:
            long r2 = r4.f21743a
            r0 = 32
            long r2 = r2 >> r0
            int r2 = (int) r2
            float r2 = java.lang.Float.intBitsToFloat(r2)
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r4.f21743a
            long r3 = r3 & r0
            int r3 = (int) r3
            float r3 = java.lang.Float.intBitsToFloat(r3)
            java.lang.Float r3 = java.lang.Float.valueOf(r3)
            java.lang.Float[] r2 = new java.lang.Float[]{r2, r3}
            java.util.ArrayList r2 = p042bi.o.p(r2)
        L44:
            return r2
        L45:
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            r3.booleanValue()
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            r4.booleanValue()
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L52:
            java.lang.Integer r3 = (java.lang.Integer) r3
            r3.intValue()
            com.apple.android.music.mediaapi.models.MediaEntity r4 = (com.apple.android.music.mediaapi.models.MediaEntity) r4
            java.lang.String r2 = "entity"
            kotlin.jvm.internal.l.g(r4, r2)
            int r2 = r4.getContentType()
            java.lang.Long r3 = r4.getPersistentId()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r0 = "recently-added-item-key-type:"
            r4.<init>(r0)
            r4.append(r2)
            java.lang.String r2 = "-pid:"
            r4.append(r2)
            r4.append(r3)
            java.lang.String r2 = r4.toString()
            return r2
    }
}
