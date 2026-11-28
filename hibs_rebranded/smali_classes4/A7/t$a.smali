.class public LA7/t$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ly7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LA7/t;->K(LA7/v;LA7/c;LA7/e;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LA7/e;

.field public final synthetic b:LA7/t;


# direct methods
.method public constructor <init>(LA7/t;LA7/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LA7/t$a;->b:LA7/t;

    .line 2
    .line 3
    iput-object p2, p0, LA7/t$a;->a:LA7/e;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Exception;Lv7/n;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object p2, p0, LA7/t$a;->a:LA7/e;

    .line 4
    .line 5
    const/16 v0, 0x1f4

    .line 6
    .line 7
    invoke-interface {p2, v0}, LA7/e;->code(I)LA7/e;

    .line 8
    .line 9
    .line 10
    iget-object p2, p0, LA7/t$a;->a:LA7/e;

    .line 11
    .line 12
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-interface {p2, p1}, LA7/e;->send(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    iget-object p1, p0, LA7/t$a;->a:LA7/e;

    .line 21
    .line 22
    invoke-interface {p1, p2}, LA7/e;->proxy(Lv7/n;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method
