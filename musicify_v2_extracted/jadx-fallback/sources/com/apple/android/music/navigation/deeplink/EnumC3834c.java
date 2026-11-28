package com.apple.android.music.navigation.deeplink;

/* JADX INFO: renamed from: com.apple.android.music.navigation.deeplink.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final enum EnumC3834c extends java.lang.Enum<com.apple.android.music.navigation.deeplink.EnumC3834c> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ com.apple.android.music.navigation.deeplink.EnumC3834c[] $VALUES = null;
    public static final com.apple.android.music.navigation.deeplink.EnumC3834c SOCIAL_ENABLED = null;
    public static final com.apple.android.music.navigation.deeplink.EnumC3834c SUBSCRIPTION = null;
    private final p308oi.l<androidx.fragment.app.ActivityC2871t, java.lang.Boolean> isSatisfied;
    private final p308oi.p<android.net.Uri, androidx.fragment.app.ActivityC2871t, kotlin.Unit> onBlocked;

    static {
            com.apple.android.music.navigation.deeplink.c r0 = new com.apple.android.music.navigation.deeplink.c
            U.x r1 = new U.x
            r2 = 1
            r1.<init>(r2)
            F7.h r2 = new F7.h
            r3 = 2
            r2.<init>(r3)
            java.lang.String r3 = "SUBSCRIPTION"
            r4 = 0
            r0.<init>(r3, r4, r1, r2)
            com.apple.android.music.navigation.deeplink.EnumC3834c.SUBSCRIPTION = r0
            com.apple.android.music.navigation.deeplink.c r1 = new com.apple.android.music.navigation.deeplink.c
            I.H0 r2 = new I.H0
            r3 = 4
            r2.<init>(r3)
            a9.p r3 = new a9.p
            r4 = 2
            r5 = 0
            r3.<init>(r4, r5)
            java.lang.String r4 = "SOCIAL_ENABLED"
            r5 = 1
            r1.<init>(r4, r5, r2, r3)
            com.apple.android.music.navigation.deeplink.EnumC3834c.SOCIAL_ENABLED = r1
            com.apple.android.music.navigation.deeplink.c[] r0 = new com.apple.android.music.navigation.deeplink.EnumC3834c[]{r0, r1}
            com.apple.android.music.navigation.deeplink.EnumC3834c.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            com.apple.android.music.navigation.deeplink.EnumC3834c.$ENTRIES = r0
            return
    }

    public EnumC3834c(java.lang.String r1, int r2, p308oi.l r3, p308oi.p r4) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.isSatisfied = r3
            r0.onBlocked = r4
            return
    }

    public static com.apple.android.music.navigation.deeplink.EnumC3834c valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.android.music.navigation.deeplink.c> r0 = com.apple.android.music.navigation.deeplink.EnumC3834c.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.android.music.navigation.deeplink.c r1 = (com.apple.android.music.navigation.deeplink.EnumC3834c) r1
            return r1
    }

    public static com.apple.android.music.navigation.deeplink.EnumC3834c[] values() {
            com.apple.android.music.navigation.deeplink.c[] r0 = com.apple.android.music.navigation.deeplink.EnumC3834c.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.android.music.navigation.deeplink.c[] r0 = (com.apple.android.music.navigation.deeplink.EnumC3834c[]) r0
            return r0
    }

    public final boolean a(android.net.Uri r2, androidx.fragment.app.ActivityC2871t r3) {
            r1 = this;
            oi.l<androidx.fragment.app.t, java.lang.Boolean> r0 = r1.isSatisfied
            java.lang.Object r0 = r0.invoke(r3)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L10
            r1 = 1
            return r1
        L10:
            oi.p<android.net.Uri, androidx.fragment.app.t, kotlin.Unit> r1 = r1.onBlocked
            r1.invoke(r2, r3)
            r1 = 0
            return r1
    }
}
