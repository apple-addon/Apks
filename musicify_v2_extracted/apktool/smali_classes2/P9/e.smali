.class public final LP9/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/viewmodel/f;


# instance fields
.field public final a:Lcom/apple/android/music/viewmodel/g;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/viewmodel/g;)V
    .locals 1

    .line 1
    const-string v0, "id"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, LP9/e;-><init>(Lcom/apple/android/music/viewmodel/g;I)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/viewmodel/g;I)V
    .locals 0

    .line 2
    const-string p2, "id"

    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, LP9/e;->a:Lcom/apple/android/music/viewmodel/g;

    return-void
.end method
