.class public final LZ2/C;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LH0/h;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, LZ2/B;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, LH0/h;

    .line 7
    .line 8
    const v2, 0x2d2af168

    .line 9
    .line 10
    .line 11
    const/4 v3, 0x0

    .line 12
    invoke-direct {v1, v2, v0, v3}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 13
    .line 14
    .line 15
    sput-object v1, LZ2/C;->a:LH0/h;

    .line 16
    .line 17
    return-void
.end method
