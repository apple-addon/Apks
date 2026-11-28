.class public LN6/I$d;
.super Landroid/database/ContentObserver;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LN6/I;->L()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LN6/I;


# direct methods
.method public constructor <init>(LN6/I;Landroid/os/Handler;)V
    .locals 0

    .line 1
    iput-object p1, p0, LN6/I$d;->a:LN6/I;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Landroid/database/ContentObserver;-><init>(Landroid/os/Handler;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onChange(Z)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/database/ContentObserver;->onChange(Z)V

    .line 2
    const-string p1, "###onChanged hide"

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 3
    iget-object p1, p0, LN6/I$d;->a:LN6/I;

    invoke-static {p1}, LN6/I;->s(LN6/I;)V

    return-void
.end method

.method public onChange(ZLandroid/net/Uri;)V
    .locals 0
    .param p2    # Landroid/net/Uri;
        .annotation build Lf/Q;
        .end annotation
    .end param

    .line 4
    invoke-super {p0, p1, p2}, Landroid/database/ContentObserver;->onChange(ZLandroid/net/Uri;)V

    .line 5
    const-string p1, "###onChanged hide"

    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 6
    iget-object p1, p0, LN6/I$d;->a:LN6/I;

    invoke-static {p1}, LN6/I;->s(LN6/I;)V

    return-void
.end method
