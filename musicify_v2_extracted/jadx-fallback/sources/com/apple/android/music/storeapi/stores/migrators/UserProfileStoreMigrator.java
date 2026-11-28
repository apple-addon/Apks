package com.apple.android.music.storeapi.stores.migrators;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000bH\u0007R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/apple/android/music/storeapi/stores/migrators/UserProfileStoreMigrator;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "convert", "Ljava/util/ArrayList;", "Lcom/apple/android/music/storeapi/model/UserProfile;", "Lkotlin/collections/ArrayList;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UserProfileStoreMigrator {
    private final java.lang.String TAG;

    public UserProfileStoreMigrator() {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = "UserProfileStoreMigrator"
            r1.TAG = r0
            return
    }

    @android.annotation.SuppressLint({"Range"})
    public final java.util.ArrayList<com.apple.android.music.storeapi.model.UserProfile> convert() {
            r22 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            lb.a r1 = Oc.c.h()
            Ck.b0 r1 = r1.a()
            java.lang.Object r1 = r1.f2301a
            android.content.Context r1 = (android.content.Context) r1
            java.io.File r1 = r1.getFilesDir()
            java.io.File r2 = new java.io.File
            java.lang.String r3 = "/mpl_db/accounts.sqlitedb"
            r2.<init>(r1, r3)
            r2.toString()
            boolean r1 = r2.exists()
            if (r1 != 0) goto L27
            goto L216
        L27:
            java.lang.String r1 = r2.getAbsolutePath()
            r2 = 0
            r3 = 1
            android.database.sqlite.SQLiteDatabase r1 = android.database.sqlite.SQLiteDatabase.openDatabase(r1, r2, r3)
            java.lang.String r4 = "SELECT * FROM profile;"
            android.database.Cursor r1 = r1.rawQuery(r4, r2)
            java.lang.String r4 = "rawQuery(...)"
            kotlin.jvm.internal.l.f(r1, r4)
            r1.getCount()
        L3f:
            boolean r4 = r1.moveToNext()
            if (r4 == 0) goto L216
            java.lang.String r4 = "entityId"
            int r4 = r1.getColumnIndex(r4)     // Catch: java.lang.Exception -> L54
            long r4 = r1.getLong(r4)     // Catch: java.lang.Exception -> L54
            java.lang.Long r4 = java.lang.Long.valueOf(r4)     // Catch: java.lang.Exception -> L54
            goto L55
        L54:
            r4 = r2
        L55:
            if (r4 == 0) goto L3f
            long r4 = r4.longValue()
            java.lang.String r6 = "entityType"
            int r6 = r1.getColumnIndex(r6)     // Catch: java.lang.Exception -> L66
            java.lang.String r6 = r1.getString(r6)     // Catch: java.lang.Exception -> L66
            goto L67
        L66:
            r6 = r2
        L67:
            java.lang.String r7 = "name"
            int r7 = r1.getColumnIndex(r7)     // Catch: java.lang.Exception -> L72
            java.lang.String r7 = r1.getString(r7)     // Catch: java.lang.Exception -> L72
            goto L73
        L72:
            r7 = r2
        L73:
            java.lang.String r8 = "handle"
            int r8 = r1.getColumnIndex(r8)     // Catch: java.lang.Exception -> L7e
            java.lang.String r8 = r1.getString(r8)     // Catch: java.lang.Exception -> L7e
            goto L7f
        L7e:
            r8 = r2
        L7f:
            java.lang.String r9 = "bio"
            int r9 = r1.getColumnIndex(r9)     // Catch: java.lang.Exception -> L88
            r1.getString(r9)     // Catch: java.lang.Exception -> L88
        L88:
            java.lang.String r9 = "profileImage"
            int r9 = r1.getColumnIndex(r9)     // Catch: java.lang.Exception -> L93
            java.lang.String r9 = r1.getString(r9)     // Catch: java.lang.Exception -> L93
            goto L94
        L93:
            r9 = r2
        L94:
            java.lang.String r10 = "backgroundImage"
            int r10 = r1.getColumnIndex(r10)     // Catch: java.lang.Exception -> L9f
            java.lang.String r10 = r1.getString(r10)     // Catch: java.lang.Exception -> L9f
            goto La0
        L9f:
            r10 = r2
        La0:
            java.lang.String r11 = "isVerified"
            int r11 = r1.getColumnIndex(r11)     // Catch: java.lang.Exception -> Laf
            int r11 = r1.getInt(r11)     // Catch: java.lang.Exception -> Laf
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)     // Catch: java.lang.Exception -> Laf
            goto Lb0
        Laf:
            r11 = r2
        Lb0:
            if (r11 == 0) goto Lb7
            int r11 = r11.intValue()
            goto Lb8
        Lb7:
            r11 = 0
        Lb8:
            java.lang.String r13 = "isFollowable"
            int r13 = r1.getColumnIndex(r13)     // Catch: java.lang.Exception -> Lc7
            int r13 = r1.getInt(r13)     // Catch: java.lang.Exception -> Lc7
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)     // Catch: java.lang.Exception -> Lc7
            goto Lc8
        Lc7:
            r13 = r2
        Lc8:
            if (r13 == 0) goto Lcf
            int r13 = r13.intValue()
            goto Ld0
        Lcf:
            r13 = 0
        Ld0:
            java.lang.String r14 = "autoFollowEnable"
            int r14 = r1.getColumnIndex(r14)     // Catch: java.lang.Exception -> Ldf
            int r14 = r1.getInt(r14)     // Catch: java.lang.Exception -> Ldf
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)     // Catch: java.lang.Exception -> Ldf
            goto Le0
        Ldf:
            r14 = r2
        Le0:
            if (r14 == 0) goto Le7
            int r14 = r14.intValue()
            goto Le8
        Le7:
            r14 = 0
        Le8:
            java.lang.String r15 = "isPrivate"
            int r15 = r1.getColumnIndex(r15)     // Catch: java.lang.Exception -> Lf7
            int r15 = r1.getInt(r15)     // Catch: java.lang.Exception -> Lf7
            java.lang.Integer r15 = java.lang.Integer.valueOf(r15)     // Catch: java.lang.Exception -> Lf7
            goto Lf8
        Lf7:
            r15 = r2
        Lf8:
            if (r15 == 0) goto Lff
            int r15 = r15.intValue()
            goto L100
        Lff:
            r15 = 0
        L100:
            java.lang.String r2 = "isOnBoarded"
            int r2 = r1.getColumnIndex(r2)     // Catch: java.lang.Exception -> L10f
            int r2 = r1.getInt(r2)     // Catch: java.lang.Exception -> L10f
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Exception -> L10f
            goto L110
        L10f:
            r2 = 0
        L110:
            if (r2 == 0) goto L117
            int r2 = r2.intValue()
            goto L118
        L117:
            r2 = 0
        L118:
            java.lang.String r3 = "isDiscoverableByContact"
            int r3 = r1.getColumnIndex(r3)     // Catch: java.lang.Exception -> L127
            int r3 = r1.getInt(r3)     // Catch: java.lang.Exception -> L127
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Exception -> L127
            goto L128
        L127:
            r3 = 0
        L128:
            if (r3 == 0) goto L12f
            int r3 = r3.intValue()
            goto L130
        L12f:
            r3 = 0
        L130:
            java.lang.String r12 = "socialProfileId"
            int r12 = r1.getColumnIndex(r12)     // Catch: java.lang.Exception -> L13b
            java.lang.String r12 = r1.getString(r12)     // Catch: java.lang.Exception -> L13b
            goto L13c
        L13b:
            r12 = 0
        L13c:
            if (r12 != 0) goto L140
            java.lang.String r12 = ""
        L140:
            r16 = r2
            java.lang.String r2 = "isOnboardingBlocked"
            int r2 = r1.getColumnIndex(r2)     // Catch: java.lang.Exception -> L151
            int r2 = r1.getInt(r2)     // Catch: java.lang.Exception -> L151
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Exception -> L151
            goto L152
        L151:
            r2 = 0
        L152:
            if (r2 == 0) goto L15b
            int r2 = r2.intValue()
            r17 = r2
            goto L15d
        L15b:
            r17 = 0
        L15d:
            java.lang.String r2 = "isContactsCheckAllowed"
            int r2 = r1.getColumnIndex(r2)     // Catch: java.lang.Exception -> L16c
            int r2 = r1.getInt(r2)     // Catch: java.lang.Exception -> L16c
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Exception -> L16c
            goto L16d
        L16c:
            r2 = 0
        L16d:
            if (r2 == 0) goto L176
            int r2 = r2.intValue()
            r18 = r2
            goto L178
        L176:
            r18 = 0
        L178:
            java.lang.String r2 = "discoverabilityConsentVersion"
            int r2 = r1.getColumnIndex(r2)     // Catch: java.lang.Exception -> L187
            long r19 = r1.getLong(r2)     // Catch: java.lang.Exception -> L187
            java.lang.Long r2 = java.lang.Long.valueOf(r19)     // Catch: java.lang.Exception -> L187
            goto L188
        L187:
            r2 = 0
        L188:
            if (r2 == 0) goto L195
            long r19 = r2.longValue()
        L18e:
            r21 = r1
            r1 = r19
            r19 = r3
            goto L198
        L195:
            r19 = 0
            goto L18e
        L198:
            com.apple.android.music.storeapi.model.UserProfile r3 = new com.apple.android.music.storeapi.model.UserProfile
            r3.<init>()
            r3.setProfileDSID(r4)
            r3.setEntityType(r6)
            r3.setName(r7)
            r3.setHandle(r8)
            if (r9 == 0) goto L1b2
            com.apple.android.music.storeapi.model.UserProfileImage$Companion r4 = com.apple.android.music.storeapi.model.UserProfileImage.Companion
            com.apple.android.music.storeapi.model.UserProfileImage r4 = r4.from(r9)
            goto L1b3
        L1b2:
            r4 = 0
        L1b3:
            r3.setProfileImage(r4)
            if (r10 == 0) goto L1bf
            com.apple.android.music.storeapi.model.UserProfileImage$Companion r4 = com.apple.android.music.storeapi.model.UserProfileImage.Companion
            com.apple.android.music.storeapi.model.UserProfileImage r4 = r4.from(r10)
            goto L1c0
        L1bf:
            r4 = 0
        L1c0:
            r3.setBackgroundImage(r4)
            if (r11 == 0) goto L1c7
            r4 = 1
            goto L1c8
        L1c7:
            r4 = 0
        L1c8:
            r3.setVerified(r4)
            if (r13 == 0) goto L1cf
            r4 = 1
            goto L1d0
        L1cf:
            r4 = 0
        L1d0:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            r3.setFollowable(r4)
            if (r14 == 0) goto L1db
            r4 = 1
            goto L1dc
        L1db:
            r4 = 0
        L1dc:
            r3.setAutoFollowEnabled(r4)
            if (r15 == 0) goto L1e3
            r4 = 1
            goto L1e4
        L1e3:
            r4 = 0
        L1e4:
            r3.setPrivate(r4)
            if (r16 == 0) goto L1eb
            r4 = 1
            goto L1ec
        L1eb:
            r4 = 0
        L1ec:
            r3.setOnBoarded(r4)
            if (r19 == 0) goto L1f3
            r4 = 1
            goto L1f4
        L1f3:
            r4 = 0
        L1f4:
            r3.setDiscoverableByContact(r4)
            r3.setSocialProfileId(r12)
            if (r17 == 0) goto L1fe
            r4 = 1
            goto L1ff
        L1fe:
            r4 = 0
        L1ff:
            r3.setOnboardingBlocked(r4)
            if (r18 == 0) goto L206
            r12 = 1
            goto L207
        L206:
            r12 = 0
        L207:
            r3.setContactsCheckAllowed(r12)
            r3.setDiscoverabilityConsentVersion(r1)
            r0.add(r3)
            r1 = r21
            r2 = 0
            r3 = 1
            goto L3f
        L216:
            return r0
    }
}
