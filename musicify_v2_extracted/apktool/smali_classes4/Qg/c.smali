.class public final synthetic LQg/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LPg/b;


# instance fields
.field public final synthetic a:Lkg/f;


# direct methods
.method public synthetic constructor <init>(Lkg/f;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LQg/c;->a:Lkg/f;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final get()Ljava/lang/Object;
    .locals 1

    .line 1
    new-instance v0, LSg/b;

    .line 2
    .line 3
    iget-object p0, p0, LQg/c;->a:Lkg/f;

    .line 4
    .line 5
    invoke-direct {v0, p0}, LSg/b;-><init>(Lkg/f;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method
