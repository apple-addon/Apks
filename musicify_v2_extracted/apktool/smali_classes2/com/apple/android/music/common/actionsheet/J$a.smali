.class public final Lcom/apple/android/music/common/actionsheet/J$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/common/actionsheet/J;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public a:J

.field public b:Ljava/lang/String;

.field public c:Z

.field public d:Z

.field public e:I

.field public f:Ljava/lang/String;

.field public g:Ljava/lang/String;

.field public h:Ljava/io/Serializable;

.field public i:Z


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-wide/16 v0, -0x1

    .line 5
    .line 6
    iput-wide v0, p0, Lcom/apple/android/music/common/actionsheet/J$a;->a:J

    .line 7
    .line 8
    const/4 v0, -0x1

    .line 9
    iput v0, p0, Lcom/apple/android/music/common/actionsheet/J$a;->e:I

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a()Lcom/apple/android/music/common/actionsheet/J;
    .locals 11

    .line 1
    new-instance v0, Lcom/apple/android/music/common/actionsheet/J;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/common/actionsheet/J$a;->b:Ljava/lang/String;

    .line 4
    .line 5
    iget-wide v2, p0, Lcom/apple/android/music/common/actionsheet/J$a;->a:J

    .line 6
    .line 7
    iget-boolean v4, p0, Lcom/apple/android/music/common/actionsheet/J$a;->c:Z

    .line 8
    .line 9
    iget-boolean v5, p0, Lcom/apple/android/music/common/actionsheet/J$a;->d:Z

    .line 10
    .line 11
    iget v6, p0, Lcom/apple/android/music/common/actionsheet/J$a;->e:I

    .line 12
    .line 13
    iget-object v7, p0, Lcom/apple/android/music/common/actionsheet/J$a;->f:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v8, p0, Lcom/apple/android/music/common/actionsheet/J$a;->g:Ljava/lang/String;

    .line 16
    .line 17
    iget-object v9, p0, Lcom/apple/android/music/common/actionsheet/J$a;->h:Ljava/io/Serializable;

    .line 18
    .line 19
    iget-boolean v10, p0, Lcom/apple/android/music/common/actionsheet/J$a;->i:Z

    .line 20
    .line 21
    invoke-direct/range {v0 .. v10}, Lcom/apple/android/music/common/actionsheet/J;-><init>(Ljava/lang/String;JZZILjava/lang/String;Ljava/lang/String;Ljava/io/Serializable;Z)V

    .line 22
    .line 23
    .line 24
    return-object v0
.end method
