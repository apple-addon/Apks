.class public final synthetic Lbe/M;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lbe/P;

.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Lbe/P;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lbe/M;->a:Lbe/P;

    .line 5
    .line 6
    iput p2, p0, Lbe/M;->b:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final synthetic run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lbe/M;->a:Lbe/P;

    .line 2
    .line 3
    iget-object v0, v0, Lbe/P;->f:Lbe/Q;

    .line 4
    .line 5
    iget-object v0, v0, Lbe/Q;->E:Lce/W;

    .line 6
    .line 7
    iget p0, p0, Lbe/M;->b:I

    .line 8
    .line 9
    invoke-virtual {v0, p0}, Lce/W;->onApplicationDisconnected(I)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
