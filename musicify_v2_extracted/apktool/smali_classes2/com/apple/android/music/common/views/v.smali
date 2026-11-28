.class public final Lcom/apple/android/music/common/views/v;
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
.field public final synthetic a:Landroidx/databinding/h;

.field public final synthetic b:Lcom/apple/android/music/common/views/w;


# direct methods
.method public constructor <init>(Landroidx/databinding/h;Lcom/apple/android/music/common/views/w;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/views/v;->a:Landroidx/databinding/h;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/common/views/v;->b:Lcom/apple/android/music/common/views/w;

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
    iget-object p1, p0, Lcom/apple/android/music/common/views/v;->a:Landroidx/databinding/h;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/common/views/v;->b:Lcom/apple/android/music/common/views/w;

    .line 6
    .line 7
    invoke-interface {p1, p0}, Landroidx/databinding/h;->removeOnPropertyChangedCallback(Landroidx/databinding/h$a;)V

    .line 8
    .line 9
    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    .line 12
    return-object p0
.end method
