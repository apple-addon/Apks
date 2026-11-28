.class public final LCa/J;
.super Lja/K;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lja/K<",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:Lja/K;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lja/K<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LCa/J;

    .line 2
    .line 3
    invoke-direct {v0}, LCa/J;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LCa/J;->a:Lja/K;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lja/K;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public Y0(Lja/N;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/N<",
            "-",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    sget-object v0, Lsa/e;->b:Lsa/e;

    .line 2
    .line 3
    invoke-interface {p1, v0}, Lja/N;->onSubscribe(Loa/c;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
