.class public final LVc/a;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LVc/a;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public static b:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LVc/a;

    .line 2
    .line 3
    invoke-direct {v0}, LVc/a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LVc/a;->a:LVc/a;

    .line 7
    .line 8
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


# virtual methods
.method public final a()Z
    .locals 1

    .line 1
    sget-boolean v0, LVc/a;->b:Z

    .line 2
    .line 3
    return v0
.end method

.method public final b(Z)V
    .locals 0

    .line 1
    sput-boolean p1, LVc/a;->b:Z

    .line 2
    .line 3
    return-void
.end method
