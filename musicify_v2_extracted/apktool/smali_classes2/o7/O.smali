.class public final synthetic Lo7/O;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lq8/M3;

.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Lq8/M3;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lo7/O;->a:Lq8/M3;

    .line 5
    .line 6
    iput p2, p0, Lo7/O;->b:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lo7/O;->a:Lq8/M3;

    .line 2
    .line 3
    iget p0, p0, Lo7/O;->b:I

    .line 4
    .line 5
    invoke-static {v0, p0}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->X(Lq8/M3;I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
