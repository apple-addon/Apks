.class public final Lp1/i1$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lp1/i1;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lp1/i1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field public final a:Landroidx/lifecycle/u;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player2/FullScreenVideoActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iget-object p1, p1, Lk2/f;->a:Landroidx/lifecycle/D;

    .line 5
    .line 6
    iput-object p1, p0, Lp1/i1$b;->a:Landroidx/lifecycle/u;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Lp1/a;)Loi/a;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lp1/a;",
            ")",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lp1/i1$b;->a:Landroidx/lifecycle/u;

    .line 2
    .line 3
    invoke-static {p1, p0}, Lp1/o1;->a(Lp1/a;Landroidx/lifecycle/u;)Lp1/n1;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
