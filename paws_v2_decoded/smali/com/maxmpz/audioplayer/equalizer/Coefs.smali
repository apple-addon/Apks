.class public Lcom/maxmpz/audioplayer/equalizer/Coefs;
.super Ljava/lang/Object;
.source "_"


# direct methods
.method public static native native_calc_bands_coefs(I[Lcom/maxmpz/dsp/data/Band;[[D)I
    .annotation build Ldalvik/annotation/optimization/FastNative;
    .end annotation
.end method

.method public static native native_calc_coefs(IIIF[D)I
    .annotation build Ldalvik/annotation/optimization/FastNative;
    .end annotation
.end method

.method public static native native_filter_evaluate_freqs(IIIFFFIF[F)V
    .annotation build Ldalvik/annotation/optimization/FastNative;
    .end annotation
.end method

.method private static native native_modify_coefs_for_gain([DIIIFF)Z
    .annotation build Ldalvik/annotation/optimization/FastNative;
    .end annotation
.end method
