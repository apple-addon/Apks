.class public final synthetic Lla/W1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/mediaapi/models/internals/Relationship;

.field public final synthetic b:LRb/A;

.field public final synthetic c:Loi/p;

.field public final synthetic d:Loi/p;

.field public final synthetic e:Loi/l;

.field public final synthetic f:Loi/a;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/mediaapi/models/internals/Relationship;LRb/A;Loi/p;Loi/p;Loi/l;Loi/a;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lla/W1;->a:Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 5
    .line 6
    iput-object p2, p0, Lla/W1;->b:LRb/A;

    .line 7
    .line 8
    iput-object p3, p0, Lla/W1;->c:Loi/p;

    .line 9
    .line 10
    iput-object p4, p0, Lla/W1;->d:Loi/p;

    .line 11
    .line 12
    iput-object p5, p0, Lla/W1;->e:Loi/l;

    .line 13
    .line 14
    iput-object p6, p0, Lla/W1;->f:Loi/a;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    move-object v6, p1

    .line 2
    check-cast v6, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Integer;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 11
    .line 12
    .line 13
    move-result v7

    .line 14
    iget-object v4, p0, Lla/W1;->e:Loi/l;

    .line 15
    .line 16
    iget-object v5, p0, Lla/W1;->f:Loi/a;

    .line 17
    .line 18
    iget-object v0, p0, Lla/W1;->a:Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 19
    .line 20
    iget-object v1, p0, Lla/W1;->b:LRb/A;

    .line 21
    .line 22
    iget-object v2, p0, Lla/W1;->c:Loi/p;

    .line 23
    .line 24
    iget-object v3, p0, Lla/W1;->d:Loi/p;

    .line 25
    .line 26
    invoke-static/range {v0 .. v7}, Lla/f2;->d(Lcom/apple/android/music/mediaapi/models/internals/Relationship;LRb/A;Loi/p;Loi/p;Loi/l;Loi/a;Lz0/n;I)V

    .line 27
    .line 28
    .line 29
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 30
    .line 31
    return-object p0
.end method
