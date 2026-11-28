.class public final Lw0/u1$c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lw0/u1;->a(Lw0/q4;Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/a<",
        "LV0/y;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lw0/q4;


# direct methods
.method public constructor <init>(Lw0/q4;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/u1$c;->a:Lw0/q4;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 5

    .line 1
    iget-object p0, p0, Lw0/u1$c;->a:Lw0/q4;

    .line 2
    .line 3
    iget-object p0, p0, Lw0/q4;->j:Lw0/j6;

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    sget-object v0, LI/D;->c:LI/w;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-virtual {v0, v1}, LI/w;->a(F)F

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    iget-wide v1, p0, Lw0/j6;->a:J

    .line 16
    .line 17
    iget-wide v3, p0, Lw0/j6;->b:J

    .line 18
    .line 19
    invoke-static {v1, v2, v3, v4, v0}, LF3/m;->C(JJF)J

    .line 20
    .line 21
    .line 22
    move-result-wide v0

    .line 23
    new-instance p0, LV0/y;

    .line 24
    .line 25
    invoke-direct {p0, v0, v1}, LV0/y;-><init>(J)V

    .line 26
    .line 27
    .line 28
    return-object p0
.end method
