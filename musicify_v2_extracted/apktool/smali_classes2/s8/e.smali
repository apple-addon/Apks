.class public final synthetic Ls8/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Lcom/apple/android/music/model/BaseContentItem;

.field public final synthetic c:Lcom/apple/android/music/model/BaseContentItem;

.field public final synthetic d:Z


# direct methods
.method public synthetic constructor <init>(ZLcom/apple/android/music/model/BaseContentItem;Lcom/apple/android/music/model/BaseContentItem;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Ls8/e;->a:Z

    .line 5
    .line 6
    iput-object p2, p0, Ls8/e;->b:Lcom/apple/android/music/model/BaseContentItem;

    .line 7
    .line 8
    iput-object p3, p0, Ls8/e;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 9
    .line 10
    iput-boolean p4, p0, Ls8/e;->d:Z

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    .line 2
    .line 3
    iget-boolean v0, p0, Ls8/e;->a:Z

    .line 4
    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    if-nez p1, :cond_0

    .line 14
    .line 15
    iget-object p1, p0, Ls8/e;->b:Lcom/apple/android/music/model/BaseContentItem;

    .line 16
    .line 17
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->isDownloading()Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-nez p1, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    return-void

    .line 25
    :cond_1
    :goto_0
    sget-object p1, Lcom/apple/android/music/download/controller/a;->a:Lcom/apple/android/music/download/controller/a;

    .line 26
    .line 27
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    .line 29
    .line 30
    iget-object p1, p0, Ls8/e;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 31
    .line 32
    iget-boolean p0, p0, Ls8/e;->d:Z

    .line 33
    .line 34
    invoke-static {p1, p0}, Lcom/apple/android/music/download/controller/a;->e(Lcom/apple/android/music/model/BaseContentItem;Z)V

    .line 35
    .line 36
    .line 37
    return-void
.end method
