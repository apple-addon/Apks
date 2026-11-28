.class public final synthetic Landroidx/fragment/app/g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroidx/fragment/app/d0$b;

.field public final synthetic b:Landroidx/fragment/app/d0$b;

.field public final synthetic c:Z

.field public final synthetic d:LF/a;


# direct methods
.method public synthetic constructor <init>(Landroidx/fragment/app/d0$b;Landroidx/fragment/app/d0$b;ZLF/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/fragment/app/g;->a:Landroidx/fragment/app/d0$b;

    .line 5
    .line 6
    iput-object p2, p0, Landroidx/fragment/app/g;->b:Landroidx/fragment/app/d0$b;

    .line 7
    .line 8
    iput-boolean p3, p0, Landroidx/fragment/app/g;->c:Z

    .line 9
    .line 10
    iput-object p4, p0, Landroidx/fragment/app/g;->d:LF/a;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/g;->d:LF/a;

    .line 2
    .line 3
    iget-object v1, p0, Landroidx/fragment/app/g;->a:Landroidx/fragment/app/d0$b;

    .line 4
    .line 5
    iget-object v2, p0, Landroidx/fragment/app/g;->b:Landroidx/fragment/app/d0$b;

    .line 6
    .line 7
    iget-boolean p0, p0, Landroidx/fragment/app/g;->c:Z

    .line 8
    .line 9
    iget-object v1, v1, Landroidx/fragment/app/d0$b;->c:Landroidx/fragment/app/o;

    .line 10
    .line 11
    iget-object v2, v2, Landroidx/fragment/app/d0$b;->c:Landroidx/fragment/app/o;

    .line 12
    .line 13
    invoke-static {v1, v2, p0, v0}, Landroidx/fragment/app/T;->a(Landroidx/fragment/app/o;Landroidx/fragment/app/o;ZLF/a;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
