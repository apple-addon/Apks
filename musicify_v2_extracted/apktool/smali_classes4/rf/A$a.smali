.class public final Lrf/A$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lx2/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lrf/A;->b(Landroid/view/View;Lrf/A$b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lrf/A$b;

.field public final synthetic b:Lrf/A$c;


# direct methods
.method public constructor <init>(Lrf/A$b;Lrf/A$c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lrf/A$a;->a:Lrf/A$b;

    .line 5
    .line 6
    iput-object p2, p0, Lrf/A$a;->b:Lrf/A$c;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final f(Landroid/view/View;Lx2/V;)Lx2/V;
    .locals 3

    .line 1
    new-instance v0, Lrf/A$c;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lrf/A$a;->b:Lrf/A$c;

    .line 7
    .line 8
    iget v2, v1, Lrf/A$c;->a:I

    .line 9
    .line 10
    iput v2, v0, Lrf/A$c;->a:I

    .line 11
    .line 12
    iget v2, v1, Lrf/A$c;->b:I

    .line 13
    .line 14
    iput v2, v0, Lrf/A$c;->b:I

    .line 15
    .line 16
    iget v2, v1, Lrf/A$c;->c:I

    .line 17
    .line 18
    iput v2, v0, Lrf/A$c;->c:I

    .line 19
    .line 20
    iget v1, v1, Lrf/A$c;->d:I

    .line 21
    .line 22
    iput v1, v0, Lrf/A$c;->d:I

    .line 23
    .line 24
    iget-object p0, p0, Lrf/A$a;->a:Lrf/A$b;

    .line 25
    .line 26
    invoke-interface {p0, p1, p2, v0}, Lrf/A$b;->b(Landroid/view/View;Lx2/V;Lrf/A$c;)Lx2/V;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    return-object p0
.end method
