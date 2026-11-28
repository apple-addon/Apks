.class public LT7/b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LT7/b$a;
    }
.end annotation


# instance fields
.field public final a:LT7/b$a;

.field public final b:Ljava/lang/Throwable;


# direct methods
.method public constructor <init>(LT7/b$a;Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LT7/b;->a:LT7/b$a;

    .line 5
    .line 6
    iput-object p2, p0, LT7/b;->b:Ljava/lang/Throwable;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a()Ljava/lang/Throwable;
    .locals 1

    .line 1
    iget-object v0, p0, LT7/b;->b:Ljava/lang/Throwable;

    .line 2
    .line 3
    return-object v0
.end method

.method public b()LT7/b$a;
    .locals 1

    .line 1
    iget-object v0, p0, LT7/b;->a:LT7/b$a;

    .line 2
    .line 3
    return-object v0
.end method
