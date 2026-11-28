.class public Lzc/q$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/io/Serializable;


# annotations
.annotation build Lac/h0;
    version = "1.2"
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lzc/q;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# static fields
.field public static final a:Lzc/q$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lzc/q$a;

    .line 2
    .line 3
    invoke-direct {v0}, Lzc/q$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lzc/q$a;->a:Lzc/q$a;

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

.method public static synthetic a()Lzc/q$a;
    .locals 1

    .line 1
    sget-object v0, Lzc/q$a;->a:Lzc/q$a;

    .line 2
    .line 3
    return-object v0
.end method

.method private readResolve()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/ObjectStreamException;
        }
    .end annotation

    .line 1
    sget-object v0, Lzc/q$a;->a:Lzc/q$a;

    .line 2
    .line 3
    return-object v0
.end method
