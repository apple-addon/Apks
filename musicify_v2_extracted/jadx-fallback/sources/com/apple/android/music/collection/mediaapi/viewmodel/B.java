package com.apple.android.music.collection.mediaapi.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class B implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39396a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f39397b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f39398c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f39399d;

    public /* synthetic */ B(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, int r4) {
            r0 = this;
            r0.f39396a = r4
            r0.f39397b = r1
            r0.f39398c = r2
            r0.f39399d = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r22) {
            r21 = this;
            r0 = r21
            r1 = r22
            int r2 = r0.f39396a
            switch(r2) {
                case 0: goto Lc8;
                default: goto L9;
            }
        L9:
            r3 = r1
            U.E r3 = (U.E) r3
            java.lang.String r1 = "$this$LazyColumn"
            kotlin.jvm.internal.l.g(r3, r1)
            k8.g r1 = new k8.g
            java.lang.Object r2 = r0.f39397b
            com.apple.android.music.concerts.c r2 = (com.apple.android.music.concerts.c) r2
            r1.<init>(r2)
            H0.h r4 = new H0.h
            r5 = -574597414(0xffffffffddc056da, float:-1.7324381E18)
            r6 = 1
            r4.<init>(r5, r1, r6)
            r1 = 0
            r5 = 3
            U.E.f(r3, r1, r4, r5)
            com.apple.android.music.concerts.c$c r2 = (com.apple.android.music.concerts.c.C0512c) r2
            com.apple.android.music.mediaapi.models.MediaEntity r4 = r2.f42877a
            com.apple.android.music.mediaapi.models.internals.Meta r4 = r4.getMeta()
            if (r4 == 0) goto L3d
            com.apple.android.music.mediaapi.models.internals.Views r4 = r4.getViews()
            if (r4 == 0) goto L3d
            java.lang.String[] r4 = r4.getOrder()
            goto L3e
        L3d:
            r4 = r1
        L3e:
            if (r4 == 0) goto Lc5
            int r6 = r4.length
            r7 = 0
            r8 = r7
        L43:
            if (r7 >= r6) goto Lc5
            r9 = r4[r7]
            int r16 = r8 + 1
            com.apple.android.music.mediaapi.models.MediaEntity r10 = r2.f42877a
            java.util.Map r10 = r10.getViews()
            if (r10 == 0) goto L58
            java.lang.Object r10 = r10.get(r9)
            com.apple.android.music.mediaapi.models.internals.Relationship r10 = (com.apple.android.music.mediaapi.models.internals.Relationship) r10
            goto L59
        L58:
            r10 = r1
        L59:
            if (r10 == 0) goto L60
            java.lang.String r11 = r10.getTitle()
            goto L61
        L60:
            r11 = r1
        L61:
            if (r10 == 0) goto L6e
            com.apple.android.music.mediaapi.models.MediaEntity[] r10 = r10.getEntities()
            if (r10 == 0) goto L6e
            java.util.List r10 = p042bi.n.m0(r10)
            goto L6f
        L6e:
            r10 = r1
        L6f:
            r12 = r10
            java.util.Collection r12 = (java.util.Collection) r12
            if (r12 == 0) goto L7a
            boolean r12 = r12.isEmpty()
            if (r12 == 0) goto L84
        L7a:
            r22 = r2
            r20 = r4
            r2 = r5
            r18 = r6
            r19 = r7
            goto Lb8
        L84:
            k8.e r13 = new k8.e
            java.lang.Object r12 = r0.f39398c
            oi.q r12 = (p308oi.q) r12
            r13.<init>(r12, r8)
            k8.f r14 = new k8.f
            java.lang.Object r8 = r0.f39399d
            oi.q r8 = (p308oi.q) r8
            r12 = 0
            r14.<init>(r8, r12)
            r8 = r6
            r6 = r11
            r11 = 0
            r12 = 0
            r15 = r4
            r4 = 0
            r17 = r5
            r5 = 0
            r18 = r8
            r8 = r9
            r9 = 0
            r19 = r7
            r7 = r10
            r10 = 0
            r20 = r15
            r15 = 971(0x3cb, float:1.36E-42)
            r22 = r2
            r2 = r17
            Sb.R3.a(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            H0.h r4 = p221k8.C5200k.f62400a
            U.E.f(r3, r1, r4, r2)
        Lb8:
            int r7 = r19 + 1
            r5 = r2
            r8 = r16
            r6 = r18
            r4 = r20
            r2 = r22
            goto L43
        Lc5:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        Lc8:
            java.lang.Object r2 = r0.f39397b
            kotlin.jvm.internal.F r2 = (kotlin.jvm.internal.F) r2
            r2.f62969a = r1
            java.lang.Object r2 = r0.f39398c
            kotlin.jvm.internal.F r2 = (kotlin.jvm.internal.F) r2
            java.lang.Object r0 = r0.f39399d
            androidx.lifecycle.MediatorLiveData r0 = (androidx.lifecycle.MediatorLiveData) r0
            T r2 = r2.f62969a
            if (r2 == 0) goto Le4
            if (r1 == 0) goto Le4
            kotlin.Pair r3 = new kotlin.Pair
            r3.<init>(r2, r1)
            r0.setValue(r3)
        Le4:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
