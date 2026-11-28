.class public final Lcom/apple/android/music/storeapi/model/UserProfile$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/storeapi/model/UserProfile;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0006\n\u0002\u0010\u0008\n\u0002\u0008\u0005\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u0006*\u0008\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0017\u0010\u000b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\u0008\u000b\u0010\u000cR\u001c\u0010\u000e\u001a\n \r*\u0004\u0018\u00010\t0\t8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00108\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00108\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00108\u0006X\u0086T\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010\u0012\u00a8\u0006\u0015"
    }
    d2 = {
        "Lcom/apple/android/music/storeapi/model/UserProfile$Companion;",
        "",
        "<init>",
        "()V",
        "Ltb/f;",
        "Lcom/apple/android/music/storeapi/modelprivate/Response;",
        "Lcom/apple/android/music/storeapi/model/UserProfile;",
        "toUserProfile",
        "(Ltb/f;)Lcom/apple/android/music/storeapi/model/UserProfile;",
        "",
        "jsonString",
        "fromJson",
        "(Ljava/lang/String;)Lcom/apple/android/music/storeapi/model/UserProfile;",
        "kotlin.jvm.PlatformType",
        "TAG",
        "Ljava/lang/String;",
        "",
        "isPrivateFlag",
        "I",
        "isDiscoverableByContactFlag",
        "isContactsCheckAllowedFlag",
        "StoreApi_musicRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/storeapi/model/UserProfile$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final fromJson(Ljava/lang/String;)Lcom/apple/android/music/storeapi/model/UserProfile;
    .locals 5

    .line 1
    const-string p0, ""

    .line 2
    .line 3
    const-string v0, "jsonString"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    :try_start_0
    new-instance v0, Lcom/apple/android/music/storeapi/model/UserProfile;

    .line 9
    .line 10
    invoke-direct {v0}, Lcom/apple/android/music/storeapi/model/UserProfile;-><init>()V

    .line 11
    .line 12
    .line 13
    new-instance v1, Lcom/google/gson/Gson;

    .line 14
    .line 15
    invoke-direct {v1}, Lcom/google/gson/Gson;-><init>()V

    .line 16
    .line 17
    .line 18
    const-class v2, Ljava/util/Map;

    .line 19
    .line 20
    invoke-virtual {v1, p1, v2}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    check-cast p1, Ljava/util/Map;

    .line 25
    .line 26
    const-string v1, "profile"

    .line 27
    .line 28
    invoke-interface {p1, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    const-string v1, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, *>"

    .line 33
    .line 34
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    check-cast p1, Ljava/util/Map;

    .line 38
    .line 39
    const-string v1, "entityId"

    .line 40
    .line 41
    invoke-static {p1, v1, p0}, Lcom/apple/android/music/storeapi/model/UserProfileKt;->valueForKey(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    check-cast v1, Ljava/lang/String;

    .line 46
    .line 47
    invoke-static {v1}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 48
    .line 49
    .line 50
    move-result-wide v1

    .line 51
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/storeapi/model/UserProfile;->setProfileDSID(J)V

    .line 52
    .line 53
    .line 54
    const-string v1, "entityType"

    .line 55
    .line 56
    invoke-static {p1, v1, p0}, Lcom/apple/android/music/storeapi/model/UserProfileKt;->valueForKey(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    check-cast v1, Ljava/lang/String;

    .line 61
    .line 62
    invoke-virtual {v0, v1}, Lcom/apple/android/music/storeapi/model/UserProfile;->setEntityType(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    const-string v1, "name"

    .line 66
    .line 67
    invoke-static {p1, v1, p0}, Lcom/apple/android/music/storeapi/model/UserProfileKt;->valueForKey(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    check-cast v1, Ljava/lang/String;

    .line 72
    .line 73
    invoke-virtual {v0, v1}, Lcom/apple/android/music/storeapi/model/UserProfile;->setName(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    const-string v1, "handle"

    .line 77
    .line 78
    invoke-static {p1, v1, p0}, Lcom/apple/android/music/storeapi/model/UserProfileKt;->valueForKey(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    check-cast v1, Ljava/lang/String;

    .line 83
    .line 84
    invoke-virtual {v0, v1}, Lcom/apple/android/music/storeapi/model/UserProfile;->setHandle(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    sget-object v1, Lcom/apple/android/music/storeapi/model/UserProfileImage;->Companion:Lcom/apple/android/music/storeapi/model/UserProfileImage$Companion;

    .line 88
    .line 89
    const-string v2, "profileImage"

    .line 90
    .line 91
    sget-object v3, Lbi/y;->a:Lbi/y;

    .line 92
    .line 93
    invoke-static {p1, v2, v3}, Lcom/apple/android/music/storeapi/model/UserProfileKt;->valueForKey(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v2

    .line 97
    check-cast v2, Ljava/util/Map;

    .line 98
    .line 99
    invoke-virtual {v1, v2}, Lcom/apple/android/music/storeapi/model/UserProfileImage$Companion;->from(Ljava/util/Map;)Lcom/apple/android/music/storeapi/model/UserProfileImage;

    .line 100
    .line 101
    .line 102
    move-result-object v2

    .line 103
    invoke-virtual {v0, v2}, Lcom/apple/android/music/storeapi/model/UserProfile;->setProfileImage(Lcom/apple/android/music/storeapi/model/UserProfileImage;)V

    .line 104
    .line 105
    .line 106
    const-string v2, "backgroundImage"

    .line 107
    .line 108
    invoke-static {p1, v2, v3}, Lcom/apple/android/music/storeapi/model/UserProfileKt;->valueForKey(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object v2

    .line 112
    check-cast v2, Ljava/util/Map;

    .line 113
    .line 114
    invoke-virtual {v1, v2}, Lcom/apple/android/music/storeapi/model/UserProfileImage$Companion;->from(Ljava/util/Map;)Lcom/apple/android/music/storeapi/model/UserProfileImage;

    .line 115
    .line 116
    .line 117
    move-result-object v1

    .line 118
    invoke-virtual {v0, v1}, Lcom/apple/android/music/storeapi/model/UserProfile;->setBackgroundImage(Lcom/apple/android/music/storeapi/model/UserProfileImage;)V

    .line 119
    .line 120
    .line 121
    const-string v1, "isVerified"

    .line 122
    .line 123
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 124
    .line 125
    invoke-static {p1, v1, v2}, Lcom/apple/android/music/storeapi/model/UserProfileKt;->valueForKey(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object v1

    .line 129
    check-cast v1, Ljava/lang/Boolean;

    .line 130
    .line 131
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 132
    .line 133
    .line 134
    move-result v1

    .line 135
    invoke-virtual {v0, v1}, Lcom/apple/android/music/storeapi/model/UserProfile;->setVerified(Z)V

    .line 136
    .line 137
    .line 138
    const-string v1, "isFollowable"

    .line 139
    .line 140
    invoke-static {p1, v1, v2}, Lcom/apple/android/music/storeapi/model/UserProfileKt;->valueForKey(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object v1

    .line 144
    check-cast v1, Ljava/lang/Boolean;

    .line 145
    .line 146
    invoke-virtual {v0, v1}, Lcom/apple/android/music/storeapi/model/UserProfile;->setFollowable(Ljava/lang/Boolean;)V

    .line 147
    .line 148
    .line 149
    const-string v1, "autoFollowEnabled"

    .line 150
    .line 151
    invoke-static {p1, v1, v2}, Lcom/apple/android/music/storeapi/model/UserProfileKt;->valueForKey(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    move-result-object v1

    .line 155
    check-cast v1, Ljava/lang/Boolean;

    .line 156
    .line 157
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 158
    .line 159
    .line 160
    move-result v1

    .line 161
    invoke-virtual {v0, v1}, Lcom/apple/android/music/storeapi/model/UserProfile;->setAutoFollowEnabled(Z)V

    .line 162
    .line 163
    .line 164
    const-string v1, "isOnBoarded"

    .line 165
    .line 166
    invoke-static {p1, v1, v2}, Lcom/apple/android/music/storeapi/model/UserProfileKt;->valueForKey(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;

    .line 167
    .line 168
    .line 169
    move-result-object v1

    .line 170
    check-cast v1, Ljava/lang/Boolean;

    .line 171
    .line 172
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 173
    .line 174
    .line 175
    move-result v1

    .line 176
    invoke-virtual {v0, v1}, Lcom/apple/android/music/storeapi/model/UserProfile;->setOnBoarded(Z)V

    .line 177
    .line 178
    .line 179
    const-string v1, "isPrivate"

    .line 180
    .line 181
    invoke-static {p1, v1, v2}, Lcom/apple/android/music/storeapi/model/UserProfileKt;->valueForKey(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;

    .line 182
    .line 183
    .line 184
    move-result-object v1

    .line 185
    check-cast v1, Ljava/lang/Boolean;

    .line 186
    .line 187
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 188
    .line 189
    .line 190
    move-result v1

    .line 191
    invoke-virtual {v0, v1}, Lcom/apple/android/music/storeapi/model/UserProfile;->setPrivate(Z)V

    .line 192
    .line 193
    .line 194
    const-string v1, "isDiscoverableByContact"

    .line 195
    .line 196
    invoke-static {p1, v1, v2}, Lcom/apple/android/music/storeapi/model/UserProfileKt;->valueForKey(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    move-result-object v1

    .line 200
    check-cast v1, Ljava/lang/Boolean;

    .line 201
    .line 202
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 203
    .line 204
    .line 205
    move-result v1

    .line 206
    invoke-virtual {v0, v1}, Lcom/apple/android/music/storeapi/model/UserProfile;->setDiscoverableByContact(Z)V

    .line 207
    .line 208
    .line 209
    const-string v1, "isContactsCheckAllowed"

    .line 210
    .line 211
    invoke-static {p1, v1, v2}, Lcom/apple/android/music/storeapi/model/UserProfileKt;->valueForKey(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;

    .line 212
    .line 213
    .line 214
    move-result-object v1

    .line 215
    check-cast v1, Ljava/lang/Boolean;

    .line 216
    .line 217
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 218
    .line 219
    .line 220
    move-result v1

    .line 221
    invoke-virtual {v0, v1}, Lcom/apple/android/music/storeapi/model/UserProfile;->setContactsCheckAllowed(Z)V

    .line 222
    .line 223
    .line 224
    const-string v1, "discoverabilityConsentVersion"

    .line 225
    .line 226
    const/4 v3, 0x1

    .line 227
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 228
    .line 229
    .line 230
    move-result-object v3

    .line 231
    invoke-static {p1, v1, v3}, Lcom/apple/android/music/storeapi/model/UserProfileKt;->valueForKey(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;

    .line 232
    .line 233
    .line 234
    move-result-object v1

    .line 235
    check-cast v1, Ljava/lang/Number;

    .line 236
    .line 237
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 238
    .line 239
    .line 240
    move-result v1

    .line 241
    int-to-long v3, v1

    .line 242
    invoke-virtual {v0, v3, v4}, Lcom/apple/android/music/storeapi/model/UserProfile;->setDiscoverabilityConsentVersion(J)V

    .line 243
    .line 244
    .line 245
    const-string v1, "socialProfileId"

    .line 246
    .line 247
    invoke-static {p1, v1, p0}, Lcom/apple/android/music/storeapi/model/UserProfileKt;->valueForKey(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;

    .line 248
    .line 249
    .line 250
    move-result-object p0

    .line 251
    check-cast p0, Ljava/lang/String;

    .line 252
    .line 253
    invoke-virtual {v0, p0}, Lcom/apple/android/music/storeapi/model/UserProfile;->setSocialProfileId(Ljava/lang/String;)V

    .line 254
    .line 255
    .line 256
    const-string p0, "isOnboardingBlocked"

    .line 257
    .line 258
    invoke-static {p1, p0, v2}, Lcom/apple/android/music/storeapi/model/UserProfileKt;->valueForKey(Ljava/util/Map;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;

    .line 259
    .line 260
    .line 261
    move-result-object p0

    .line 262
    check-cast p0, Ljava/lang/Boolean;

    .line 263
    .line 264
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 265
    .line 266
    .line 267
    move-result p0

    .line 268
    invoke-virtual {v0, p0}, Lcom/apple/android/music/storeapi/model/UserProfile;->setOnboardingBlocked(Z)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 269
    .line 270
    .line 271
    return-object v0

    .line 272
    :catch_0
    invoke-static {}, Lcom/apple/android/music/storeapi/model/UserProfile;->access$getTAG$cp()Ljava/lang/String;

    .line 273
    .line 274
    .line 275
    const/4 p0, 0x0

    .line 276
    return-object p0
.end method

.method public final toUserProfile(Ltb/f;)Lcom/apple/android/music/storeapi/model/UserProfile;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ltb/f<",
            "+",
            "Lcom/apple/android/music/storeapi/modelprivate/Response;",
            ">;)",
            "Lcom/apple/android/music/storeapi/model/UserProfile;"
        }
    .end annotation

    .line 1
    const-string p0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, p0}, LHd/a;->b(Ltb/f;Ljava/lang/String;)Lcom/google/gson/Gson;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    iget-object p1, p1, Ltb/f;->b:Lcom/apple/android/music/storeapi/modelprivate/Response;

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Response;->bodyAsString()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const-class v0, Lcom/apple/android/music/storeapi/model/UserProfileStatus;

    .line 14
    .line 15
    invoke-virtual {p0, p1, v0}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    check-cast p0, Lcom/apple/android/music/storeapi/model/UserProfileStatus;

    .line 20
    .line 21
    if-eqz p0, :cond_0

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/UserProfileStatus;->getProfile()Lcom/apple/android/music/storeapi/model/UserProfile;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    return-object p0

    .line 28
    :cond_0
    const/4 p0, 0x0

    .line 29
    return-object p0
.end method
