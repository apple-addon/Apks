.class public final synthetic Lcom/apple/android/music/library3/M;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic b:I

.field public final synthetic c:Lcom/apple/android/music/library2/LibraryViewModel;

.field public final synthetic d:Lcom/apple/android/music/library3/i;

.field public final synthetic e:LSb/o;

.field public final synthetic f:I


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;ILcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/library3/i;LSb/o;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library3/M;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 5
    .line 6
    iput p2, p0, Lcom/apple/android/music/library3/M;->b:I

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/library3/M;->c:Lcom/apple/android/music/library2/LibraryViewModel;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/library3/M;->d:Lcom/apple/android/music/library3/i;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/library3/M;->e:LSb/o;

    .line 13
    .line 14
    iput p6, p0, Lcom/apple/android/music/library3/M;->f:I

    .line 15
    .line 16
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
    iget p1, p0, Lcom/apple/android/music/library3/M;->f:I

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
    iget-object v2, p0, Lcom/apple/android/music/library3/M;->c:Lcom/apple/android/music/library2/LibraryViewModel;

    .line 18
    .line 19
    iget-object v3, p0, Lcom/apple/android/music/library3/M;->d:Lcom/apple/android/music/library3/i;

    .line 20
    .line 21
    iget-object v4, p0, Lcom/apple/android/music/library3/M;->e:LSb/o;

    .line 22
    .line 23
    iget-object v0, p0, Lcom/apple/android/music/library3/M;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 24
    .line 25
    iget v1, p0, Lcom/apple/android/music/library3/M;->b:I

    .line 26
    .line 27
    invoke-static/range {v0 .. v6}, Lcom/apple/android/music/library3/v0;->k(Lcom/apple/android/music/mediaapi/models/MediaEntity;ILcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/library3/i;LSb/o;Lz0/n;I)V

    .line 28
    .line 29
    .line 30
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 31
    .line 32
    return-object p0
.end method
