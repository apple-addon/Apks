.class public final Lcom/apple/android/music/library3/t;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/a<",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/library3/LibraryComposeContentFragment;

.field public final synthetic b:Z

.field public final synthetic c:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library3/LibraryComposeContentFragment;Lz0/t0;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library3/t;->a:Lcom/apple/android/music/library3/LibraryComposeContentFragment;

    .line 5
    .line 6
    iput-boolean p3, p0, Lcom/apple/android/music/library3/t;->b:Z

    .line 7
    .line 8
    iput-object p2, p0, Lcom/apple/android/music/library3/t;->c:Lz0/t0;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    sget v0, Lcom/apple/android/music/library3/librarypin/l;->a:F

    .line 2
    .line 3
    const-string v0, "library / pins"

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/music/library3/t;->a:Lcom/apple/android/music/library3/LibraryComposeContentFragment;

    .line 6
    .line 7
    invoke-virtual {v1, v0}, Lcom/apple/android/music/common/BaseActivityFragment;->setPlayActivityFeatureName(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    sget v0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->U:I

    .line 11
    .line 12
    iget-boolean v0, p0, Lcom/apple/android/music/library3/t;->b:Z

    .line 13
    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    iget-object p0, p0, Lcom/apple/android/music/library3/t;->c:Lz0/t0;

    .line 17
    .line 18
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 19
    .line 20
    invoke-interface {p0, v0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 24
    .line 25
    return-object p0
.end method
