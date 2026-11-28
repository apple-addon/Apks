.class public final Li1/A;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lr1/o;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lr1/o;)V
    .locals 1
    .param p1    # Lr1/o;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .line 1
    const-string v0, "id"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Li1/A;->a:Lr1/o;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a()Lr1/o;
    .locals 1
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    iget-object v0, p0, Li1/A;->a:Lr1/o;

    .line 2
    .line 3
    return-object v0
.end method
