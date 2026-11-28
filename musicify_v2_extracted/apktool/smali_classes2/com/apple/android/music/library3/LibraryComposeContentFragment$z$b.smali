.class public final Lcom/apple/android/music/library3/LibraryComposeContentFragment$z$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/library3/LibraryComposeContentFragment$z;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/a<",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Lcom/apple/android/music/library3/LibraryComposeContentFragment;

.field public final synthetic d:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/library3/LibraryComposeContentFragment;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$z$b;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p3, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$z$b;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p4, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$z$b;->c:Lcom/apple/android/music/library3/LibraryComposeContentFragment;

    .line 9
    .line 10
    iput-object p5, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$z$b;->d:Ljava/lang/String;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/Unit;"
        }
    .end annotation

    .line 1
    sget v0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->U:I

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$z$b;->c:Lcom/apple/android/music/library3/LibraryComposeContentFragment;

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/common/BaseActivityFragment;->getLibraryViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    new-instance v2, Lcom/apple/android/music/library3/H;

    .line 10
    .line 11
    new-instance v7, Lcom/apple/android/music/library3/LibraryComposeContentFragment$z$a;

    .line 12
    .line 13
    invoke-direct {v7, v0}, Lcom/apple/android/music/library3/LibraryComposeContentFragment$z$a;-><init>(Lcom/apple/android/music/library3/LibraryComposeContentFragment;)V

    .line 14
    .line 15
    .line 16
    iget-object v3, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$z$b;->a:Ljava/lang/String;

    .line 17
    .line 18
    iget-object v4, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$z$b;->d:Ljava/lang/String;

    .line 19
    .line 20
    const/4 v5, 0x0

    .line 21
    iget-object v6, p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment$z$b;->b:Ljava/lang/String;

    .line 22
    .line 23
    invoke-direct/range {v2 .. v7}, Lcom/apple/android/music/library3/H;-><init>(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Loi/a;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1, v2}, Lcom/apple/android/music/library2/LibraryViewModel;->notifyLibraryLoadingErrorChanged(Lcom/apple/android/music/library3/H;)V

    .line 27
    .line 28
    .line 29
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 30
    .line 31
    return-object p0
.end method
