.class public LI2/n$e;
.super Lcom/bumptech/glide/request/target/b;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LI2/n;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "e"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/bumptech/glide/request/target/b<",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# instance fields
.field public a:I

.field public b:I


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/bumptech/glide/request/target/b;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(LI2/n$a;)V
    .locals 0

    .line 2
    invoke-direct {p0}, LI2/n$e;-><init>()V

    return-void
.end method

.method public static synthetic a(LI2/n$e;I)I
    .locals 0

    .line 1
    iput p1, p0, LI2/n$e;->b:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic b(LI2/n$e;I)I
    .locals 0

    .line 1
    iput p1, p0, LI2/n$e;->a:I

    .line 2
    .line 3
    return p1
.end method


# virtual methods
.method public getSize(Lcom/bumptech/glide/request/target/k;)V
    .locals 2

    .line 1
    iget v0, p0, LI2/n$e;->b:I

    .line 2
    .line 3
    iget v1, p0, LI2/n$e;->a:I

    .line 4
    .line 5
    invoke-interface {p1, v0, v1}, Lcom/bumptech/glide/request/target/k;->c(II)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public onResourceReady(Ljava/lang/Object;Li3/c;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Li3/c<",
            "-",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    return-void
.end method
