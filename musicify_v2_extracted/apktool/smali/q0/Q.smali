.class public final Lq0/Q;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Lz0/E1;

.field public static final b:Lz0/T;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LRb/j;

    .line 2
    .line 3
    const/16 v1, 0x9

    .line 4
    .line 5
    invoke-direct {v0, v1}, LRb/j;-><init>(I)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lz0/E1;

    .line 9
    .line 10
    invoke-direct {v1, v0}, Lz0/C;-><init>(Loi/a;)V

    .line 11
    .line 12
    .line 13
    sput-object v1, Lq0/Q;->a:Lz0/E1;

    .line 14
    .line 15
    new-instance v0, LRb/k;

    .line 16
    .line 17
    const/16 v1, 0x8

    .line 18
    .line 19
    invoke-direct {v0, v1}, LRb/k;-><init>(I)V

    .line 20
    .line 21
    .line 22
    new-instance v1, Lz0/T;

    .line 23
    .line 24
    invoke-direct {v1, v0}, Lz0/T;-><init>(Loi/a;)V

    .line 25
    .line 26
    .line 27
    sput-object v1, Lq0/Q;->b:Lz0/T;

    .line 28
    .line 29
    return-void
.end method
