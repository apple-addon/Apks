.class public final Lq/G$f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lq/G;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "f"
.end annotation


# instance fields
.field public final synthetic a:Lq/G;


# direct methods
.method public constructor <init>(Lq/G;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lq/G$f;->a:Lq/G;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object p0, p0, Lq/G$f;->a:Lq/G;

    .line 3
    .line 4
    iput-object v0, p0, Lq/G;->x:Lq/G$f;

    .line 5
    .line 6
    invoke-virtual {p0}, Lq/G;->drawableStateChanged()V

    .line 7
    .line 8
    .line 9
    return-void
.end method
