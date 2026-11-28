.class public final LX3/k$b;
.super LX3/k;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LX3/k;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# static fields
.field public static final b:LX3/k$b;

.field public static final c:LX3/k$b;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LX3/k$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LX3/k$b;-><init>(Z)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LX3/k$b;->b:LX3/k$b;

    .line 8
    .line 9
    new-instance v0, LX3/k$b;

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    invoke-direct {v0, v1}, LX3/k$b;-><init>(Z)V

    .line 13
    .line 14
    .line 15
    sput-object v0, LX3/k$b;->c:LX3/k$b;

    .line 16
    .line 17
    return-void
.end method

.method public constructor <init>(Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LX3/k;-><init>(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public m(Ljava/lang/Class;LG3/o;)LX3/k;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;",
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;)",
            "LX3/k;"
        }
    .end annotation

    .line 1
    new-instance v0, LX3/k$e;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2}, LX3/k$e;-><init>(LX3/k;Ljava/lang/Class;LG3/o;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public n(Ljava/lang/Class;)LG3/o;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "LG3/o<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method
