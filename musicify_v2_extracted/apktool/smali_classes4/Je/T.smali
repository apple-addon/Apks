.class public final LJe/T;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJe/S;


# static fields
.field public static final a:LJe/f;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget v0, LJe/s;->c:I

    .line 2
    .line 3
    sget-object v0, LJe/v;->j:[Ljava/lang/Object;

    .line 4
    .line 5
    new-instance v0, LJe/w;

    .line 6
    .line 7
    const-string v1, "FIDO"

    .line 8
    .line 9
    invoke-direct {v0, v1}, LJe/w;-><init>(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    new-instance v0, LJe/f;

    .line 13
    .line 14
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 15
    .line 16
    invoke-direct {v0, v1}, LJe/f;-><init>(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    sput-object v0, LJe/T;->a:LJe/f;

    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 1

    .line 1
    sget-object p0, LJe/T;->a:LJe/f;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    sget-object p0, LJe/e;->b:LJe/d;

    .line 7
    .line 8
    if-nez p0, :cond_0

    .line 9
    .line 10
    new-instance p0, LJe/d;

    .line 11
    .line 12
    invoke-direct {p0}, Ljava/lang/Exception;-><init>()V

    .line 13
    .line 14
    .line 15
    sput-object p0, LJe/e;->b:LJe/d;

    .line 16
    .line 17
    :cond_0
    sget-object p0, LJe/e;->a:Ljava/lang/Object;

    .line 18
    .line 19
    monitor-enter p0

    .line 20
    :try_start_0
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 22
    .line 23
    const-string v0, "Must call PhenotypeContext.setContext() first"

    .line 24
    .line 25
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    throw p0

    .line 29
    :catchall_0
    move-exception v0

    .line 30
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 31
    throw v0
.end method
