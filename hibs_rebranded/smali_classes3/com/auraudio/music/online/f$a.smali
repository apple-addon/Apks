.class public Lcom/auraudio/music/online/f$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/online/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "a"
.end annotation


# instance fields
.field public a:J

.field public b:Lcom/auraudio/music/online/q;

.field public c:Lcom/auraudio/music/online/e;

.field public d:Landroid/os/Handler;

.field public final synthetic e:Lcom/auraudio/music/online/f;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/online/f;Lcom/auraudio/music/online/q;JLcom/auraudio/music/online/e;Landroid/os/Handler;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/online/f$a;->e:Lcom/auraudio/music/online/f;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/online/f$a;->b:Lcom/auraudio/music/online/q;

    .line 7
    .line 8
    iput-object p5, p0, Lcom/auraudio/music/online/f$a;->c:Lcom/auraudio/music/online/e;

    .line 9
    .line 10
    iput-object p6, p0, Lcom/auraudio/music/online/f$a;->d:Landroid/os/Handler;

    .line 11
    .line 12
    iput-wide p3, p0, Lcom/auraudio/music/online/f$a;->a:J

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public a()Lcom/auraudio/music/online/e;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/online/f$a;->c:Lcom/auraudio/music/online/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public b()Landroid/os/Handler;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/online/f$a;->d:Landroid/os/Handler;

    .line 2
    .line 3
    return-object v0
.end method

.method public c()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/auraudio/music/online/f$a;->a:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public d()Lcom/auraudio/music/online/q;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/online/f$a;->b:Lcom/auraudio/music/online/q;

    .line 2
    .line 3
    return-object v0
.end method
