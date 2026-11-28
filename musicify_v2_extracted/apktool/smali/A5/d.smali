.class public final LA5/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LA5/b;


# direct methods
.method public constructor <init>(LA5/b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LA5/d;->a:LA5/b;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object p0, p0, LA5/d;->a:LA5/b;

    .line 3
    .line 4
    iput-boolean v0, p0, LA5/b;->j:Z

    .line 5
    .line 6
    invoke-virtual {p0}, LA5/b;->z()V

    .line 7
    .line 8
    .line 9
    return-void
.end method
