.class public final Lac/B;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lac/B;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lac/B;

    .line 2
    .line 3
    invoke-direct {v0}, Lac/B;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lac/B;->a:Lac/B;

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

.method public static final a()Lac/A;
    .locals 4
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .annotation runtime Lxc/m;
    .end annotation

    .line 1
    new-instance v0, Lac/A;

    .line 2
    .line 3
    const/16 v1, 0x8

    .line 4
    .line 5
    const/16 v2, 0x16

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    invoke-direct {v0, v3, v1, v2}, Lac/A;-><init>(III)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method
