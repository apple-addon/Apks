.class public final Lxh/t;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/a<",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lxh/P;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lxh/P<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:I


# direct methods
.method public constructor <init>(Lxh/P;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lxh/P<",
            "Ljava/lang/Object;",
            ">;I)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lxh/t;->a:Lxh/P;

    .line 2
    .line 3
    iput p2, p0, Lxh/t;->b:I

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lxh/t;->a:Lxh/P;

    .line 2
    .line 3
    iget-object v0, v0, Lxh/P;->a:Lxh/Q;

    .line 4
    .line 5
    iget-object v0, v0, Lxh/Q;->e:Lz0/A0;

    .line 6
    .line 7
    iget p0, p0, Lxh/t;->b:I

    .line 8
    .line 9
    invoke-virtual {v0, p0}, Lz0/q1;->f(I)V

    .line 10
    .line 11
    .line 12
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 13
    .line 14
    return-object p0
.end method
