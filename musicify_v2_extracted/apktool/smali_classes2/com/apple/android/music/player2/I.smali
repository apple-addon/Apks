.class public final synthetic Lcom/apple/android/music/player2/I;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:J

.field public final synthetic b:Loi/a;

.field public final synthetic c:LO0/i;


# direct methods
.method public synthetic constructor <init>(IJLO0/i;Loi/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p2, p0, Lcom/apple/android/music/player2/I;->a:J

    .line 5
    .line 6
    iput-object p5, p0, Lcom/apple/android/music/player2/I;->b:Loi/a;

    .line 7
    .line 8
    iput-object p4, p0, Lcom/apple/android/music/player2/I;->c:LO0/i;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    move-object v5, p1

    .line 2
    check-cast v5, Lz0/n;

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
    move-result v0

    .line 14
    iget-object v4, p0, Lcom/apple/android/music/player2/I;->b:Loi/a;

    .line 15
    .line 16
    iget-object v3, p0, Lcom/apple/android/music/player2/I;->c:LO0/i;

    .line 17
    .line 18
    iget-wide v1, p0, Lcom/apple/android/music/player2/I;->a:J

    .line 19
    .line 20
    invoke-static/range {v0 .. v5}, Lcom/apple/android/music/player2/J;->a(IJLO0/i;Loi/a;Lz0/n;)V

    .line 21
    .line 22
    .line 23
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 24
    .line 25
    return-object p0
.end method
