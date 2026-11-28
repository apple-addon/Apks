.class public final synthetic Lׅ/yk0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/widget/CompoundButton$OnCheckedChangeListener;


# instance fields
.field public final synthetic A:Lcom/maxmpz/audioplayer/dialogs/ListOptsActivity;

.field public final synthetic B:I

.field public final synthetic X:Landroid/net/Uri;

.field public final synthetic x:J


# direct methods
.method public synthetic constructor <init>(Lcom/maxmpz/audioplayer/dialogs/ListOptsActivity;Landroid/net/Uri;JI)V
    .locals 0

    .line 1
    iput p5, p0, Lׅ/yk0;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/yk0;->A:Lcom/maxmpz/audioplayer/dialogs/ListOptsActivity;

    .line 4
    .line 5
    iput-object p2, p0, Lׅ/yk0;->X:Landroid/net/Uri;

    .line 6
    .line 7
    iput-wide p3, p0, Lׅ/yk0;->x:J

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final onCheckedChanged(Landroid/widget/CompoundButton;Z)V
    .locals 10

    .line 1
    iget v0, p0, Lׅ/yk0;->B:I

    .line 2
    .line 3
    const v1, 0x7f0d0360

    .line 4
    .line 5
    .line 6
    const v2, 0x7f0d0037

    .line 7
    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    const/4 v4, 0x1

    .line 11
    iget-wide v5, p0, Lׅ/yk0;->x:J

    .line 12
    .line 13
    iget-object v7, p0, Lׅ/yk0;->X:Landroid/net/Uri;

    .line 14
    .line 15
    iget-object v8, p0, Lׅ/yk0;->A:Lcom/maxmpz/audioplayer/dialogs/ListOptsActivity;

    .line 16
    .line 17
    const/4 v9, 0x0

    .line 18
    packed-switch v0, :pswitch_data_0

    .line 19
    .line 20
    .line 21
    sget v0, Lcom/maxmpz/audioplayer/dialogs/ListOptsActivity;->h:I

    .line 22
    .line 23
    invoke-virtual {p1}, Landroid/view/View;->isPressed()Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-eqz p1, :cond_0

    .line 28
    .line 29
    new-instance p1, Landroid/content/ContentValues;

    .line 30
    .line 31
    invoke-direct {p1}, Landroid/content/ContentValues;-><init>()V

    .line 32
    .line 33
    .line 34
    const-string v0, "keep_track_pos"

    .line 35
    .line 36
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    invoke-virtual {p1, v0, p2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 41
    .line 42
    .line 43
    new-instance p2, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 44
    .line 45
    new-array v0, v4, [J

    .line 46
    .line 47
    aput-wide v5, v0, v9

    .line 48
    .line 49
    invoke-direct {p2, v7, v0, p1, v3}, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;-><init>(Landroid/net/Uri;[JLandroid/content/ContentValues;Landroid/os/Bundle;)V

    .line 50
    .line 51
    .line 52
    invoke-static {v8, v2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    invoke-interface {p1, v1, v9, v9, p2}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    :cond_0
    return-void

    .line 60
    :pswitch_0
    sget v0, Lcom/maxmpz/audioplayer/dialogs/ListOptsActivity;->h:I

    .line 61
    .line 62
    invoke-virtual {p1}, Landroid/view/View;->isPressed()Z

    .line 63
    .line 64
    .line 65
    move-result p1

    .line 66
    if-eqz p1, :cond_1

    .line 67
    .line 68
    new-instance p1, Landroid/content/ContentValues;

    .line 69
    .line 70
    invoke-direct {p1}, Landroid/content/ContentValues;-><init>()V

    .line 71
    .line 72
    .line 73
    const-string v0, "keep_list_pos"

    .line 74
    .line 75
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 76
    .line 77
    .line 78
    move-result-object p2

    .line 79
    invoke-virtual {p1, v0, p2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 80
    .line 81
    .line 82
    new-instance p2, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;

    .line 83
    .line 84
    new-array v0, v4, [J

    .line 85
    .line 86
    aput-wide v5, v0, v9

    .line 87
    .line 88
    invoke-direct {p2, v7, v0, p1, v3}, Lcom/maxmpz/audioplayer/rest/library/UriAndIds;-><init>(Landroid/net/Uri;[JLandroid/content/ContentValues;Landroid/os/Bundle;)V

    .line 89
    .line 90
    .line 91
    invoke-static {v8, v2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    invoke-interface {p1, v1, v9, v9, p2}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    :cond_1
    return-void

    .line 99
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
