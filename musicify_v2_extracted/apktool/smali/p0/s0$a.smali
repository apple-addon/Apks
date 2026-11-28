.class public final Lp0/s0$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lp0/r;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lp0/s0;->a(ZLK1/g;Lp0/p0;Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lp0/p0;

.field public final synthetic b:Z


# direct methods
.method public constructor <init>(Lp0/p0;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lp0/s0$a;->a:Lp0/p0;

    .line 5
    .line 6
    iput-boolean p2, p0, Lp0/s0$a;->b:Z

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a()J
    .locals 2

    .line 1
    iget-object v0, p0, Lp0/s0$a;->a:Lp0/p0;

    .line 2
    .line 3
    iget-boolean p0, p0, Lp0/s0$a;->b:Z

    .line 4
    .line 5
    invoke-virtual {v0, p0}, Lp0/p0;->l(Z)J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    return-wide v0
.end method
