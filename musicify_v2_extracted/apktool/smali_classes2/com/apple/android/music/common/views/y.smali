.class public final Lcom/apple/android/music/common/views/y;
.super Landroidx/databinding/m;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/databinding/m<",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Landroidx/databinding/ViewDataBinding;

.field public final synthetic b:LNj/l;


# direct methods
.method public constructor <init>(Landroidx/databinding/ViewDataBinding;LNj/l;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/views/y;->a:Landroidx/databinding/ViewDataBinding;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/common/views/y;->b:LNj/l;

    .line 4
    .line 5
    invoke-direct {p0}, Landroidx/databinding/m;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Landroidx/databinding/ViewDataBinding;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")V"
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/common/views/y;->a:Landroidx/databinding/ViewDataBinding;

    .line 2
    .line 3
    iget-object p1, p1, Landroidx/databinding/ViewDataBinding;->e:Landroidx/databinding/c;

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1, p0}, Landroidx/databinding/c;->g(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    .line 12
    iget-object p0, p0, Lcom/apple/android/music/common/views/y;->b:LNj/l;

    .line 13
    .line 14
    invoke-virtual {p0, p1}, LNj/l;->resumeWith(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method
