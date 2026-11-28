.class public final Landroidx/paging/A$a;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/paging/A;->d(Landroidx/paging/y;Landroidx/paging/y;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/l<",
        "LT4/n;",
        "LT4/n;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Landroidx/paging/A;

.field public final synthetic b:Landroidx/paging/y;

.field public final synthetic c:Landroidx/paging/y;


# direct methods
.method public constructor <init>(Landroidx/paging/A;Landroidx/paging/y;Landroidx/paging/y;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/paging/A$a;->a:Landroidx/paging/A;

    .line 2
    .line 3
    iput-object p2, p0, Landroidx/paging/A$a;->b:Landroidx/paging/y;

    .line 4
    .line 5
    iput-object p3, p0, Landroidx/paging/A$a;->c:Landroidx/paging/y;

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
    .locals 2

    .line 1
    check-cast p1, LT4/n;

    .line 2
    .line 3
    iget-object v0, p0, Landroidx/paging/A$a;->c:Landroidx/paging/y;

    .line 4
    .line 5
    iget-object v1, p0, Landroidx/paging/A$a;->a:Landroidx/paging/A;

    .line 6
    .line 7
    iget-object p0, p0, Landroidx/paging/A$a;->b:Landroidx/paging/y;

    .line 8
    .line 9
    invoke-static {v1, p1, p0, v0}, Landroidx/paging/A;->a(Landroidx/paging/A;LT4/n;Landroidx/paging/y;Landroidx/paging/y;)LT4/n;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method
