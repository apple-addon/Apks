.class public final synthetic Lcom/apple/android/music/player2/m0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:J

.field public final synthetic c:J

.field public final synthetic d:I


# direct methods
.method public synthetic constructor <init>(ZJJI)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lcom/apple/android/music/player2/m0;->a:Z

    .line 5
    .line 6
    iput-wide p2, p0, Lcom/apple/android/music/player2/m0;->b:J

    .line 7
    .line 8
    iput-wide p4, p0, Lcom/apple/android/music/player2/m0;->c:J

    .line 9
    .line 10
    iput p6, p0, Lcom/apple/android/music/player2/m0;->d:I

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    move-object v5, p1

    .line 2
    check-cast v5, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Integer;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 7
    .line 8
    .line 9
    iget p1, p0, Lcom/apple/android/music/player2/m0;->d:I

    .line 10
    .line 11
    or-int/lit8 p1, p1, 0x1

    .line 12
    .line 13
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 14
    .line 15
    .line 16
    move-result v6

    .line 17
    iget-boolean v0, p0, Lcom/apple/android/music/player2/m0;->a:Z

    .line 18
    .line 19
    iget-wide v1, p0, Lcom/apple/android/music/player2/m0;->b:J

    .line 20
    .line 21
    iget-wide v3, p0, Lcom/apple/android/music/player2/m0;->c:J

    .line 22
    .line 23
    invoke-static/range {v0 .. v6}, Lcom/apple/android/music/player2/n0;->a(ZJJLz0/n;I)V

    .line 24
    .line 25
    .line 26
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 27
    .line 28
    return-object p0
.end method
