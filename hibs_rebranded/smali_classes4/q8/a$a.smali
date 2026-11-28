.class public Lq8/a$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lq8/a$e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lq8/a;->J(Lr8/t;I)[Lr8/p;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:[B

.field public final synthetic b:I

.field public final synthetic c:Lq8/a;


# direct methods
.method public constructor <init>(Lq8/a;[BI)V
    .locals 0

    .line 1
    iput-object p1, p0, Lq8/a$a;->c:Lq8/a;

    .line 2
    .line 3
    iput-object p2, p0, Lq8/a$a;->a:[B

    .line 4
    .line 5
    iput p3, p0, Lq8/a$a;->b:I

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public a(I)Ls8/j;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Ls8/e;

    .line 2
    .line 3
    iget-object v1, p0, Lq8/a$a;->a:[B

    .line 4
    .line 5
    iget v2, p0, Lq8/a$a;->b:I

    .line 6
    .line 7
    invoke-direct {v0, v1, p1, v2}, Ls8/e;-><init>([BII)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lq8/a$a;->c:Lq8/a;

    .line 11
    .line 12
    invoke-static {p1, v0}, Lq8/a;->t(Lq8/a;Lg8/f;)Lg8/g;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Ls8/j;

    .line 17
    .line 18
    return-object p1
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "SamrEnumerateDomainsInSamServer"

    .line 2
    .line 3
    return-object v0
.end method
