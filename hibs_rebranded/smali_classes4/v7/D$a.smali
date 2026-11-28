.class public Lv7/D$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ls7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lv7/D;->e(Lv7/g$c;)Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Ls7/a;

.field public final synthetic b:Lr7/E;

.field public final synthetic c:Lv7/D;


# direct methods
.method public constructor <init>(Lv7/D;Ls7/a;Lr7/E;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lv7/D$a;->c:Lv7/D;

    .line 2
    .line 3
    iput-object p2, p0, Lv7/D$a;->a:Ls7/a;

    .line 4
    .line 5
    iput-object p3, p0, Lv7/D$a;->b:Lr7/E;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onCompleted(Ljava/lang/Exception;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lv7/D$a;->a:Ls7/a;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lr7/b0;->c(Ls7/a;Ljava/lang/Exception;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lv7/D$a;->b:Lr7/E;

    .line 7
    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    invoke-virtual {p1, v0}, Lr7/E;->f(Z)V

    .line 12
    .line 13
    .line 14
    iget-object p1, p0, Lv7/D$a;->b:Lr7/E;

    .line 15
    .line 16
    invoke-virtual {p1, v0}, Lr7/E;->q(I)V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method
