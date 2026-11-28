.class public final Lcom/apple/android/music/library3/LibraryComposeContentFragment$k;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/library3/LibraryComposeContentFragment;->x1(Ljava/lang/String;Ljava/util/List;Lmh/w;Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/library3/LibraryComposeContentFragment;

.field public final synthetic b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/library/model/LibrarySections;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library3/LibraryComposeContentFragment;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/library3/LibraryComposeContentFragment;",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/library/model/LibrarySections;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$k;->a:Lcom/apple/android/music/library3/LibraryComposeContentFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$k;->b:Ljava/util/List;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, Lz0/n;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/Number;

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    and-int/lit8 p2, p2, 0x3

    .line 10
    .line 11
    const/4 v0, 0x2

    .line 12
    if-ne p2, v0, :cond_1

    .line 13
    .line 14
    invoke-interface {p1}, Lz0/n;->j()Z

    .line 15
    .line 16
    .line 17
    move-result p2

    .line 18
    if-nez p2, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-interface {p1}, Lz0/n;->I()V

    .line 22
    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_1
    :goto_0
    sget p2, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->U:I

    .line 26
    .line 27
    iget-object p2, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$k;->b:Ljava/util/List;

    .line 28
    .line 29
    const/4 v0, 0x0

    .line 30
    iget-object p0, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$k;->a:Lcom/apple/android/music/library3/LibraryComposeContentFragment;

    .line 31
    .line 32
    invoke-virtual {p0, p2, p1, v0}, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->v1(Ljava/util/List;Lz0/n;I)V

    .line 33
    .line 34
    .line 35
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 36
    .line 37
    return-object p0
.end method
