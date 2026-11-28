.class public final Landroidx/paging/F$c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LT4/z0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/paging/F;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "c"
.end annotation


# instance fields
.field public final a:LE8/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LE8/h;"
        }
    .end annotation
.end field

.field public final synthetic b:Landroidx/paging/F;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/F<",
            "TKey;TValue;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/paging/F;LE8/h;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LE8/h;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "retryEventBus"

    .line 5
    .line 6
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Landroidx/paging/F$c;->b:Landroidx/paging/F;

    .line 10
    .line 11
    iput-object p2, p0, Landroidx/paging/F$c;->a:LE8/h;

    .line 12
    .line 13
    return-void
.end method
