.class public Lu4/b$k;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lb9/t;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lu4/b;->L(Lv4/b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lu4/b;


# direct methods
.method public constructor <init>(Lu4/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lu4/b$k;->a:Lu4/b;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private b(Lb9/A;)Z
    .locals 1

    .line 1
    invoke-virtual {p1}, Lb9/A;->o()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const/16 v0, 0x191

    .line 6
    .line 7
    if-ne p1, v0, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 p1, 0x0

    .line 12
    :goto_0
    return p1
.end method


# virtual methods
.method public a(Lb9/t$a;)Lb9/A;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Lb9/t$a;->request()Lb9/y;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {p1, v0}, Lb9/t$a;->a(Lb9/y;)Lb9/A;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-direct {p0, v0}, Lu4/b$k;->b(Lb9/A;)Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    iget-object v1, p0, Lu4/b$k;->a:Lu4/b;

    .line 16
    .line 17
    invoke-static {v1}, Lu4/b;->a(Lu4/b;)Lu4/b$F;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    iget-object v1, p0, Lu4/b$k;->a:Lu4/b;

    .line 24
    .line 25
    invoke-static {v1}, Lu4/b;->a(Lu4/b;)Lu4/b$F;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-interface {p1}, Lb9/t$a;->request()Lb9/y;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-interface {v1, p1}, Lu4/b$F;->a(Lb9/y;)V

    .line 34
    .line 35
    .line 36
    :cond_0
    iget-object p1, p0, Lu4/b$k;->a:Lu4/b;

    .line 37
    .line 38
    const/4 v1, 0x0

    .line 39
    invoke-virtual {p1, v1}, Lu4/b;->f(Lu4/b$E;)V

    .line 40
    .line 41
    .line 42
    :cond_1
    return-object v0
.end method
