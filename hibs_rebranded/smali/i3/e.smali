.class public Li3/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Li3/c;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Li3/e$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<R:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Li3/c<",
        "TR;>;"
    }
.end annotation


# static fields
.field public static final a:Li3/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Li3/e<",
            "*>;"
        }
    .end annotation
.end field

.field public static final b:Li3/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Li3/d<",
            "*>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Li3/e;

    .line 2
    .line 3
    invoke-direct {v0}, Li3/e;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Li3/e;->a:Li3/e;

    .line 7
    .line 8
    new-instance v0, Li3/e$a;

    .line 9
    .line 10
    invoke-direct {v0}, Li3/e$a;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Li3/e;->b:Li3/d;

    .line 14
    .line 15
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

.method public static synthetic b()Li3/e;
    .locals 1

    .line 1
    sget-object v0, Li3/e;->a:Li3/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public static c()Li3/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">()",
            "Li3/c<",
            "TR;>;"
        }
    .end annotation

    .line 1
    sget-object v0, Li3/e;->a:Li3/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public static d()Li3/d;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">()",
            "Li3/d<",
            "TR;>;"
        }
    .end annotation

    .line 1
    sget-object v0, Li3/e;->b:Li3/d;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public a(Ljava/lang/Object;Li3/c$a;)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method
