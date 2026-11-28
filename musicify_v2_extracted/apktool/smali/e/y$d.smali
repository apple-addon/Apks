.class public final Le/y$d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Le/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Le/y;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "d"
.end annotation


# instance fields
.field public final a:Le/t;

.field public final synthetic b:Le/y;


# direct methods
.method public constructor <init>(Le/y;Le/t;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Le/t;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "onBackPressedCallback"

    .line 5
    .line 6
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Le/y$d;->b:Le/y;

    .line 10
    .line 11
    iput-object p2, p0, Le/y$d;->a:Le/t;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final cancel()V
    .locals 4

    .line 1
    iget-object v0, p0, Le/y$d;->b:Le/y;

    .line 2
    .line 3
    iget-object v1, v0, Le/y;->b:Lbi/l;

    .line 4
    .line 5
    iget-object v2, p0, Le/y$d;->a:Le/t;

    .line 6
    .line 7
    invoke-virtual {v1, v2}, Lbi/l;->remove(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    iget-object v1, v0, Le/y;->c:Le/t;

    .line 11
    .line 12
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    const/4 v3, 0x0

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    invoke-virtual {v2}, Le/t;->a()V

    .line 20
    .line 21
    .line 22
    iput-object v3, v0, Le/y;->c:Le/t;

    .line 23
    .line 24
    :cond_0
    iget-object v0, v2, Le/t;->b:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 25
    .line 26
    invoke-virtual {v0, p0}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    iget-object p0, v2, Le/t;->c:Lkotlin/jvm/internal/k;

    .line 30
    .line 31
    if-eqz p0, :cond_1

    .line 32
    .line 33
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    :cond_1
    iput-object v3, v2, Le/t;->c:Lkotlin/jvm/internal/k;

    .line 37
    .line 38
    return-void
.end method
