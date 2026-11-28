.class public Lj9/g;
.super Lj9/l;
.source "SourceFile"


# static fields
.field private static final serialVersionUID:J = 0x4fcb2db4e6c2e197L


# instance fields
.field public transient b:Lj9/k;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lj9/l;-><init>()V

    return-void
.end method

.method public constructor <init>(Lj9/k;Lj9/m;)V
    .locals 0

    .line 3
    invoke-direct {p0, p2}, Lj9/l;-><init>(Lj9/m;)V

    .line 4
    iput-object p1, p0, Lj9/g;->b:Lj9/k;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lj9/l;-><init>(Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public b()Lj9/k;
    .locals 1

    .line 1
    iget-object v0, p0, Lj9/g;->b:Lj9/k;

    .line 2
    .line 3
    return-object v0
.end method
