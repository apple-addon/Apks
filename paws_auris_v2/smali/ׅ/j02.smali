.class public final Lׅ/j02;
.super Lׅ/pl2;
.source "_"


# instance fields
.field public final synthetic p:Lׅ/s52;

.field public final synthetic О:Lׅ/k02;


# direct methods
.method public constructor <init>(Lׅ/k02;Lׅ/s52;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/j02;->О:Lׅ/k02;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/j02;->p:Lׅ/s52;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final h(I)V
    .locals 1

    .line 1
    iget-object p1, p0, Lׅ/j02;->О:Lׅ/k02;

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    iput-boolean v0, p1, Lׅ/k02;->K:Z

    .line 5
    .line 6
    iget-object p1, p0, Lׅ/j02;->p:Lׅ/s52;

    .line 7
    .line 8
    iget-object v0, p1, Lׅ/s52;->B:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, Landroid/graphics/Typeface;

    .line 11
    .line 12
    invoke-virtual {p1, v0}, Lׅ/s52;->В(Landroid/graphics/Typeface;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final i(Landroid/graphics/Typeface;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/j02;->О:Lׅ/k02;

    .line 2
    .line 3
    iget v1, v0, Lׅ/k02;->А:I

    .line 4
    .line 5
    invoke-static {p1, v1}, Landroid/graphics/Typeface;->create(Landroid/graphics/Typeface;I)Landroid/graphics/Typeface;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iput-object p1, v0, Lׅ/k02;->Н:Landroid/graphics/Typeface;

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    iput-boolean p1, v0, Lׅ/k02;->K:Z

    .line 13
    .line 14
    iget-object p1, p0, Lׅ/j02;->p:Lׅ/s52;

    .line 15
    .line 16
    iget-object v0, v0, Lׅ/k02;->Н:Landroid/graphics/Typeface;

    .line 17
    .line 18
    invoke-virtual {p1, v0}, Lׅ/s52;->В(Landroid/graphics/Typeface;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method
