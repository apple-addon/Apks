.class public final LS1/n;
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
.field public final synthetic a:LS1/L;

.field public final synthetic b:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:LS1/T;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:LO1/n;


# direct methods
.method public constructor <init>(LS1/L;Loi/a;LS1/T;Ljava/lang/String;LO1/n;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS1/L;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "LS1/T;",
            "Ljava/lang/String;",
            "LO1/n;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LS1/n;->a:LS1/L;

    .line 2
    .line 3
    iput-object p2, p0, LS1/n;->b:Loi/a;

    .line 4
    .line 5
    iput-object p3, p0, LS1/n;->c:LS1/T;

    .line 6
    .line 7
    iput-object p4, p0, LS1/n;->d:Ljava/lang/String;

    .line 8
    .line 9
    iput-object p5, p0, LS1/n;->e:LO1/n;

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    .line 1
    iget-object v0, p0, LS1/n;->b:Loi/a;

    .line 2
    .line 3
    iget-object v1, p0, LS1/n;->c:LS1/T;

    .line 4
    .line 5
    iget-object v2, p0, LS1/n;->a:LS1/L;

    .line 6
    .line 7
    iget-object v3, p0, LS1/n;->d:Ljava/lang/String;

    .line 8
    .line 9
    iget-object p0, p0, LS1/n;->e:LO1/n;

    .line 10
    .line 11
    invoke-virtual {v2, v0, v1, v3, p0}, LS1/L;->l(Loi/a;LS1/T;Ljava/lang/String;LO1/n;)V

    .line 12
    .line 13
    .line 14
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 15
    .line 16
    return-object p0
.end method
