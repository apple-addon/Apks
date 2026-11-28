package com.apple.android.music.common;

/* JADX INFO: renamed from: com.apple.android.music.common.m0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3479m0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41665a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f41666b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.io.Serializable f41667c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f41668d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f41669e;

    public /* synthetic */ C3479m0(com.apple.android.music.mediaapi.models.MediaEntity r2, com.apple.android.music.common.C3492t0 r3, android.view.View r4, int r5) {
            r1 = this;
            r0 = 0
            r1.f41665a = r0
            r1.<init>()
            r1.f41667c = r2
            r1.f41668d = r3
            r1.f41669e = r4
            r1.f41666b = r5
            return
    }

    public /* synthetic */ C3479m0(java.lang.String r2, p337q7.k r3, int r4, android.content.Context r5) {
            r1 = this;
            r0 = 1
            r1.f41665a = r0
            r1.<init>()
            r1.f41667c = r2
            r1.f41668d = r3
            r1.f41666b = r4
            r1.f41669e = r5
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r6) {
            r5 = this;
            int r0 = r5.f41665a
            switch(r0) {
                case 0: goto L4e;
                default: goto L5;
            }
        L5:
            w1.L r6 = (p447w1.L) r6
            java.lang.String r0 = "$this$semantics"
            kotlin.jvm.internal.l.g(r6, r0)
            java.io.Serializable r0 = r5.f41667c
            java.lang.String r0 = (java.lang.String) r0
            p447w1.H.h(r0, r6)
            java.lang.Object r0 = r5.f41668d
            q7.k r0 = (p337q7.k) r0
            boolean r1 = r0.f69510a
            if (r1 == 0) goto L4b
            int r1 = r5.f41666b
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            oi.l<java.lang.Integer, java.lang.Boolean> r0 = r0.f69514e
            java.lang.Object r0 = r0.invoke(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            java.lang.Object r5 = r5.f41669e
            android.content.Context r5 = (android.content.Context) r5
            if (r0 == 0) goto L3e
            r0 = 2132017424(0x7f140110, float:1.9673126E38)
            java.lang.String r5 = r5.getString(r0)
            kotlin.jvm.internal.l.d(r5)
            goto L48
        L3e:
            r0 = 2132017425(0x7f140111, float:1.9673128E38)
            java.lang.String r5 = r5.getString(r0)
            kotlin.jvm.internal.l.d(r5)
        L48:
            p447w1.H.p(r5, r6)
        L4b:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L4e:
            android.os.Bundle r6 = (android.os.Bundle) r6
            java.lang.String r0 = "clickExtras"
            kotlin.jvm.internal.l.g(r6, r0)
            java.io.Serializable r0 = r5.f41667c
            com.apple.android.music.mediaapi.models.MediaEntity r0 = (com.apple.android.music.mediaapi.models.MediaEntity) r0
            int r1 = r0.getContentType()
            r2 = 27
            java.lang.Object r3 = r5.f41668d
            com.apple.android.music.common.t0 r3 = (com.apple.android.music.common.C3492t0) r3
            java.lang.Object r4 = r5.f41669e
            android.view.View r4 = (android.view.View) r4
            int r5 = r5.f41666b
            if (r1 != r2) goto L77
            com.apple.android.music.model.CollectionItemView r6 = r0.toCollectionItemView(r6)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r3.c0(r6, r4, r5)
            goto L7f
        L77:
            com.apple.android.music.model.CollectionItemView r6 = r0.toCollectionItemView(r6)
            r0 = 0
            r3.a0(r6, r4, r5, r0)
        L7f:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
