.class public final synthetic Lcom/apple/android/music/library3/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/library3/LibraryComposeContentFragment;

.field public final synthetic b:Lcom/apple/android/music/library3/G;

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/library3/LibraryComposeContentFragment;Lcom/apple/android/music/library3/G;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library3/d;->a:Lcom/apple/android/music/library3/LibraryComposeContentFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/library3/d;->b:Lcom/apple/android/music/library3/G;

    .line 7
    .line 8
    iput p3, p0, Lcom/apple/android/music/library3/d;->c:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, Lz0/n;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/Integer;

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 6
    .line 7
    .line 8
    sget p2, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->U:I

    .line 9
    .line 10
    iget p2, p0, Lcom/apple/android/music/library3/d;->c:I

    .line 11
    .line 12
    or-int/lit8 p2, p2, 0x1

    .line 13
    .line 14
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 15
    .line 16
    .line 17
    move-result p2

    .line 18
    iget-object v0, p0, Lcom/apple/android/music/library3/d;->a:Lcom/apple/android/music/library3/LibraryComposeContentFragment;

    .line 19
    .line 20
    iget-object p0, p0, Lcom/apple/android/music/library3/d;->b:Lcom/apple/android/music/library3/G;

    .line 21
    .line 22
    invoke-virtual {v0, p0, p1, p2}, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->y1(Lcom/apple/android/music/library3/G;Lz0/n;I)V

    .line 23
    .line 24
    .line 25
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 26
    .line 27
    return-object p0
.end method
