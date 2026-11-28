.class public final Lo1/c$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lo1/q0$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo1/c;->r2(Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lo1/c;


# direct methods
.method public constructor <init>(Lo1/c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lo1/c$b;->a:Lo1/c;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final i()V
    .locals 1

    .line 1
    iget-object p0, p0, Lo1/c$b;->a:Lo1/c;

    .line 2
    .line 3
    iget-object v0, p0, Lo1/c;->U:Lm1/A;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/high16 v0, 0x400000

    .line 8
    .line 9
    invoke-static {p0, v0}, Lo1/k;->e(Lo1/j;I)Lo1/d0;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {p0, v0}, Lo1/c;->j(Lm1/A;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method
