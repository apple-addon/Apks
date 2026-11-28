.class public final LN4/w$a;
.super Landroid/content/BroadcastReceiver;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LN4/w;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LN4/w;


# direct methods
.method public constructor <init>(LN4/w;)V
    .locals 0

    .line 1
    iput-object p1, p0, LN4/w$a;->a:LN4/w;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 0

    .line 1
    iget-object p0, p0, LN4/w$a;->a:LN4/w;

    .line 2
    .line 3
    invoke-virtual {p0}, LN4/w;->a()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
