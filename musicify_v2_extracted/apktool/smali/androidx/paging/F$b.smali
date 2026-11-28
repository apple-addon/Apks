.class public final Landroidx/paging/F$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LT4/z;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/paging/F;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<Key:",
        "Ljava/lang/Object;",
        "Value:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LT4/z;"
    }
.end annotation


# instance fields
.field public final a:Landroidx/paging/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/H<",
            "TKey;TValue;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/paging/H;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/paging/F$b;->a:Landroidx/paging/H;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Landroidx/paging/o0;)V
    .locals 2

    .line 1
    iget-object p0, p0, Landroidx/paging/F$b;->a:Landroidx/paging/H;

    .line 2
    .line 3
    iget-object p0, p0, Landroidx/paging/H;->e:Landroidx/paging/m;

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    instance-of v0, p1, Landroidx/paging/o0$a;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    move-object v0, p1

    .line 13
    check-cast v0, Landroidx/paging/o0$a;

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    :goto_0
    new-instance v1, Landroidx/paging/o;

    .line 18
    .line 19
    invoke-direct {v1, p1}, Landroidx/paging/o;-><init>(Landroidx/paging/o0;)V

    .line 20
    .line 21
    .line 22
    iget-object p0, p0, Landroidx/paging/m;->a:Landroidx/paging/m$b;

    .line 23
    .line 24
    invoke-virtual {p0, v0, v1}, Landroidx/paging/m$b;->a(Landroidx/paging/o0$a;Loi/p;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method
