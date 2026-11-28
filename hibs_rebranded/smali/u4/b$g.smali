.class public Lu4/b$g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lb9/f;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lu4/b;->E(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Lu4/b$G;)V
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
    iput-object p1, p0, Lu4/b$g;->b:Lu4/b;

    .line 2
    .line 3
    iput-object p2, p0, Lu4/b$g;->a:Lu4/b$G;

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
    iget-object p1, p0, Lu4/b$g;->a:Lu4/b$G;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-interface {p1, p2}, Lu4/b$G;->onFailure(Ljava/lang/Exception;)V

    .line 6
    .line 7
    .line 8
    :cond_0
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
    iget-object v0, p0, Lu4/b$g;->b:Lu4/b;

    .line 2
    .line 3
    invoke-static {v0}, Lu4/b;->b(Lu4/b;)Lv4/b;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Lu4/b$g$a;

    .line 8
    .line 9
    invoke-direct {v1, p0}, Lu4/b$g$a;-><init>(Lu4/b$g;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v1}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v0, p1, v1}, Lv4/b;->C(Lb9/A;Ljava/lang/reflect/Type;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    check-cast p1, Ljava/util/List;

    .line 21
    .line 22
    iget-object v0, p0, Lu4/b$g;->a:Lu4/b$G;

    .line 23
    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    invoke-interface {v0, p1}, Lu4/b$G;->onResponse(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :catch_0
    move-exception p1

    .line 31
    iget-object v0, p0, Lu4/b$g;->a:Lu4/b$G;

    .line 32
    .line 33
    if-eqz v0, :cond_0

    .line 34
    .line 35
    invoke-interface {v0, p1}, Lu4/b$G;->onFailure(Ljava/lang/Exception;)V

    .line 36
    .line 37
    .line 38
    :cond_0
    :goto_0
    return-void
.end method
