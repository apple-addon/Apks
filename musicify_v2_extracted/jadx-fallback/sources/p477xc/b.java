package p477xc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b {
    public static p458wc.a a(com.apple.android.svgroupactivities.generated.MRGroupSessions.GroupSessionParticipantProtobuf r11, int r12, boolean r13) {
            wc.a r0 = new wc.a
            com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf r1 = r11.getIdentity()
            java.lang.String r1 = r1.getIdentifier()
            java.lang.String r2 = "getIdentifier(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            r3 = r2
            java.lang.String r2 = r11.getIdentifier()
            kotlin.jvm.internal.l.f(r2, r3)
            com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf r3 = r11.getIdentity()
            com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$UserIdentityType r3 = r3.getType()
            com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf$UserIdentityType r4 = com.apple.android.svgroupactivities.generated.MRUserIdentity.UserIdentityProtobuf.UserIdentityType.ResolvableIdentity
            r5 = 0
            r6 = 1
            if (r3 != r4) goto L27
            r3 = r6
            goto L28
        L27:
            r3 = r5
        L28:
            com.apple.android.svgroupactivities.generated.MRUserIdentity$UserIdentityProtobuf r4 = r11.getIdentity()
            java.lang.String r4 = r4.getDisplayName()
            java.lang.String r7 = "getDisplayName(...)"
            kotlin.jvm.internal.l.f(r4, r7)
            r7 = r12 & 1
            if (r7 <= 0) goto L3d
            r7 = r5
            r5 = r6
            r8 = r5
            goto L3f
        L3d:
            r7 = r5
            r8 = r6
        L3f:
            boolean r6 = r11.getConnected()
            r12 = r12 & 2
            if (r12 <= 0) goto L48
            r7 = r8
        L48:
            boolean r8 = r11.getGuest()
            r10 = 128(0x80, float:1.8E-43)
            r9 = r13
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return r0
    }
}
