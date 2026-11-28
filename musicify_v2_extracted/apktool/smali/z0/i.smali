.class public final Lz0/i;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LH0/h;

.field public static final b:LH0/h;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, LNj/z;

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-direct {v0, v1, v2}, LNj/z;-><init>(IB)V

    .line 6
    .line 7
    .line 8
    new-instance v1, LH0/h;

    .line 9
    .line 10
    const v2, 0x38ea4dba

    .line 11
    .line 12
    .line 13
    const/4 v3, 0x0

    .line 14
    invoke-direct {v1, v2, v0, v3}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 15
    .line 16
    .line 17
    sput-object v1, Lz0/i;->a:LH0/h;

    .line 18
    .line 19
    new-instance v0, Lz0/h;

    .line 20
    .line 21
    const/4 v1, 0x0

    .line 22
    invoke-direct {v0, v1}, Lz0/h;-><init>(I)V

    .line 23
    .line 24
    .line 25
    new-instance v1, LH0/h;

    .line 26
    .line 27
    const v2, 0x72535ae8

    .line 28
    .line 29
    .line 30
    invoke-direct {v1, v2, v0, v3}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 31
    .line 32
    .line 33
    sput-object v1, Lz0/i;->b:LH0/h;

    .line 34
    .line 35
    return-void
.end method
