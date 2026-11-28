.class public Ll3/d$f;
.super Ll3/d$N;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ll3/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "f"
.end annotation


# static fields
.field public static a:Ll3/d$f;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ll3/d$f;

    .line 2
    .line 3
    invoke-direct {v0}, Ll3/d$f;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Ll3/d$f;->a:Ll3/d$f;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ll3/d$N;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static a()Ll3/d$f;
    .locals 1

    .line 1
    sget-object v0, Ll3/d$f;->a:Ll3/d$f;

    .line 2
    .line 3
    return-object v0
.end method
