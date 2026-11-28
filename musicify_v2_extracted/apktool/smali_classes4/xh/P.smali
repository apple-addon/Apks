.class public final Lxh/P;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public final a:Lxh/Q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lxh/Q<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final b:Lw0/W4;


# direct methods
.method public constructor <init>(Lxh/Q;Lw0/W4;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lxh/Q<",
            "TT;>;",
            "Lw0/W4;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "sheetState"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "snackbarHostState"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lxh/P;->a:Lxh/Q;

    .line 15
    .line 16
    iput-object p2, p0, Lxh/P;->b:Lw0/W4;

    .line 17
    .line 18
    return-void
.end method
