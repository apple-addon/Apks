.class public final LP9/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/viewmodel/f;


# instance fields
.field public final a:Lcom/apple/android/music/viewmodel/e;

.field public final b:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/viewmodel/e;)V
    .locals 1

    const-string v0, "id"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, LP9/a;-><init>(Lcom/apple/android/music/viewmodel/e;Ljava/lang/Object;)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/viewmodel/e;Ljava/lang/Object;)V
    .locals 1

    const-string v0, "id"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, LP9/a;->a:Lcom/apple/android/music/viewmodel/e;

    .line 4
    iput-object p2, p0, LP9/a;->b:Ljava/lang/Object;

    return-void
.end method
