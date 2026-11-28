.class public LXa/c;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LXa/c$a;,
        LXa/c$b;
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static a(Lcom/apple/android/music/model/PageModule;Ljava/util/List;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/model/PageModule;",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/SocialNetwork;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/model/PageModule;->getRecommendedProfilesToSocialNetworks()Ljava/util/Map;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/model/PageModule;->getRecommendedProfilesToSocialNetworks()Ljava/util/Map;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-interface {v1}, Ljava/util/Map;->isEmpty()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-nez v1, :cond_2

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/model/PageModule;->getItemCount()I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-ge v1, v2, :cond_2

    .line 21
    .line 22
    invoke-virtual {p0, v1}, Lcom/apple/android/music/model/PageModule;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    invoke-interface {v2}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    invoke-interface {v0, v3}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    if-eqz v3, :cond_1

    .line 35
    .line 36
    instance-of v3, v2, Lcom/apple/android/music/model/SocialProfile;

    .line 37
    .line 38
    if-eqz v3, :cond_1

    .line 39
    .line 40
    invoke-interface {v2}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    invoke-interface {v0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    check-cast v3, Lcom/apple/android/music/model/PageModuleExtras;

    .line 49
    .line 50
    check-cast v2, Lcom/apple/android/music/model/SocialProfile;

    .line 51
    .line 52
    invoke-virtual {v3}, Lcom/apple/android/music/model/PageModuleExtras;->getReason()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v4

    .line 56
    invoke-virtual {v2, v4}, Lcom/apple/android/music/model/BaseContentItem;->setSecondarySubTitle(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    if-eqz p1, :cond_1

    .line 60
    .line 61
    invoke-virtual {v3}, Lcom/apple/android/music/model/PageModuleExtras;->getSource()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 66
    .line 67
    .line 68
    move-result-object v4

    .line 69
    :cond_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 70
    .line 71
    .line 72
    move-result v5

    .line 73
    if-eqz v5, :cond_1

    .line 74
    .line 75
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v5

    .line 79
    check-cast v5, Lcom/apple/android/music/model/SocialNetwork;

    .line 80
    .line 81
    invoke-virtual {v5}, Lcom/apple/android/music/model/SocialNetwork;->getName()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v6

    .line 85
    invoke-virtual {v6, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    move-result v6

    .line 89
    if-eqz v6, :cond_0

    .line 90
    .line 91
    invoke-virtual {v5}, Lcom/apple/android/music/model/SocialNetwork;->getImageUrl()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v3

    .line 95
    invoke-virtual {v2, v3}, Lcom/apple/android/music/model/SocialProfile;->setNetworkBadgeUrl(Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 99
    .line 100
    goto :goto_0

    .line 101
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/model/PageModule;->getChildren()Ljava/util/List;

    .line 102
    .line 103
    .line 104
    move-result-object p0

    .line 105
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 106
    .line 107
    .line 108
    move-result-object p0

    .line 109
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 110
    .line 111
    .line 112
    move-result v0

    .line 113
    if-eqz v0, :cond_3

    .line 114
    .line 115
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    check-cast v0, Lcom/apple/android/music/model/PageModule;

    .line 120
    .line 121
    invoke-static {v0, p1}, LXa/c;->a(Lcom/apple/android/music/model/PageModule;Ljava/util/List;)V

    .line 122
    .line 123
    .line 124
    goto :goto_1

    .line 125
    :cond_3
    return-void
.end method

.method public static b(Lcom/apple/android/music/model/Contact;Lcom/apple/android/music/model/ContactRequestBodyModel;Z)Lcom/apple/android/music/model/SocialProfile;
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/model/SocialProfile;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/model/SocialProfile;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/model/Contact;->getStringForDisplay()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BaseCollectionItemView;->setCaption(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/model/Contact;->isPrivate()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/SocialProfile;->setPrivate(Z)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/apple/android/music/model/Contact;->getSocialProfileId()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BaseContentItem;->setId(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, p1}, Lcom/apple/android/music/model/SocialProfile;->setContactDetails(Lcom/apple/android/music/model/ContactRequestBodyModel;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0}, Lcom/apple/android/music/model/Contact;->getProfileImage()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    if-eqz v1, :cond_0

    .line 35
    .line 36
    invoke-virtual {p0}, Lcom/apple/android/music/model/Contact;->getProfileImage()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BaseContentItem;->setImageUrl(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_0
    if-eqz p1, :cond_1

    .line 45
    .line 46
    invoke-virtual {p1}, Lcom/apple/android/music/model/ContactRequestBodyModel;->getImageUrl()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    invoke-virtual {v0, v1}, Lcom/apple/android/music/model/BaseContentItem;->setImageUrl(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    :cond_1
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/model/Contact;->getName()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    if-eqz v1, :cond_2

    .line 58
    .line 59
    invoke-virtual {p0}, Lcom/apple/android/music/model/Contact;->getName()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    invoke-virtual {v0, p1}, Lcom/apple/android/music/model/BaseContentItem;->setTitle(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_2
    invoke-virtual {p1}, Lcom/apple/android/music/model/ContactRequestBodyModel;->getName()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    invoke-virtual {v0, p1}, Lcom/apple/android/music/model/BaseContentItem;->setTitle(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    :goto_1
    invoke-virtual {p0}, Lcom/apple/android/music/model/Contact;->getStringForDisplay()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    invoke-virtual {v0, p0}, Lcom/apple/android/music/model/BaseContentItem;->setSecondarySubTitle(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    if-eqz p2, :cond_3

    .line 82
    .line 83
    sget-object p0, Lcom/apple/android/music/model/SocialProfileStatus;->PROFILE_NONE:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 84
    .line 85
    goto :goto_2

    .line 86
    :cond_3
    sget-object p0, Lcom/apple/android/music/model/SocialProfileStatus;->PROFILE_NOT_FOLLOWING:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 87
    .line 88
    :goto_2
    invoke-virtual {v0, p0}, Lcom/apple/android/music/model/SocialProfile;->setSocialProfileFollowStatus(Lcom/apple/android/music/model/SocialProfileStatus;)V

    .line 89
    .line 90
    .line 91
    return-object v0
.end method

.method public static c()Lcom/apple/android/music/storeapi/model/UserProfile;
    .locals 3

    .line 1
    invoke-static {}, LJ3/F;->b()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    invoke-virtual {v2}, Llb/b;->i()Lcom/apple/android/music/storeapi/stores/interfaces/UserProfileStoreInterface;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-interface {v2, v0, v1}, Lcom/apple/android/music/storeapi/stores/interfaces/UserProfileStoreInterface;->userProfile(J)Lcom/apple/android/music/storeapi/model/UserProfile;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    return-object v0
.end method

.method public static d(Ljava/util/Map;Ljava/util/Map;Ljava/util/List;Z)Ljava/util/ArrayList;
    .locals 5

    .line 1
    new-instance v0, Ljava/util/TreeMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/TreeMap;-><init>()V

    .line 4
    .line 5
    .line 6
    if-eqz p2, :cond_5

    .line 7
    .line 8
    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-nez v1, :cond_5

    .line 13
    .line 14
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    :catch_0
    :cond_0
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_5

    .line 23
    .line 24
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    check-cast v1, Lcom/apple/android/music/model/Contact;

    .line 29
    .line 30
    invoke-virtual {v1}, Lcom/apple/android/music/model/Contact;->isHashedContact()Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-eqz v2, :cond_3

    .line 35
    .line 36
    invoke-virtual {v1}, Lcom/apple/android/music/model/Contact;->getContactId()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    invoke-interface {p1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    check-cast v2, Lcom/apple/android/music/model/ContactHash;

    .line 45
    .line 46
    if-eqz v2, :cond_0

    .line 47
    .line 48
    iget-object v3, v2, Lcom/apple/android/music/model/ContactHash;->fullHash:Ljava/lang/String;

    .line 49
    .line 50
    if-nez v3, :cond_1

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_1
    :try_start_0
    invoke-virtual {v1}, Lcom/apple/android/music/model/Contact;->getPayload()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    iget-object v3, v2, Lcom/apple/android/music/model/ContactHash;->fullHash:Ljava/lang/String;

    .line 58
    .line 59
    sget-object v4, LZa/b$b;->AES_256:LZa/b$b;

    .line 60
    .line 61
    invoke-static {v1, v3, v4}, LZa/b;->b(Ljava/lang/String;Ljava/lang/String;LZa/b$b;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    if-eqz p0, :cond_0

    .line 66
    .line 67
    invoke-interface {p0}, Ljava/util/Map;->isEmpty()Z

    .line 68
    .line 69
    .line 70
    move-result v3

    .line 71
    if-nez v3, :cond_0

    .line 72
    .line 73
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 74
    .line 75
    .line 76
    move-result v3

    .line 77
    if-eqz v3, :cond_0

    .line 78
    .line 79
    invoke-static {v1}, Lcom/apple/android/music/utils/B0;->b(Ljava/lang/String;)Lcom/apple/android/music/model/Contact;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    if-eqz p3, :cond_2

    .line 84
    .line 85
    iget-object v3, v2, Lcom/apple/android/music/model/ContactHash;->localContactId:Ljava/lang/String;

    .line 86
    .line 87
    invoke-interface {p0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v3

    .line 91
    check-cast v3, Lcom/apple/android/music/model/ContactRequestBodyModel;

    .line 92
    .line 93
    invoke-virtual {v3}, Lcom/apple/android/music/model/ContactRequestBodyModel;->getId()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v4

    .line 97
    invoke-virtual {v0, v4}, Ljava/util/TreeMap;->containsKey(Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    move-result v4

    .line 101
    if-nez v4, :cond_0

    .line 102
    .line 103
    invoke-virtual {v3}, Lcom/apple/android/music/model/ContactRequestBodyModel;->getId()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v3

    .line 107
    iget-object v2, v2, Lcom/apple/android/music/model/ContactHash;->localContactId:Ljava/lang/String;

    .line 108
    .line 109
    invoke-interface {p0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object v2

    .line 113
    check-cast v2, Lcom/apple/android/music/model/ContactRequestBodyModel;

    .line 114
    .line 115
    invoke-static {v1, v2, p3}, LXa/c;->b(Lcom/apple/android/music/model/Contact;Lcom/apple/android/music/model/ContactRequestBodyModel;Z)Lcom/apple/android/music/model/SocialProfile;

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    invoke-virtual {v0, v3, v1}, Ljava/util/TreeMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    goto :goto_0

    .line 123
    :catch_1
    move-exception v1

    .line 124
    goto :goto_1

    .line 125
    :cond_2
    invoke-virtual {v1}, Lcom/apple/android/music/model/Contact;->getSocialProfileId()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v3

    .line 129
    invoke-virtual {v0, v3}, Ljava/util/TreeMap;->containsKey(Ljava/lang/Object;)Z

    .line 130
    .line 131
    .line 132
    move-result v3

    .line 133
    if-nez v3, :cond_0

    .line 134
    .line 135
    invoke-virtual {v1}, Lcom/apple/android/music/model/Contact;->getSocialProfileId()Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v3

    .line 139
    iget-object v2, v2, Lcom/apple/android/music/model/ContactHash;->localContactId:Ljava/lang/String;

    .line 140
    .line 141
    invoke-interface {p0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object v2

    .line 145
    check-cast v2, Lcom/apple/android/music/model/ContactRequestBodyModel;

    .line 146
    .line 147
    invoke-static {v1, v2, p3}, LXa/c;->b(Lcom/apple/android/music/model/Contact;Lcom/apple/android/music/model/ContactRequestBodyModel;Z)Lcom/apple/android/music/model/SocialProfile;

    .line 148
    .line 149
    .line 150
    move-result-object v1

    .line 151
    invoke-virtual {v0, v3, v1}, Ljava/util/TreeMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch LZa/a; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    .line 152
    .line 153
    .line 154
    goto/16 :goto_0

    .line 155
    .line 156
    :goto_1
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    goto/16 :goto_0

    .line 160
    .line 161
    :cond_3
    const/4 v2, 0x0

    .line 162
    if-eqz p3, :cond_4

    .line 163
    .line 164
    invoke-virtual {v1}, Lcom/apple/android/music/model/Contact;->getSocialProfileId()Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object v3

    .line 168
    if-eqz v3, :cond_0

    .line 169
    .line 170
    invoke-virtual {v1}, Lcom/apple/android/music/model/Contact;->getSocialProfileId()Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object v3

    .line 174
    invoke-virtual {v0, v3}, Ljava/util/TreeMap;->containsKey(Ljava/lang/Object;)Z

    .line 175
    .line 176
    .line 177
    move-result v3

    .line 178
    if-nez v3, :cond_0

    .line 179
    .line 180
    invoke-virtual {v1}, Lcom/apple/android/music/model/Contact;->getSocialProfileId()Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    move-result-object v3

    .line 184
    invoke-static {v1, v2, p3}, LXa/c;->b(Lcom/apple/android/music/model/Contact;Lcom/apple/android/music/model/ContactRequestBodyModel;Z)Lcom/apple/android/music/model/SocialProfile;

    .line 185
    .line 186
    .line 187
    move-result-object v1

    .line 188
    invoke-virtual {v0, v3, v1}, Ljava/util/TreeMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    goto/16 :goto_0

    .line 192
    .line 193
    :cond_4
    invoke-virtual {v1}, Lcom/apple/android/music/model/Contact;->getSocialProfileId()Ljava/lang/String;

    .line 194
    .line 195
    .line 196
    move-result-object v3

    .line 197
    if-eqz v3, :cond_0

    .line 198
    .line 199
    invoke-virtual {v1}, Lcom/apple/android/music/model/Contact;->getSocialProfileId()Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object v3

    .line 203
    invoke-virtual {v0, v3}, Ljava/util/TreeMap;->containsKey(Ljava/lang/Object;)Z

    .line 204
    .line 205
    .line 206
    move-result v3

    .line 207
    if-nez v3, :cond_0

    .line 208
    .line 209
    invoke-virtual {v1}, Lcom/apple/android/music/model/Contact;->getSocialProfileId()Ljava/lang/String;

    .line 210
    .line 211
    .line 212
    move-result-object v3

    .line 213
    invoke-static {v1, v2, p3}, LXa/c;->b(Lcom/apple/android/music/model/Contact;Lcom/apple/android/music/model/ContactRequestBodyModel;Z)Lcom/apple/android/music/model/SocialProfile;

    .line 214
    .line 215
    .line 216
    move-result-object v1

    .line 217
    invoke-virtual {v0, v3, v1}, Ljava/util/TreeMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 218
    .line 219
    .line 220
    goto/16 :goto_0

    .line 221
    .line 222
    :cond_5
    new-instance p0, Ljava/util/ArrayList;

    .line 223
    .line 224
    invoke-virtual {v0}, Ljava/util/TreeMap;->values()Ljava/util/Collection;

    .line 225
    .line 226
    .line 227
    move-result-object p1

    .line 228
    invoke-direct {p0, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 229
    .line 230
    .line 231
    return-object p0
.end method

.method public static e()Z
    .locals 1

    .line 1
    invoke-static {}, LA/b;->g()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-static {}, Lja/T0;->a()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_2

    .line 13
    .line 14
    invoke-static {}, Lja/a1;->k()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    invoke-static {}, LH/a;->b()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    if-eqz v0, :cond_2

    .line 26
    .line 27
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/BagConfig;->isAMFEnabled()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    return v0

    .line 32
    :cond_2
    :goto_0
    const/4 v0, 0x0

    .line 33
    return v0
.end method

.method public static f(Ljava/lang/String;Ljava/lang/String;)LMh/a;
    .locals 2

    .line 1
    new-instance v0, Lorg/json/JSONObject;

    .line 2
    .line 3
    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 4
    .line 5
    .line 6
    :try_start_0
    const-string v1, "id"

    .line 7
    .line 8
    invoke-virtual {v0, v1, p0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    .line 10
    .line 11
    :catch_0
    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    const-string v0, "jsonBody"

    .line 16
    .line 17
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    new-instance v0, Lkb/y;

    .line 21
    .line 22
    invoke-direct {v0, p1, p0}, Lkb/y;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    new-instance p0, LMh/a;

    .line 26
    .line 27
    invoke-direct {p0, v0}, LMh/a;-><init>(Lzh/p;)V

    .line 28
    .line 29
    .line 30
    return-object p0
.end method

.method public static g(Lcom/apple/android/music/model/SocialProfileAdditionalSettings;)LMh/a;
    .locals 3

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/utils/B0;->v(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    new-instance v0, Lorg/json/JSONObject;

    .line 6
    .line 7
    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 8
    .line 9
    .line 10
    :try_start_0
    const-string v1, "listeningToSettings"

    .line 11
    .line 12
    new-instance v2, Lorg/json/JSONObject;

    .line 13
    .line 14
    invoke-direct {v2, p0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 18
    .line 19
    .line 20
    :catch_0
    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    const-string v0, "jsonBody"

    .line 25
    .line 26
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    new-instance v0, Lkb/z;

    .line 30
    .line 31
    invoke-direct {v0, p0}, Lkb/z;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    new-instance p0, LMh/a;

    .line 35
    .line 36
    invoke-direct {p0, v0}, LMh/a;-><init>(Lzh/p;)V

    .line 37
    .line 38
    .line 39
    return-object p0
.end method
