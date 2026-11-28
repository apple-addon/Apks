.class public final synthetic Lla/o1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Loi/q;

.field public final synthetic c:I

.field public final synthetic d:Ljava/util/List;

.field public final synthetic e:Lla/t1;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Loi/q;ILjava/util/List;Lla/t1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lla/o1;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lla/o1;->b:Loi/q;

    .line 7
    .line 8
    iput p3, p0, Lla/o1;->c:I

    .line 9
    .line 10
    iput-object p4, p0, Lla/o1;->d:Ljava/util/List;

    .line 11
    .line 12
    iput-object p5, p0, Lla/o1;->e:Lla/t1;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, Lla/o1;->a:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget v0, p0, Lla/o1;->c:I

    .line 6
    .line 7
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, Lla/o1;->e:Lla/t1;

    .line 12
    .line 13
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    sget-object v1, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->shelfItem:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 17
    .line 18
    iget-object v2, p0, Lla/o1;->b:Loi/q;

    .line 19
    .line 20
    iget-object p0, p0, Lla/o1;->d:Ljava/util/List;

    .line 21
    .line 22
    invoke-interface {v2, v0, p0, v1}, Loi/q;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 26
    .line 27
    return-object p0
.end method
