.class public final synthetic Lla/X;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Lla/d;

.field public final synthetic b:I

.field public final synthetic c:Lcom/apple/android/music/mediaapi/models/internals/Relationship;


# direct methods
.method public synthetic constructor <init>(Lla/d;ILcom/apple/android/music/mediaapi/models/internals/Relationship;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lla/X;->a:Lla/d;

    .line 5
    .line 6
    iput p2, p0, Lla/X;->b:I

    .line 7
    .line 8
    iput-object p3, p0, Lla/X;->c:Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    check-cast p1, Ljava/lang/Integer;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    check-cast p2, Ljava/util/List;

    .line 8
    .line 9
    const-string v1, "list"

    .line 10
    .line 11
    invoke-static {p2, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    iget-object v1, p0, Lla/X;->a:Lla/d;

    .line 15
    .line 16
    iget-object v1, v1, Lla/d;->i:Lla/c0;

    .line 17
    .line 18
    iget v2, p0, Lla/X;->b:I

    .line 19
    .line 20
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    iget-object p0, p0, Lla/X;->c:Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 29
    .line 30
    invoke-virtual {v1, v2, p0, p2, p1}, Lla/c0;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 34
    .line 35
    return-object p0
.end method
