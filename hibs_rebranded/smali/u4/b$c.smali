.class public Lu4/b$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lb9/f;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lu4/b;->K(Ljava/lang/String;Ljava/lang/String;ZLu4/b$G;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lu4/b$G;

.field public final synthetic b:Lu4/b;


# direct methods
.method public constructor <init>(Lu4/b;Lu4/b$G;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lu4/b$c;->b:Lu4/b;

    .line 2
    .line 3
    iput-object p2, p0, Lu4/b$c;->a:Lu4/b$G;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onFailure(Lb9/y;Ljava/io/IOException;)V
    .locals 0

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    invoke-virtual {p2}, Ljava/lang/Throwable;->printStackTrace()V

    .line 4
    .line 5
    .line 6
    :cond_0
    iget-object p1, p0, Lu4/b$c;->a:Lu4/b$G;

    .line 7
    .line 8
    if-eqz p1, :cond_1

    .line 9
    .line 10
    invoke-interface {p1, p2}, Lu4/b$G;->onFailure(Ljava/lang/Exception;)V

    .line 11
    .line 12
    .line 13
    :cond_1
    return-void
.end method

.method public onResponse(Lb9/A;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    :try_start_0
    iget-object v0, p0, Lu4/b$c;->b:Lu4/b;

    .line 2
    .line 3
    invoke-static {v0}, Lu4/b;->b(Lu4/b;)Lv4/b;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-class v1, Ly4/r;

    .line 8
    .line 9
    invoke-virtual {v0, p1, v1}, Lv4/b;->C(Lb9/A;Ljava/lang/reflect/Type;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    check-cast p1, Ly4/r;

    .line 14
    .line 15
    iget-object v0, p0, Lu4/b$c;->a:Lu4/b$G;

    .line 16
    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    invoke-interface {v0, p1}, Lu4/b$G;->onResponse(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :catch_0
    move-exception p1

    .line 24
    iget-object v0, p0, Lu4/b$c;->a:Lu4/b$G;

    .line 25
    .line 26
    if-eqz v0, :cond_0

    .line 27
    .line 28
    invoke-interface {v0, p1}, Lu4/b$G;->onFailure(Ljava/lang/Exception;)V

    .line 29
    .line 30
    .line 31
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 32
    .line 33
    .line 34
    :cond_1
    :goto_0
    return-void
.end method
