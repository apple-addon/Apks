.class public final Lf/d$b;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lf/d;->a(ZLoi/a;Lz0/n;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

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
.field public final synthetic a:Le/y;

.field public final synthetic b:Landroidx/lifecycle/C;

.field public final synthetic c:Lf/d$d;


# direct methods
.method public constructor <init>(Le/y;Landroidx/lifecycle/C;Lf/d$d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lf/d$b;->a:Le/y;

    .line 2
    .line 3
    iput-object p2, p0, Lf/d$b;->b:Landroidx/lifecycle/C;

    .line 4
    .line 5
    iput-object p3, p0, Lf/d$b;->c:Lf/d$d;

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, Lz0/S;

    .line 2
    .line 3
    iget-object p1, p0, Lf/d$b;->a:Le/y;

    .line 4
    .line 5
    iget-object v0, p0, Lf/d$b;->b:Landroidx/lifecycle/C;

    .line 6
    .line 7
    iget-object p0, p0, Lf/d$b;->c:Lf/d$d;

    .line 8
    .line 9
    invoke-virtual {p1, v0, p0}, Le/y;->a(Landroidx/lifecycle/C;Le/t;)V

    .line 10
    .line 11
    .line 12
    new-instance p1, Lf/e;

    .line 13
    .line 14
    invoke-direct {p1, p0}, Lf/e;-><init>(Lf/d$d;)V

    .line 15
    .line 16
    .line 17
    return-object p1
.end method
