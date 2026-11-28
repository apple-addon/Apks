.class public final Lcom/apple/android/music/common/views/w;
.super Landroidx/databinding/h$a;
.source "MusicApp"


# instance fields
.field public final synthetic a:Landroidx/databinding/h;

.field public final synthetic b:LNj/l;


# direct methods
.method public constructor <init>(Landroidx/databinding/h;LNj/l;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/views/w;->a:Landroidx/databinding/h;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/common/views/w;->b:LNj/l;

    .line 4
    .line 5
    invoke-direct {p0}, Landroidx/databinding/h$a;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(ILandroidx/databinding/h;)V
    .locals 0

    .line 1
    const/16 p2, 0x16b

    .line 2
    .line 3
    if-ne p1, p2, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Lcom/apple/android/music/common/views/w;->a:Landroidx/databinding/h;

    .line 6
    .line 7
    invoke-interface {p1, p0}, Landroidx/databinding/h;->removeOnPropertyChangedCallback(Landroidx/databinding/h$a;)V

    .line 8
    .line 9
    .line 10
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    .line 12
    iget-object p0, p0, Lcom/apple/android/music/common/views/w;->b:LNj/l;

    .line 13
    .line 14
    invoke-virtual {p0, p1}, LNj/l;->resumeWith(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method
