.class public LI2/h$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/h;->G(II)Lh3/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lh3/e;

.field public final synthetic b:LI2/h;


# direct methods
.method public constructor <init>(LI2/h;Lh3/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI2/h$a;->b:LI2/h;

    .line 2
    .line 3
    iput-object p2, p0, LI2/h$a;->a:Lh3/e;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    iget-object v0, p0, LI2/h$a;->a:Lh3/e;

    .line 2
    .line 3
    invoke-virtual {v0}, Lh3/e;->isCancelled()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LI2/h$a;->b:LI2/h;

    .line 10
    .line 11
    iget-object v1, p0, LI2/h$a;->a:Lh3/e;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, LI2/h;->F(Lcom/bumptech/glide/request/target/m;)Lcom/bumptech/glide/request/target/m;

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method
