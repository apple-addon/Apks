.class public final Lga/g;
.super Lga/h;
.source "MusicApp"


# instance fields
.field public final u:Landroid/content/Context;

.field public final v:Lq8/dd;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lq8/dd;)V
    .locals 1

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p2}, Lga/h;-><init>(Landroidx/databinding/ViewDataBinding;)V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lga/g;->u:Landroid/content/Context;

    .line 10
    .line 11
    iput-object p2, p0, Lga/g;->v:Lq8/dd;

    .line 12
    .line 13
    return-void
.end method
