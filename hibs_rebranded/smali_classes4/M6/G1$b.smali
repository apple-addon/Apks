.class public LM6/G1$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/helpers/SearchOnlineHelper$OnSearchResult;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM6/G1;->V1(Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LM6/G1;


# direct methods
.method public constructor <init>(LM6/G1;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM6/G1$b;->a:LM6/G1;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onSearchFailed(ILjava/lang/Object;I)V
    .locals 0

    .line 1
    return-void
.end method

.method public onSearchResult(ILjava/lang/Object;I)V
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, LM6/G1$b;->a:LM6/G1;

    .line 4
    .line 5
    invoke-static {p1, p2}, LM6/G1;->B1(LM6/G1;Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method
