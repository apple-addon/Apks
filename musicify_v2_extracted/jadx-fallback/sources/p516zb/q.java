package p516zb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class q {
    public static final java.lang.Object a(long r2, kotlin.coroutines.Continuation r4) throws p400tb.g {
            zb.o r0 = new zb.o
            r1 = 0
            r0.<init>(r2, r1)
            java.lang.Object r2 = Pb.e.b(r0, r4)
            return r2
    }

    public static final java.lang.Object b(long r8, com.apple.android.music.storeapi.model.UserProfile r10, p150gi.c r11) throws p400tb.g {
            boolean r0 = r11 instanceof p516zb.p
            if (r0 == 0) goto L13
            r0 = r11
            zb.p r0 = (p516zb.p) r0
            int r1 = r0.f87341c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f87341c = r1
            goto L18
        L13:
            zb.p r0 = new zb.p
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.f87340b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f87341c
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            com.apple.android.music.storeapi.model.UpdateProfileStatus$Companion r8 = r0.f87339a
            p020ai.r.b(r11)
            goto L143
        L2a:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L32:
            p020ai.r.b(r11)
            java.util.LinkedHashMap r11 = new java.util.LinkedHashMap
            r11.<init>()
            r10.getName()
            java.lang.String r2 = r10.getName()
            if (r2 == 0) goto L48
            java.lang.String r4 = "name"
            r11.put(r4, r2)
        L48:
            r10.getHandle()
            java.lang.String r2 = r10.getHandle()
            if (r2 == 0) goto L56
            java.lang.String r4 = "handle"
            r11.put(r4, r2)
        L56:
            com.apple.android.music.storeapi.model.UserProfileImage r2 = r10.getProfileImage()
            if (r2 == 0) goto La4
            r2.key()
            r2.getToken()
            r2.getTokenType()
            java.lang.String r4 = r2.getToken()
            if (r4 == 0) goto La4
            int r4 = r4.length()
            if (r4 != 0) goto L72
            goto La4
        L72:
            java.lang.String r4 = r2.getTokenType()
            if (r4 == 0) goto La4
            int r4 = r4.length()
            if (r4 != 0) goto L7f
            goto La4
        L7f:
            java.lang.String r4 = r2.getToken()
            kotlin.Pair r5 = new kotlin.Pair
            java.lang.String r6 = "contentToken"
            r5.<init>(r6, r4)
            java.lang.String r4 = r2.getTokenType()
            kotlin.Pair r6 = new kotlin.Pair
            java.lang.String r7 = "contentTokenType"
            r6.<init>(r7, r4)
            kotlin.Pair[] r4 = new kotlin.Pair[]{r5, r6}
            java.util.Map r4 = p042bi.H.s(r4)
            java.lang.String r2 = r2.key()
            r11.put(r2, r4)
        La4:
            int r2 = r10.getModifiedFlags()
            r4 = r2 & 2
            if (r4 == 0) goto Lc6
            boolean r4 = r10.isDiscoverableByContact()
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            java.lang.String r5 = "isDiscoverableByContact"
            r11.put(r5, r4)
            long r4 = r10.getDiscoverabilityConsentVersion()
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
            java.lang.String r5 = "discoverabilityConsentVersion"
            r11.put(r5, r4)
        Lc6:
            r4 = r2 & 3
            if (r4 == 0) goto Ld7
            boolean r4 = r10.isContactsCheckAllowed()
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            java.lang.String r5 = "isContactsCheckAllowed"
            r11.put(r5, r4)
        Ld7:
            r2 = r2 & r3
            if (r2 == 0) goto Le7
            boolean r10 = r10.isPrivate()
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r10)
            java.lang.String r2 = "isPrivate"
            r11.put(r2, r10)
        Le7:
            boolean r10 = r11.isEmpty()
            if (r10 == 0) goto Lef
            r11 = 0
            goto L110
        Lef:
            java.lang.Long r8 = java.lang.Long.valueOf(r8)
            kotlin.Pair r9 = new kotlin.Pair
            java.lang.String r10 = "id"
            r9.<init>(r10, r8)
            kotlin.Pair r8 = new kotlin.Pair
            java.lang.String r10 = "type"
            java.lang.String r2 = "user"
            r8.<init>(r10, r2)
            kotlin.Pair[] r8 = new kotlin.Pair[]{r9, r8}
            java.util.Map r8 = p042bi.H.s(r8)
            java.lang.String r9 = "owner"
            r11.put(r9, r8)
        L110:
            if (r11 == 0) goto L14a
            com.apple.android.music.storeapi.model.UpdateProfileStatus$Companion r8 = com.apple.android.music.storeapi.model.UpdateProfileStatus.Companion
            tb.c$a r9 = new tb.c$a
            r9.<init>()
            com.apple.android.music.storeapi.modelprivate.Request$Method r10 = com.apple.android.music.storeapi.modelprivate.Request.Method.POST
            r9.e(r10)
            java.lang.String r10 = "musicCommon/updateProfile"
            r9.f76189a = r10
            com.google.gson.Gson r10 = new com.google.gson.Gson
            r10.<init>()
            java.lang.String r10 = r10.toJson(r11)
            java.lang.String r11 = "toJson(...)"
            kotlin.jvm.internal.l.f(r10, r11)
            java.nio.charset.Charset r11 = Gj.C1150b.f5517b
            java.lang.String r2 = "getBytes(...)"
            tb.b r9 = G4.C1135c.d(r10, r11, r2, r9)
            r0.f87339a = r8
            r0.f87341c = r3
            java.lang.Object r11 = p400tb.c.a(r9, r0)
            if (r11 != r1) goto L143
            return r1
        L143:
            tb.f r11 = (p400tb.f) r11
            com.apple.android.music.storeapi.model.UpdateProfileStatus r8 = r8.toUpdateProfileStatus(r11)
            return r8
        L14a:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r9 = "Not enough information to compose an update profile request"
            r8.<init>(r9)
            throw r8
    }
}
