package androidx.media;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesImplBase implements androidx.media.AudioAttributesImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31609a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f31610b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f31611c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f31612d;

    public AudioAttributesImplBase() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f31609a = r0
            r1.f31610b = r0
            r1.f31611c = r0
            r0 = -1
            r1.f31612d = r0
            return
    }

    public final boolean equals(java.lang.Object r11) {
            r10 = this;
            r0 = 4
            r1 = 1
            boolean r2 = r11 instanceof androidx.media.AudioAttributesImplBase
            r3 = 0
            if (r2 != 0) goto L8
            return r3
        L8:
            androidx.media.AudioAttributesImplBase r11 = (androidx.media.AudioAttributesImplBase) r11
            int r2 = r10.f31610b
            int r4 = r11.f31610b
            if (r2 != r4) goto L57
            int r2 = r10.f31611c
            int r4 = r11.f31611c
            int r5 = r11.f31612d
            r6 = -1
            r7 = 6
            r8 = 7
            if (r5 == r6) goto L1d
            r6 = r5
            goto L41
        L1d:
            int r6 = r11.f31609a
            int r9 = androidx.media.AudioAttributesCompat.f31605b
            r9 = r4 & 1
            if (r9 != r1) goto L27
            r6 = r8
            goto L41
        L27:
            r9 = r4 & 4
            if (r9 != r0) goto L2d
            r6 = r7
            goto L41
        L2d:
            switch(r6) {
                case 2: goto L40;
                case 3: goto L3d;
                case 4: goto L3b;
                case 5: goto L39;
                case 6: goto L37;
                case 7: goto L39;
                case 8: goto L39;
                case 9: goto L39;
                case 10: goto L39;
                case 11: goto L34;
                case 12: goto L30;
                case 13: goto L32;
                default: goto L30;
            }
        L30:
            r6 = 3
            goto L41
        L32:
            r6 = r1
            goto L41
        L34:
            r6 = 10
            goto L41
        L37:
            r6 = 2
            goto L41
        L39:
            r6 = 5
            goto L41
        L3b:
            r6 = r0
            goto L41
        L3d:
            r6 = 8
            goto L41
        L40:
            r6 = r3
        L41:
            if (r6 != r7) goto L45
            r4 = r4 | r0
            goto L48
        L45:
            if (r6 != r8) goto L48
            r4 = r4 | r1
        L48:
            r0 = r4 & 273(0x111, float:3.83E-43)
            if (r2 != r0) goto L57
            int r0 = r10.f31609a
            int r11 = r11.f31609a
            if (r0 != r11) goto L57
            int r10 = r10.f31612d
            if (r10 != r5) goto L57
            return r1
        L57:
            return r3
    }

    public final int hashCode() {
            r3 = this;
            int r0 = r3.f31610b
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            int r1 = r3.f31611c
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            int r2 = r3.f31609a
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            int r3 = r3.f31612d
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object[] r3 = new java.lang.Object[]{r0, r1, r2, r3}
            int r3 = java.util.Arrays.hashCode(r3)
            return r3
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "AudioAttributesCompat:"
            r0.<init>(r1)
            int r1 = r3.f31612d
            r2 = -1
            if (r1 == r2) goto L1b
            java.lang.String r1 = " stream="
            r0.append(r1)
            int r1 = r3.f31612d
            r0.append(r1)
            java.lang.String r1 = " derived"
            r0.append(r1)
        L1b:
            java.lang.String r1 = " usage="
            r0.append(r1)
            int r1 = r3.f31609a
            int r2 = androidx.media.AudioAttributesCompat.f31605b
            switch(r1) {
                case 0: goto L5b;
                case 1: goto L58;
                case 2: goto L55;
                case 3: goto L52;
                case 4: goto L4f;
                case 5: goto L4c;
                case 6: goto L49;
                case 7: goto L46;
                case 8: goto L43;
                case 9: goto L40;
                case 10: goto L3d;
                case 11: goto L3a;
                case 12: goto L37;
                case 13: goto L34;
                case 14: goto L31;
                case 15: goto L27;
                case 16: goto L2e;
                default: goto L27;
            }
        L27:
            java.lang.String r2 = "unknown usage "
            java.lang.String r1 = F9.c.a(r1, r2)
            goto L5d
        L2e:
            java.lang.String r1 = "USAGE_ASSISTANT"
            goto L5d
        L31:
            java.lang.String r1 = "USAGE_GAME"
            goto L5d
        L34:
            java.lang.String r1 = "USAGE_ASSISTANCE_SONIFICATION"
            goto L5d
        L37:
            java.lang.String r1 = "USAGE_ASSISTANCE_NAVIGATION_GUIDANCE"
            goto L5d
        L3a:
            java.lang.String r1 = "USAGE_ASSISTANCE_ACCESSIBILITY"
            goto L5d
        L3d:
            java.lang.String r1 = "USAGE_NOTIFICATION_EVENT"
            goto L5d
        L40:
            java.lang.String r1 = "USAGE_NOTIFICATION_COMMUNICATION_DELAYED"
            goto L5d
        L43:
            java.lang.String r1 = "USAGE_NOTIFICATION_COMMUNICATION_INSTANT"
            goto L5d
        L46:
            java.lang.String r1 = "USAGE_NOTIFICATION_COMMUNICATION_REQUEST"
            goto L5d
        L49:
            java.lang.String r1 = "USAGE_NOTIFICATION_RINGTONE"
            goto L5d
        L4c:
            java.lang.String r1 = "USAGE_NOTIFICATION"
            goto L5d
        L4f:
            java.lang.String r1 = "USAGE_ALARM"
            goto L5d
        L52:
            java.lang.String r1 = "USAGE_VOICE_COMMUNICATION_SIGNALLING"
            goto L5d
        L55:
            java.lang.String r1 = "USAGE_VOICE_COMMUNICATION"
            goto L5d
        L58:
            java.lang.String r1 = "USAGE_MEDIA"
            goto L5d
        L5b:
            java.lang.String r1 = "USAGE_UNKNOWN"
        L5d:
            r0.append(r1)
            java.lang.String r1 = " content="
            r0.append(r1)
            int r1 = r3.f31610b
            r0.append(r1)
            java.lang.String r1 = " flags=0x"
            r0.append(r1)
            int r3 = r3.f31611c
            java.lang.String r3 = java.lang.Integer.toHexString(r3)
            java.lang.String r3 = r3.toUpperCase()
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
