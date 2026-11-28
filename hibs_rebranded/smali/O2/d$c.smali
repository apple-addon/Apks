.class public LO2/d$c;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LO2/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "c"
.end annotation


# instance fields
.field public final a:LO2/e;

.field public final b:Lh3/g;


# direct methods
.method public constructor <init>(Lh3/g;LO2/e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LO2/d$c;->b:Lh3/g;

    .line 5
    .line 6
    iput-object p2, p0, LO2/d$c;->a:LO2/e;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a()V
    .locals 2

    .line 1
    iget-object v0, p0, LO2/d$c;->a:LO2/e;

    .line 2
    .line 3
    iget-object v1, p0, LO2/d$c;->b:Lh3/g;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, LO2/e;->m(Lh3/g;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
