.class public Lcom/hierynomus/msdfsc/ReferralCache$ReferralCacheEntry;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hierynomus/msdfsc/ReferralCache;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "ReferralCacheEntry"
.end annotation


# instance fields
.field private final dfsPathPrefix:Ljava/lang/String;

.field private final expires:J

.field private final interlink:Z

.field private final rootOrLink:Lcom/hierynomus/msdfsc/messages/DFSReferral$ServerType;

.field private final targetFailback:Z

.field private final targetHint:Lcom/hierynomus/msdfsc/ReferralCache$TargetSetEntry;

.field private final targetList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/hierynomus/msdfsc/ReferralCache$TargetSetEntry;",
            ">;"
        }
    .end annotation
.end field

.field private final ttl:I


# direct methods
.method public constructor <init>(Lcom/hierynomus/msdfsc/messages/SMB2GetDFSReferralResponse;Lcom/hierynomus/msdfsc/DomainCache;)V
    .locals 8

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Lcom/hierynomus/msdfsc/messages/SMB2GetDFSReferralResponse;->getReferralEntries()Ljava/util/List;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    if-eqz v2, :cond_1

    .line 17
    .line 18
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    check-cast v2, Lcom/hierynomus/msdfsc/messages/DFSReferral;

    .line 23
    .line 24
    invoke-virtual {v2}, Lcom/hierynomus/msdfsc/messages/DFSReferral;->getPath()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    if-eqz v2, :cond_0

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 32
    .line 33
    const-string p2, "Path cannot be null for a ReferralCacheEntry?"

    .line 34
    .line 35
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    throw p1

    .line 39
    :cond_1
    const/4 v1, 0x0

    .line 40
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    check-cast v2, Lcom/hierynomus/msdfsc/messages/DFSReferral;

    .line 45
    .line 46
    invoke-virtual {v2}, Lcom/hierynomus/msdfsc/messages/DFSReferral;->getDfsPath()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    iput-object v3, p0, Lcom/hierynomus/msdfsc/ReferralCache$ReferralCacheEntry;->dfsPathPrefix:Ljava/lang/String;

    .line 51
    .line 52
    invoke-virtual {v2}, Lcom/hierynomus/msdfsc/messages/DFSReferral;->getServerType()Lcom/hierynomus/msdfsc/messages/DFSReferral$ServerType;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    iput-object v3, p0, Lcom/hierynomus/msdfsc/ReferralCache$ReferralCacheEntry;->rootOrLink:Lcom/hierynomus/msdfsc/messages/DFSReferral$ServerType;

    .line 57
    .line 58
    invoke-virtual {p1}, Lcom/hierynomus/msdfsc/messages/SMB2GetDFSReferralResponse;->getReferralHeaderFlags()Ljava/util/Set;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    sget-object v4, Lcom/hierynomus/msdfsc/messages/SMB2GetDFSReferralResponse$ReferralHeaderFlags;->ReferralServers:Lcom/hierynomus/msdfsc/messages/SMB2GetDFSReferralResponse$ReferralHeaderFlags;

    .line 63
    .line 64
    invoke-interface {v3, v4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v3

    .line 68
    const/4 v4, 0x1

    .line 69
    if-eqz v3, :cond_2

    .line 70
    .line 71
    invoke-virtual {p1}, Lcom/hierynomus/msdfsc/messages/SMB2GetDFSReferralResponse;->getReferralHeaderFlags()Ljava/util/Set;

    .line 72
    .line 73
    .line 74
    move-result-object v3

    .line 75
    sget-object v5, Lcom/hierynomus/msdfsc/messages/SMB2GetDFSReferralResponse$ReferralHeaderFlags;->StorageServers:Lcom/hierynomus/msdfsc/messages/SMB2GetDFSReferralResponse$ReferralHeaderFlags;

    .line 76
    .line 77
    invoke-interface {v3, v5}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result v3

    .line 81
    if-nez v3, :cond_2

    .line 82
    .line 83
    const/4 v3, 0x1

    .line 84
    goto :goto_1

    .line 85
    :cond_2
    const/4 v3, 0x0

    .line 86
    :goto_1
    if-nez v3, :cond_4

    .line 87
    .line 88
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 89
    .line 90
    .line 91
    move-result v5

    .line 92
    if-ne v5, v4, :cond_4

    .line 93
    .line 94
    new-instance v3, Lcom/hierynomus/msdfsc/DFSPath;

    .line 95
    .line 96
    invoke-virtual {v2}, Lcom/hierynomus/msdfsc/messages/DFSReferral;->getPath()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v5

    .line 100
    invoke-direct {v3, v5}, Lcom/hierynomus/msdfsc/DFSPath;-><init>(Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v3}, Lcom/hierynomus/msdfsc/DFSPath;->getPathComponents()Ljava/util/List;

    .line 104
    .line 105
    .line 106
    move-result-object v3

    .line 107
    invoke-interface {v3, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v3

    .line 111
    check-cast v3, Ljava/lang/String;

    .line 112
    .line 113
    invoke-virtual {p2, v3}, Lcom/hierynomus/msdfsc/DomainCache;->lookup(Ljava/lang/String;)Lcom/hierynomus/msdfsc/DomainCache$DomainCacheEntry;

    .line 114
    .line 115
    .line 116
    move-result-object p2

    .line 117
    if-eqz p2, :cond_3

    .line 118
    .line 119
    goto :goto_2

    .line 120
    :cond_3
    const/4 v4, 0x0

    .line 121
    :goto_2
    move v3, v4

    .line 122
    :cond_4
    iput-boolean v3, p0, Lcom/hierynomus/msdfsc/ReferralCache$ReferralCacheEntry;->interlink:Z

    .line 123
    .line 124
    invoke-virtual {v2}, Lcom/hierynomus/msdfsc/messages/DFSReferral;->getTtl()I

    .line 125
    .line 126
    .line 127
    move-result p2

    .line 128
    iput p2, p0, Lcom/hierynomus/msdfsc/ReferralCache$ReferralCacheEntry;->ttl:I

    .line 129
    .line 130
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 131
    .line 132
    .line 133
    move-result-wide v2

    .line 134
    int-to-long v4, p2

    .line 135
    const-wide/16 v6, 0x3e8

    .line 136
    .line 137
    mul-long v4, v4, v6

    .line 138
    .line 139
    add-long/2addr v2, v4

    .line 140
    iput-wide v2, p0, Lcom/hierynomus/msdfsc/ReferralCache$ReferralCacheEntry;->expires:J

    .line 141
    .line 142
    invoke-virtual {p1}, Lcom/hierynomus/msdfsc/messages/SMB2GetDFSReferralResponse;->getReferralHeaderFlags()Ljava/util/Set;

    .line 143
    .line 144
    .line 145
    move-result-object p1

    .line 146
    sget-object p2, Lcom/hierynomus/msdfsc/messages/SMB2GetDFSReferralResponse$ReferralHeaderFlags;->TargetFailback:Lcom/hierynomus/msdfsc/messages/SMB2GetDFSReferralResponse$ReferralHeaderFlags;

    .line 147
    .line 148
    invoke-interface {p1, p2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 149
    .line 150
    .line 151
    move-result p1

    .line 152
    iput-boolean p1, p0, Lcom/hierynomus/msdfsc/ReferralCache$ReferralCacheEntry;->targetFailback:Z

    .line 153
    .line 154
    new-instance p1, Ljava/util/ArrayList;

    .line 155
    .line 156
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 157
    .line 158
    .line 159
    move-result p2

    .line 160
    invoke-direct {p1, p2}, Ljava/util/ArrayList;-><init>(I)V

    .line 161
    .line 162
    .line 163
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 164
    .line 165
    .line 166
    move-result-object p2

    .line 167
    :goto_3
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 168
    .line 169
    .line 170
    move-result v0

    .line 171
    if-eqz v0, :cond_5

    .line 172
    .line 173
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 174
    .line 175
    .line 176
    move-result-object v0

    .line 177
    check-cast v0, Lcom/hierynomus/msdfsc/messages/DFSReferral;

    .line 178
    .line 179
    new-instance v2, Lcom/hierynomus/msdfsc/ReferralCache$TargetSetEntry;

    .line 180
    .line 181
    invoke-virtual {v0}, Lcom/hierynomus/msdfsc/messages/DFSReferral;->getPath()Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v0

    .line 185
    invoke-direct {v2, v0, v1}, Lcom/hierynomus/msdfsc/ReferralCache$TargetSetEntry;-><init>(Ljava/lang/String;Z)V

    .line 186
    .line 187
    .line 188
    invoke-interface {p1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 189
    .line 190
    .line 191
    goto :goto_3

    .line 192
    :cond_5
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 193
    .line 194
    .line 195
    move-result-object p2

    .line 196
    check-cast p2, Lcom/hierynomus/msdfsc/ReferralCache$TargetSetEntry;

    .line 197
    .line 198
    iput-object p2, p0, Lcom/hierynomus/msdfsc/ReferralCache$ReferralCacheEntry;->targetHint:Lcom/hierynomus/msdfsc/ReferralCache$TargetSetEntry;

    .line 199
    .line 200
    invoke-static {p1}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 201
    .line 202
    .line 203
    move-result-object p1

    .line 204
    iput-object p1, p0, Lcom/hierynomus/msdfsc/ReferralCache$ReferralCacheEntry;->targetList:Ljava/util/List;

    .line 205
    .line 206
    return-void
.end method

.method public static synthetic access$000(Lcom/hierynomus/msdfsc/ReferralCache$ReferralCacheEntry;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/hierynomus/msdfsc/ReferralCache$ReferralCacheEntry;->dfsPathPrefix:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public getDfsPathPrefix()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hierynomus/msdfsc/ReferralCache$ReferralCacheEntry;->dfsPathPrefix:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTargetHint()Lcom/hierynomus/msdfsc/ReferralCache$TargetSetEntry;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hierynomus/msdfsc/ReferralCache$ReferralCacheEntry;->targetHint:Lcom/hierynomus/msdfsc/ReferralCache$TargetSetEntry;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTargetList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/hierynomus/msdfsc/ReferralCache$TargetSetEntry;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/hierynomus/msdfsc/ReferralCache$ReferralCacheEntry;->targetList:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public isExpired()Z
    .locals 5

    .line 1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    iget-wide v2, p0, Lcom/hierynomus/msdfsc/ReferralCache$ReferralCacheEntry;->expires:J

    .line 6
    .line 7
    cmp-long v4, v0, v2

    .line 8
    .line 9
    if-lez v4, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    :goto_0
    return v0
.end method

.method public isInterlink()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/hierynomus/msdfsc/ReferralCache$ReferralCacheEntry;->isLink()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-boolean v0, p0, Lcom/hierynomus/msdfsc/ReferralCache$ReferralCacheEntry;->interlink:Z

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    :goto_0
    return v0
.end method

.method public isLink()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hierynomus/msdfsc/ReferralCache$ReferralCacheEntry;->rootOrLink:Lcom/hierynomus/msdfsc/messages/DFSReferral$ServerType;

    .line 2
    .line 3
    sget-object v1, Lcom/hierynomus/msdfsc/messages/DFSReferral$ServerType;->LINK:Lcom/hierynomus/msdfsc/messages/DFSReferral$ServerType;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    return v0
.end method

.method public isRoot()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/hierynomus/msdfsc/ReferralCache$ReferralCacheEntry;->rootOrLink:Lcom/hierynomus/msdfsc/messages/DFSReferral$ServerType;

    .line 2
    .line 3
    sget-object v1, Lcom/hierynomus/msdfsc/messages/DFSReferral$ServerType;->ROOT:Lcom/hierynomus/msdfsc/messages/DFSReferral$ServerType;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/hierynomus/msdfsc/ReferralCache$ReferralCacheEntry;->dfsPathPrefix:Ljava/lang/String;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    const-string v1, "->"

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    iget-object v1, p0, Lcom/hierynomus/msdfsc/ReferralCache$ReferralCacheEntry;->targetHint:Lcom/hierynomus/msdfsc/ReferralCache$TargetSetEntry;

    .line 17
    .line 18
    iget-object v1, v1, Lcom/hierynomus/msdfsc/ReferralCache$TargetSetEntry;->targetPath:Ljava/lang/String;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v1, "("

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    iget-object v1, p0, Lcom/hierynomus/msdfsc/ReferralCache$ReferralCacheEntry;->rootOrLink:Lcom/hierynomus/msdfsc/messages/DFSReferral$ServerType;

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v1, "), "

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    iget-object v1, p0, Lcom/hierynomus/msdfsc/ReferralCache$ReferralCacheEntry;->targetList:Ljava/util/List;

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    return-object v0
.end method
