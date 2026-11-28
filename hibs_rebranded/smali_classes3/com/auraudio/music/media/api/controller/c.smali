.class public final synthetic Lcom/auraudio/music/media/api/controller/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ls7/d;


# instance fields
.field public final synthetic a:[Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>([Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/media/api/controller/c;->a:[Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final w(Lr7/I;Lr7/G;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/media/api/controller/c;->a:[Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {v0, p1, p2}, Lcom/auraudio/music/media/api/controller/FileController;->d([Ljava/lang/String;Lr7/I;Lr7/G;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
