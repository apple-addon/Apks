.class public LP6/n0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LP6/n0$a;
    }
.end annotation


# static fields
.field public static a:LP6/n0$a;

.field public static b:LP6/n0;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static a()LP6/n0$a;
    .locals 1

    .line 1
    sget-object v0, LP6/n0;->a:LP6/n0$a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static b()LP6/n0;
    .locals 1

    .line 1
    sget-object v0, LP6/n0;->b:LP6/n0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, LP6/n0;

    .line 6
    .line 7
    invoke-direct {v0}, LP6/n0;-><init>()V

    .line 8
    .line 9
    .line 10
    sput-object v0, LP6/n0;->b:LP6/n0;

    .line 11
    .line 12
    :cond_0
    sget-object v0, LP6/n0;->b:LP6/n0;

    .line 13
    .line 14
    return-object v0
.end method

.method public static c(LP6/n0$a;)V
    .locals 0

    .line 1
    sput-object p0, LP6/n0;->a:LP6/n0$a;

    .line 2
    .line 3
    return-void
.end method
