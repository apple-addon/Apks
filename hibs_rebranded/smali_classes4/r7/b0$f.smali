.class public final Lr7/b0$f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ls7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lr7/b0;->i(Lr7/I;Lr7/L;Ls7/a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = null
.end annotation


# instance fields
.field public final synthetic a:Ls7/a;


# direct methods
.method public constructor <init>(Ls7/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lr7/b0$f;->a:Ls7/a;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onCompleted(Ljava/lang/Exception;)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    new-instance p1, Ljava/io/IOException;

    .line 4
    .line 5
    const-string v0, "sink was closed before emitter ended"

    .line 6
    .line 7
    invoke-direct {p1, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    iget-object v0, p0, Lr7/b0$f;->a:Ls7/a;

    .line 11
    .line 12
    invoke-interface {v0, p1}, Ls7/a;->onCompleted(Ljava/lang/Exception;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
