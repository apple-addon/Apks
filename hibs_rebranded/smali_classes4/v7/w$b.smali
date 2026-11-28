.class public Lv7/w$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ls7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lv7/w;->u(Lr7/A;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lr7/A;

.field public final synthetic b:Lv7/w;


# direct methods
.method public constructor <init>(Lv7/w;Lr7/A;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lv7/w$b;->b:Lv7/w;

    .line 2
    .line 3
    iput-object p2, p0, Lv7/w$b;->a:Lr7/A;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onCompleted(Ljava/lang/Exception;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lv7/w$b;->a:Lr7/A;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-interface {p1, v0}, Lr7/L;->setClosedCallback(Ls7/a;)V

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, Lv7/w$b;->a:Lr7/A;

    .line 8
    .line 9
    invoke-interface {p1}, Lr7/I;->close()V

    .line 10
    .line 11
    .line 12
    return-void
.end method
