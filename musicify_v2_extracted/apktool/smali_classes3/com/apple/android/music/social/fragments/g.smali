.class public final synthetic Lcom/apple/android/music/social/fragments/g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/social/fragments/SocialEditProfileOptionsFragment;

.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Ljava/lang/Float;

.field public final synthetic e:Loi/a;

.field public final synthetic f:I

.field public final synthetic g:I


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/social/fragments/SocialEditProfileOptionsFragment;ILjava/lang/String;Ljava/lang/Float;Loi/a;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/social/fragments/g;->a:Lcom/apple/android/music/social/fragments/SocialEditProfileOptionsFragment;

    .line 5
    .line 6
    iput p2, p0, Lcom/apple/android/music/social/fragments/g;->b:I

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/social/fragments/g;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/social/fragments/g;->d:Ljava/lang/Float;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/social/fragments/g;->e:Loi/a;

    .line 13
    .line 14
    iput p6, p0, Lcom/apple/android/music/social/fragments/g;->f:I

    .line 15
    .line 16
    iput p7, p0, Lcom/apple/android/music/social/fragments/g;->g:I

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    move-object v5, p1

    .line 2
    check-cast v5, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Integer;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    sget p1, Lcom/apple/android/music/social/fragments/SocialEditProfileOptionsFragment;->g:F

    .line 10
    .line 11
    iget p1, p0, Lcom/apple/android/music/social/fragments/g;->f:I

    .line 12
    .line 13
    or-int/lit8 p1, p1, 0x1

    .line 14
    .line 15
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 16
    .line 17
    .line 18
    move-result v6

    .line 19
    iget-object v4, p0, Lcom/apple/android/music/social/fragments/g;->e:Loi/a;

    .line 20
    .line 21
    iget v7, p0, Lcom/apple/android/music/social/fragments/g;->g:I

    .line 22
    .line 23
    iget-object v0, p0, Lcom/apple/android/music/social/fragments/g;->a:Lcom/apple/android/music/social/fragments/SocialEditProfileOptionsFragment;

    .line 24
    .line 25
    iget v1, p0, Lcom/apple/android/music/social/fragments/g;->b:I

    .line 26
    .line 27
    iget-object v2, p0, Lcom/apple/android/music/social/fragments/g;->c:Ljava/lang/String;

    .line 28
    .line 29
    iget-object v3, p0, Lcom/apple/android/music/social/fragments/g;->d:Ljava/lang/Float;

    .line 30
    .line 31
    invoke-virtual/range {v0 .. v7}, Lcom/apple/android/music/social/fragments/SocialEditProfileOptionsFragment;->g1(ILjava/lang/String;Ljava/lang/Float;Loi/a;Lz0/n;II)V

    .line 32
    .line 33
    .line 34
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 35
    .line 36
    return-object p0
.end method
