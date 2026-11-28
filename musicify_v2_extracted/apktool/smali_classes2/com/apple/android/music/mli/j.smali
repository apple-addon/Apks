.class public final synthetic Lcom/apple/android/music/mli/j;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;

.field public final synthetic b:Lcom/apple/android/music/mli/MLIViewModel$a;

.field public final synthetic c:Lcom/apple/android/music/mli/MLIViewModel;

.field public final synthetic d:Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;Lcom/apple/android/music/mli/MLIViewModel$a;Lcom/apple/android/music/mli/MLIViewModel;Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/mli/j;->a:Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/mli/j;->b:Lcom/apple/android/music/mli/MLIViewModel$a;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/mli/j;->c:Lcom/apple/android/music/mli/MLIViewModel;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/mli/j;->d:Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/mli/j;->c:Lcom/apple/android/music/mli/MLIViewModel;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/mli/j;->d:Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/mli/j;->a:Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/mli/j;->b:Lcom/apple/android/music/mli/MLIViewModel$a;

    .line 8
    .line 9
    invoke-static {v2, p0, v0, v1}, Lcom/apple/android/music/mli/MLIViewModel;->g(Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;Lcom/apple/android/music/mli/MLIViewModel$a;Lcom/apple/android/music/mli/MLIViewModel;Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;)Lkotlin/Unit;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method
