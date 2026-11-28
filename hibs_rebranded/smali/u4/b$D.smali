.class public Lu4/b$D;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lu4/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "D"
.end annotation


# static fields
.field public static final a:Lu4/b;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lu4/b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lu4/b;-><init>(Lu4/b$k;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lu4/b$D;->a:Lu4/b;

    .line 8
    .line 9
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

.method public static synthetic a()Lu4/b;
    .locals 1

    .line 1
    sget-object v0, Lu4/b$D;->a:Lu4/b;

    .line 2
    .line 3
    return-object v0
.end method
