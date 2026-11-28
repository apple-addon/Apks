.class public final Lcom/google/protobuf/F0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/google/protobuf/e0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/protobuf/F0$a;
    }
.end annotation


# instance fields
.field public final a:Lcom/google/protobuf/u0;

.field public final b:Z

.field public final c:[I

.field public final d:[Lcom/google/protobuf/C;

.field public final e:Lcom/google/protobuf/g0;


# direct methods
.method public constructor <init>(Lcom/google/protobuf/u0;Z[I[Lcom/google/protobuf/C;Lcom/google/protobuf/d0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/google/protobuf/F0;->a:Lcom/google/protobuf/u0;

    .line 5
    .line 6
    iput-boolean p2, p0, Lcom/google/protobuf/F0;->b:Z

    .line 7
    .line 8
    iput-object p3, p0, Lcom/google/protobuf/F0;->c:[I

    .line 9
    .line 10
    iput-object p4, p0, Lcom/google/protobuf/F0;->d:[Lcom/google/protobuf/C;

    .line 11
    .line 12
    const-string p1, "defaultInstance"

    .line 13
    .line 14
    invoke-static {p5, p1}, Lcom/google/protobuf/K;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    iput-object p5, p0, Lcom/google/protobuf/F0;->e:Lcom/google/protobuf/g0;

    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/google/protobuf/F0;->b:Z

    .line 2
    .line 3
    return p0
.end method

.method public final b()Lcom/google/protobuf/g0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/F0;->e:Lcom/google/protobuf/g0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final c()Lcom/google/protobuf/u0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/protobuf/F0;->a:Lcom/google/protobuf/u0;

    .line 2
    .line 3
    return-object p0
.end method
