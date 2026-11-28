.class public Lorg/beyka/tiffbitmapfactory/TiffSaver;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lorg/beyka/tiffbitmapfactory/TiffSaver$SaveOptions;
    }
.end annotation


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "tiff"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/System;->loadLibrary(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "tiffsaver"

    .line 7
    .line 8
    invoke-static {v0}, Ljava/lang/System;->loadLibrary(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static appendBitmap(ILandroid/graphics/Bitmap;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/beyka/tiffbitmapfactory/exceptions/CantOpenFileException;,
            Lorg/beyka/tiffbitmapfactory/exceptions/NotEnoughtMemoryException;
        }
    .end annotation

    .line 5
    new-instance v0, Lorg/beyka/tiffbitmapfactory/TiffSaver$SaveOptions;

    invoke-direct {v0}, Lorg/beyka/tiffbitmapfactory/TiffSaver$SaveOptions;-><init>()V

    invoke-static {p0, p1, v0}, Lorg/beyka/tiffbitmapfactory/TiffSaver;->appendBitmap(ILandroid/graphics/Bitmap;Lorg/beyka/tiffbitmapfactory/TiffSaver$SaveOptions;)Z

    move-result p0

    return p0
.end method

.method public static appendBitmap(ILandroid/graphics/Bitmap;Lorg/beyka/tiffbitmapfactory/TiffSaver$SaveOptions;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/beyka/tiffbitmapfactory/exceptions/CantOpenFileException;,
            Lorg/beyka/tiffbitmapfactory/exceptions/NotEnoughtMemoryException;
        }
    .end annotation

    const/4 v0, 0x0

    const/4 v1, 0x1

    .line 6
    invoke-static {v0, p0, p1, p2, v1}, Lorg/beyka/tiffbitmapfactory/TiffSaver;->save(Ljava/lang/String;ILandroid/graphics/Bitmap;Lorg/beyka/tiffbitmapfactory/TiffSaver$SaveOptions;Z)Z

    move-result p0

    return p0
.end method

.method public static appendBitmap(Ljava/io/File;Landroid/graphics/Bitmap;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/beyka/tiffbitmapfactory/exceptions/CantOpenFileException;,
            Lorg/beyka/tiffbitmapfactory/exceptions/NotEnoughtMemoryException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object p0

    new-instance v0, Lorg/beyka/tiffbitmapfactory/TiffSaver$SaveOptions;

    invoke-direct {v0}, Lorg/beyka/tiffbitmapfactory/TiffSaver$SaveOptions;-><init>()V

    invoke-static {p0, p1, v0}, Lorg/beyka/tiffbitmapfactory/TiffSaver;->appendBitmap(Ljava/lang/String;Landroid/graphics/Bitmap;Lorg/beyka/tiffbitmapfactory/TiffSaver$SaveOptions;)Z

    move-result p0

    return p0
.end method

.method public static appendBitmap(Ljava/io/File;Landroid/graphics/Bitmap;Lorg/beyka/tiffbitmapfactory/TiffSaver$SaveOptions;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/beyka/tiffbitmapfactory/exceptions/CantOpenFileException;
        }
    .end annotation

    .line 2
    invoke-virtual {p0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0, p1, p2}, Lorg/beyka/tiffbitmapfactory/TiffSaver;->appendBitmap(Ljava/lang/String;Landroid/graphics/Bitmap;Lorg/beyka/tiffbitmapfactory/TiffSaver$SaveOptions;)Z

    move-result p0

    return p0
.end method

.method public static appendBitmap(Ljava/lang/String;ILandroid/graphics/Bitmap;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/beyka/tiffbitmapfactory/exceptions/CantOpenFileException;
        }
    .end annotation

    .line 3
    new-instance p1, Lorg/beyka/tiffbitmapfactory/TiffSaver$SaveOptions;

    invoke-direct {p1}, Lorg/beyka/tiffbitmapfactory/TiffSaver$SaveOptions;-><init>()V

    invoke-static {p0, p2, p1}, Lorg/beyka/tiffbitmapfactory/TiffSaver;->appendBitmap(Ljava/lang/String;Landroid/graphics/Bitmap;Lorg/beyka/tiffbitmapfactory/TiffSaver$SaveOptions;)Z

    move-result p0

    return p0
.end method

.method public static appendBitmap(Ljava/lang/String;Landroid/graphics/Bitmap;Lorg/beyka/tiffbitmapfactory/TiffSaver$SaveOptions;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/beyka/tiffbitmapfactory/exceptions/CantOpenFileException;
        }
    .end annotation

    const/4 v0, -0x1

    const/4 v1, 0x1

    .line 4
    invoke-static {p0, v0, p1, p2, v1}, Lorg/beyka/tiffbitmapfactory/TiffSaver;->save(Ljava/lang/String;ILandroid/graphics/Bitmap;Lorg/beyka/tiffbitmapfactory/TiffSaver$SaveOptions;Z)Z

    move-result p0

    return p0
.end method

.method public static native closeFd(I)V
.end method

.method private static synchronized native save(Ljava/lang/String;ILandroid/graphics/Bitmap;Lorg/beyka/tiffbitmapfactory/TiffSaver$SaveOptions;Z)Z
.end method

.method public static saveBitmap(ILandroid/graphics/Bitmap;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/beyka/tiffbitmapfactory/exceptions/CantOpenFileException;,
            Lorg/beyka/tiffbitmapfactory/exceptions/NotEnoughtMemoryException;
        }
    .end annotation

    .line 5
    new-instance v0, Lorg/beyka/tiffbitmapfactory/TiffSaver$SaveOptions;

    invoke-direct {v0}, Lorg/beyka/tiffbitmapfactory/TiffSaver$SaveOptions;-><init>()V

    invoke-static {p0, p1, v0}, Lorg/beyka/tiffbitmapfactory/TiffSaver;->saveBitmap(ILandroid/graphics/Bitmap;Lorg/beyka/tiffbitmapfactory/TiffSaver$SaveOptions;)Z

    move-result p0

    return p0
.end method

.method public static saveBitmap(ILandroid/graphics/Bitmap;Lorg/beyka/tiffbitmapfactory/TiffSaver$SaveOptions;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/beyka/tiffbitmapfactory/exceptions/CantOpenFileException;,
            Lorg/beyka/tiffbitmapfactory/exceptions/NotEnoughtMemoryException;
        }
    .end annotation

    const/4 v0, 0x0

    const/4 v1, 0x0

    .line 6
    invoke-static {v0, p0, p1, p2, v1}, Lorg/beyka/tiffbitmapfactory/TiffSaver;->save(Ljava/lang/String;ILandroid/graphics/Bitmap;Lorg/beyka/tiffbitmapfactory/TiffSaver$SaveOptions;Z)Z

    move-result p0

    return p0
.end method

.method public static saveBitmap(Ljava/io/File;Landroid/graphics/Bitmap;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/beyka/tiffbitmapfactory/exceptions/CantOpenFileException;,
            Lorg/beyka/tiffbitmapfactory/exceptions/NotEnoughtMemoryException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object p0

    new-instance v0, Lorg/beyka/tiffbitmapfactory/TiffSaver$SaveOptions;

    invoke-direct {v0}, Lorg/beyka/tiffbitmapfactory/TiffSaver$SaveOptions;-><init>()V

    invoke-static {p0, p1, v0}, Lorg/beyka/tiffbitmapfactory/TiffSaver;->saveBitmap(Ljava/lang/String;Landroid/graphics/Bitmap;Lorg/beyka/tiffbitmapfactory/TiffSaver$SaveOptions;)Z

    move-result p0

    return p0
.end method

.method public static saveBitmap(Ljava/io/File;Landroid/graphics/Bitmap;Lorg/beyka/tiffbitmapfactory/TiffSaver$SaveOptions;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/beyka/tiffbitmapfactory/exceptions/CantOpenFileException;
        }
    .end annotation

    .line 2
    invoke-virtual {p0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0, p1, p2}, Lorg/beyka/tiffbitmapfactory/TiffSaver;->saveBitmap(Ljava/lang/String;Landroid/graphics/Bitmap;Lorg/beyka/tiffbitmapfactory/TiffSaver$SaveOptions;)Z

    move-result p0

    return p0
.end method

.method public static saveBitmap(Ljava/lang/String;Landroid/graphics/Bitmap;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/beyka/tiffbitmapfactory/exceptions/CantOpenFileException;
        }
    .end annotation

    .line 3
    new-instance v0, Lorg/beyka/tiffbitmapfactory/TiffSaver$SaveOptions;

    invoke-direct {v0}, Lorg/beyka/tiffbitmapfactory/TiffSaver$SaveOptions;-><init>()V

    invoke-static {p0, p1, v0}, Lorg/beyka/tiffbitmapfactory/TiffSaver;->saveBitmap(Ljava/lang/String;Landroid/graphics/Bitmap;Lorg/beyka/tiffbitmapfactory/TiffSaver$SaveOptions;)Z

    move-result p0

    return p0
.end method

.method public static saveBitmap(Ljava/lang/String;Landroid/graphics/Bitmap;Lorg/beyka/tiffbitmapfactory/TiffSaver$SaveOptions;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/beyka/tiffbitmapfactory/exceptions/CantOpenFileException;
        }
    .end annotation

    const/4 v0, -0x1

    const/4 v1, 0x0

    .line 4
    invoke-static {p0, v0, p1, p2, v1}, Lorg/beyka/tiffbitmapfactory/TiffSaver;->save(Ljava/lang/String;ILandroid/graphics/Bitmap;Lorg/beyka/tiffbitmapfactory/TiffSaver$SaveOptions;Z)Z

    move-result p0

    return p0
.end method
