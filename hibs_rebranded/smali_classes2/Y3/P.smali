.class public LY3/P;
.super LY3/Q;
.source "SourceFile"


# annotations
.annotation runtime LH3/a;
.end annotation


# static fields
.field public static final c:LY3/P;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LY3/P;

    .line 2
    .line 3
    invoke-direct {v0}, LY3/P;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LY3/P;->c:LY3/P;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    const-class v0, Ljava/lang/Object;

    invoke-direct {p0, v0}, LY3/Q;-><init>(Ljava/lang/Class;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/Class;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)V"
        }
    .end annotation

    .line 2
    invoke-direct {p0, p1}, LY3/Q;-><init>(Ljava/lang/Class;)V

    return-void
.end method


# virtual methods
.method public final z(Ljava/lang/Object;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method
