.class public final LUf/T;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LTf/e;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LTf/e<",
        "Ljava/lang/Object;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LUf/X;

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LUf/X;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LUf/T;->a:LUf/X;

    .line 5
    .line 6
    iput-object p2, p0, LUf/T;->b:Ljava/lang/Object;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LUf/T;->a:LUf/X;

    .line 2
    .line 3
    iget-object p0, p0, LUf/X;->a:LTf/e;

    .line 4
    .line 5
    invoke-interface {p0, p1}, LTf/e;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method
