.class public Lu4/b$d;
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
    iput-object p1, p0, Lu4/b$d;->b:Lu4/b;

    .line 2
    .line 3
    iput-object p2, p0, Lu4/b$d;->a:Lu4/b$G;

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
    iget-object p1, p0, Lu4/b$d;->a:Lu4/b$G;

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
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    :try_start_0
    iget-object p1, p0, Lu4/b$d;->a:Lu4/b$G;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    new-instance v0, Ly4/r;

    .line 6
    .line 7
    invoke-direct {v0}, Ly4/r;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-interface {p1, v0}, Lu4/b$G;->onResponse(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :catchall_0
    move-exception p1

    .line 15
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 16
    .line 17
    .line 18
    :cond_0
    :goto_0
    return-void
.end method
