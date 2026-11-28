.class public final synthetic Lcom/apple/android/music/r;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/AppleMusicApplication;

.field public final synthetic b:LDh/e;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/AppleMusicApplication;LDh/e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/r;->a:Lcom/apple/android/music/AppleMusicApplication;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/r;->b:LDh/e;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/r;->a:Lcom/apple/android/music/AppleMusicApplication;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/r;->b:LDh/e;

    .line 4
    .line 5
    check-cast p1, Ljava/lang/Throwable;

    .line 6
    .line 7
    sget-object v1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 8
    .line 9
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    iput-boolean v1, v0, Lcom/apple/android/music/AppleMusicApplication;->b:Z

    .line 17
    .line 18
    invoke-interface {p0, p1}, LDh/e;->accept(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, Lcom/apple/android/music/AppleMusicApplication;->d()V

    .line 22
    .line 23
    .line 24
    return-void
.end method
