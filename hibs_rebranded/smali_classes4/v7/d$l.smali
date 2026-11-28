.class public Lv7/d$l;
.super Lu7/Y;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lv7/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "l"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lu7/Y<",
        "Lv7/n;",
        ">;"
    }
.end annotation


# instance fields
.field public k:Lr7/A;

.field public l:Lu7/a;

.field public m:Ljava/lang/Runnable;

.field public final synthetic n:Lv7/d;


# direct methods
.method public constructor <init>(Lv7/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lv7/d$l;->n:Lv7/d;

    invoke-direct {p0}, Lu7/Y;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lv7/d;Lv7/d$a;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lv7/d$l;-><init>(Lv7/d;)V

    return-void
.end method


# virtual methods
.method public cancel()Z
    .locals 2

    .line 1
    invoke-super {p0}, Lu7/Y;->cancel()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    return v0

    .line 9
    :cond_0
    iget-object v0, p0, Lv7/d$l;->k:Lr7/A;

    .line 10
    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    new-instance v1, Ls7/d$a;

    .line 14
    .line 15
    invoke-direct {v1}, Ls7/d$a;-><init>()V

    .line 16
    .line 17
    .line 18
    invoke-interface {v0, v1}, Lr7/I;->m(Ls7/d;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lv7/d$l;->k:Lr7/A;

    .line 22
    .line 23
    invoke-interface {v0}, Lr7/I;->close()V

    .line 24
    .line 25
    .line 26
    :cond_1
    iget-object v0, p0, Lv7/d$l;->l:Lu7/a;

    .line 27
    .line 28
    if-eqz v0, :cond_2

    .line 29
    .line 30
    invoke-interface {v0}, Lu7/a;->cancel()Z

    .line 31
    .line 32
    .line 33
    :cond_2
    const/4 v0, 0x1

    .line 34
    return v0
.end method
