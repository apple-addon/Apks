.class public final Lg5/c$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/room/F;
.implements Lf5/n;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lg5/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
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
.field public final synthetic a:Lg5/c;


# direct methods
.method public constructor <init>(Lg5/c;)V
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
    iput-object p1, p0, Lg5/c$a;->a:Lg5/c;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/String;Loi/l;Lgi/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lg5/c$a;->a:Lg5/c;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, Lg5/c;->c(Ljava/lang/String;Loi/l;Lgi/c;)Ljava/lang/Object;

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
    iget-object p0, p0, Lg5/c$a;->a:Lg5/c;

    .line 2
    .line 3
    iget-object p0, p0, Lg5/c;->a:Lg5/a;

    .line 4
    .line 5
    return-object p0
.end method
