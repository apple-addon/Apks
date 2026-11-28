.class public final Lcom/apple/android/music/common/views/x;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/l<",
        "Ljava/lang/Throwable;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Landroidx/databinding/ViewDataBinding;

.field public final synthetic b:Lcom/apple/android/music/common/views/y;


# direct methods
.method public constructor <init>(Landroidx/databinding/ViewDataBinding;Lcom/apple/android/music/common/views/y;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/views/x;->a:Landroidx/databinding/ViewDataBinding;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/common/views/x;->b:Lcom/apple/android/music/common/views/y;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    .line 2
    .line 3
    iget-object p1, p0, Lcom/apple/android/music/common/views/x;->b:Lcom/apple/android/music/common/views/y;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/common/views/x;->a:Landroidx/databinding/ViewDataBinding;

    .line 6
    .line 7
    iget-object p0, p0, Landroidx/databinding/ViewDataBinding;->e:Landroidx/databinding/c;

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Landroidx/databinding/c;->g(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 15
    .line 16
    return-object p0
.end method
