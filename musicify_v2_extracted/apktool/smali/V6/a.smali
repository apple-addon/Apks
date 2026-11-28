.class public final LV6/a;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:I

.field public final b:Ljava/lang/String;

.field public final c:Ljava/lang/String;

.field public final d:Z

.field public final e:I

.field public final f:I


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 8
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(IIILjava/lang/String;Ljava/lang/String;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput p1, p0, LV6/a;->a:I

    .line 3
    iput-object p4, p0, LV6/a;->b:Ljava/lang/String;

    .line 4
    iput-object p5, p0, LV6/a;->c:Ljava/lang/String;

    .line 5
    iput p2, p0, LV6/a;->e:I

    .line 6
    iput p3, p0, LV6/a;->f:I

    .line 7
    iput-boolean p6, p0, LV6/a;->d:Z

    return-void
.end method
