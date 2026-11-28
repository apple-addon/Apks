.class public final synthetic Lj8/f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Loi/q;

.field public final synthetic c:I

.field public final synthetic d:Ljava/util/List;

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Ljava/lang/Integer;

.field public final synthetic g:LW8/d;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Loi/q;ILjava/util/List;Ljava/lang/String;Ljava/lang/Integer;LW8/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lj8/f;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lj8/f;->b:Loi/q;

    .line 7
    .line 8
    iput p3, p0, Lj8/f;->c:I

    .line 9
    .line 10
    iput-object p4, p0, Lj8/f;->d:Ljava/util/List;

    .line 11
    .line 12
    iput-object p5, p0, Lj8/f;->e:Ljava/lang/String;

    .line 13
    .line 14
    iput-object p6, p0, Lj8/f;->f:Ljava/lang/Integer;

    .line 15
    .line 16
    iput-object p7, p0, Lj8/f;->g:LW8/d;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, Lj8/f;->a:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    .line 5
    iget v0, p0, Lj8/f;->c:I

    .line 6
    .line 7
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const-string v1, "favorite-artists-concerts"

    .line 12
    .line 13
    iget-object v2, p0, Lj8/f;->e:Ljava/lang/String;

    .line 14
    .line 15
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-nez v1, :cond_0

    .line 20
    .line 21
    const-string v1, "popular-concerts"

    .line 22
    .line 23
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_2

    .line 28
    .line 29
    :cond_0
    iget-object v1, p0, Lj8/f;->f:Ljava/lang/Integer;

    .line 30
    .line 31
    if-nez v1, :cond_1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-nez v1, :cond_2

    .line 39
    .line 40
    sget-object v1, LW8/d;->Swiping:LW8/d;

    .line 41
    .line 42
    iget-object v2, p0, Lj8/f;->g:LW8/d;

    .line 43
    .line 44
    if-ne v2, v1, :cond_2

    .line 45
    .line 46
    sget-object v1, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->posterItem:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_2
    :goto_0
    sget-object v1, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->shelfItem:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 50
    .line 51
    :goto_1
    iget-object v2, p0, Lj8/f;->b:Loi/q;

    .line 52
    .line 53
    iget-object p0, p0, Lj8/f;->d:Ljava/util/List;

    .line 54
    .line 55
    invoke-interface {v2, v0, p0, v1}, Loi/q;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    :cond_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 59
    .line 60
    return-object p0
.end method
