.class public final Lf2/q$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lf2/q;->onAttachedToWindow()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lf2/q;


# direct methods
.method public constructor <init>(Lf2/q;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lf2/q$b;->a:Lf2/q;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 0

    .line 1
    iget-object p0, p0, Lf2/q$b;->a:Lf2/q;

    .line 2
    .line 3
    iget-object p0, p0, Lf2/q;->X0:Lf2/q$h;

    .line 4
    .line 5
    invoke-virtual {p0}, Lf2/q$h;->a()V

    .line 6
    .line 7
    .line 8
    return-void
.end method
