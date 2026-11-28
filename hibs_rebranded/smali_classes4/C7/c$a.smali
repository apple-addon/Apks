.class public LC7/c$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LC7/c;->l(Ljava/lang/Exception;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Ljava/lang/Exception;

.field public final synthetic b:LC7/c;


# direct methods
.method public constructor <init>(LC7/c;Ljava/lang/Exception;)V
    .locals 0

    .line 1
    iput-object p1, p0, LC7/c$a;->b:LC7/c;

    .line 2
    .line 3
    iput-object p2, p0, LC7/c$a;->a:Ljava/lang/Exception;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    iget-object v0, p0, LC7/c$a;->a:Ljava/lang/Exception;

    .line 2
    .line 3
    :try_start_0
    iget-object v1, p0, LC7/c$a;->b:LC7/c;

    .line 4
    .line 5
    iget-object v1, v1, LC7/c;->b:Ljava/io/InputStream;

    .line 6
    .line 7
    invoke-virtual {v1}, Ljava/io/InputStream;->close()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :catch_0
    move-exception v0

    .line 12
    :goto_0
    iget-object v1, p0, LC7/c$a;->b:LC7/c;

    .line 13
    .line 14
    iget-object v1, v1, LC7/c;->h:Ls7/a;

    .line 15
    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    invoke-interface {v1, v0}, Ls7/a;->onCompleted(Ljava/lang/Exception;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method
