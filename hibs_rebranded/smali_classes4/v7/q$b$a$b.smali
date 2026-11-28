.class public Lv7/q$b$a$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ls7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lv7/q$b$a;->onCompleted(Ljava/lang/Exception;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lv7/q$b$a;


# direct methods
.method public constructor <init>(Lv7/q$b$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lv7/q$b$a$b;->a:Lv7/q$b$a;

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
    .locals 2

    .line 1
    iget-object v0, p0, Lv7/q$b$a$b;->a:Lv7/q$b$a;

    .line 2
    .line 3
    iget-object v0, v0, Lv7/q$b$a;->a:Lr7/A;

    .line 4
    .line 5
    invoke-interface {v0}, Lr7/L;->isOpen()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    if-nez p1, :cond_0

    .line 12
    .line 13
    new-instance p1, Ljava/io/IOException;

    .line 14
    .line 15
    const-string v0, "socket closed before proxy connect response"

    .line 16
    .line 17
    invoke-direct {p1, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    iget-object v0, p0, Lv7/q$b$a$b;->a:Lv7/q$b$a;

    .line 21
    .line 22
    iget-object v1, v0, Lv7/q$b$a;->b:Lv7/q$b;

    .line 23
    .line 24
    iget-object v1, v1, Lv7/q$b;->a:Ls7/b;

    .line 25
    .line 26
    iget-object v0, v0, Lv7/q$b$a;->a:Lr7/A;

    .line 27
    .line 28
    invoke-interface {v1, p1, v0}, Ls7/b;->a(Ljava/lang/Exception;Lr7/A;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method
