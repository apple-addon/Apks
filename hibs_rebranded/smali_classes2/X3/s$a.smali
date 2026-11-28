.class public LX3/s$a;
.super LQ3/g$a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LX3/s;->h(LQ3/l;LG3/E;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic b:LQ3/l;

.field public final synthetic c:LX3/s;


# direct methods
.method public constructor <init>(LX3/s;LG3/E;LQ3/l;)V
    .locals 0

    .line 1
    iput-object p1, p0, LX3/s$a;->c:LX3/s;

    .line 2
    .line 3
    iput-object p3, p0, LX3/s$a;->b:LQ3/l;

    .line 4
    .line 5
    invoke-direct {p0, p2}, LQ3/g$a;-><init>(LG3/E;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public s(LG3/j;)LQ3/l;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation

    .line 1
    iget-object p1, p0, LX3/s$a;->b:LQ3/l;

    .line 2
    .line 3
    return-object p1
.end method
