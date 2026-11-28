.class public final Lac/Y0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build Lac/b0;
.end annotation


# static fields
.field public static final a:Lac/Y0;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public static final b:Z
    .annotation build Lxc/e;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lac/Y0;

    .line 2
    .line 3
    invoke-direct {v0}, Lac/Y0;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lac/Y0;->a:Lac/Y0;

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

.method public static synthetic a()V
    .locals 0
    .annotation build Lac/b0;
    .end annotation

    .line 1
    return-void
.end method
