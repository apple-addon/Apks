.class public final synthetic Lp1/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Ljava/util/List;

.field public final synthetic b:Lp1/g;


# direct methods
.method public synthetic constructor <init>(Ljava/util/List;Lp1/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lp1/f;->a:Ljava/util/List;

    .line 5
    .line 6
    iput-object p2, p0, Lp1/f;->b:Lp1/g;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lp1/f;->a:Ljava/util/List;

    .line 2
    .line 3
    iget-object v1, p0, Lp1/f;->b:Lp1/g;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lp1/g;->a(Ljava/util/List;Lp1/g;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
