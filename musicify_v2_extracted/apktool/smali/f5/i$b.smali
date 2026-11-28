.class public final Lf5/i$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/room/F;
.implements Lf5/n;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lf5/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Landroidx/room/F<",
        "TT;>;",
        "Lf5/n;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lf5/i;


# direct methods
.method public constructor <init>(Lf5/i;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lf5/i$b;->a:Lf5/i;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/String;Loi/l;Lgi/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lf5/i$b;->a:Lf5/i;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, Lf5/i;->c(Ljava/lang/String;Loi/l;Lgi/c;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final d()Lo5/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lf5/i$b;->a:Lf5/i;

    .line 2
    .line 3
    iget-object p0, p0, Lf5/i;->a:Lf5/e;

    .line 4
    .line 5
    return-object p0
.end method
