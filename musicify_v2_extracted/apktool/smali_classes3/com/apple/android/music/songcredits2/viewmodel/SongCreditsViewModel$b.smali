.class public final Lcom/apple/android/music/songcredits2/viewmodel/SongCreditsViewModel$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/e0$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/songcredits2/viewmodel/SongCreditsViewModel;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field public final a:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/songcredits2/viewmodel/SongCreditsViewModel$b;->a:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Class;)Landroidx/lifecycle/b0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Landroidx/lifecycle/b0;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;)TT;"
        }
    .end annotation

    .line 1
    new-instance p1, Lcom/apple/android/music/songcredits2/viewmodel/SongCreditsViewModel;

    .line 2
    .line 3
    const/4 v0, 0x2

    .line 4
    iget-object p0, p0, Lcom/apple/android/music/songcredits2/viewmodel/SongCreditsViewModel$b;->a:Ljava/lang/String;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-direct {p1, p0, v1, v0, v1}, Lcom/apple/android/music/songcredits2/viewmodel/SongCreditsViewModel;-><init>(Ljava/lang/String;Lgb/b;ILkotlin/jvm/internal/g;)V

    .line 8
    .line 9
    .line 10
    return-object p1
.end method
