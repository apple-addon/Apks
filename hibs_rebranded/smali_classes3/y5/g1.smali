.class public final synthetic Ly5/g1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Ly5/h1;

.field public final synthetic b:Z


# direct methods
.method public synthetic constructor <init>(Ly5/h1;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ly5/g1;->a:Ly5/h1;

    .line 5
    .line 6
    iput-boolean p2, p0, Ly5/g1;->b:Z

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Ly5/g1;->a:Ly5/h1;

    .line 2
    .line 3
    iget-boolean v1, p0, Ly5/g1;->b:Z

    .line 4
    .line 5
    invoke-static {v0, v1}, Ly5/h1;->y1(Ly5/h1;Z)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
