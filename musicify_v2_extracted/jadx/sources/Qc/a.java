package Qc;

import Ic.h;
import Ic.i;
import Ic.j;
import Rc.m;
import Rc.n;
import Rc.s;
import android.graphics.ColorSpace;
import android.graphics.ImageDecoder;
import android.util.Log;
import android.util.Size;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements ImageDecoder.OnHeaderDecodedListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f15812a = s.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f15813b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f15814c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Ic.b f15815d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final m f15816e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f15817f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final j f15818g;

    /* JADX INFO: renamed from: Qc.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class C0170a implements ImageDecoder.OnPartialImageListener {
        @Override // android.graphics.ImageDecoder.OnPartialImageListener
        public final boolean onPartialImage(ImageDecoder.DecodeException decodeException) {
            return false;
        }
    }

    public a(int i10, int i11, i iVar) {
        this.f15813b = i10;
        this.f15814c = i11;
        this.f15815d = (Ic.b) iVar.c(n.f17125f);
        this.f15816e = (m) iVar.c(m.f17123f);
        h<Boolean> hVar = n.f17128i;
        this.f15817f = iVar.c(hVar) != null && ((Boolean) iVar.c(hVar)).booleanValue();
        this.f15818g = (j) iVar.c(n.f17126g);
    }

    @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
    public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
        s sVar = this.f15812a;
        int width = this.f15813b;
        int height = this.f15814c;
        if (sVar.b(width, height, this.f15817f, false)) {
            imageDecoder.setAllocator(3);
        } else {
            imageDecoder.setAllocator(1);
        }
        if (this.f15815d == Ic.b.PREFER_RGB_565) {
            imageDecoder.setMemorySizePolicy(0);
        }
        imageDecoder.setOnPartialImageListener(new C0170a());
        Size size = imageInfo.getSize();
        if (width == Integer.MIN_VALUE) {
            width = size.getWidth();
        }
        if (height == Integer.MIN_VALUE) {
            height = size.getHeight();
        }
        float fB = this.f15816e.b(size.getWidth(), size.getHeight(), width, height);
        int iRound = Math.round(size.getWidth() * fB);
        int iRound2 = Math.round(fB * size.getHeight());
        if (Log.isLoggable("ImageDecoder", 2)) {
            size.getWidth();
            size.getHeight();
        }
        imageDecoder.setTargetSize(iRound, iRound2);
        j jVar = this.f15818g;
        if (jVar != null) {
            imageDecoder.setTargetColorSpace(ColorSpace.get((jVar == j.DISPLAY_P3 && imageInfo.getColorSpace() != null && imageInfo.getColorSpace().isWideGamut()) ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB));
        }
    }
}
