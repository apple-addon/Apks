.class public Lk9/e$i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lk9/e$u;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lk9/e;->P(Lk9/a;C)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lk9/e;

.field public final synthetic b:C

.field public final synthetic c:Lk9/a;


# direct methods
.method public constructor <init>(Lk9/e;CLk9/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lk9/e$i;->a:Lk9/e;

    .line 2
    .line 3
    iput-char p2, p0, Lk9/e$i;->b:C

    .line 4
    .line 5
    iput-object p3, p0, Lk9/e$i;->c:Lk9/a;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public a(Ll9/i;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lj9/l;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lk9/e$i;->a:Lk9/e;

    .line 2
    .line 3
    iget-object v0, v0, Lk9/e;->a:Ljava/lang/String;

    .line 4
    .line 5
    iget-char v1, p0, Lk9/e$i;->b:C

    .line 6
    .line 7
    iget-object v2, p0, Lk9/e$i;->c:Lk9/a;

    .line 8
    .line 9
    invoke-virtual {p1, v0, v1, v2}, Ll9/i;->H0(Ljava/lang/String;CLk9/a;)V

    .line 10
    .line 11
    .line 12
    const/4 p1, 0x0

    .line 13
    return-object p1
.end method
