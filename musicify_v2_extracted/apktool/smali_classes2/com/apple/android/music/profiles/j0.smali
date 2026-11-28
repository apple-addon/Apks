.class public final synthetic Lcom/apple/android/music/profiles/j0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Loi/q;

.field public final synthetic b:I

.field public final synthetic c:Ljava/util/List;

.field public final synthetic d:Lcom/apple/android/music/profiles/n0;


# direct methods
.method public synthetic constructor <init>(Loi/q;ILjava/util/List;Lcom/apple/android/music/profiles/n0;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/profiles/j0;->a:Loi/q;

    .line 5
    .line 6
    iput p2, p0, Lcom/apple/android/music/profiles/j0;->b:I

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/profiles/j0;->c:Ljava/util/List;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/profiles/j0;->d:Lcom/apple/android/music/profiles/n0;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .line 1
    iget v0, p0, Lcom/apple/android/music/profiles/j0;->b:I

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/apple/android/music/profiles/j0;->d:Lcom/apple/android/music/profiles/n0;

    .line 8
    .line 9
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    sget-object v1, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->shelfItem:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 13
    .line 14
    iget-object v2, p0, Lcom/apple/android/music/profiles/j0;->a:Loi/q;

    .line 15
    .line 16
    iget-object p0, p0, Lcom/apple/android/music/profiles/j0;->c:Ljava/util/List;

    .line 17
    .line 18
    invoke-interface {v2, v0, p0, v1}, Loi/q;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 22
    .line 23
    return-object p0
.end method
