package p348Qc;

import android.graphics.ColorSpace;
import android.graphics.ImageDecoder;
import android.util.Log;
import android.util.Size;
import p183Ic.C2363h;
import p183Ic.C2364i;
import p183Ic.EnumC2357b;
import p183Ic.EnumC2365j;
import p369Rc.AbstractC5098m;
import p369Rc.C5099n;
import p369Rc.C5104s;

/* JADX INFO: renamed from: Qc.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4784a implements ImageDecoder.OnHeaderDecodedListener {

    /* JADX INFO: renamed from: a */
    public final C5104s f16008a = C5104s.m7399a();

    /* JADX INFO: renamed from: b */
    public final int f16009b;

    /* JADX INFO: renamed from: c */
    public final int f16010c;

    /* JADX INFO: renamed from: d */
    public final EnumC2357b f16011d;

    /* JADX INFO: renamed from: e */
    public final AbstractC5098m f16012e;

    /* JADX INFO: renamed from: f */
    public final boolean f16013f;

    /* JADX INFO: renamed from: g */
    public final EnumC2365j f16014g;

    /* JADX INFO: renamed from: Qc.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements ImageDecoder.OnPartialImageListener {
        @Override // android.graphics.ImageDecoder.OnPartialImageListener
        public final boolean onPartialImage(ImageDecoder.DecodeException decodeException) {
            return false;
        }
    }

    public C4784a(int i10, int i11, C2364i c2364i) {
        this.f16009b = i10;
        this.f16010c = i11;
        this.f16011d = (EnumC2357b) c2364i.m3733c(C5099n.f17343f);
        this.f16012e = (AbstractC5098m) c2364i.m3733c(AbstractC5098m.f17341f);
        C2363h<Boolean> c2363h = C5099n.f17346i;
        this.f16013f = c2364i.m3733c(c2363h) != null && ((Boolean) c2364i.m3733c(c2363h)).booleanValue();
        this.f16014g = (EnumC2365j) c2364i.m3733c(C5099n.f17344g);
    }

    @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
    public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
        C5104s c5104s = this.f16008a;
        int width = this.f16009b;
        int height = this.f16010c;
        if (c5104s.m7400b(width, height, this.f16013f, false)) {
            imageDecoder.setAllocator(3);
        } else {
            imageDecoder.setAllocator(1);
        }
        if (this.f16011d == EnumC2357b.PREFER_RGB_565) {
            imageDecoder.setMemorySizePolicy(0);
        }
        imageDecoder.setOnPartialImageListener(new a());
        Size size = imageInfo.getSize();
        if (width == Integer.MIN_VALUE) {
            width = size.getWidth();
        }
        if (height == Integer.MIN_VALUE) {
            height = size.getHeight();
        }
        float fMo7392b = this.f16012e.mo7392b(size.getWidth(), size.getHeight(), width, height);
        int iRound = Math.round(size.getWidth() * fMo7392b);
        int iRound2 = Math.round(fMo7392b * size.getHeight());
        if (Log.isLoggable("ImageDecoder", 2)) {
            size.getWidth();
            size.getHeight();
        }
        imageDecoder.setTargetSize(iRound, iRound2);
        EnumC2365j enumC2365j = this.f16014g;
        if (enumC2365j != null) {
            imageDecoder.setTargetColorSpace(ColorSpace.get((enumC2365j == EnumC2365j.DISPLAY_P3 && imageInfo.getColorSpace() != null && imageInfo.getColorSpace().isWideGamut()) ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB));
        }
    }
}
