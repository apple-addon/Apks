.class public final Lv2/c$c;
.super Lv2/c$b;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lv2/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "c"
.end annotation


# instance fields
.field public final b:Z


# direct methods
.method public constructor <init>(Lv2/c$a;Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lv2/c$b;-><init>(Lv2/c$a;)V

    .line 2
    .line 3
    .line 4
    iput-boolean p2, p0, Lv2/c$c;->b:Z

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lv2/c$c;->b:Z

    .line 2
    .line 3
    return p0
.end method
