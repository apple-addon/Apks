.class public Lq8/a$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lq8/a$e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lq8/a;->W(Lr8/e;II)[Lr8/p;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:[B

.field public final synthetic b:I

.field public final synthetic c:I

.field public final synthetic d:Lq8/a;


# direct methods
.method public constructor <init>(Lq8/a;[BII)V
    .locals 0

    .line 1
    iput-object p1, p0, Lq8/a$d;->d:Lq8/a;

    .line 2
    .line 3
    iput-object p2, p0, Lq8/a$d;->a:[B

    .line 4
    .line 5
    iput p3, p0, Lq8/a$d;->b:I

    .line 6
    .line 7
    iput p4, p0, Lq8/a$d;->c:I

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public a(I)Ls8/j;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Ls8/k;

    .line 2
    .line 3
    iget-object v1, p0, Lq8/a$d;->a:[B

    .line 4
    .line 5
    iget v2, p0, Lq8/a$d;->b:I

    .line 6
    .line 7
    iget v3, p0, Lq8/a$d;->c:I

    .line 8
    .line 9
    invoke-direct {v0, v1, p1, v2, v3}, Ls8/k;-><init>([BIII)V

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, Lq8/a$d;->d:Lq8/a;

    .line 13
    .line 14
    invoke-static {p1, v0}, Lq8/a;->w(Lq8/a;Lg8/f;)Lg8/g;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    check-cast p1, Ls8/j;

    .line 19
    .line 20
    return-object p1
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "SamrEnumerateUsersInDomain"

    .line 2
    .line 3
    return-object v0
.end method
