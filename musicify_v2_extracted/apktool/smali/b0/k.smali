.class public final synthetic Lb0/k;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ll0/o;


# instance fields
.field public final synthetic a:Lz0/t0;


# direct methods
.method public synthetic constructor <init>(Lz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lb0/k;->a:Lz0/t0;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(II)I
    .locals 0

    .line 1
    iget-object p0, p0, Lb0/k;->a:Lz0/t0;

    .line 2
    .line 3
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/lang/Character;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/lang/Character;->charValue()C

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method
