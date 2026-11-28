.class public final LN/c;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LH0/h;

.field public static final b:LH0/h;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, LN/a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, LH0/h;

    .line 7
    .line 8
    const v2, -0x5da563b0

    .line 9
    .line 10
    .line 11
    const/4 v3, 0x0

    .line 12
    invoke-direct {v1, v2, v0, v3}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 13
    .line 14
    .line 15
    sput-object v1, LN/c;->a:LH0/h;

    .line 16
    .line 17
    new-instance v0, LN/b;

    .line 18
    .line 19
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 20
    .line 21
    .line 22
    new-instance v1, LH0/h;

    .line 23
    .line 24
    const v2, -0x56bfabc5

    .line 25
    .line 26
    .line 27
    invoke-direct {v1, v2, v0, v3}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 28
    .line 29
    .line 30
    sput-object v1, LN/c;->b:LH0/h;

    .line 31
    .line 32
    return-void
.end method
