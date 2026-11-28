.class public abstract Lej/h;
.super Lej/a;
.source "MusicApp"

# interfaces
.implements Ljava/io/Serializable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lej/h$f;,
        Lej/h$e;,
        Lej/h$c;,
        Lej/h$d;,
        Lej/h$b;
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lej/a;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static b(Lej/h$d;Lej/h;ILej/x;Ljava/lang/Class;)Lej/h$f;
    .locals 6

    .line 1
    sget-object v2, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 2
    .line 3
    new-instance v0, Lej/h$f;

    .line 4
    .line 5
    new-instance v4, Lej/h$e;

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-direct {v4, p2, p3, v1}, Lej/h$e;-><init>(ILej/x;Z)V

    .line 9
    .line 10
    .line 11
    move-object v1, p0

    .line 12
    move-object v3, p1

    .line 13
    move-object v5, p4

    .line 14
    invoke-direct/range {v0 .. v5}, Lej/h$f;-><init>(Lej/h$d;Ljava/lang/Object;Lej/h;Lej/h$e;Ljava/lang/Class;)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public static c(Lej/h$d;Ljava/io/Serializable;Lej/h;ILej/x;Ljava/lang/Class;)Lej/h$f;
    .locals 3

    .line 1
    move v0, p3

    .line 2
    move-object p3, p2

    .line 3
    move-object p2, p1

    .line 4
    move-object p1, p0

    .line 5
    new-instance p0, Lej/h$f;

    .line 6
    .line 7
    move-object v1, p4

    .line 8
    new-instance p4, Lej/h$e;

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    invoke-direct {p4, v0, v1, v2}, Lej/h$e;-><init>(ILej/x;Z)V

    .line 12
    .line 13
    .line 14
    invoke-direct/range {p0 .. p5}, Lej/h$f;-><init>(Lej/h$d;Ljava/lang/Object;Lej/h;Lej/h$e;Ljava/lang/Class;)V

    .line 15
    .line 16
    .line 17
    return-object p0
.end method
