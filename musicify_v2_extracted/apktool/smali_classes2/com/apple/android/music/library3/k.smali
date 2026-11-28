.class public final synthetic Lcom/apple/android/music/library3/k;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/library3/LibraryComposeContentFragment;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Ljava/util/List;

.field public final synthetic d:Lmh/w;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/library3/LibraryComposeContentFragment;Ljava/lang/String;Ljava/util/List;Lmh/w;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library3/k;->a:Lcom/apple/android/music/library3/LibraryComposeContentFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/library3/k;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/library3/k;->c:Ljava/util/List;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/library3/k;->d:Lmh/w;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    move-object v4, p1

    .line 2
    check-cast v4, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Integer;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    sget p1, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->U:I

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 13
    .line 14
    .line 15
    move-result v5

    .line 16
    iget-object v1, p0, Lcom/apple/android/music/library3/k;->b:Ljava/lang/String;

    .line 17
    .line 18
    iget-object v3, p0, Lcom/apple/android/music/library3/k;->d:Lmh/w;

    .line 19
    .line 20
    iget-object v0, p0, Lcom/apple/android/music/library3/k;->a:Lcom/apple/android/music/library3/LibraryComposeContentFragment;

    .line 21
    .line 22
    iget-object v2, p0, Lcom/apple/android/music/library3/k;->c:Ljava/util/List;

    .line 23
    .line 24
    invoke-virtual/range {v0 .. v5}, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->x1(Ljava/lang/String;Ljava/util/List;Lmh/w;Lz0/n;I)V

    .line 25
    .line 26
    .line 27
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 28
    .line 29
    return-object p0
.end method
