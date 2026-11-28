.class public final synthetic LJ4/J2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJ4/G2$e;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LJ4/J2;->a:I

    .line 5
    .line 6
    iput p2, p0, LJ4/J2;->b:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final c(LJ4/q2$d;I)V
    .locals 1

    .line 1
    iget v0, p0, LJ4/J2;->a:I

    .line 2
    .line 3
    iget p0, p0, LJ4/J2;->b:I

    .line 4
    .line 5
    invoke-interface {p1, p2, v0, p0}, LJ4/q2$d;->y(III)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
