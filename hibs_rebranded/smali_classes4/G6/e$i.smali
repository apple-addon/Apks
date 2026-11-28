.class public LG6/e$i;
.super LG6/i;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LG6/e;->x(Ljava/lang/String;LG6/e$n;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic b:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/Object;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p2, p0, LG6/e$i;->b:Ljava/lang/String;

    .line 2
    .line 3
    invoke-direct {p0, p1}, LG6/i;-><init>(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a()V
    .locals 2

    .line 1
    iget-object v0, p0, LG6/e$i;->b:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p0}, LG6/i;->b()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    check-cast v1, LG6/e$n;

    .line 8
    .line 9
    invoke-static {v0, v1}, LG6/e;->x(Ljava/lang/String;LG6/e$n;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
