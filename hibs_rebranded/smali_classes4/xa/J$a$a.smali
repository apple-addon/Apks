.class public final Lxa/J$a$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lxa/J$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation


# instance fields
.field public final synthetic a:Lxa/J$a;


# direct methods
.method public constructor <init>(Lxa/J$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lxa/J$a$a;->a:Lxa/J$a;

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
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, Lxa/J$a$a;->a:Lxa/J$a;

    .line 2
    .line 3
    iget-object v0, v0, Lxa/J$a;->a:Lorg/reactivestreams/Subscriber;

    .line 4
    .line 5
    invoke-interface {v0}, Lorg/reactivestreams/Subscriber;->onComplete()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lxa/J$a$a;->a:Lxa/J$a;

    .line 9
    .line 10
    iget-object v0, v0, Lxa/J$a;->d:Lja/J$c;

    .line 11
    .line 12
    invoke-interface {v0}, Loa/c;->dispose()V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :catchall_0
    move-exception v0

    .line 17
    iget-object v1, p0, Lxa/J$a$a;->a:Lxa/J$a;

    .line 18
    .line 19
    iget-object v1, v1, Lxa/J$a;->d:Lja/J$c;

    .line 20
    .line 21
    invoke-interface {v1}, Loa/c;->dispose()V

    .line 22
    .line 23
    .line 24
    throw v0
.end method
