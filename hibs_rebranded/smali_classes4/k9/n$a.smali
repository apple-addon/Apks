.class public final Lk9/n$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lk9/n;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field public static b:[Lk9/n$a;

.field public static final c:Lk9/n$a;

.field public static final d:Lk9/n$a;

.field public static final e:Lk9/n$a;

.field public static final f:Lk9/n$a;

.field public static final g:Lk9/n$a;

.field public static final h:Lk9/n$a;

.field public static final i:Lk9/n$a;

.field public static final j:Lk9/n$a;

.field public static final k:Lk9/n$a;


# instance fields
.field public a:C


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/16 v0, 0x80

    .line 2
    .line 3
    new-array v0, v0, [Lk9/n$a;

    .line 4
    .line 5
    sput-object v0, Lk9/n$a;->b:[Lk9/n$a;

    .line 6
    .line 7
    const/16 v0, 0x6c

    .line 8
    .line 9
    invoke-static {v0}, Lk9/n$a;->a(C)Lk9/n$a;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    sput-object v0, Lk9/n$a;->c:Lk9/n$a;

    .line 14
    .line 15
    const/16 v0, 0x72

    .line 16
    .line 17
    invoke-static {v0}, Lk9/n$a;->a(C)Lk9/n$a;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sput-object v0, Lk9/n$a;->d:Lk9/n$a;

    .line 22
    .line 23
    const/16 v0, 0x73

    .line 24
    .line 25
    invoke-static {v0}, Lk9/n$a;->a(C)Lk9/n$a;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    sput-object v0, Lk9/n$a;->e:Lk9/n$a;

    .line 30
    .line 31
    const/16 v0, 0x77

    .line 32
    .line 33
    invoke-static {v0}, Lk9/n$a;->a(C)Lk9/n$a;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    sput-object v0, Lk9/n$a;->f:Lk9/n$a;

    .line 38
    .line 39
    const/16 v0, 0x69

    .line 40
    .line 41
    invoke-static {v0}, Lk9/n$a;->a(C)Lk9/n$a;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    sput-object v0, Lk9/n$a;->g:Lk9/n$a;

    .line 46
    .line 47
    const/16 v0, 0x70

    .line 48
    .line 49
    invoke-static {v0}, Lk9/n$a;->a(C)Lk9/n$a;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    sput-object v0, Lk9/n$a;->h:Lk9/n$a;

    .line 54
    .line 55
    const/16 v0, 0x63

    .line 56
    .line 57
    invoke-static {v0}, Lk9/n$a;->a(C)Lk9/n$a;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    sput-object v0, Lk9/n$a;->i:Lk9/n$a;

    .line 62
    .line 63
    const/16 v0, 0x64

    .line 64
    .line 65
    invoke-static {v0}, Lk9/n$a;->a(C)Lk9/n$a;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    sput-object v0, Lk9/n$a;->j:Lk9/n$a;

    .line 70
    .line 71
    const/16 v0, 0x61

    .line 72
    .line 73
    invoke-static {v0}, Lk9/n$a;->a(C)Lk9/n$a;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    sput-object v0, Lk9/n$a;->k:Lk9/n$a;

    .line 78
    .line 79
    return-void
.end method

.method public constructor <init>(C)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0x80

    .line 5
    .line 6
    if-ge p1, v0, :cond_0

    .line 7
    .line 8
    iput-char p1, p0, Lk9/n$a;->a:C

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 12
    .line 13
    const-string v0, "Right must be ASCII"

    .line 14
    .line 15
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    throw p1
.end method

.method public static declared-synchronized a(C)Lk9/n$a;
    .locals 3

    .line 1
    const-class v0, Lk9/n$a;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    const/16 v1, 0x80

    .line 5
    .line 6
    if-ge p0, v1, :cond_1

    .line 7
    .line 8
    :try_start_0
    sget-object v1, Lk9/n$a;->b:[Lk9/n$a;

    .line 9
    .line 10
    aget-object v2, v1, p0

    .line 11
    .line 12
    if-nez v2, :cond_0

    .line 13
    .line 14
    new-instance v2, Lk9/n$a;

    .line 15
    .line 16
    invoke-direct {v2, p0}, Lk9/n$a;-><init>(C)V

    .line 17
    .line 18
    .line 19
    aput-object v2, v1, p0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :catchall_0
    move-exception p0

    .line 23
    goto :goto_1

    .line 24
    :cond_0
    :goto_0
    sget-object v1, Lk9/n$a;->b:[Lk9/n$a;

    .line 25
    .line 26
    aget-object p0, v1, p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    .line 28
    monitor-exit v0

    .line 29
    return-object p0

    .line 30
    :cond_1
    :try_start_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 31
    .line 32
    const-string v1, "Right must be ASCII"

    .line 33
    .line 34
    invoke-direct {p0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    throw p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 38
    :goto_1
    monitor-exit v0

    .line 39
    throw p0
.end method


# virtual methods
.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    iget-char v0, p0, Lk9/n$a;->a:C

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
