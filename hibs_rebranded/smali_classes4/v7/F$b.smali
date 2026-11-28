.class public Lv7/F$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ls7/d;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lv7/F;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lv7/F;


# direct methods
.method public constructor <init>(Lv7/F;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lv7/F$b;->a:Lv7/F;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public w(Lr7/I;Lr7/G;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lv7/F$b;->a:Lv7/F;

    .line 2
    .line 3
    invoke-virtual {p2}, Lr7/G;->h()B

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    invoke-static {p1, p2}, Lv7/F;->b(Lv7/F;B)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lv7/F$b;->a:Lv7/F;

    .line 11
    .line 12
    invoke-virtual {p1}, Lv7/F;->E()V

    .line 13
    .line 14
    .line 15
    return-void
.end method
