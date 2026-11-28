.class public Lv7/o$c;
.super Ls7/d$a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lv7/o;->T()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lv7/o;


# direct methods
.method public constructor <init>(Lv7/o;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lv7/o$c;->a:Lv7/o;

    .line 2
    .line 3
    invoke-direct {p0}, Ls7/d$a;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public w(Lr7/I;Lr7/G;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Ls7/d$a;->w(Lr7/I;Lr7/G;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lv7/o$c;->a:Lv7/o;

    .line 5
    .line 6
    invoke-static {p1}, Lv7/o;->O(Lv7/o;)Lr7/A;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-interface {p1}, Lr7/I;->close()V

    .line 11
    .line 12
    .line 13
    return-void
.end method
