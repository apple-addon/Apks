.class public final Lx2/j$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lx2/j;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field public final a:Landroidx/lifecycle/u;

.field public b:Lx2/i;


# direct methods
.method public constructor <init>(Landroidx/lifecycle/u;Lx2/i;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lx2/j$a;->a:Landroidx/lifecycle/u;

    .line 5
    .line 6
    iput-object p2, p0, Lx2/j$a;->b:Lx2/i;

    .line 7
    .line 8
    invoke-virtual {p1, p2}, Landroidx/lifecycle/u;->a(Landroidx/lifecycle/B;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
