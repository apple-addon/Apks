.class public final Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$IconUrl;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "IconUrl"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0008\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0005\u0008\u0087\u0008\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J!\u0010\u000c\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u0002H\u0017\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u001a\u0010\u000f\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002H\u00c6\u0001\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002H\u00d6\u0001\u00a2\u0006\u0004\u0008\u0011\u0010\u000eJ\u0010\u0010\u0013\u001a\u00020\u0012H\u00d6\u0001\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\u0008\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u00d6\u0003\u00a2\u0006\u0004\u0008\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u001a\u001a\u0004\u0008\u001b\u0010\u000e\u00a8\u0006\u001c"
    }
    d2 = {
        "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$IconUrl;",
        "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage;",
        "",
        "iconUrl",
        "<init>",
        "(Ljava/lang/String;)V",
        "LV0/y;",
        "color",
        "contentDesc",
        "",
        "Render-Iv8Zu3U",
        "(JLjava/lang/String;Lz0/n;I)V",
        "Render",
        "component1",
        "()Ljava/lang/String;",
        "copy",
        "(Ljava/lang/String;)Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$IconUrl;",
        "toString",
        "",
        "hashCode",
        "()I",
        "",
        "other",
        "",
        "equals",
        "(Ljava/lang/Object;)Z",
        "Ljava/lang/String;",
        "getIconUrl",
        "AMSUIKit_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final $stable:I


# instance fields
.field private final iconUrl:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "iconUrl"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$IconUrl;->iconUrl:Ljava/lang/String;

    .line 10
    .line 11
    return-void
.end method

.method private static final Render_Iv8Zu3U$lambda$1$lambda$0(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$IconUrl;Lw1/L;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "$this$semantics"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$IconUrl;->iconUrl:Ljava/lang/String;

    .line 7
    .line 8
    invoke-static {p1, p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItemKt;->setIconImageResource(Lw1/L;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    return-object p0
.end method

.method private static final Render_Iv8Zu3U$lambda$2(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$IconUrl;JLjava/lang/String;ILz0/n;I)Lkotlin/Unit;
    .locals 6

    .line 1
    or-int/lit8 p4, p4, 0x1

    .line 2
    .line 3
    invoke-static {p4}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 4
    .line 5
    .line 6
    move-result v5

    .line 7
    move-object v0, p0

    .line 8
    move-wide v1, p1

    .line 9
    move-object v3, p3

    .line 10
    move-object v4, p5

    .line 11
    invoke-virtual/range {v0 .. v5}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$IconUrl;->Render-Iv8Zu3U(JLjava/lang/String;Lz0/n;I)V

    .line 12
    .line 13
    .line 14
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 15
    .line 16
    return-object p0
.end method

.method public static synthetic a(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$IconUrl;Lw1/L;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$IconUrl;->Render_Iv8Zu3U$lambda$1$lambda$0(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$IconUrl;Lw1/L;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$IconUrl;JLjava/lang/String;ILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static/range {p0 .. p6}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$IconUrl;->Render_Iv8Zu3U$lambda$2(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$IconUrl;JLjava/lang/String;ILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic copy$default(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$IconUrl;Ljava/lang/String;ILjava/lang/Object;)Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$IconUrl;
    .locals 0

    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$IconUrl;->iconUrl:Ljava/lang/String;

    .line 6
    .line 7
    :cond_0
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$IconUrl;->copy(Ljava/lang/String;)Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$IconUrl;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method


# virtual methods
.method public Render-Iv8Zu3U(JLjava/lang/String;Lz0/n;I)V
    .locals 9

    .line 1
    const v0, 0x5ffe40d9

    .line 2
    .line 3
    .line 4
    invoke-interface {p4, v0}, Lz0/n;->i(I)Lz0/q;

    .line 5
    .line 6
    .line 7
    move-result-object v6

    .line 8
    and-int/lit8 p4, p5, 0x6

    .line 9
    .line 10
    if-nez p4, :cond_1

    .line 11
    .line 12
    invoke-virtual {v6, p1, p2}, Lz0/q;->f(J)Z

    .line 13
    .line 14
    .line 15
    move-result p4

    .line 16
    if-eqz p4, :cond_0

    .line 17
    .line 18
    const/4 p4, 0x4

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 p4, 0x2

    .line 21
    :goto_0
    or-int/2addr p4, p5

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    move p4, p5

    .line 24
    :goto_1
    and-int/lit8 v0, p5, 0x30

    .line 25
    .line 26
    if-nez v0, :cond_3

    .line 27
    .line 28
    invoke-virtual {v6, p3}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_2

    .line 33
    .line 34
    const/16 v0, 0x20

    .line 35
    .line 36
    goto :goto_2

    .line 37
    :cond_2
    const/16 v0, 0x10

    .line 38
    .line 39
    :goto_2
    or-int/2addr p4, v0

    .line 40
    :cond_3
    and-int/lit16 v0, p5, 0x180

    .line 41
    .line 42
    const/16 v1, 0x100

    .line 43
    .line 44
    if-nez v0, :cond_5

    .line 45
    .line 46
    invoke-virtual {v6, p0}, Lz0/q;->O(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    if-eqz v0, :cond_4

    .line 51
    .line 52
    move v0, v1

    .line 53
    goto :goto_3

    .line 54
    :cond_4
    const/16 v0, 0x80

    .line 55
    .line 56
    :goto_3
    or-int/2addr p4, v0

    .line 57
    :cond_5
    and-int/lit16 v0, p4, 0x93

    .line 58
    .line 59
    const/16 v2, 0x92

    .line 60
    .line 61
    if-ne v0, v2, :cond_6

    .line 62
    .line 63
    invoke-virtual {v6}, Lz0/q;->j()Z

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    if-nez v0, :cond_7

    .line 68
    .line 69
    :cond_6
    move v0, v1

    .line 70
    goto :goto_4

    .line 71
    :cond_7
    invoke-virtual {v6}, Lz0/q;->I()V

    .line 72
    .line 73
    .line 74
    goto :goto_7

    .line 75
    :goto_4
    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$IconUrl;->iconUrl:Ljava/lang/String;

    .line 76
    .line 77
    if-nez p3, :cond_8

    .line 78
    .line 79
    const-string v2, ""

    .line 80
    .line 81
    goto :goto_5

    .line 82
    :cond_8
    move-object v2, p3

    .line 83
    :goto_5
    sget-object v3, LO0/i$a;->a:LO0/i$a;

    .line 84
    .line 85
    const/high16 v4, 0x3f800000    # 1.0f

    .line 86
    .line 87
    const/4 v5, 0x0

    .line 88
    invoke-static {v3, v4, v5}, LS/J0;->a(LO0/i;FZ)LO0/i;

    .line 89
    .line 90
    .line 91
    move-result-object v3

    .line 92
    invoke-static {}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItemKt;->access$getIconSize$p()F

    .line 93
    .line 94
    .line 95
    move-result v4

    .line 96
    invoke-static {v3, v4}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 97
    .line 98
    .line 99
    move-result-object v3

    .line 100
    const-string v4, "UIKitBarButtonItem.Icon"

    .line 101
    .line 102
    invoke-static {v3, v4}, Lp1/c1;->a(LO0/i;Ljava/lang/String;)LO0/i;

    .line 103
    .line 104
    .line 105
    move-result-object v3

    .line 106
    const v4, 0x4c5de2

    .line 107
    .line 108
    .line 109
    invoke-virtual {v6, v4}, Lz0/q;->P(I)V

    .line 110
    .line 111
    .line 112
    and-int/lit16 p4, p4, 0x380

    .line 113
    .line 114
    if-ne p4, v0, :cond_9

    .line 115
    .line 116
    const/4 p4, 0x1

    .line 117
    goto :goto_6

    .line 118
    :cond_9
    move p4, v5

    .line 119
    :goto_6
    invoke-virtual {v6}, Lz0/q;->A()Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    if-nez p4, :cond_a

    .line 124
    .line 125
    sget-object p4, Lz0/n$a;->a:Lz0/n$a$a;

    .line 126
    .line 127
    if-ne v0, p4, :cond_b

    .line 128
    .line 129
    :cond_a
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/U;

    .line 130
    .line 131
    const/4 p4, 0x1

    .line 132
    invoke-direct {v0, p0, p4}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/U;-><init>(Ljava/lang/Object;I)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {v6, v0}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 136
    .line 137
    .line 138
    :cond_b
    check-cast v0, Loi/l;

    .line 139
    .line 140
    invoke-virtual {v6, v5}, Lz0/q;->Y(Z)V

    .line 141
    .line 142
    .line 143
    invoke-static {v3, v5, v0}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 144
    .line 145
    .line 146
    move-result-object v3

    .line 147
    new-instance v5, LV0/r;

    .line 148
    .line 149
    const/4 p4, 0x5

    .line 150
    invoke-direct {v5, p1, p2, p4}, LV0/r;-><init>(JI)V

    .line 151
    .line 152
    .line 153
    const/4 v4, 0x0

    .line 154
    const/4 v7, 0x0

    .line 155
    const/16 v8, 0xef8

    .line 156
    .line 157
    invoke-static/range {v1 .. v8}, LY5/r;->b(Ljava/lang/Object;Ljava/lang/String;LO0/i;Lm1/k;LV0/r;Lz0/n;II)V

    .line 158
    .line 159
    .line 160
    :goto_7
    invoke-virtual {v6}, Lz0/q;->a0()Lz0/S0;

    .line 161
    .line 162
    .line 163
    move-result-object p4

    .line 164
    if-eqz p4, :cond_c

    .line 165
    .line 166
    new-instance v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/a;

    .line 167
    .line 168
    move-object v1, p0

    .line 169
    move-wide v2, p1

    .line 170
    move-object v4, p3

    .line 171
    move v5, p5

    .line 172
    invoke-direct/range {v0 .. v5}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/a;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$IconUrl;JLjava/lang/String;I)V

    .line 173
    .line 174
    .line 175
    iput-object v0, p4, Lz0/S0;->d:Loi/p;

    .line 176
    .line 177
    :cond_c
    return-void
.end method

.method public final component1()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$IconUrl;->iconUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final copy(Ljava/lang/String;)Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$IconUrl;
    .locals 0

    .line 1
    const-string p0, "iconUrl"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$IconUrl;

    .line 7
    .line 8
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$IconUrl;-><init>(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    return-object p0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$IconUrl;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$IconUrl;

    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$IconUrl;->iconUrl:Ljava/lang/String;

    .line 14
    .line 15
    iget-object p1, p1, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$IconUrl;->iconUrl:Ljava/lang/String;

    .line 16
    .line 17
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    if-nez p0, :cond_2

    .line 22
    .line 23
    return v2

    .line 24
    :cond_2
    return v0
.end method

.method public final getIconUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$IconUrl;->iconUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public hashCode()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$IconUrl;->iconUrl:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "IconUrl(iconUrl="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$IconUrl;->iconUrl:Ljava/lang/String;

    .line 9
    .line 10
    const/16 v1, 0x29

    .line 11
    .line 12
    invoke-static {v0, p0, v1}, LH/a;->f(Ljava/lang/StringBuilder;Ljava/lang/String;C)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method
