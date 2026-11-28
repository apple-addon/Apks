.class public final Lxc/b;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static a(Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;IZ)Lwc/a;
    .locals 11

    .line 1
    new-instance v0, Lwc/a;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->getIdentity()Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;->getIdentifier()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const-string v2, "getIdentifier(...)"

    .line 12
    .line 13
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    move-object v3, v2

    .line 17
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->getIdentifier()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->getIdentity()Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    invoke-virtual {v3}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;->getType()Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$UserIdentityType;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    sget-object v4, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$UserIdentityType;->ResolvableIdentity:Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf$UserIdentityType;

    .line 33
    .line 34
    const/4 v5, 0x0

    .line 35
    const/4 v6, 0x1

    .line 36
    if-ne v3, v4, :cond_0

    .line 37
    .line 38
    move v3, v6

    .line 39
    goto :goto_0

    .line 40
    :cond_0
    move v3, v5

    .line 41
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->getIdentity()Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;

    .line 42
    .line 43
    .line 44
    move-result-object v4

    .line 45
    invoke-virtual {v4}, Lcom/apple/android/svgroupactivities/generated/MRUserIdentity$UserIdentityProtobuf;->getDisplayName()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v4

    .line 49
    const-string v7, "getDisplayName(...)"

    .line 50
    .line 51
    invoke-static {v4, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    and-int/lit8 v7, p1, 0x1

    .line 55
    .line 56
    if-lez v7, :cond_1

    .line 57
    .line 58
    move v7, v5

    .line 59
    move v5, v6

    .line 60
    move v8, v5

    .line 61
    goto :goto_1

    .line 62
    :cond_1
    move v7, v5

    .line 63
    move v8, v6

    .line 64
    :goto_1
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->getConnected()Z

    .line 65
    .line 66
    .line 67
    move-result v6

    .line 68
    and-int/lit8 p1, p1, 0x2

    .line 69
    .line 70
    if-lez p1, :cond_2

    .line 71
    .line 72
    move v7, v8

    .line 73
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/svgroupactivities/generated/MRGroupSessions$GroupSessionParticipantProtobuf;->getGuest()Z

    .line 74
    .line 75
    .line 76
    move-result v8

    .line 77
    const/16 v10, 0x80

    .line 78
    .line 79
    move v9, p2

    .line 80
    invoke-direct/range {v0 .. v10}, Lwc/a;-><init>(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;ZZZZZI)V

    .line 81
    .line 82
    .line 83
    return-object v0
.end method
