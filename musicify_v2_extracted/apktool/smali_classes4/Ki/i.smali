.class public final LKi/i;
.super LKi/h;
.source "MusicApp"

# interfaces
.implements LUi/c;


# instance fields
.field public final b:Ljava/lang/annotation/Annotation;


# direct methods
.method public constructor <init>(Ldj/f;Ljava/lang/annotation/Annotation;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LKi/h;-><init>(Ldj/f;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LKi/i;->b:Ljava/lang/annotation/Annotation;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final getAnnotation()LKi/g;
    .locals 1

    .line 1
    new-instance v0, LKi/g;

    .line 2
    .line 3
    iget-object p0, p0, LKi/i;->b:Ljava/lang/annotation/Annotation;

    .line 4
    .line 5
    invoke-direct {v0, p0}, LKi/g;-><init>(Ljava/lang/annotation/Annotation;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method
