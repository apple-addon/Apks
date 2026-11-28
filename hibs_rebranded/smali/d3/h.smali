.class public Ld3/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ld3/f;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<Z:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Ld3/f<",
        "TZ;TZ;>;"
    }
.end annotation


# static fields
.field public static final a:Ld3/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ld3/h<",
            "*>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ld3/h;

    .line 2
    .line 3
    invoke-direct {v0}, Ld3/h;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Ld3/h;->a:Ld3/h;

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

.method public static b()Ld3/f;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<Z:",
            "Ljava/lang/Object;",
            ">()",
            "Ld3/f<",
            "TZ;TZ;>;"
        }
    .end annotation

    .line 1
    sget-object v0, Ld3/h;->a:Ld3/h;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public a(LO2/l;)LO2/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO2/l<",
            "TZ;>;)",
            "LO2/l<",
            "TZ;>;"
        }
    .end annotation

    .line 1
    return-object p1
.end method

.method public getId()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    return-object v0
.end method
