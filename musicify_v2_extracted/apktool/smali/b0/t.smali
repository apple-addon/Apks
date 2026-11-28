.class public final Lb0/t;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lz0/Q;


# instance fields
.field public final synthetic a:Lb0/d0;

.field public final synthetic b:Lb0/u;


# direct methods
.method public constructor <init>(Lb0/d0;Lb0/u;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lb0/t;->a:Lb0/d0;

    .line 5
    .line 6
    iput-object p2, p0, Lb0/t;->b:Lb0/u;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final dispose()V
    .locals 1

    .line 1
    iget-object v0, p0, Lb0/t;->a:Lb0/d0;

    .line 2
    .line 3
    iget-object p0, p0, Lb0/t;->b:Lb0/u;

    .line 4
    .line 5
    invoke-interface {v0, p0}, Lb0/d0;->b(Landroid/database/ContentObserver;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
