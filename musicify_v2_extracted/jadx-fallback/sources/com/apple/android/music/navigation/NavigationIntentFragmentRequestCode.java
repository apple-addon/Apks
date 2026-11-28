package com.apple.android.music.navigation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p020ai.InterfaceC2824d
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0087\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/apple/android/music/navigation/NavigationIntentFragmentRequestCode;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "a", "DIALOG_NOTIFICATIONS_UPSELL", "APPLE_REDEEM_CODE_DIALOG", "SETTINGS_DIAGNOSTICS", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum NavigationIntentFragmentRequestCode extends java.lang.Enum<com.apple.android.music.navigation.NavigationIntentFragmentRequestCode> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ com.apple.android.music.navigation.NavigationIntentFragmentRequestCode[] $VALUES = null;
    public static final com.apple.android.music.navigation.NavigationIntentFragmentRequestCode APPLE_REDEEM_CODE_DIALOG = null;
    public static final com.apple.android.music.navigation.NavigationIntentFragmentRequestCode.a Companion = null;
    public static final com.apple.android.music.navigation.NavigationIntentFragmentRequestCode DIALOG_NOTIFICATIONS_UPSELL = null;
    public static final com.apple.android.music.navigation.NavigationIntentFragmentRequestCode SETTINGS_DIAGNOSTICS = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: com.apple.android.music.navigation.NavigationIntentFragmentRequestCode$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public /* synthetic */ class C0546a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f45556a = null;

            static {
                    com.apple.android.music.navigation.NavigationIntentFragmentRequestCode[] r0 = com.apple.android.music.navigation.NavigationIntentFragmentRequestCode.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    com.apple.android.music.navigation.NavigationIntentFragmentRequestCode r1 = com.apple.android.music.navigation.NavigationIntentFragmentRequestCode.DIALOG_NOTIFICATIONS_UPSELL     // Catch: java.lang.NoSuchFieldError -> L10
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                    r2 = 1
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
                L10:
                    com.apple.android.music.navigation.NavigationIntentFragmentRequestCode r1 = com.apple.android.music.navigation.NavigationIntentFragmentRequestCode.APPLE_REDEEM_CODE_DIALOG     // Catch: java.lang.NoSuchFieldError -> L19
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                    r2 = 2
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
                L19:
                    com.apple.android.music.navigation.NavigationIntentFragmentRequestCode r1 = com.apple.android.music.navigation.NavigationIntentFragmentRequestCode.SETTINGS_DIAGNOSTICS     // Catch: java.lang.NoSuchFieldError -> L22
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                    r2 = 3
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
                L22:
                    com.apple.android.music.navigation.NavigationIntentFragmentRequestCode.a.C0546a.f45556a = r0
                    return
            }
        }
    }

    private static final /* synthetic */ com.apple.android.music.navigation.NavigationIntentFragmentRequestCode[] $values() {
            com.apple.android.music.navigation.NavigationIntentFragmentRequestCode r0 = com.apple.android.music.navigation.NavigationIntentFragmentRequestCode.DIALOG_NOTIFICATIONS_UPSELL
            com.apple.android.music.navigation.NavigationIntentFragmentRequestCode r1 = com.apple.android.music.navigation.NavigationIntentFragmentRequestCode.APPLE_REDEEM_CODE_DIALOG
            com.apple.android.music.navigation.NavigationIntentFragmentRequestCode r2 = com.apple.android.music.navigation.NavigationIntentFragmentRequestCode.SETTINGS_DIAGNOSTICS
            com.apple.android.music.navigation.NavigationIntentFragmentRequestCode[] r0 = new com.apple.android.music.navigation.NavigationIntentFragmentRequestCode[]{r0, r1, r2}
            return r0
    }

    static {
            com.apple.android.music.navigation.NavigationIntentFragmentRequestCode r0 = new com.apple.android.music.navigation.NavigationIntentFragmentRequestCode
            java.lang.String r1 = "DIALOG_NOTIFICATIONS_UPSELL"
            r2 = 0
            r0.<init>(r1, r2)
            com.apple.android.music.navigation.NavigationIntentFragmentRequestCode.DIALOG_NOTIFICATIONS_UPSELL = r0
            com.apple.android.music.navigation.NavigationIntentFragmentRequestCode r0 = new com.apple.android.music.navigation.NavigationIntentFragmentRequestCode
            java.lang.String r1 = "APPLE_REDEEM_CODE_DIALOG"
            r2 = 1
            r0.<init>(r1, r2)
            com.apple.android.music.navigation.NavigationIntentFragmentRequestCode.APPLE_REDEEM_CODE_DIALOG = r0
            com.apple.android.music.navigation.NavigationIntentFragmentRequestCode r0 = new com.apple.android.music.navigation.NavigationIntentFragmentRequestCode
            java.lang.String r1 = "SETTINGS_DIAGNOSTICS"
            r2 = 2
            r0.<init>(r1, r2)
            com.apple.android.music.navigation.NavigationIntentFragmentRequestCode.SETTINGS_DIAGNOSTICS = r0
            com.apple.android.music.navigation.NavigationIntentFragmentRequestCode[] r0 = $values()
            com.apple.android.music.navigation.NavigationIntentFragmentRequestCode.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            com.apple.android.music.navigation.NavigationIntentFragmentRequestCode.$ENTRIES = r0
            com.apple.android.music.navigation.NavigationIntentFragmentRequestCode$a r0 = new com.apple.android.music.navigation.NavigationIntentFragmentRequestCode$a
            r0.<init>()
            com.apple.android.music.navigation.NavigationIntentFragmentRequestCode.Companion = r0
            return
    }

    private NavigationIntentFragmentRequestCode(java.lang.String r1, int r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static p169hi.a<com.apple.android.music.navigation.NavigationIntentFragmentRequestCode> getEntries() {
            hi.a r0 = com.apple.android.music.navigation.NavigationIntentFragmentRequestCode.$ENTRIES
            return r0
    }

    public static final androidx.fragment.app.ComponentCallbacksC2867o getFragmentForRequestCode(com.apple.android.music.navigation.NavigationIntentFragmentRequestCode r3) {
            com.apple.android.music.navigation.NavigationIntentFragmentRequestCode$a r0 = com.apple.android.music.navigation.NavigationIntentFragmentRequestCode.Companion
            r0.getClass()
            if (r3 != 0) goto L9
            r0 = -1
            goto L11
        L9:
            int[] r0 = com.apple.android.music.navigation.NavigationIntentFragmentRequestCode.a.C0546a.f45556a
            int r1 = r3.ordinal()
            r0 = r0[r1]
        L11:
            r1 = 1
            if (r0 == r1) goto L3a
            r1 = 2
            if (r0 == r1) goto L34
            r1 = 3
            if (r0 != r1) goto L20
            com.apple.android.music.settings.fragment.c r3 = new com.apple.android.music.settings.fragment.c
            r3.<init>()
            return r3
        L20:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Unable to get a fragment for request code "
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r0.<init>(r3)
            throw r0
        L34:
            com.apple.android.music.settings.fragment.GiftCardRedeemDialog r3 = new com.apple.android.music.settings.fragment.GiftCardRedeemDialog
            r3.<init>()
            return r3
        L3a:
            com.apple.android.music.pushnotifications.fragment.NotificationsUpsellFragment r3 = new com.apple.android.music.pushnotifications.fragment.NotificationsUpsellFragment
            r3.<init>()
            return r3
    }

    public static com.apple.android.music.navigation.NavigationIntentFragmentRequestCode valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.android.music.navigation.NavigationIntentFragmentRequestCode> r0 = com.apple.android.music.navigation.NavigationIntentFragmentRequestCode.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.android.music.navigation.NavigationIntentFragmentRequestCode r1 = (com.apple.android.music.navigation.NavigationIntentFragmentRequestCode) r1
            return r1
    }

    public static com.apple.android.music.navigation.NavigationIntentFragmentRequestCode[] values() {
            com.apple.android.music.navigation.NavigationIntentFragmentRequestCode[] r0 = com.apple.android.music.navigation.NavigationIntentFragmentRequestCode.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.android.music.navigation.NavigationIntentFragmentRequestCode[] r0 = (com.apple.android.music.navigation.NavigationIntentFragmentRequestCode[]) r0
            return r0
    }
}
