.class public Lm6/n$h$f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lm6/n$h;->onError(I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lm6/n$h;


# direct methods
.method public constructor <init>(Lm6/n$h;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lm6/n$h$f;->a:Lm6/n$h;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lm6/n$h$f;->a:Lm6/n$h;

    .line 2
    .line 3
    iget-object v0, v0, Lm6/n$h;->a:Lm6/n;

    .line 4
    .line 5
    invoke-static {v0}, Lm6/n;->H1(Lm6/n;)Lo6/e;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lm6/n$h$f;->a:Lm6/n$h;

    .line 12
    .line 13
    iget-object v0, v0, Lm6/n$h;->a:Lm6/n;

    .line 14
    .line 15
    const/4 v1, 0x3

    .line 16
    invoke-static {v0}, Lm6/n;->G1(Lm6/n;)I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    invoke-static {v0, v1, v2}, Lm6/n;->B1(Lm6/n;II)V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
.end method
