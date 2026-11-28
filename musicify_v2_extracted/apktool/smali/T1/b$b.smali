.class public final LT1/b$b;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LT1/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# static fields
.field public static final c:LT1/b$b;

.field public static final d:LT1/b$b;


# instance fields
.field public final a:Z

.field public final b:Ljava/util/concurrent/CancellationException;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    sget-boolean v0, LT1/b;->d:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    sput-object v1, LT1/b$b;->d:LT1/b$b;

    .line 7
    .line 8
    sput-object v1, LT1/b$b;->c:LT1/b$b;

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    new-instance v0, LT1/b$b;

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    invoke-direct {v0, v2, v1}, LT1/b$b;-><init>(ZLjava/util/concurrent/CancellationException;)V

    .line 15
    .line 16
    .line 17
    sput-object v0, LT1/b$b;->d:LT1/b$b;

    .line 18
    .line 19
    new-instance v0, LT1/b$b;

    .line 20
    .line 21
    const/4 v2, 0x1

    .line 22
    invoke-direct {v0, v2, v1}, LT1/b$b;-><init>(ZLjava/util/concurrent/CancellationException;)V

    .line 23
    .line 24
    .line 25
    sput-object v0, LT1/b$b;->c:LT1/b$b;

    .line 26
    .line 27
    return-void
.end method

.method public constructor <init>(ZLjava/util/concurrent/CancellationException;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, LT1/b$b;->a:Z

    .line 5
    .line 6
    iput-object p2, p0, LT1/b$b;->b:Ljava/util/concurrent/CancellationException;

    .line 7
    .line 8
    return-void
.end method
