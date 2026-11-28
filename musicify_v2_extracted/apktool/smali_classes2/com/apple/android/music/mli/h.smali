.class public final synthetic Lcom/apple/android/music/mli/h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/mli/MLIViewModel;

.field public final synthetic b:Z

.field public final synthetic c:Lcom/apple/android/music/mli/MLIViewModel$a;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/mli/MLIViewModel;ZLcom/apple/android/music/mli/MLIViewModel$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/mli/h;->a:Lcom/apple/android/music/mli/MLIViewModel;

    .line 5
    .line 6
    iput-boolean p2, p0, Lcom/apple/android/music/mli/h;->b:Z

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/mli/h;->c:Lcom/apple/android/music/mli/MLIViewModel$a;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/mli/h;->c:Lcom/apple/android/music/mli/MLIViewModel$a;

    .line 2
    .line 3
    check-cast p1, Ljava/lang/Throwable;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/music/mli/h;->a:Lcom/apple/android/music/mli/MLIViewModel;

    .line 6
    .line 7
    iget-boolean p0, p0, Lcom/apple/android/music/mli/h;->b:Z

    .line 8
    .line 9
    invoke-static {v1, p0, v0, p1}, Lcom/apple/android/music/mli/MLIViewModel;->d(Lcom/apple/android/music/mli/MLIViewModel;ZLcom/apple/android/music/mli/MLIViewModel$a;Ljava/lang/Throwable;)Lkotlin/Unit;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method
