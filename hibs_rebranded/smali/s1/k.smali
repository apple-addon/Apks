.class public final synthetic Ls1/k;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:Ls1/l;

.field public final synthetic b:I

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Ls1/l;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls1/k;->a:Ls1/l;

    .line 5
    .line 6
    iput p2, p0, Ls1/k;->b:I

    .line 7
    .line 8
    iput p3, p0, Ls1/k;->c:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, Ls1/k;->a:Ls1/l;

    .line 2
    .line 3
    iget v1, p0, Ls1/k;->b:I

    .line 4
    .line 5
    iget v2, p0, Ls1/k;->c:I

    .line 6
    .line 7
    invoke-static {v0, v1, v2}, Ls1/l;->a(Ls1/l;II)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method
