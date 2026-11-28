.class public final LR4/g$b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LR4/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field public final a:J

.field public final b:Ljava/lang/String;

.field public final c:Ljava/lang/Object;


# direct methods
.method public constructor <init>(JLjava/lang/String;Ljava/lang/Object;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-wide p1, p0, LR4/g$b;->a:J

    .line 4
    iput-object p3, p0, LR4/g$b;->b:Ljava/lang/String;

    .line 5
    iput-object p4, p0, LR4/g$b;->c:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(JLjava/lang/String;Ljava/lang/Object;LR4/g$a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, LR4/g$b;-><init>(JLjava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method public static synthetic a(LR4/g$b;)J
    .locals 2

    .line 1
    iget-wide v0, p0, LR4/g$b;->a:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public static synthetic b(LR4/g$b;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LR4/g$b;->b:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic c(LR4/g$b;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, LR4/g$b;->c:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method
