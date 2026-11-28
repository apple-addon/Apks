.class public final Lnd/a;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final c:[I

.field public static final d:[I


# instance fields
.field public final a:[[B

.field public final b:[[C


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const/16 v0, 0x1f40

    .line 2
    .line 3
    const/16 v1, 0x7d0

    .line 4
    .line 5
    filled-new-array {v0, v0, v1, v1}, [I

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sput-object v0, Lnd/a;->c:[I

    .line 10
    .line 11
    const/16 v0, 0xfa0

    .line 12
    .line 13
    const/16 v1, 0xc8

    .line 14
    .line 15
    filled-new-array {v0, v0, v1, v1}, [I

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    sput-object v0, Lnd/a;->d:[I

    .line 20
    .line 21
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x4

    .line 5
    new-array v1, v0, [[B

    .line 6
    .line 7
    iput-object v1, p0, Lnd/a;->a:[[B

    .line 8
    .line 9
    new-array v0, v0, [[C

    .line 10
    .line 11
    iput-object v0, p0, Lnd/a;->b:[[C

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final a(I)[B
    .locals 3

    .line 1
    sget-object v0, Lnd/a;->c:[I

    .line 2
    .line 3
    aget v0, v0, p1

    .line 4
    .line 5
    if-lez v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    :goto_0
    iget-object p0, p0, Lnd/a;->a:[[B

    .line 10
    .line 11
    aget-object v1, p0, p1

    .line 12
    .line 13
    if-eqz v1, :cond_2

    .line 14
    .line 15
    array-length v2, v1

    .line 16
    if-ge v2, v0, :cond_1

    .line 17
    .line 18
    goto :goto_1

    .line 19
    :cond_1
    const/4 v0, 0x0

    .line 20
    aput-object v0, p0, p1

    .line 21
    .line 22
    return-object v1

    .line 23
    :cond_2
    :goto_1
    new-array p0, v0, [B

    .line 24
    .line 25
    return-object p0
.end method
