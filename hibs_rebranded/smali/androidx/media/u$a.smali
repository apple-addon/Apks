.class public final Landroidx/media/u$a;
.super Landroid/media/VolumeProvider;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/media/u;->a(IIILandroidx/media/u$b;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroidx/media/u$b;


# direct methods
.method public constructor <init>(IIILandroidx/media/u$b;)V
    .locals 0

    .line 1
    iput-object p4, p0, Landroidx/media/u$a;->a:Landroidx/media/u$b;

    .line 2
    .line 3
    invoke-direct {p0, p1, p2, p3}, Landroid/media/VolumeProvider;-><init>(III)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onAdjustVolume(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/media/u$a;->a:Landroidx/media/u$b;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Landroidx/media/u$b;->b(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onSetVolumeTo(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/media/u$a;->a:Landroidx/media/u$b;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Landroidx/media/u$b;->a(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
