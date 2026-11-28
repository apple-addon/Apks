.class public final LS7/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# static fields
.field public static final e:Ljava/lang/String; = "PostProcess image before displaying [%s]"


# instance fields
.field public final a:LS7/g;

.field public final b:Landroid/graphics/Bitmap;

.field public final c:LS7/h;

.field public final d:Landroid/os/Handler;


# direct methods
.method public constructor <init>(LS7/g;Landroid/graphics/Bitmap;LS7/h;Landroid/os/Handler;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LS7/j;->a:LS7/g;

    .line 5
    .line 6
    iput-object p2, p0, LS7/j;->b:Landroid/graphics/Bitmap;

    .line 7
    .line 8
    iput-object p3, p0, LS7/j;->c:LS7/h;

    .line 9
    .line 10
    iput-object p4, p0, LS7/j;->d:Landroid/os/Handler;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public run()V
    .locals 5

    .line 1
    iget-object v0, p0, LS7/j;->c:LS7/h;

    .line 2
    .line 3
    iget-object v0, v0, LS7/h;->b:Ljava/lang/String;

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    new-array v1, v1, [Ljava/lang/Object;

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    aput-object v0, v1, v2

    .line 10
    .line 11
    const-string v0, "PostProcess image before displaying [%s]"

    .line 12
    .line 13
    invoke-static {v0, v1}, La8/d;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, LS7/j;->c:LS7/h;

    .line 17
    .line 18
    iget-object v0, v0, LS7/h;->e:LS7/c;

    .line 19
    .line 20
    invoke-virtual {v0}, LS7/c;->E()LZ7/a;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    iget-object v1, p0, LS7/j;->b:Landroid/graphics/Bitmap;

    .line 25
    .line 26
    invoke-interface {v0, v1}, LZ7/a;->a(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    new-instance v1, LS7/b;

    .line 31
    .line 32
    iget-object v2, p0, LS7/j;->c:LS7/h;

    .line 33
    .line 34
    iget-object v3, p0, LS7/j;->a:LS7/g;

    .line 35
    .line 36
    sget-object v4, LT7/f;->c:LT7/f;

    .line 37
    .line 38
    invoke-direct {v1, v0, v2, v3, v4}, LS7/b;-><init>(Landroid/graphics/Bitmap;LS7/h;LS7/g;LT7/f;)V

    .line 39
    .line 40
    .line 41
    iget-object v0, p0, LS7/j;->c:LS7/h;

    .line 42
    .line 43
    iget-object v0, v0, LS7/h;->e:LS7/c;

    .line 44
    .line 45
    invoke-virtual {v0}, LS7/c;->L()Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    iget-object v2, p0, LS7/j;->d:Landroid/os/Handler;

    .line 50
    .line 51
    iget-object v3, p0, LS7/j;->a:LS7/g;

    .line 52
    .line 53
    invoke-static {v1, v0, v2, v3}, LS7/i;->t(Ljava/lang/Runnable;ZLandroid/os/Handler;LS7/g;)V

    .line 54
    .line 55
    .line 56
    return-void
.end method
