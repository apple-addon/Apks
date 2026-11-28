.class public final synthetic Lb0/C1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lz0/t0;

.field public final synthetic b:LQ/k;


# direct methods
.method public synthetic constructor <init>(LQ/k;Lz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lb0/C1;->a:Lz0/t0;

    .line 5
    .line 6
    iput-object p1, p0, Lb0/C1;->b:LQ/k;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, Lz0/S;

    .line 2
    .line 3
    new-instance p1, Lb0/F1;

    .line 4
    .line 5
    iget-object v0, p0, Lb0/C1;->a:Lz0/t0;

    .line 6
    .line 7
    iget-object p0, p0, Lb0/C1;->b:LQ/k;

    .line 8
    .line 9
    invoke-direct {p1, p0, v0}, Lb0/F1;-><init>(LQ/k;Lz0/t0;)V

    .line 10
    .line 11
    .line 12
    return-object p1
.end method
