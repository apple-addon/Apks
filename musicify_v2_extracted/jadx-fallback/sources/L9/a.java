package L9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends com.apple.android.music.figarometrics.events.Event {

    /* JADX INFO: renamed from: L9.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final enum EnumC0100a extends java.lang.Enum<L9.a.EnumC0100a> {
        private static final /* synthetic */ L9.a.EnumC0100a[] $VALUES = null;
        public static final L9.a.EnumC0100a Authorization = null;
        public static final L9.a.EnumC0100a Error = null;
        public static final L9.a.EnumC0100a Verification = null;

        static {
                L9.a$a r0 = new L9.a$a
                java.lang.String r1 = "Authorization"
                r2 = 0
                r0.<init>(r1, r2)
                L9.a.EnumC0100a.Authorization = r0
                L9.a$a r1 = new L9.a$a
                java.lang.String r2 = "Verification"
                r3 = 1
                r1.<init>(r2, r3)
                L9.a.EnumC0100a.Verification = r1
                L9.a$a r2 = new L9.a$a
                java.lang.String r3 = "Error"
                r4 = 2
                r2.<init>(r3, r4)
                L9.a.EnumC0100a.Error = r2
                L9.a$a[] r0 = new L9.a.EnumC0100a[]{r0, r1, r2}
                L9.a.EnumC0100a.$VALUES = r0
                return
        }

        public EnumC0100a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static L9.a.EnumC0100a valueOf(java.lang.String r1) {
                java.lang.Class<L9.a$a> r0 = L9.a.EnumC0100a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                L9.a$a r1 = (L9.a.EnumC0100a) r1
                return r1
        }

        public static L9.a.EnumC0100a[] values() {
                L9.a$a[] r0 = L9.a.EnumC0100a.$VALUES
                java.lang.Object r0 = r0.clone()
                L9.a$a[] r0 = (L9.a.EnumC0100a[]) r0
                return r0
        }
    }

    public a(N8.q r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String[] r7, java.lang.String r8, java.lang.String r9, java.lang.String r10, java.util.HashMap r11) {
            r1 = this;
            com.apple.android.music.figarometrics.events.Event$EventType r0 = com.apple.android.music.figarometrics.events.Event.EventType.dialog
            r1.<init>(r0, r2)
            if (r3 == 0) goto Le
            java.util.HashMap<java.lang.String, java.lang.Object> r2 = r1.eventData
            java.lang.String r0 = "dialogId"
            r2.put(r0, r3)
        Le:
            if (r4 == 0) goto L17
            java.util.HashMap<java.lang.String, java.lang.Object> r2 = r1.eventData
            java.lang.String r3 = "dialogType"
            r2.put(r3, r4)
        L17:
            if (r5 == 0) goto L20
            java.util.HashMap<java.lang.String, java.lang.Object> r2 = r1.eventData
            java.lang.String r3 = "title"
            r2.put(r3, r5)
        L20:
            if (r6 == 0) goto L29
            java.util.HashMap<java.lang.String, java.lang.Object> r2 = r1.eventData
            java.lang.String r3 = "message"
            r2.put(r3, r6)
        L29:
            java.util.HashMap<java.lang.String, java.lang.Object> r2 = r1.eventData
            java.lang.String r3 = "options"
            java.util.List r4 = java.util.Arrays.asList(r7)
            r2.put(r3, r4)
            if (r8 == 0) goto L3d
            java.util.HashMap<java.lang.String, java.lang.Object> r2 = r1.eventData
            java.lang.String r3 = "targetId"
            r2.put(r3, r8)
        L3d:
            if (r9 == 0) goto L46
            java.util.HashMap<java.lang.String, java.lang.Object> r2 = r1.eventData
            java.lang.String r3 = "targetType"
            r2.put(r3, r9)
        L46:
            if (r10 == 0) goto L4f
            java.util.HashMap<java.lang.String, java.lang.Object> r2 = r1.eventData
            java.lang.String r3 = "actionType"
            r2.put(r3, r10)
        L4f:
            if (r11 == 0) goto L5c
            java.util.List r2 = java.util.Collections.singletonList(r11)
            java.util.HashMap<java.lang.String, java.lang.Object> r1 = r1.eventData
            java.lang.String r3 = "userActions"
            r1.put(r3, r2)
        L5c:
            return
    }

    public a(java.lang.String r6, java.util.ArrayList r7, int r8, java.lang.String r9) {
            r5 = this;
            java.lang.String r0 = "alert"
            com.apple.android.music.figarometrics.events.Event$EventType r1 = com.apple.android.music.figarometrics.events.Event.EventType.dialog
            r5.<init>(r1)
            java.util.HashMap<java.lang.String, java.lang.Object> r1 = r5.eventData     // Catch: java.lang.IllegalArgumentException -> L16
            java.lang.String r2 = "dialogType"
            L9.a$a r0 = L9.a.EnumC0100a.valueOf(r0)     // Catch: java.lang.IllegalArgumentException -> L16
            java.lang.String r0 = r0.name()     // Catch: java.lang.IllegalArgumentException -> L16
            r1.put(r2, r0)     // Catch: java.lang.IllegalArgumentException -> L16
        L16:
            java.util.HashMap<java.lang.String, java.lang.Object> r0 = r5.eventData
            java.lang.String r1 = "dialogId"
            r0.put(r1, r6)
            if (r9 == 0) goto L2c
            boolean r6 = r9.isEmpty()
            if (r6 != 0) goto L2c
            java.util.HashMap<java.lang.String, java.lang.Object> r6 = r5.eventData
            java.lang.String r0 = "details"
            r6.put(r0, r9)
        L2c:
            com.apple.android.music.AppleMusicApplication r6 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r6 = com.apple.android.music.AppleMusicApplication.a.a()
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            r0 = 0
        L38:
            int r1 = r7.size()
            java.lang.String r2 = "actionType"
            java.lang.String r3 = "targetId"
            if (r0 >= r1) goto L8d
            java.lang.Object r1 = r7.get(r0)
            com.apple.android.music.commerce.fragments.b$d r1 = (com.apple.android.music.commerce.fragments.C3368b.d) r1
            r1.getClass()
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            java.lang.String r4 = ""
            r1.put(r3, r4)
            r3 = 2132019930(0x7f140ada, float:1.9678209E38)
            java.lang.String r3 = r6.getString(r3)
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L65
            java.lang.String r4 = "navigate"
            goto L84
        L65:
            r3 = 2132019931(0x7f140adb, float:1.967821E38)
            java.lang.String r3 = r6.getString(r3)
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L75
            java.lang.String r4 = "signIn"
            goto L84
        L75:
            r3 = 2132017813(0x7f140295, float:1.9673915E38)
            java.lang.String r3 = r6.getString(r3)
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L84
            java.lang.String r4 = "cancel"
        L84:
            r1.put(r2, r4)
            r9.add(r1)
            int r0 = r0 + 1
            goto L38
        L8d:
            java.util.HashMap<java.lang.String, java.lang.Object> r6 = r5.eventData
            java.lang.String r7 = "userActions"
            r6.put(r7, r9)
            java.util.HashMap<java.lang.String, java.lang.Object> r6 = r5.eventData
            java.lang.Object r7 = r9.get(r8)
            java.util.Map r7 = (java.util.Map) r7
            java.lang.Object r7 = r7.get(r2)
            java.lang.String r7 = (java.lang.String) r7
            r6.put(r2, r7)
            java.util.HashMap<java.lang.String, java.lang.Object> r5 = r5.eventData
            java.lang.Object r6 = r9.get(r8)
            java.util.Map r6 = (java.util.Map) r6
            java.lang.Object r6 = r6.get(r3)
            java.lang.String r6 = (java.lang.String) r6
            r5.put(r3, r6)
            return
    }
}
