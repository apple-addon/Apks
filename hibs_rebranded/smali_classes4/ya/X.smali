.class public final Lya/X;
.super Lja/s;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lja/s<",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:Lya/X;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lya/X;

    .line 2
    .line 3
    invoke-direct {v0}, Lya/X;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lya/X;->a:Lya/X;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lja/s;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public p1(Lja/v;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/v<",
            "-",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    sget-object v0, Lsa/e;->b:Lsa/e;

    .line 2
    .line 3
    invoke-interface {p1, v0}, Lja/v;->onSubscribe(Loa/c;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
