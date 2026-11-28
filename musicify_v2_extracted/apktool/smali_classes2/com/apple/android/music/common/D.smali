.class public final Lcom/apple/android/music/common/D;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LH0/h;

.field public static final b:LH0/h;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    sget-object v0, Lcom/apple/android/music/common/D$a;->a:Lcom/apple/android/music/common/D$a;

    .line 2
    .line 3
    new-instance v1, LH0/h;

    .line 4
    .line 5
    const v2, -0xb53948c

    .line 6
    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    invoke-direct {v1, v2, v0, v3}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 10
    .line 11
    .line 12
    sput-object v1, Lcom/apple/android/music/common/D;->a:LH0/h;

    .line 13
    .line 14
    sget-object v0, Lcom/apple/android/music/common/D$b;->a:Lcom/apple/android/music/common/D$b;

    .line 15
    .line 16
    new-instance v1, LH0/h;

    .line 17
    .line 18
    const v2, 0x49604762    # 918646.1f

    .line 19
    .line 20
    .line 21
    invoke-direct {v1, v2, v0, v3}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 22
    .line 23
    .line 24
    sput-object v1, Lcom/apple/android/music/common/D;->b:LH0/h;

    .line 25
    .line 26
    return-void
.end method
