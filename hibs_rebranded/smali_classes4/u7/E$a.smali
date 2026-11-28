.class public Lu7/E$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lu7/E;-><init>(Ljava/util/concurrent/ExecutorService;Lu7/D;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lu7/D;

.field public final synthetic b:Lu7/E;


# direct methods
.method public constructor <init>(Lu7/E;Lu7/D;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lu7/E$a;->b:Lu7/E;

    .line 2
    .line 3
    iput-object p2, p0, Lu7/E$a;->a:Lu7/D;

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
    :try_start_0
    iget-object v0, p0, Lu7/E$a;->b:Lu7/E;

    .line 2
    .line 3
    iget-object v1, p0, Lu7/E$a;->a:Lu7/D;

    .line 4
    .line 5
    invoke-interface {v1}, Lu7/D;->run()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0, v1}, Lu7/Y;->R(Ljava/lang/Object;)Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :catch_0
    move-exception v0

    .line 14
    iget-object v1, p0, Lu7/E$a;->b:Lu7/E;

    .line 15
    .line 16
    invoke-virtual {v1, v0}, Lu7/Y;->O(Ljava/lang/Exception;)Z

    .line 17
    .line 18
    .line 19
    :goto_0
    return-void
.end method
