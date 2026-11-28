.class public final synthetic LTc/j$c;
.super Lzc/H;
.source "SourceFile"

# interfaces
.implements Lyc/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LTc/j;->t()Lcd/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1001
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lzc/H;",
        "Lyc/q<",
        "LTc/j<",
        "*>;",
        "Lcd/m<",
        "*>;",
        "Ljava/lang/Object;",
        "Lac/T0;",
        ">;"
    }
.end annotation


# static fields
.field public static final j:LTc/j$c;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LTc/j$c;

    .line 2
    .line 3
    invoke-direct {v0}, LTc/j$c;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LTc/j$c;->j:LTc/j$c;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 6

    .line 1
    const-string v4, "registerSelectForReceive(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V"

    .line 2
    .line 3
    const/4 v5, 0x0

    .line 4
    const/4 v1, 0x3

    .line 5
    const-class v2, LTc/j;

    .line 6
    .line 7
    const-string v3, "registerSelectForReceive"

    .line 8
    .line 9
    move-object v0, p0

    .line 10
    invoke-direct/range {v0 .. v5}, Lzc/H;-><init>(ILjava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public bridge synthetic N(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LTc/j;

    .line 2
    .line 3
    check-cast p2, Lcd/m;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2, p3}, LTc/j$c;->n0(LTc/j;Lcd/m;Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    sget-object p1, Lac/T0;->a:Lac/T0;

    .line 9
    .line 10
    return-object p1
.end method

.method public final n0(LTc/j;Lcd/m;Ljava/lang/Object;)V
    .locals 0
    .param p1    # LTc/j;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lcd/m;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Ljava/lang/Object;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LTc/j<",
            "*>;",
            "Lcd/m<",
            "*>;",
            "Ljava/lang/Object;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-static {p1, p2, p3}, LTc/j;->M(LTc/j;Lcd/m;Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method
