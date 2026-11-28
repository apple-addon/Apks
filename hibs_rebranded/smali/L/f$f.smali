.class public final LL/f$f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LL/f$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LL/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "f"
.end annotation


# instance fields
.field public final a:LZ/g;
    .annotation build Lf/O;
    .end annotation
.end field

.field public final b:I

.field public final c:I

.field public final d:Ljava/lang/String;
    .annotation build Lf/Q;
    .end annotation
.end field


# direct methods
.method public constructor <init>(LZ/g;II)V
    .locals 1
    .param p1    # LZ/g;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, p3, v0}, LL/f$f;-><init>(LZ/g;IILjava/lang/String;)V

    return-void
.end method

.method public constructor <init>(LZ/g;IILjava/lang/String;)V
    .locals 0
    .param p1    # LZ/g;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p4    # Ljava/lang/String;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .annotation build Lf/c0;
        value = {
            .enum Lf/c0$a;->a:Lf/c0$a;
        }
    .end annotation

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, LL/f$f;->a:LZ/g;

    .line 5
    iput p2, p0, LL/f$f;->c:I

    .line 6
    iput p3, p0, LL/f$f;->b:I

    .line 7
    iput-object p4, p0, LL/f$f;->d:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public a()I
    .locals 1

    .line 1
    iget v0, p0, LL/f$f;->c:I

    .line 2
    .line 3
    return v0
.end method

.method public b()LZ/g;
    .locals 1
    .annotation build Lf/O;
    .end annotation

    .line 1
    iget-object v0, p0, LL/f$f;->a:LZ/g;

    .line 2
    .line 3
    return-object v0
.end method

.method public c()Ljava/lang/String;
    .locals 1
    .annotation build Lf/Q;
    .end annotation

    .annotation build Lf/c0;
        value = {
            .enum Lf/c0$a;->a:Lf/c0$a;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LL/f$f;->d:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public d()I
    .locals 1

    .line 1
    iget v0, p0, LL/f$f;->b:I

    .line 2
    .line 3
    return v0
.end method
