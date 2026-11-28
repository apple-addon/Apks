.class public final Lcom/apple/android/music/library3/s0;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/l<",
        "Lw1/L;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LU1/F;


# direct methods
.method public constructor <init>(LU1/F;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library3/s0;->a:LU1/F;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lw1/L;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/library3/s0;->a:LU1/F;

    .line 4
    .line 5
    invoke-static {p1, p0}, LU1/H;->a(Lw1/L;LU1/u;)V

    .line 6
    .line 7
    .line 8
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    .line 10
    return-object p0
.end method
