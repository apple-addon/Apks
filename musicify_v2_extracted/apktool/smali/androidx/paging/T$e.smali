.class public abstract Landroidx/paging/T$e;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/paging/T;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "e"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/paging/T$e$a;
    }
.end annotation


# instance fields
.field public a:Landroidx/paging/x;

.field public b:Landroidx/paging/x;

.field public c:Landroidx/paging/x;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Landroidx/paging/x$c;->c:Landroidx/paging/x$c;

    .line 5
    .line 6
    iput-object v0, p0, Landroidx/paging/T$e;->a:Landroidx/paging/x;

    .line 7
    .line 8
    iput-object v0, p0, Landroidx/paging/T$e;->b:Landroidx/paging/x;

    .line 9
    .line 10
    iput-object v0, p0, Landroidx/paging/T$e;->c:Landroidx/paging/x;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public abstract a(LT4/D;Landroidx/paging/x;)V
.end method

.method public final b(LT4/D;Landroidx/paging/x;)V
    .locals 2

    .line 1
    const-string v0, "type"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "state"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object v0, Landroidx/paging/T$e$a;->a:[I

    .line 12
    .line 13
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    aget v0, v0, v1

    .line 18
    .line 19
    const/4 v1, 0x1

    .line 20
    if-eq v0, v1, :cond_4

    .line 21
    .line 22
    const/4 v1, 0x2

    .line 23
    if-eq v0, v1, :cond_2

    .line 24
    .line 25
    const/4 v1, 0x3

    .line 26
    if-eq v0, v1, :cond_0

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_0
    iget-object v0, p0, Landroidx/paging/T$e;->c:Landroidx/paging/x;

    .line 30
    .line 31
    invoke-static {v0, p2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_1

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    iput-object p2, p0, Landroidx/paging/T$e;->c:Landroidx/paging/x;

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_2
    iget-object v0, p0, Landroidx/paging/T$e;->b:Landroidx/paging/x;

    .line 42
    .line 43
    invoke-static {v0, p2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    if-eqz v0, :cond_3

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_3
    iput-object p2, p0, Landroidx/paging/T$e;->b:Landroidx/paging/x;

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_4
    iget-object v0, p0, Landroidx/paging/T$e;->a:Landroidx/paging/x;

    .line 54
    .line 55
    invoke-static {v0, p2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    if-eqz v0, :cond_5

    .line 60
    .line 61
    :goto_0
    return-void

    .line 62
    :cond_5
    iput-object p2, p0, Landroidx/paging/T$e;->a:Landroidx/paging/x;

    .line 63
    .line 64
    :goto_1
    invoke-virtual {p0, p1, p2}, Landroidx/paging/T$e;->a(LT4/D;Landroidx/paging/x;)V

    .line 65
    .line 66
    .line 67
    return-void
.end method
