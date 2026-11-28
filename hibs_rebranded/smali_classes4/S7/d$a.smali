.class public LS7/d$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LS7/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "a"
.end annotation


# instance fields
.field public a:LS7/g;

.field public b:LS7/i;

.field public c:Ljava/lang/String;

.field public d:Ljava/lang/String;

.field public final synthetic e:LS7/d;


# direct methods
.method public constructor <init>(LS7/d;LS7/g;LS7/i;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LS7/d$a;->e:LS7/d;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, LS7/d$a;->a:LS7/g;

    .line 7
    .line 8
    iput-object p3, p0, LS7/d$a;->b:LS7/i;

    .line 9
    .line 10
    iput-object p4, p0, LS7/d$a;->c:Ljava/lang/String;

    .line 11
    .line 12
    iput-object p5, p0, LS7/d$a;->d:Ljava/lang/String;

    .line 13
    .line 14
    return-void
.end method
