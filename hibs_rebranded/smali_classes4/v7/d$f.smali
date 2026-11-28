.class public Lv7/d$f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ls7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lv7/d;->y(Lv7/m;ILv7/d$l;Ly7/a;Lv7/g$g;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lv7/o;

.field public final synthetic b:Lv7/d;


# direct methods
.method public constructor <init>(Lv7/d;Lv7/o;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lv7/d$f;->b:Lv7/d;

    .line 2
    .line 3
    iput-object p2, p0, Lv7/d$f;->a:Lv7/o;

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
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lv7/d$f;->a:Lv7/o;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lv7/o;->N(Ljava/lang/Exception;)V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    iget-object p1, p0, Lv7/d$f;->a:Lv7/o;

    .line 10
    .line 11
    invoke-virtual {p1}, Lv7/o;->Q()V

    .line 12
    .line 13
    .line 14
    :goto_0
    return-void
.end method
