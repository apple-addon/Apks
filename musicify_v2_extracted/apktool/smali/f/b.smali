.class public final Lf/b;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/l<",
        "Lz0/S;",
        "Lz0/Q;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lf/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lf/a<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:Lh/e;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Li/e;

.field public final synthetic e:Lz0/t0;


# direct methods
.method public constructor <init>(Lf/a;Lh/e;Ljava/lang/String;Li/e;Lz0/t0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lf/b;->a:Lf/a;

    .line 2
    .line 3
    iput-object p2, p0, Lf/b;->b:Lh/e;

    .line 4
    .line 5
    iput-object p3, p0, Lf/b;->c:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, Lf/b;->d:Li/e;

    .line 8
    .line 9
    iput-object p5, p0, Lf/b;->e:Lz0/t0;

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    check-cast p1, Lz0/S;

    .line 2
    .line 3
    new-instance p1, LG8/t;

    .line 4
    .line 5
    iget-object v0, p0, Lf/b;->e:Lz0/t0;

    .line 6
    .line 7
    const/4 v1, 0x7

    .line 8
    invoke-direct {p1, v0, v1}, LG8/t;-><init>(Ljava/lang/Object;I)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lf/b;->d:Li/e;

    .line 12
    .line 13
    iget-object v1, p0, Lf/b;->b:Lh/e;

    .line 14
    .line 15
    iget-object v2, p0, Lf/b;->c:Ljava/lang/String;

    .line 16
    .line 17
    invoke-virtual {v1, v2, v0, p1}, Lh/e;->d(Ljava/lang/String;Li/a;Lh/b;)Lh/h;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    iget-object p0, p0, Lf/b;->a:Lf/a;

    .line 22
    .line 23
    iput-object p1, p0, Lf/a;->a:Lh/h;

    .line 24
    .line 25
    new-instance p1, LW/G;

    .line 26
    .line 27
    const/4 v0, 0x1

    .line 28
    invoke-direct {p1, p0, v0}, LW/G;-><init>(Ljava/lang/Object;I)V

    .line 29
    .line 30
    .line 31
    return-object p1
.end method
