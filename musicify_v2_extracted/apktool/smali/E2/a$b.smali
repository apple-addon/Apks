.class public final LE2/a$b;
.super Landroid/database/DataSetObserver;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LE2/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "b"
.end annotation


# instance fields
.field public final synthetic a:Lq/Q;


# direct methods
.method public constructor <init>(Lq/Q;)V
    .locals 0

    .line 1
    iput-object p1, p0, LE2/a$b;->a:Lq/Q;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/database/DataSetObserver;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onChanged()V
    .locals 1

    .line 1
    iget-object p0, p0, LE2/a$b;->a:Lq/Q;

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    iput-boolean v0, p0, LE2/a;->a:Z

    .line 5
    .line 6
    invoke-virtual {p0}, Lq/Q;->notifyDataSetChanged()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final onInvalidated()V
    .locals 1

    .line 1
    iget-object p0, p0, LE2/a$b;->a:Lq/Q;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    iput-boolean v0, p0, LE2/a;->a:Z

    .line 5
    .line 6
    invoke-virtual {p0}, Lq/Q;->notifyDataSetInvalidated()V

    .line 7
    .line 8
    .line 9
    return-void
.end method
