.class public final LT4/x0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<Key:",
        "Ljava/lang/Object;",
        "Value:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Loi/a<",
        "Landroidx/paging/b0<",
        "TKey;TValue;>;>;"
    }
.end annotation


# instance fields
.field public final a:LNj/C;

.field public final b:Landroidx/paging/i;


# direct methods
.method public constructor <init>(LNj/C;Landroidx/paging/i;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LT4/x0;->a:LNj/C;

    .line 5
    .line 6
    iput-object p2, p0, LT4/x0;->b:Landroidx/paging/i;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, LT4/x0;->b:Landroidx/paging/i;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/paging/i;->invoke()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Landroidx/paging/b0;

    .line 8
    .line 9
    return-object p0
.end method
