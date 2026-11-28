.class public final Ld9/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ld9/d;


# direct methods
.method public constructor <init>(Ld9/d;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ld9/b;->b:Ld9/d;

    .line 5
    .line 6
    iput p2, p0, Ld9/b;->a:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, Ld9/b;->b:Ld9/d;

    .line 2
    .line 3
    iget p0, p0, Ld9/b;->a:I

    .line 4
    .line 5
    invoke-virtual {v0, p0}, Landroidx/recyclerview/widget/RecyclerView$f;->h(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
