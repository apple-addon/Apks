.class public final Lׅ/h02;
.super Lׅ/cy0;
.source "_"


# instance fields
.field public final synthetic H:Lׅ/j02;

.field public final synthetic Н:Lׅ/k02;


# direct methods
.method public constructor <init>(Lׅ/j02;Lׅ/k02;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/h02;->H:Lׅ/j02;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/h02;->Н:Lׅ/k02;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final i(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/h02;->H:Lׅ/j02;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    iput-boolean v1, v0, Lׅ/j02;->Н:Z

    .line 5
    .line 6
    iget-object v0, p0, Lׅ/h02;->Н:Lׅ/k02;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lׅ/k02;->у(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final j(Landroid/graphics/Typeface;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/h02;->H:Lׅ/j02;

    .line 2
    .line 3
    iget v1, v0, Lׅ/j02;->А:I

    .line 4
    .line 5
    invoke-static {p1, v1}, Landroid/graphics/Typeface;->create(Landroid/graphics/Typeface;I)Landroid/graphics/Typeface;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iput-object p1, v0, Lׅ/j02;->H:Landroid/graphics/Typeface;

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    iput-boolean p1, v0, Lׅ/j02;->Н:Z

    .line 13
    .line 14
    iget-object p1, v0, Lׅ/j02;->H:Landroid/graphics/Typeface;

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    iget-object v1, p0, Lׅ/h02;->Н:Lׅ/k02;

    .line 18
    .line 19
    invoke-virtual {v1, p1, v0}, Lׅ/k02;->К(Landroid/graphics/Typeface;Z)V

    .line 20
    .line 21
    .line 22
    return-void
.end method
