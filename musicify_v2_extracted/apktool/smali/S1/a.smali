.class public final LS1/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lz0/Q;


# instance fields
.field public final synthetic a:LS1/J;


# direct methods
.method public constructor <init>(LS1/J;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LS1/a;->a:LS1/J;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final dispose()V
    .locals 0

    .line 1
    iget-object p0, p0, LS1/a;->a:LS1/J;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/app/Dialog;->dismiss()V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LS1/J;->g:LS1/G;

    .line 7
    .line 8
    invoke-virtual {p0}, Lp1/a;->d()V

    .line 9
    .line 10
    .line 11
    return-void
.end method
