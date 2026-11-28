.class public final LG3/x$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LG3/x;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public final a:LO3/h;

.field public final b:Z


# direct methods
.method public constructor <init>(LO3/h;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LG3/x$a;->a:LO3/h;

    .line 5
    .line 6
    iput-boolean p2, p0, LG3/x$a;->b:Z

    .line 7
    .line 8
    return-void
.end method

.method public static a(LO3/h;)LG3/x$a;
    .locals 2

    .line 1
    new-instance v0, LG3/x$a;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, p0, v1}, LG3/x$a;-><init>(LO3/h;Z)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method

.method public static b(LO3/h;)LG3/x$a;
    .locals 2

    .line 1
    new-instance v0, LG3/x$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, LG3/x$a;-><init>(LO3/h;Z)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method

.method public static c(LO3/h;)LG3/x$a;
    .locals 2

    .line 1
    new-instance v0, LG3/x$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, LG3/x$a;-><init>(LO3/h;Z)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method
