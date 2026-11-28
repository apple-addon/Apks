.class public final Lr7/b0$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ls7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lr7/b0;->g(Ljava/io/InputStream;JLr7/L;Ls7/a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = null
.end annotation


# instance fields
.field public a:Z

.field public final synthetic b:Ls7/a;


# direct methods
.method public constructor <init>(Ls7/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lr7/b0$a;->b:Ls7/a;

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
    iget-boolean v0, p0, Lr7/b0$a;->a:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lr7/b0$a;->a:Z

    .line 8
    .line 9
    iget-object v0, p0, Lr7/b0$a;->b:Ls7/a;

    .line 10
    .line 11
    invoke-interface {v0, p1}, Ls7/a;->onCompleted(Ljava/lang/Exception;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
