.class public final LK3/c$b;
.super Landroid/database/ContentObserver;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LK3/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "b"
.end annotation


# instance fields
.field public final a:Landroid/content/ContentResolver;

.field public final b:Landroid/net/Uri;

.field public final synthetic c:LK3/c;


# direct methods
.method public constructor <init>(LK3/c;Landroid/os/Handler;Landroid/content/ContentResolver;Landroid/net/Uri;)V
    .locals 0

    .line 1
    iput-object p1, p0, LK3/c$b;->c:LK3/c;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Landroid/database/ContentObserver;-><init>(Landroid/os/Handler;)V

    .line 4
    .line 5
    .line 6
    iput-object p3, p0, LK3/c$b;->a:Landroid/content/ContentResolver;

    .line 7
    .line 8
    iput-object p4, p0, LK3/c$b;->b:Landroid/net/Uri;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onChange(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, LK3/c$b;->c:LK3/c;

    .line 2
    .line 3
    invoke-virtual {p0}, LK3/c;->c()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
