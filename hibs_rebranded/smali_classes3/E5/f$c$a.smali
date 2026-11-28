.class public LE5/f$c$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/helpers/PluginDownloadHelper$PluginDownLoadLisenter;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LE5/f$c;->a(Li4/a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Li4/a;

.field public final synthetic b:LE5/f$c;


# direct methods
.method public constructor <init>(LE5/f$c;Li4/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LE5/f$c$a;->b:LE5/f$c;

    .line 2
    .line 3
    iput-object p2, p0, LE5/f$c$a;->a:Li4/a;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public static synthetic a(LE5/f$c$a;Li4/a;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LE5/f$c$a;->b(Li4/a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final synthetic b(Li4/a;)V
    .locals 1

    .line 1
    iget-object v0, p0, LE5/f$c$a;->b:LE5/f$c;

    .line 2
    .line 3
    iget-object v0, v0, LE5/f$c;->a:LE5/f;

    .line 4
    .line 5
    invoke-static {v0, p1}, LE5/f;->y(LE5/f;Li4/a;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public onFailed()V
    .locals 2

    .line 1
    iget-object v0, p0, LE5/f$c$a;->b:LE5/f$c;

    .line 2
    .line 3
    iget-object v0, v0, LE5/f$c;->a:LE5/f;

    .line 4
    .line 5
    invoke-static {v0}, LE5/f;->x(LE5/f;)Landroid/os/Handler;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/16 v1, 0x66

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onSuccess()V
    .locals 5

    .line 1
    iget-object v0, p0, LE5/f$c$a;->b:LE5/f$c;

    .line 2
    .line 3
    iget-object v0, v0, LE5/f$c;->a:LE5/f;

    .line 4
    .line 5
    invoke-static {v0}, LE5/f;->x(LE5/f;)Landroid/os/Handler;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, LE5/f$c$a;->a:Li4/a;

    .line 10
    .line 11
    new-instance v2, LE5/g;

    .line 12
    .line 13
    invoke-direct {v2, p0, v1}, LE5/g;-><init>(LE5/f$c$a;Li4/a;)V

    .line 14
    .line 15
    .line 16
    const-wide/16 v3, 0x1f4

    .line 17
    .line 18
    invoke-virtual {v0, v2, v3, v4}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 19
    .line 20
    .line 21
    return-void
.end method
