.class public Lcom/auraudio/music/ui/fragment/AppOlineListFragment$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lc6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/fragment/AppOlineListFragment;->s1()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc6/a<",
        "Lcom/auraudio/music/helpers/AppOnlineDataGetHelper$AppDataResponse;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/AppOlineListFragment;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/AppOlineListFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/AppOlineListFragment$a;->a:Lcom/auraudio/music/ui/fragment/AppOlineListFragment;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Lcom/auraudio/music/helpers/AppOnlineDataGetHelper$AppDataResponse;)V
    .locals 6

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/helpers/AppOnlineDataGetHelper$AppDataResponse;->getResult()Ljava/util/ArrayList;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/AppOlineListFragment$a;->a:Lcom/auraudio/music/ui/fragment/AppOlineListFragment;

    .line 6
    .line 7
    invoke-static {v1}, Lcom/auraudio/music/ui/fragment/AppOlineListFragment;->t1(Lcom/auraudio/music/ui/fragment/AppOlineListFragment;)Ljava/util/ArrayList;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    new-instance v2, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 14
    .line 15
    .line 16
    const-string v3, "onSuccess: code: "

    .line 17
    .line 18
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1}, Lcom/auraudio/music/helpers/AppOnlineDataGetHelper$AppDataResponse;->getResultCode()I

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    const-string p1, ",resultlist: "

    .line 29
    .line 30
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    const-string v2, "AppFragment"

    .line 41
    .line 42
    invoke-static {v2, p1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 43
    .line 44
    .line 45
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/AppOlineListFragment$a;->a:Lcom/auraudio/music/ui/fragment/AppOlineListFragment;

    .line 46
    .line 47
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/AppOlineListFragment;->u1(Lcom/auraudio/music/ui/fragment/AppOlineListFragment;)Ljava/util/ArrayList;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-virtual {p1}, Ljava/util/ArrayList;->clear()V

    .line 52
    .line 53
    .line 54
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/AppOlineListFragment$a;->a:Lcom/auraudio/music/ui/fragment/AppOlineListFragment;

    .line 55
    .line 56
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/AppOlineListFragment;->u1(Lcom/auraudio/music/ui/fragment/AppOlineListFragment;)Ljava/util/ArrayList;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 61
    .line 62
    .line 63
    const/4 p1, 0x0

    .line 64
    const/4 v2, 0x0

    .line 65
    :goto_0
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 66
    .line 67
    .line 68
    move-result v3

    .line 69
    if-ge v2, v3, :cond_3

    .line 70
    .line 71
    const/4 v3, 0x0

    .line 72
    :goto_1
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 73
    .line 74
    .line 75
    move-result v4

    .line 76
    if-ge v3, v4, :cond_2

    .line 77
    .line 78
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v4

    .line 82
    check-cast v4, Lcom/auraudio/music/tools/AppOnlineInfo;

    .line 83
    .line 84
    invoke-virtual {v4}, Lcom/auraudio/music/tools/AppOnlineInfo;->getPackage_name()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v4

    .line 88
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v5

    .line 92
    check-cast v5, Lcom/auraudio/music/tools/AppInstalledInfo;

    .line 93
    .line 94
    invoke-virtual {v5}, Lcom/auraudio/music/tools/AppInstalledInfo;->getPackage_name()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v5

    .line 98
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    move-result v4

    .line 102
    if-eqz v4, :cond_1

    .line 103
    .line 104
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object v4

    .line 108
    check-cast v4, Lcom/auraudio/music/tools/AppOnlineInfo;

    .line 109
    .line 110
    invoke-virtual {v4}, Lcom/auraudio/music/tools/AppOnlineInfo;->getVersion()I

    .line 111
    .line 112
    .line 113
    move-result v4

    .line 114
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object v5

    .line 118
    check-cast v5, Lcom/auraudio/music/tools/AppInstalledInfo;

    .line 119
    .line 120
    invoke-virtual {v5}, Lcom/auraudio/music/tools/AppInstalledInfo;->getVersion()I

    .line 121
    .line 122
    .line 123
    move-result v5

    .line 124
    if-gt v4, v5, :cond_0

    .line 125
    .line 126
    iget-object v4, p0, Lcom/auraudio/music/ui/fragment/AppOlineListFragment$a;->a:Lcom/auraudio/music/ui/fragment/AppOlineListFragment;

    .line 127
    .line 128
    invoke-static {v4}, Lcom/auraudio/music/ui/fragment/AppOlineListFragment;->u1(Lcom/auraudio/music/ui/fragment/AppOlineListFragment;)Ljava/util/ArrayList;

    .line 129
    .line 130
    .line 131
    move-result-object v4

    .line 132
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    move-result-object v5

    .line 136
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    goto :goto_2

    .line 140
    :cond_0
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object v4

    .line 144
    check-cast v4, Lcom/auraudio/music/tools/AppOnlineInfo;

    .line 145
    .line 146
    const/4 v5, 0x1

    .line 147
    invoke-virtual {v4, v5}, Lcom/auraudio/music/tools/AppOnlineInfo;->setUpgradge(Z)V

    .line 148
    .line 149
    .line 150
    :cond_1
    :goto_2
    add-int/lit8 v3, v3, 0x1

    .line 151
    .line 152
    goto :goto_1

    .line 153
    :cond_2
    add-int/lit8 v2, v2, 0x1

    .line 154
    .line 155
    goto :goto_0

    .line 156
    :cond_3
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/AppOlineListFragment$a;->a:Lcom/auraudio/music/ui/fragment/AppOlineListFragment;

    .line 157
    .line 158
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/AppOlineListFragment;->w1(Lcom/auraudio/music/ui/fragment/AppOlineListFragment;)Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;

    .line 159
    .line 160
    .line 161
    move-result-object p1

    .line 162
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/AppOlineListFragment$a;->a:Lcom/auraudio/music/ui/fragment/AppOlineListFragment;

    .line 163
    .line 164
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/AppOlineListFragment;->u1(Lcom/auraudio/music/ui/fragment/AppOlineListFragment;)Ljava/util/ArrayList;

    .line 165
    .line 166
    .line 167
    move-result-object v0

    .line 168
    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;->setData(Ljava/util/List;)V

    .line 169
    .line 170
    .line 171
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/AppOlineListFragment$a;->a:Lcom/auraudio/music/ui/fragment/AppOlineListFragment;

    .line 172
    .line 173
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/AppOlineListFragment;->w1(Lcom/auraudio/music/ui/fragment/AppOlineListFragment;)Lcom/auraudio/music/ui/adapters/AppOnlineListAdapter;

    .line 174
    .line 175
    .line 176
    move-result-object p1

    .line 177
    invoke-virtual {p1}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 178
    .line 179
    .line 180
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/AppOlineListFragment$a;->a:Lcom/auraudio/music/ui/fragment/AppOlineListFragment;

    .line 181
    .line 182
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/AppOlineListFragment;->y1(Lcom/auraudio/music/ui/fragment/AppOlineListFragment;)Landroid/app/Activity;

    .line 183
    .line 184
    .line 185
    move-result-object p1

    .line 186
    new-instance v0, Lcom/auraudio/music/ui/fragment/AppOlineListFragment$a$a;

    .line 187
    .line 188
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/fragment/AppOlineListFragment$a$a;-><init>(Lcom/auraudio/music/ui/fragment/AppOlineListFragment$a;)V

    .line 189
    .line 190
    .line 191
    invoke-virtual {p1, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 192
    .line 193
    .line 194
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 0

    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/auraudio/music/helpers/AppOnlineDataGetHelper$AppDataResponse;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/fragment/AppOlineListFragment$a;->a(Lcom/auraudio/music/helpers/AppOnlineDataGetHelper$AppDataResponse;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
