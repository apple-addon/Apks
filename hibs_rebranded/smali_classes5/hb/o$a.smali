.class public Lhb/o$a;
.super Lrb/e;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lhb/o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "a"
.end annotation


# instance fields
.field public final synthetic d:Lhb/o;


# direct methods
.method public constructor <init>(Lhb/o;Lhb/w$g;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lhb/o$a;->d:Lhb/o;

    .line 2
    .line 3
    invoke-direct {p0}, Lrb/e;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object p1, p2, Lhb/w$g;->a:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p1, p0, Lrb/e;->a:Ljava/lang/String;

    .line 9
    .line 10
    iget p1, p2, Lhb/w$g;->b:I

    .line 11
    .line 12
    iput p1, p0, Lrb/e;->b:I

    .line 13
    .line 14
    iget-object p1, p2, Lhb/w$g;->c:Ljava/lang/String;

    .line 15
    .line 16
    iput-object p1, p0, Lrb/e;->c:Ljava/lang/String;

    .line 17
    .line 18
    return-void
.end method
