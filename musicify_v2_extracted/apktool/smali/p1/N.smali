.class public final Lp1/N;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/l<",
        "LNj/G;",
        "Lp1/F0;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lp1/P0;

.field public final synthetic b:Lp1/P;


# direct methods
.method public constructor <init>(Lp1/P0;Lp1/P;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lp1/N;->a:Lp1/P0;

    .line 2
    .line 3
    iput-object p2, p0, Lp1/N;->b:Lp1/P;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    check-cast p1, LNj/G;

    .line 2
    .line 3
    new-instance p1, Lp1/F0;

    .line 4
    .line 5
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/fragment/A0;

    .line 6
    .line 7
    iget-object v1, p0, Lp1/N;->b:Lp1/P;

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    invoke-direct {v0, v1, v2}, Lcom/apple/android/music/collection/mediaapi/fragment/A0;-><init>(Ljava/lang/Object;I)V

    .line 11
    .line 12
    .line 13
    iget-object p0, p0, Lp1/N;->a:Lp1/P0;

    .line 14
    .line 15
    invoke-direct {p1, p0, v0}, Lp1/F0;-><init>(Lp1/P0;Lcom/apple/android/music/collection/mediaapi/fragment/A0;)V

    .line 16
    .line 17
    .line 18
    return-object p1
.end method
