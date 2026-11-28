.class public final LS1/b;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/l<",
        "Lz0/S;",
        "Lz0/Q;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LS1/J;


# direct methods
.method public constructor <init>(LS1/J;)V
    .locals 0

    .line 1
    iput-object p1, p0, LS1/b;->a:LS1/J;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lz0/S;

    .line 2
    .line 3
    iget-object p0, p0, LS1/b;->a:LS1/J;

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/app/Dialog;->show()V

    .line 6
    .line 7
    .line 8
    new-instance p1, LS1/a;

    .line 9
    .line 10
    invoke-direct {p1, p0}, LS1/a;-><init>(LS1/J;)V

    .line 11
    .line 12
    .line 13
    return-object p1
.end method
