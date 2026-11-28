.class public final LP9/b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Ljava/lang/Deprecated;
.end annotation


# static fields
.field public static final a:LP9/b;

.field public static final b:LN9/e;
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final c:LN9/e;
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LP9/b;

    .line 2
    .line 3
    invoke-direct {v0}, LP9/b;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LP9/b;->a:LP9/b;

    .line 7
    .line 8
    sget-object v0, LN9/g;->b:LN9/e;

    .line 9
    .line 10
    sput-object v0, LP9/b;->b:LN9/e;

    .line 11
    .line 12
    sget-object v0, LN9/g;->c:LN9/e;

    .line 13
    .line 14
    sput-object v0, LP9/b;->c:LN9/e;

    .line 15
    .line 16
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
