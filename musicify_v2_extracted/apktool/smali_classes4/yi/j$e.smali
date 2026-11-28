.class public final Lyi/j$e;
.super Lyi/j;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lyi/j;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "e"
.end annotation


# instance fields
.field public final a:Lcj/d$b;

.field public final b:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcj/d$b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lyi/j;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lyi/j$e;->a:Lcj/d$b;

    .line 5
    .line 6
    invoke-virtual {p1}, Lcj/d$b;->a()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iput-object p1, p0, Lyi/j$e;->b:Ljava/lang/String;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lyi/j$e;->b:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
