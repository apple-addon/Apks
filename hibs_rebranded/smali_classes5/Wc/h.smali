.class public final LWc/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LWc/i;


# static fields
.field public static final a:LWc/h;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LWc/h;

    .line 2
    .line 3
    invoke-direct {v0}, LWc/h;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LWc/h;->a:LWc/h;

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


# virtual methods
.method public a(LWc/j;Ljc/d;)Ljava/lang/Object;
    .locals 0
    .param p1    # LWc/j;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Ljc/d;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LWc/j<",
            "*>;",
            "Ljc/d<",
            "-",
            "Lac/T0;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    .line 1
    sget-object p1, Lac/T0;->a:Lac/T0;

    .line 2
    .line 3
    return-object p1
.end method
