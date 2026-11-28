.class public final synthetic Lcom/apple/android/music/common/fragment/f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/fragment/MusicContentFragment;

.field public final synthetic b:Lcom/apple/android/music/common/y;

.field public final synthetic c:J

.field public final synthetic d:Loi/l;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/common/fragment/MusicContentFragment;Lcom/apple/android/music/common/y;JLoi/l;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/fragment/f;->a:Lcom/apple/android/music/common/fragment/MusicContentFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/common/fragment/f;->b:Lcom/apple/android/music/common/y;

    .line 7
    .line 8
    iput-wide p3, p0, Lcom/apple/android/music/common/fragment/f;->c:J

    .line 9
    .line 10
    iput-object p5, p0, Lcom/apple/android/music/common/fragment/f;->d:Loi/l;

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
    move-result v6

    .line 14
    iget-wide v2, p0, Lcom/apple/android/music/common/fragment/f;->c:J

    .line 15
    .line 16
    iget-object v4, p0, Lcom/apple/android/music/common/fragment/f;->d:Loi/l;

    .line 17
    .line 18
    iget-object v0, p0, Lcom/apple/android/music/common/fragment/f;->a:Lcom/apple/android/music/common/fragment/MusicContentFragment;

    .line 19
    .line 20
    iget-object v1, p0, Lcom/apple/android/music/common/fragment/f;->b:Lcom/apple/android/music/common/y;

    .line 21
    .line 22
    invoke-virtual/range {v0 .. v6}, Lcom/apple/android/music/common/fragment/MusicContentFragment;->g1(Lcom/apple/android/music/common/y;JLoi/l;Lz0/n;I)V

    .line 23
    .line 24
    .line 25
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 26
    .line 27
    return-object p0
.end method
