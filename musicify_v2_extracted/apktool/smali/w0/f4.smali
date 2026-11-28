.class public final synthetic Lw0/f4;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:LO1/c;

.field public final synthetic b:F


# direct methods
.method public synthetic constructor <init>(FLO1/c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lw0/f4;->a:LO1/c;

    .line 5
    .line 6
    iput p1, p0, Lw0/f4;->b:F

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lw0/f4;->a:LO1/c;

    .line 2
    .line 3
    iget p0, p0, Lw0/f4;->b:F

    .line 4
    .line 5
    invoke-interface {v0, p0}, LO1/c;->A1(F)F

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method
