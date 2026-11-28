.class public LR4/i$c;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LR4/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "c"
.end annotation


# static fields
.field public static final a:LR4/i;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LR4/i;

    .line 2
    .line 3
    invoke-direct {v0}, LR4/i;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LR4/i$c;->a:LR4/i;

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

.method public static synthetic a()LR4/i;
    .locals 1

    .line 1
    sget-object v0, LR4/i$c;->a:LR4/i;

    .line 2
    .line 3
    return-object v0
.end method
