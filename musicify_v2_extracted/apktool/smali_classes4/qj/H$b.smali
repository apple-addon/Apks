.class public final Lqj/H$b;
.super Lqj/H;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lqj/H;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field public final d:Ldj/c;


# direct methods
.method public constructor <init>(Ldj/c;Laj/c;Laj/g;LWi/p;)V
    .locals 1

    .line 1
    const-string v0, "fqName"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "nameResolver"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0, p2, p3, p4}, Lqj/H;-><init>(Laj/c;Laj/g;LEi/b0;)V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lqj/H$b;->d:Ldj/c;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final a()Ldj/c;
    .locals 0

    .line 1
    iget-object p0, p0, Lqj/H$b;->d:Ldj/c;

    .line 2
    .line 3
    return-object p0
.end method
