.class public LM6/L0$i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lt5/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LM6/L0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "i"
.end annotation


# instance fields
.field public final synthetic a:LM6/L0;


# direct methods
.method public constructor <init>(LM6/L0;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM6/L0$i;->a:LM6/L0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(LM6/L0;LM6/L0$a;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, LM6/L0$i;-><init>(LM6/L0;)V

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    iget-object p1, p0, LM6/L0$i;->a:LM6/L0;

    .line 2
    .line 3
    invoke-static {p1, p2}, LM6/L0;->w1(LM6/L0;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public b(ILjava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, LM6/L0$i;->a:LM6/L0;

    .line 2
    .line 3
    invoke-static {v0, p1, p2, p3}, LM6/L0;->S1(LM6/L0;ILjava/lang/String;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public c(ILjava/lang/String;Z)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->getInstance()Lcom/auraudio/music/tools/HiByLinkSettingUtils;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, LM6/L0$i;->a:LM6/L0;

    .line 6
    .line 7
    invoke-static {v1}, LM6/L0;->x1(LM6/L0;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    if-eqz p3, :cond_0

    .line 12
    .line 13
    const-string p3, "1"

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const-string p3, "0"

    .line 17
    .line 18
    :goto_0
    invoke-virtual {v0, v1, p2, p3}, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->setValue(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z

    .line 19
    .line 20
    .line 21
    iget-object p2, p0, LM6/L0$i;->a:LM6/L0;

    .line 22
    .line 23
    invoke-static {p2}, LM6/L0;->z1(LM6/L0;)LO6/k;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    iget-object p3, p0, LM6/L0$i;->a:LM6/L0;

    .line 28
    .line 29
    invoke-static {p3}, LM6/L0;->x1(LM6/L0;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p3

    .line 33
    invoke-virtual {p2, p1, p3}, LO6/k;->B(ILjava/lang/String;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method
