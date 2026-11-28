.class public final Lf/d$a;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/a;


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
        "Loi/a<",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lf/d$d;

.field public final synthetic b:Z


# direct methods
.method public constructor <init>(Lf/d$d;Z)V
    .locals 0

    .line 1
    iput-object p1, p0, Lf/d$a;->a:Lf/d$d;

    .line 2
    .line 3
    iput-boolean p2, p0, Lf/d$a;->b:Z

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
    iget-object v0, p0, Lf/d$a;->a:Lf/d$d;

    .line 2
    .line 3
    iget-boolean p0, p0, Lf/d$a;->b:Z

    .line 4
    .line 5
    invoke-virtual {v0, p0}, Le/t;->f(Z)V

    .line 6
    .line 7
    .line 8
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    .line 10
    return-object p0
.end method
