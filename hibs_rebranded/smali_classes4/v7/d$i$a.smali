.class public Lv7/d$i$a;
.super LC7/d;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lv7/d$i;->a(Ljava/lang/Exception;Lv7/n;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic b:Lv7/n;

.field public final synthetic c:J

.field public final synthetic d:Lv7/d$i;


# direct methods
.method public constructor <init>(Lv7/d$i;Ljava/io/OutputStream;Lv7/n;J)V
    .locals 0

    .line 1
    iput-object p1, p0, Lv7/d$i$a;->d:Lv7/d$i;

    .line 2
    .line 3
    iput-object p3, p0, Lv7/d$i$a;->b:Lv7/n;

    .line 4
    .line 5
    iput-wide p4, p0, Lv7/d$i$a;->c:J

    .line 6
    .line 7
    invoke-direct {p0, p2}, LC7/d;-><init>(Ljava/io/OutputStream;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public w(Lr7/I;Lr7/G;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lv7/d$i$a;->d:Lv7/d$i;

    .line 2
    .line 3
    iget-wide v1, v0, Lv7/d$i;->a:J

    .line 4
    .line 5
    invoke-virtual {p2}, Lr7/G;->P()I

    .line 6
    .line 7
    .line 8
    move-result v3

    .line 9
    int-to-long v3, v3

    .line 10
    add-long/2addr v1, v3

    .line 11
    iput-wide v1, v0, Lv7/d$i;->a:J

    .line 12
    .line 13
    invoke-super {p0, p1, p2}, LC7/d;->w(Lr7/I;Lr7/G;)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, Lv7/d$i$a;->d:Lv7/d$i;

    .line 17
    .line 18
    iget-object v0, p1, Lv7/d$i;->f:Lv7/d;

    .line 19
    .line 20
    iget-object v1, p1, Lv7/d$i;->d:Lv7/d$k;

    .line 21
    .line 22
    iget-object v2, p0, Lv7/d$i$a;->b:Lv7/n;

    .line 23
    .line 24
    iget-wide v3, p1, Lv7/d$i;->a:J

    .line 25
    .line 26
    iget-wide v5, p0, Lv7/d$i$a;->c:J

    .line 27
    .line 28
    invoke-static/range {v0 .. v6}, Lv7/d;->f(Lv7/d;Ly7/b;Lv7/n;JJ)V

    .line 29
    .line 30
    .line 31
    return-void
.end method
