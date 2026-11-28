.class public final synthetic Lcom/apple/android/music/data/emoji/db/dao/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:J

.field public final synthetic b:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(JLjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, Lcom/apple/android/music/data/emoji/db/dao/c;->a:J

    .line 5
    .line 6
    iput-object p3, p0, Lcom/apple/android/music/data/emoji/db/dao/c;->b:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, Lo5/a;

    .line 2
    .line 3
    iget-wide v0, p0, Lcom/apple/android/music/data/emoji/db/dao/c;->a:J

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/data/emoji/db/dao/c;->b:Ljava/lang/String;

    .line 6
    .line 7
    invoke-static {p0, v0, v1, p1}, Lcom/apple/android/music/data/emoji/db/dao/EmojiRecentlyUsedDao_Impl;->c(Ljava/lang/String;JLo5/a;)I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method
