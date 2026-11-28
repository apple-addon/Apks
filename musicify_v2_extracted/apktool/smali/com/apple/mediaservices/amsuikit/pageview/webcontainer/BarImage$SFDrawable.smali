.class public final Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$SFDrawable;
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
    name = "SFDrawable"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0005\u0008\u0087\u0008\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J!\u0010\r\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008H\u0017\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0010\u0010\u000e\u001a\u00020\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u001a\u0010\u0010\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002H\u00c6\u0001\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0008H\u00d6\u0001\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002H\u00d6\u0001\u00a2\u0006\u0004\u0008\u0014\u0010\u000fJ\u001a\u0010\u0018\u001a\u00020\u00172\u0008\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u00d6\u0003\u00a2\u0006\u0004\u0008\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u001a\u001a\u0004\u0008\u001b\u0010\u000f\u00a8\u0006\u001c"
    }
    d2 = {
        "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$SFDrawable;",
        "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage;",
        "",
        "sfDrawable",
        "<init>",
        "(I)V",
        "LV0/y;",
        "color",
        "",
        "contentDesc",
        "",
        "Render-Iv8Zu3U",
        "(JLjava/lang/String;Lz0/n;I)V",
        "Render",
        "component1",
        "()I",
        "copy",
        "(I)Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$SFDrawable;",
        "toString",
        "()Ljava/lang/String;",
        "hashCode",
        "",
        "other",
        "",
        "equals",
        "(Ljava/lang/Object;)Z",
        "I",
        "getSfDrawable",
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
.field private final sfDrawable:I


# direct methods
.method public constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$SFDrawable;->sfDrawable:I

    .line 5
    .line 6
    return-void
.end method

.method private static final Render_Iv8Zu3U$lambda$1$lambda$0(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$SFDrawable;Lw1/L;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "$this$semantics"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$SFDrawable;->sfDrawable:I

    .line 7
    .line 8
    invoke-static {p1, p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItemKt;->setIconResource(Lw1/L;I)V

    .line 9
    .line 10
    .line 11
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    return-object p0
.end method

.method private static final Render_Iv8Zu3U$lambda$2(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$SFDrawable;JLjava/lang/String;ILz0/n;I)Lkotlin/Unit;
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
    invoke-virtual/range {v0 .. v5}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$SFDrawable;->Render-Iv8Zu3U(JLjava/lang/String;Lz0/n;I)V

    .line 12
    .line 13
    .line 14
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 15
    .line 16
    return-object p0
.end method

.method public static synthetic a(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$SFDrawable;JLjava/lang/String;ILz0/n;I)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static/range {p0 .. p6}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$SFDrawable;->Render_Iv8Zu3U$lambda$2(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$SFDrawable;JLjava/lang/String;ILz0/n;I)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$SFDrawable;Lw1/L;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$SFDrawable;->Render_Iv8Zu3U$lambda$1$lambda$0(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$SFDrawable;Lw1/L;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic copy$default(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$SFDrawable;IILjava/lang/Object;)Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$SFDrawable;
    .locals 0

    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    iget p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$SFDrawable;->sfDrawable:I

    .line 6
    .line 7
    :cond_0
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$SFDrawable;->copy(I)Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$SFDrawable;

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
    const v0, -0x4d282c0c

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
    if-ne v0, v2, :cond_7

    .line 62
    .line 63
    invoke-virtual {v6}, Lz0/q;->j()Z

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    if-nez v0, :cond_6

    .line 68
    .line 69
    goto :goto_4

    .line 70
    :cond_6
    invoke-virtual {v6}, Lz0/q;->I()V

    .line 71
    .line 72
    .line 73
    move-wide v4, p1

    .line 74
    goto :goto_7

    .line 75
    :cond_7
    :goto_4
    iget v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$SFDrawable;->sfDrawable:I

    .line 76
    .line 77
    const/4 v2, 0x6

    .line 78
    invoke-static {v0, v6, v2}, Lu1/f;->b(ILz0/n;I)Lb1/d;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    if-nez p3, :cond_8

    .line 83
    .line 84
    const-string v2, ""

    .line 85
    .line 86
    goto :goto_5

    .line 87
    :cond_8
    move-object v2, p3

    .line 88
    :goto_5
    sget-object v3, LO0/i$a;->a:LO0/i$a;

    .line 89
    .line 90
    const/high16 v4, 0x3f800000    # 1.0f

    .line 91
    .line 92
    const/4 v5, 0x0

    .line 93
    invoke-static {v3, v4, v5}, LS/J0;->a(LO0/i;FZ)LO0/i;

    .line 94
    .line 95
    .line 96
    move-result-object v3

    .line 97
    invoke-static {}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItemKt;->access$getIconSize$p()F

    .line 98
    .line 99
    .line 100
    move-result v4

    .line 101
    invoke-static {v3, v4}, LS/f1;->n(LO0/i;F)LO0/i;

    .line 102
    .line 103
    .line 104
    move-result-object v3

    .line 105
    const-string v4, "UIKitBarButtonItem.Icon"

    .line 106
    .line 107
    invoke-static {v3, v4}, Lp1/c1;->a(LO0/i;Ljava/lang/String;)LO0/i;

    .line 108
    .line 109
    .line 110
    move-result-object v3

    .line 111
    const v4, 0x4c5de2

    .line 112
    .line 113
    .line 114
    invoke-virtual {v6, v4}, Lz0/q;->P(I)V

    .line 115
    .line 116
    .line 117
    and-int/lit16 v4, p4, 0x380

    .line 118
    .line 119
    if-ne v4, v1, :cond_9

    .line 120
    .line 121
    const/4 v1, 0x1

    .line 122
    goto :goto_6

    .line 123
    :cond_9
    move v1, v5

    .line 124
    :goto_6
    invoke-virtual {v6}, Lz0/q;->A()Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object v4

    .line 128
    if-nez v1, :cond_a

    .line 129
    .line 130
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 131
    .line 132
    if-ne v4, v1, :cond_b

    .line 133
    .line 134
    :cond_a
    new-instance v4, LBa/X;

    .line 135
    .line 136
    const/16 v1, 0x9

    .line 137
    .line 138
    invoke-direct {v4, p0, v1}, LBa/X;-><init>(Ljava/lang/Object;I)V

    .line 139
    .line 140
    .line 141
    invoke-virtual {v6, v4}, Lz0/q;->t(Ljava/lang/Object;)V

    .line 142
    .line 143
    .line 144
    :cond_b
    check-cast v4, Loi/l;

    .line 145
    .line 146
    invoke-virtual {v6, v5}, Lz0/q;->Y(Z)V

    .line 147
    .line 148
    .line 149
    invoke-static {v3, v5, v4}, Lw1/v;->b(LO0/i;ZLoi/l;)LO0/i;

    .line 150
    .line 151
    .line 152
    move-result-object v3

    .line 153
    shl-int/lit8 p4, p4, 0x9

    .line 154
    .line 155
    and-int/lit16 v7, p4, 0x1c00

    .line 156
    .line 157
    const/4 v8, 0x0

    .line 158
    move-wide v4, p1

    .line 159
    move-object v1, v0

    .line 160
    invoke-static/range {v1 .. v8}, Lw0/R1;->c(Lb1/d;Ljava/lang/String;LO0/i;JLz0/n;II)V

    .line 161
    .line 162
    .line 163
    :goto_7
    invoke-virtual {v6}, Lz0/q;->a0()Lz0/S0;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    if-eqz v0, :cond_c

    .line 168
    .line 169
    move-object p1, p0

    .line 170
    new-instance p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/b;

    .line 171
    .line 172
    move-object p4, p3

    .line 173
    move-wide p2, v4

    .line 174
    invoke-direct/range {p0 .. p5}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/b;-><init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$SFDrawable;JLjava/lang/String;I)V

    .line 175
    .line 176
    .line 177
    iput-object p0, v0, Lz0/S0;->d:Loi/p;

    .line 178
    .line 179
    :cond_c
    return-void
.end method

.method public final component1()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$SFDrawable;->sfDrawable:I

    .line 2
    .line 3
    return p0
.end method

.method public final copy(I)Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$SFDrawable;
    .locals 0

    .line 1
    new-instance p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$SFDrawable;

    .line 2
    .line 3
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$SFDrawable;-><init>(I)V

    .line 4
    .line 5
    .line 6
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
    instance-of v1, p1, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$SFDrawable;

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
    check-cast p1, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$SFDrawable;

    .line 12
    .line 13
    iget p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$SFDrawable;->sfDrawable:I

    .line 14
    .line 15
    iget p1, p1, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$SFDrawable;->sfDrawable:I

    .line 16
    .line 17
    if-eq p0, p1, :cond_2

    .line 18
    .line 19
    return v2

    .line 20
    :cond_2
    return v0
.end method

.method public final getSfDrawable()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$SFDrawable;->sfDrawable:I

    .line 2
    .line 3
    return p0
.end method

.method public hashCode()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$SFDrawable;->sfDrawable:I

    .line 2
    .line 3
    invoke-static {p0}, Ljava/lang/Integer;->hashCode(I)I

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
    const-string v1, "SFDrawable(sfDrawable="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage$SFDrawable;->sfDrawable:I

    .line 9
    .line 10
    const/16 v1, 0x29

    .line 11
    .line 12
    invoke-static {v0, p0, v1}, LJ3/x;->d(Ljava/lang/StringBuilder;IC)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method
