.class public Lx2/a$c;
.super Landroid/os/Handler;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lx2/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lx2/a;


# direct methods
.method public constructor <init>(Lx2/a;Landroid/os/Looper;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lx2/a$c;->a:Lx2/a;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public dispatchMessage(Landroid/os/Message;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lx2/a$c;->a:Lx2/a;

    .line 2
    .line 3
    invoke-virtual {p1}, Lx2/a;->c()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
