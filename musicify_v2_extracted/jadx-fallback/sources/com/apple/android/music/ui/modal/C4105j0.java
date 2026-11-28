package com.apple.android.music.ui.modal;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.j0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4105j0 implements p308oi.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50924a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.p f50925b;

    public /* synthetic */ C4105j0(int r1, p308oi.p r2) {
            r0 = this;
            r0.f50924a = r1
            r0.f50925b = r2
            r0.<init>()
            return
    }

    @Override // p308oi.q
    public final java.lang.Object invoke(java.lang.Object r4, java.lang.Object r5, java.lang.Object r6) {
            r3 = this;
            int r0 = r3.f50924a
            switch(r0) {
                case 0: goto L31;
                default: goto L5;
            }
        L5:
            w0.K5 r4 = (p446w0.K5) r4
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Number r6 = (java.lang.Number) r6
            int r4 = r6.intValue()
            r6 = r4 & 17
            r0 = 16
            r1 = 0
            r2 = 1
            if (r6 == r0) goto L19
            r6 = r2
            goto L1a
        L19:
            r6 = r1
        L1a:
            r4 = r4 & r2
            boolean r4 = r5.s(r4, r6)
            if (r4 == 0) goto L2b
            java.lang.Integer r4 = java.lang.Integer.valueOf(r1)
            oi.p r3 = r3.f50925b
            r3.invoke(r5, r4)
            goto L2e
        L2b:
            r5.I()
        L2e:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L31:
            S.A r4 = (S.A) r4
            z0.n r5 = (p506z0.InterfaceC6988n) r5
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            java.lang.String r0 = "$this$BottomSheetScaffold"
            kotlin.jvm.internal.l.g(r4, r0)
            r0 = r6 & 6
            if (r0 != 0) goto L4e
            boolean r0 = r5.O(r4)
            if (r0 == 0) goto L4c
            r0 = 4
            goto L4d
        L4c:
            r0 = 2
        L4d:
            r6 = r6 | r0
        L4e:
            r0 = r6 & 19
            r1 = 18
            if (r0 != r1) goto L5f
            boolean r0 = r5.j()
            if (r0 != 0) goto L5b
            goto L5f
        L5b:
            r5.I()
            goto L6c
        L5f:
            r6 = r6 & 14
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            oi.p r3 = r3.f50925b
            H0.h r3 = (H0.h) r3
            r3.invoke(r4, r5, r6)
        L6c:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
